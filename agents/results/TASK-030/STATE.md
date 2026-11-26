# TASK-030 — Critical services and donor HAL pruning

## State
task: TASK-030
status: done
last_verified: 2026-11-02 01:2x IST on live device dd89fda1 (adb, root shell)
next_step: none — acceptance met with 0 matching critical services; no rc edit needed.
  Optional follow-up (not in acceptance): disable `nqnfcinfo` (NFC, binary removed)
  and `ufcsd`/`wlschgd` (ODM charger HALs, binaries removed) to silence exec failures.

## Environment
- Work tree: `/data/DNA/DNA_V2_FINAL` (on-device; vendor = writable EEA copy)
- No reboot, no flash, no image write. Read-only on the tree (no files modified).
- rc files pulled to `/tmp/opencode/t030` (299 under the 5 partitions + 302 tree-wide,
  all rc files in the tree are inside vendor/system_ext/system/odm/product).

## 1. Critical service inventory (acceptance 1–3)

Parser: 302 `.rc` files, init `service` blocks, option `critical` (fixed to not
break on unindented `class main` lines; every `critical` line in the tree maps to
a block). Result: **8 critical service blocks, all platform, 0 vendor.oplus.\***.

| service | binary | exists in tree | vendor.oplus | action |
|---|---|---|---|---|
| hwservicemanager | /system/system_ext/bin/hwservicemanager | YES (system_ext/bin, 99936, 755; same md5 in system/system/bin) | no | kept |
| keystore2 | /system/bin/keystore2 | YES (2556472, 755) | no | kept |
| lmkd | /system/bin/lmkd | YES (134000, 755) | no | kept |
| mmd | /system/bin/mmd | YES (104432, 755) | no | kept |
| servicemanager | /system/bin/servicemanager | YES (108736, 755) | no | kept |
| ueventd | /system/bin/ueventd | YES (symlink -> init; init 2876040, 755) | no | kept |
| zygote (32) | /system/bin/app_process | YES (symlink -> app_process64, 23208, 755) | no | kept |
| zygote (64) | /system/bin/app_process64 | YES (23208, 755) | no | kept |

- No critical service references a missing binary, so nothing was disabled/removed.
- The `oplus` substring inside servicemanager/zygote blocks is only `#ifdef OPLUS_*`
  comments (preprocessor markers), not a HAL/binary reference.
- `zygote64.rc` has `class main` unindented and `disabled` inside
  `#ifdef OPLUS_FEATURE_QUICKBOOT`; the tree rc is md5-identical to the live
  booting system (`bd82f548...`), so ColorOS init handles it — not touched.

## 2. hwservicemanager (acceptance 4) — PASS
- `system_ext/bin/hwservicemanager` 99936 B, mode 755; md5 `c6553f7205f845962f5ddbcaa0a8a4ee`
- same md5 at `system/system/bin/hwservicemanager` and live `/system_ext/bin/hwservicemanager`
- service is `critical` + `disabled`, started explicitly by `init.rc:1014 start hwservicemanager`
- live: `ps -A | grep hwservicemanager` -> pid 700 running.

## 3. needed_check.py (acceptance 5)

Command (vendor copied to host at `/home/starlight/t030/vendor`, system/odm/
system_ext/product mirrored by filename, VNDK v30 apex unpacked from
`system_ext/apex/com.android.vndk.v30.apex` with debugfs):

```
python3 sweet-rom-porting/scripts/needed_check.py \
  --vendor /home/starlight/t030/vendor --odm /home/starlight/t030/odm \
  --system /home/starlight/t030/system/system \
  --system-ext /home/starlight/t030/system_ext --product /home/starlight/t030/product
```
- lenient: scanned **1925 ELF**, **43 distinct missing** DT_NEEDED names
  (libaudioroute.so, libwifi-system-iface.so, android.hardware.wifi@1.0.so, …)
- cross-check: all 43 are present in the VNDK v30 APEX. Strict run
  (`--apex-libs .../vndk/lib64 --apex-libs .../vndk/lib`) -> **1 distinct**:
  `libselinux.so` (176 users)
- `libselinux.so` is a platform lib: exists at `system/system/lib64/libselinux.so`
  in the tree, and live `/vendor/bin/base64` (which NEEDs libselinux.so) runs
  with exit 0 -> resolves at runtime.
- **Real broken links: 0. Nothing fixed, nothing fabricated.**

## 4. Extra findings (documented, not changed)
- Tree vs live `/vendor/bin` filename diff: 1 file (live `wlfx0install-recoverybak0xwlf`
  artifact). `/vendor/bin/hw` and `/odm/bin*`: only the NFC binaries removed
  (android.hardware.nfc@1.2-service, vendor.nxp/oplus nfc services, nqnfcinfo) —
  intentional per goal.md item 11 (sweetin has no NFC).
- 83 services reference a binary missing from the tree; 81 are also missing on the
  live working ROM (68 of the 83 are `disabled`). 2 are tree-only gaps, both NFC:
  `nqnfcinfo` (/odm/bin/nqnfcinfo, late_start, enabled) and
  `vendor.nfc_hal_service` (/vendor/bin/hw/android.hardware.nfc@1.2-service, disabled).
- Donor ODM charger HALs with removed binaries and live start triggers:
  `ufcsd` (/odm/bin/hw/ufcsd), `wlschgd` (/odm/bin/hw/wlschgd) in
  `odm/etc/init/vendor.oplus.hardware.charger-V3-service.rc`. Not `critical`.
- Staging modes in `vendor/bin` + `odm/bin/hw` are 644, but the image build uses
  `config/vendor_fs_config` (e.g. `vendor/bin/displayfeature 0 2000 0755`), so the
  repacked image keeps 0755. No action.

## 5. Size (acceptance: final du)
`du -sk /data/DNA/DNA_V2_FINAL` -> **10,337,335 KiB** (unchanged; no edits)

## Log
- 2026-11-02 00:5x adb devices -> dd89fda1 device
- 00:53 tar of 5 init dirs (299 rc) -> /tmp/opencode/t030/init.tar
- 00:56 scan.py (fixed block parser) -> 8 critical blocks, 0 oplus
- 00:57 binary checks -> all 8 exist (incl. symlink targets)
- 01:01 vendor ELF dirs pulled -> 1,504,872 KiB local mirror
- 01:07 needed_check lenient -> 1925 scanned / 43 missing
- 01:08 VNDK v30 apex pulled (114,761,728 B) + debugfs names -> 287 libs/dir
- 01:12 needed_check strict (apex libs) -> 1 missing (libselinux.so)
- 01:15 761-service inventory + tree/live binary checks -> 83 missing, 81 also on live
- 01:18 live /vendor/bin/base64 (NEEDs libselinux) -> exit 0
- 01:2x hwservicemanager md5 identical tree/live, pid 700 running
- 01:2x du -sk -> 10,337,335 KiB
