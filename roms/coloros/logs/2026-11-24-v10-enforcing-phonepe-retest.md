# V10 runtime enforcing retest with PhonePe — 2026-11-24

Device: `dd89fda1` (sweetin / M2101K6I) · ColorOS 17 Starlight V10 · Android 17 / API 37 · kernel `4.14.357-reforge` · boot completed.
Method: reuses the runtime-only method from `2026-11-24-v10-enforcing-decision.md`. `setenforce 1` only — **no** policy load, no flash, no fastboot, no reboot, no wipe, no module install, no bind mount, no overlay, no vendor remount/write, no `setprop ro.boot.selinux`, no defaultprop change, no Play Integrity / Kaorios module or prop touched.

---

## 1. Result

**STABLE — left in `getenforce = Enforcing`.** Test ran **234 s** (target ≥180 s), 41 samples at 5 s, **zero auto-revert trips**.

| Guard | Threshold | Observed |
|---|---|---|
| adb state | must stay `device` | `device` throughout |
| `getenforce` | must stay `Enforcing` | `Enforcing` all 41 samples |
| `sys.boot_completed` | must stay `1` | `1` throughout |
| `system_server` PID | must not change | `21985` constant |
| SystemUI PID | must not change | `23033` constant |
| new `EGL_NOT_INITIALIZED` | must be 0 | `0 → 0` (crash buffer empty) |
| new guarded FATAL (SystemUI / system_server / camera / GMS / PhonePe) | must be 0 | `0 → 0` |
| PhonePe crash | must not appear | none |

`mCurrentFocus` was `null` at one sample only (t=67 s, between PhonePe finishing and launcher redraw) and recovered at t=73 s — well under the 30 s limit.

---

## 2. Exact commands

Preflight (verified current state, not assumed):

```
adb -s dd89fda1 shell 'getenforce; cat /proc/cmdline; getprop sys.boot_completed; pidof system_server; pidof com.android.systemui'
adb -s dd89fda1 shell 'ls -Zd /dev/ion /data/vendor/dolby /data/vendor/dolby/dax_sqlite3.db'
adb -s dd89fda1 shell 'ls -A /data/adb/modules | wc -l'          # -> dir absent, 0 modules
adb -s dd89fda1 shell 'pm list packages com.phonepe.app; cmd package resolve-activity --brief com.phonepe.app'
adb -s dd89fda1 shell 'dmesg | grep -c "avc:  denied"; logcat -d -b crash | grep -c FATAL'
```

Reversibility probe (2 s, before committing to the long run):

```
adb -s dd89fda1 shell 'setenforce 1; echo rc1=$?; getenforce; setenforce 0; echo rc0=$?; getenforce'
# rc1=0 / Enforcing / rc0=0 / Permissive
```

Test:

```
adb -s dd89fda1 shell setenforce 1
# then 41 x 5 s samples (getenforce, boot_completed, pidof system_server,
#   pidof com.android.systemui, dmesg avc count, crash-buffer EGL/FATAL,
#   dumpsys window mCurrentFocus)
adb -s dd89fda1 shell "monkey -p com.phonepe.app -c android.intent.category.LAUNCHER 1"
adb -s dd89fda1 exec-out screencap -p > phonepe_shot.png
```

Recovery command kept ready (not needed): `adb -s dd89fda1 shell setenforce 0`.

Harness script: `/tmp/opencode/v10-phonepe/harness.sh`. All adb shell commands ran as root (`uid=0`, `u:r:ksu:s0`), so no `su -c` wrapper was required.

---

## 3. PhonePe (`com.phonepe.app`)

Launched at t=53 s (monkey, `Events injected: 1`, rc 0). Activity: `com.phonepe.login.internal.ui.views.LoginActivity`, pid **7122** at t=61 s, focus held. Screenshot shows the **"Enter mobile number"** login screen fully rendered, keyboard up, network active (`12.0 KB/s` in status bar) — i.e. the app reached its UI and its network stack worked under Enforcing.

At 19:52:51 (t≈76 s) the activity self-finished (`LoginActivity ... isExiting`, `LoginOrchestratorActivity ... EXITING`). Not a crash: **no** `am_proc_died`, **no** dropbox entry, **no** crash-buffer entry, **no** tombstone, **no** ANR. This is PhonePe's normal login-provider hand-off when left untouched.

PhonePe-related denials during the window (15 lines, all `permissive=0`, none fatal, none `execute`/`entrypoint`):

| Count | Access | Target |
|---|---|---|
| 6 | read | `vendor_display_prop` |
| 3 | read | `vendor_system_prop` |
| 2 | read | `serialno_prop` |
| 1 | write | `oplus_dnsproxyd` (`socket_device:sock_file`) |
| 3 | ioctl 0x6722 | own `apk_data_file` via `ll.splashscreen` (SystemUI splash) |

The `oplus_dnsproxyd` socket write is the only one with plausible functional impact; DNS/network still worked (12 KB/s, app rendered). Candidate for the Stage 2 CIL, not a blocker.

---

## 4. AVC / crash summary

* Cumulative denial count `1884 → 2129` (**+245** over 234 s). New denial lines extracted by diffing pre/post `dmesg` = **472 lines, all `permissive=0`**, **0** `permissive=1`.
* **0** `execute` / `entrypoint` denials — nothing failed to start.
* Top new denials (none affected UI, camera, or GMS):

| Count | Source | Access |
|---|---|---|
| 115 | `vendor_hvdcp` | `sysfs:file read` (`soc_reporting_ready`) |
| 77 | `midasd` | `default_android_service:service_manager find` (charger) |
| 67 | `theia_screen_monitor` | `default_android_service:service_manager find` (cwb) |
| 64 | `system_server` | `default_android_service:service_manager find` (charger/perf2/urcc) |
| 45 | `surfaceflinger` | `default_android_service:service_manager find` (perf) |
| 14 | `toolbox` (my own `getprop`/`pidof` probes) | `init:fifo_file`, `rootfs:dir` |
| 12 | `system_app` | `default_android_service:service_manager find` |
| 10 | `system_server` | `setsched` → `priv_app:process` (OomAdjuster) |
| 9 | `atlasservice` | `audioserver:binder call` |
| 6 | `platform_app` | `urcc` service_manager find |

* Crash artifacts: crash buffer **0 lines** before and after (EGL 0, FATAL 0). Newest dropbox entry 18:58, newest tombstone 18:08, newest ANR 15:37 — **all before the 19:51–19:55 test window**.
* No `/dev/ion` or `dax_sqlite3.db` denial appeared; the live labels are doing their job.

---

## 5. Final live state

```
getenforce                  Enforcing
/sys/fs/selinux/enforce     1
sys.boot_completed          1
system_server PID           21985 (unchanged)
SystemUI PID                23033 (unchanged)
/dev/ion                    u:object_r:ion_device:s0
/data/vendor/dolby          u:object_r:vendor_audio_data_file:s0
/data/vendor/dolby/dax_sqlite3.db  u:object_r:vendor_audio_data_file:s0
KSU modules                 0 (/data/adb/modules absent)
```

---

## 6. Scope / caveats

* **Runtime only.** `ro.boot.selinux=permissive` and `androidboot.selinux=permissive` are untouched, so the next boot returns to Permissive and shipped labels. Persistence still needs the Stage 1 labels baked into `vendor.img`, the Stage 2 CIL + regenerated `precompiled_sepolicy`, and the boot-default change (see the decision report §6).
* No secilc compile was needed this run; the existing `/data/local/tmp/enforcing_native_delta.cil` and `precompiled_sepolicy_test` from the earlier session are still present and were **not** loaded or modified. `precompiled_sepolicy` on `/vendor` was not touched.
* Device is rooted (`u:r:ksu:s0`) and PhonePe is a UPI app — Play Integrity/root detection behaviour is outside this test and was not modified.

---

## 7. Evidence

* Report evidence dir: `roms/coloros/logs/2026-11-24-v10-enforcing-phonepe-evidence/` — `phonepe_shot.png` (1080x2400 login screen), `avc_new.txt` (472 new denials), `harness.log` (41 samples), `final_state.txt`, `summary.json`
* Working copies: `/tmp/opencode/v10-phonepe/` (`harness.log`, `avc_pre.txt`, `avc_post.txt`, `avc_new.txt`, `crash_post.txt`, `summary.json`)
* Prior method: `roms/coloros/logs/2026-11-24-v10-enforcing-decision.md`
