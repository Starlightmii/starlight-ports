# V10 live enforcing decision — 2026-11-24 (native labels, 180 s test)

Device: `dd89fda1` (sweetin / M2101K6I) · ColorOS 17 Starlight V10 · policy `plat_sepolicy_vers.txt = 30.0`, binary policy format 31 · kernel `4.14.357-reforge-*` · build `0db26aa7d67625a36f932c9a`.
Method: live `chcon` labels only, no KSU/LSPosed/Zygisk/Magisk module, no bind mount, no overlay, no flash, no reboot, no wipe, no fastboot. `adb` root used for diagnosis/commands only. KSU module count: **0** before and after.

Prepared set: `v10/logs/enforcing-native/REPORT.md`, `v10/work/fix-gaps/enforcing-native/{vendor_file_contexts.patch,vendor_init_enforcing.rc,enforcing_native_delta.cil,README.md,manifest.yaml}`.

---

## 1. Decision

**RUNTIME ENFORCING LEFT ON (`getenforce = Enforcing`).** The 180 s strict test completed with all auto-revert guards clear: stable `system_server`/SystemUI PIDs, `sys.boot_completed = 1`, no focus loss, **0 new `EGL_NOT_INITIALIZED`**, and no fatal UI / camera / GMS crash. Apps launched where the package actually has a launchable activity.

This is **runtime-only**. Persistence is NOT established: on next boot the device returns to Permissive (`ro.boot.selinux = permissive`) and the shipped labels return. A permanent fix still requires the Stage 1 labels baked into `vendor.img`, the Stage 2 CIL baked with a regenerated `precompiled_sepolicy`, and the boot cmdline/defaultprop change — none of which were done here.

---

## 2. Labels applied (reversible, `chcon` only)

Commands run (no file-context file edited, no policy reloaded):

```
adb shell chcon u:object_r:ion_device:s0 /dev/ion
adb shell chcon -R u:object_r:vendor_audio_data_file:s0 /data/vendor/dolby
```

Verified before → after:

| Path | Before | After |
|---|---|---|
| `/dev/ion` | `u:object_r:device:s0` | `u:object_r:ion_device:s0` |
| `/data/vendor/dolby` | `u:object_r:vendor_data_file:s0` | `u:object_r:vendor_audio_data_file:s0` |
| `/data/vendor/dolby/dax_sqlite3.db` | `u:object_r:vendor_data_file:s0` | `u:object_r:vendor_audio_data_file:s0` |

`/vendor` was **not** remounted or written. `gralloc.sm6150.so` therefore stayed `vendor_file` (erofs read-only), as in the prior diagnosis; its denial is nonfatal and is handled by the Stage 1 patch at bake time.

---

## 3. CIL compilation (validation only — nothing flashed)

`/system/bin/secilc` exists (346,560 B). The prepared `README.md` command **does not work as written**. Two corrections were needed:

1. `mapping/30.0.compat.cil` must **not** be an input — including it yields `Failed to resolve expandtypeattribute statement at .../30.0.cil:87`.
2. `/vendor/etc/selinux/plat_pub_versioned.cil` must be an input — without it, compiling the *shipped* vendor CIL already fails with `Failed to resolve typeattributeset statement at vendor_sepolicy.cil:260`.

Corrected, working command (delta appended to a temp copy of the vendor CIL, compiled to `/data/local/tmp` — **not** written to `precompiled_sepolicy`):

```
adb shell 'cat /vendor/etc/selinux/vendor_sepolicy.cil \
  /data/local/tmp/enforcing_native_delta.cil \
  > /data/local/tmp/vendor_sepolicy_combined.cil'

adb shell '/system/bin/secilc -m -M true -G -N -c 30 \
  /system/etc/selinux/plat_sepolicy.cil \
  /system/etc/selinux/mapping/30.0.cil \
  /system_ext/etc/selinux/system_ext_sepolicy.cil \
  /product/etc/selinux/product_sepolicy.cil \
  /data/local/tmp/vendor_sepolicy_combined.cil \
  /vendor/etc/selinux/plat_pub_versioned.cil \
  -f /data/local/tmp/fc_delta \
  -o /data/local/tmp/precompiled_sepolicy_test'
```

Result: **exit 0**, `/data/local/tmp/precompiled_sepolicy_test` = 1,752,916 B, SHA-256 `0ca455b96b2da051d5c09e6af030571972da35cad829cac09164bad12dfdb6aa`. The delta CIL is syntactically valid and compiles with current CIL sources.

For the baked build, substitute `/vendor/etc/selinux/vendor_sepolicy.cil` (with the delta appended) for the temp combined file in that command, then replace `/vendor/etc/selinux/precompiled_sepolicy` and remove the three `precompiled_sepolicy.*.sha256` hash files as the README describes. Note: recompiling the *unmodified* shipped CIL with the corrected command produced SHA-256 `44bdc21dd...` vs shipped `dedb581ab...`, so a regenerated binary is not byte-identical — the hash files must be regenerated/removed, not left stale. Nothing was loaded by init in this session.

---

## 4. Strict 180 s enforcing test

Setup: `setenforce 1` (rc 0, `getenforce = Enforcing`), then poll every 5 s for 181 s (37 samples). Each sample: `adb get-state`, `getenforce`, `sys.boot_completed`, `pidof system_server`, `pidof com.android.systemui`, `mCurrentFocus`, `dmesg | grep -c "avc:  denied"` (two spaces — the earlier count bug), `logcat -d -b crash` FATAL / EGL / severe counts. Auto-revert triggers: device offline, boot completion lost, enforce lost, system_server PID change, SystemUI PID change, any new EGL crash, any new fatal in SystemUI / system_server / camera / GMS, or `mCurrentFocus` null for >30 s.

### 4.1 Stability timeline (selected samples)

| t (s) | enforce | boot | system_server | SystemUI | focus | AVC cum. | EGL | FATAL cum. |
|---|---|---|---|---|---|---|---|---|
| pre | Permissive | 1 | 2711 | 3260 | KernelSU | 1948 | 75 | 373 |
| 1 | Enforcing | 1 | 2711 | 3260 | KernelSU | 1948 | 75 | 373 |
| 36 | Enforcing | 1 | 2711 | 3260 | Settings | 1995 | 75 | 373 |
| 41 | Enforcing | 1 | 2711 | 3260 | NotificationShade (Photos launched) | 2003 | 75 | 373 |
| 61 | Enforcing | 1 | 2711 | 3260 | KernelSU | 2037 | 75 | 373 |
| 91 | Enforcing | 1 | 2711 | 3260 | Mind Pilot | 2064 | 75 | 374 |
| 136 | Enforcing | 1 | 2711 | 3260 | Mind Pilot | 2111 | 75 | 376 |
| 141 | Enforcing | 1 | 2711 | 3260 | Starlight Camera | 2114 | 75 | 377 |
| 181 | Enforcing | 1 | 2711 | 3260 | Starlight Camera | 2166 | 75 | 433 |

* No auto-revert fired. PIDs unchanged throughout; `boot_completed` never dropped; focus never went null; EGL count stayed at the 75 historical baseline (zero new).
* AVC denials: **1948 → 2166 = +218** in 181 s. These are cumulative boot-wide kernel counts, not all from the window; none was fatal to the UI.
* FATAL count: 373 → 433 = **+60** (61 in the timestamped window). Breakdown: **58 `org.lunaris.dolby`** (`AudioEffect.checkStatus unavailable via reflection` / `AudioEffect: set/get parameter error`) and **3 `com.oplus.vip`**. **0** for SystemUI, system_server, GCam/Starlight Camera, Play Store/GMS. This is the known Stage 2 CIL gap, not a UI/camera/GMS failure.
* Final AVCs (top `permissive=0`, from captured samples): `system_server → default_android_service:service_manager find` (perf2/urcc, 31), `untrusted_app_29 (Starlight Camera) → vendor_sysfs_kgsl:file read` (gpu_busy/cur_freq, 20), `atlasservice → audioserver:binder call` (7), `surfaceflinger/midasd/theia_screen_monitor → default_android_service` (13 combined), `priv_app (Dolby) → vendor_system_prop:file read` (3), plus small toolbox/rootfs/hvdcp noise. The GCam sysfs reads did not crash the camera.
* No `/dev/ion` or `dax_sqlite3.db` denial appeared — the live labels are doing the work, consistent with the earlier 120 s test.

### 4.2 App launches (`monkey -p <pkg> 1`, once each, during the test)

| Requested app | Package | Result |
|---|---|---|
| Game Assistant | `com.oplus.games` | monkey rc 252 — `No activities found to run`; `cmd package resolve-activity` also reports *No activity found*. Not launchable on this build (not an enforcing regression). |
| Photos | `com.coloros.gallery3d` | rc 0, `Events injected: 1`, came to foreground. No crash. |
| Agent Framework | `com.oplus.matrix` | monkey rc 252 — `No activities found to run`; no activity exists on this build. |
| Mind Pilot | `com.oplus.aiassistant` | rc 0, `Events injected: 1`, came to foreground. No crash. |
| Play Store | `com.android.vending` | monkey rc 252 — `No activities found to run`; no activity exists (this package maps to `GooglePlayServicesUpdater.apk`, no launcher). |
| Starlight Camera | `com.google.android.GoogleCameraLMCR17` | rc 0, `Events injected: 1`, came to foreground, held focus through end of test. No camera crash; only the `vendor_sysfs_kgsl` read denials above. |

Package-name mapping was resolved from APK resource strings (e.g. `Agent Framework`, `Mind Pilot`, `/StarlightCamera/`, `Game Assistant` all appear in the respective `resources.arsc`).

---

## 5. Final live state

```
getenforce                 Enforcing
sys.boot_completed         1
system_server PID          2711 (unchanged)
SystemUI PID               3260 (unchanged)
/dev/ion                   u:object_r:ion_device:s0
/data/vendor/dolby         u:object_r:vendor_audio_data_file:s0
KSU modules                0
```

---

## 6. Persistence still required (not done)

1. Append `vendor_file_contexts.patch` to `/vendor/etc/selinux/vendor_file_contexts` and install `vendor_init_enforcing.rc` as `/vendor/etc/init/enforcing-labels.rc` (boot-time `restorecon_recursive /data/vendor/dolby`). Verify ueventd labels `/dev/ion` at creation after reboot.
2. Append `enforcing_native_delta.cil` to `/vendor/etc/selinux/vendor_sepolicy.cil`; regenerate `precompiled_sepolicy` with the **corrected** command in §3; remove the three `precompiled_sepolicy.*.sha256` files so init does not load a stale binary.
3. Remove the `androidboot.selinux=permissive` / Permissive boot default so Enforcing survives boot. Verify with `dmesg | grep -i selinux` in recovery.
4. Soak what this test could not: long Dolby playback (the FATAL loop is real until Stage 2 is baked), Bluetooth audio, video, suspend/resume, and at least one reboot already in Enforcing.

---

## 7. Restore steps (to return to the prior state)

```
adb shell setenforce 0
adb shell chcon u:object_r:device:s0 /dev/ion
adb shell chcon -R u:object_r:vendor_data_file:s0 /data/vendor/dolby
adb shell rm -f /data/local/tmp/enforcing_native_delta.cil \
  /data/local/tmp/vendor_sepolicy_combined.cil \
  /data/local/tmp/precompiled_sepolicy_test \
  /data/local/tmp/testA.policy /data/local/tmp/testB.policy \
  /data/local/tmp/testC.policy /data/local/tmp/testD.policy \
  /data/local/tmp/testF.policy /data/local/tmp/testG.policy \
  /data/local/tmp/control.policy /data/local/tmp/variantE*.policy \
  /data/local/tmp/fc_control /data/local/tmp/fc_delta
```

These restore the shipped labels and Permissive mode. The CIL artifacts under `v10/work/fix-gaps/enforcing-native/` were not modified.

---

## 8. Evidence

* Harness output: `/tmp/opencode/enforcing-180s/{harness.log,summary.json,crash.txt,avc_samples.txt,avc_permissive0.txt,final_state.txt}` (`summary.json` holds all 37 samples and the six launch records)
* Prepared diagnosis: `/run/media/starlight/Windows-SSD/v10/logs/enforcing-native/REPORT.md`
* Prepared artifacts: `/run/media/starlight/Windows-SSD/v10/work/fix-gaps/enforcing-native/`
