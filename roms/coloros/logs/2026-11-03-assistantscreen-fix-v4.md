# 2026-11-03 — V4 Fix #3: restore com.coloros.assistantscreen (Circle to Search)

## State
task: 2026-11-03-assistantscreen-fix-v4 (V4 batch, fix #3)
status: done — tree edit only; NO flash, NO DSU, NO reboot, NO repack
device: dd89fda1 (sweetin), adb root uid=0, no su
last_verified: 2026-11-03 18:30 — APK present at the V3 target with md5/sha256
  matching the donor copy; package parsed as com.coloros.assistantscreen;
  4 system + 2 vendor config files carry the new entries; `find -newerct`
  since 18:24 lists only the intended files/dirs; fix #1 and fix #2 hashes
  unchanged.
next_step: V4 repack — system.img from /data/DNA/DNA_V3_MERGED/system with
  V3_MERGED/config/system_{fs,file_contexts}.merged, and vendor.img from
  /data/DNA/DNA_V2_FINAL/vendor with V2 config/vendor_* (same as the V3 build,
  and required anyway for fix #2). Then live-test CTS.

## Source of the APK (found)

- The donor extracted tree `/data/DNA/DNA_DNA_PORT_ROM/my_stock/app/AssistantScreen`
  is stripped (only an empty `oat/arm64`); the SEP tree has no such app; the
  V1/SEP super/system images are post-removal too.
- The **donor EROFS image itself still contains the file**:
  `/data/media/0/DNA/DNA_DNA_PORT_ROM/my_stock.img` (4,713,422,848 B, EROFS,
  magic e2e1f5e0 at +1024). Mounted read-only on-device:
  `mount -t erofs -o loop,ro /data/media/0/DNA/DNA_DNA_PORT_ROM/my_stock.img /data/local/tmp/mnt_stock`
  -> `app/AssistantScreen/AssistantScreen.apk` (98,044,642 B) +
  `app/AssistantScreen/oat/arm64/AssistantScreen.vdex` (1,104,992 B).
- Package confirmed by parsing the binary AndroidManifest.xml (AOSP AXML string
  pool, UTF-16LE): `manifest package = com.coloros.assistantscreen`,
  `versionName 17.0.48`, `versionCode 170000048`, no sharedUserId.
  (aapt2 is not installed on host or device; the AXML parser reads the same
  `package` attribute aapt2 badging would report.)
- Original layout is **`my_stock/app/AssistantScreen`**, not priv-app. Mirrored
  exactly. TASK-003's inventory also recorded `my_stock/app/AssistantScreen`.
  The priv-app allowlist under `my_stock/etc/permissions/privapp-permissions-oplus-product.xml`
  lists only `MANAGE_EXTERNAL_STORAGE` for this package; the runtime grants are
  in `default_grant_permissions_list.xml`. Since the donor ships the app in
  `app/`, it stays in `app/` (the service is exported; CTS binding does not
  require priv-app).

## Files placed (V3 merged system)

- `system/my_stock/app/AssistantScreen/AssistantScreen.apk`
  98,044,642 B, 0644 root:root, ctx `u:object_r:system_file:s0`,
  md5 `d1c21cb803a9624c5451300f7c4ee6d0`,
  sha256 `051712ebacc676d770548cf148ceef3c61bab4f3f8887dd39352c299694f89c9`
- `system/my_stock/app/AssistantScreen/oat/arm64/AssistantScreen.vdex`
  1,104,992 B, 0644 root:root, ctx `u:object_r:system_file:s0`,
  md5 `92c8ebc3f6b426e9ca92ab434fe95904`,
  sha256 `e699e82031b495c9fb59c251fff1b4a78d0ae98b9308744865270e988afd1502`
- Dirs `AssistantScreen`, `oat`, `oat/arm64`: 0755 root:root,
  ctx `u:object_r:system_data_root_file:s0` (matches SmartSideBar siblings in
  the staging tree); mtime mirrors the donor (2026-09-30 19:13).

## Config entries added (mirroring sibling style)

- `V3_MERGED/config/system_fs_config.merged` — +5 lines (11706 -> 11711),
  inserted after the `my_stock/app/Aod/oat/arm64/Aod.vdex` block:
  `my_stock/app/AssistantScreen{,.../AssistantScreen.apk,.../oat,.../oat/arm64,.../oat/arm64/AssistantScreen.vdex}`
  with 0755 dirs / 0644 files, uid/gid 0.
- `V3_MERGED/config/system_file_contexts.merged` — +5 lines (11711 -> 11716),
  same paths, all `u:object_r:system_file:s0`.
- `V2_FINAL/config/my_stock_fs_config` — +5 lines (972 -> 977), same fs_config
  style (`my_*` key set, used if a per-partition my_stock image is rebuilt).
- `V2_FINAL/config/my_stock_file_contexts` — +5 lines (973 -> 978), same labels.
- `V2_FINAL/config/vendor_fs_config` — +2 lines (3623 -> 3625) for the new
  boot script/rc (0755 / 0644).
- `V2_FINAL/config/vendor_file_contexts` — +2 lines (3628 -> 3630):
  `/vendor/bin/starlight-cts.sh u:object_r:vendor_qti_init_shell_exec:s0`,
  `/vendor/etc/init/starlight-cts.rc u:object_r:vendor_configs_file:s0`
  (same labels as starlight-perf.*).
- Owner/mode/SELinux ctx/mtime of all six config files restored to their
  pre-edit values (`system_data_root_file`).

## Assist flags (no static default exists)

Searched whole V3/V2 trees and the donor `my_stock` build.prop/etc:
`assist_screenshot_enabled` / `assist_structure_enabled` occur nowhere as a
static default (no settings_global/secure overlay, no build.prop key). Chosen
mechanism: first-boot `sys.boot_completed=1` setter, following the
starlight-perf/starlight-torchd vendor pattern.

- NEW `V2_FINAL/vendor/bin/starlight-cts.sh` (0755,
  `vendor_qti_init_shell_exec`) — if `/data/system/starlight-cts.flags` is
  absent, runs `settings put secure assist_screenshot_enabled 1` and
  `... assist_structure_enabled 1`, logs to `starlight-cts`, writes the marker
  only if both succeed. The marker means a later user change is not overwritten
  on every boot; a factory reset (or deleting the marker) re-applies it.
- NEW `V2_FINAL/vendor/etc/init/starlight-cts.rc` (0644,
  `vendor_configs_file`) — `service starlight-cts ... user root`, `disabled`,
  `oneshot`, started only by `on property:sys.boot_completed=1`.
  Root UID passes the settingsprovider WRITE_SECURE_SETTINGS check; the tree
  also runs SELinux permissive (`getenforce` = Permissive).
- Both files are in the vendor fix source, so the V4 **vendor** repack picks
  them up (fix #2 already requires a vendor repack).

## Verification (real output)

- `ls -laR` target: APK + `oat/arm64/AssistantScreen.vdex` present, 0644 root:root.
- `md5sum`/`sha256sum` on device == pulled donor copy (values above).
- AXML parse: `manifest package = com.coloros.assistantscreen`.
- `wc -l` / `grep -c`: 11711+5, 11716+5, 977+5, 978+5, 3625+2, 3630+2 lines;
  `grep -n` shows the entries in the Aod..BaseOcrScanner slot.
- `diff -u` vs the backups: exactly +5 (system/my_stock) / +2 (vendor) lines,
  nothing else changed.
- `sh -n` accepts `starlight-cts.sh` on host and on device.
- `/system/bin/settings` and `/system/bin/log` exist in the merged config.
- `find /data/DNA/DNA_V3_MERGED /data/DNA/DNA_V2_FINAL -newerct "2026-11-03 18:24:00" -print`
  lists only: the 6 edited configs, the 2 new vendor files, the 4 new
  AssistantScreen paths, and their parent dirs.
- Fix #1/#2 untouched: V3 my_product/build.prop `ebd777d6...`,
  V2 my_product/build.prop `910d5ad1...`, dms-hal-2-0.rc `9684a491...`,
  vendor.dolby...service.rc `c95b503e...`.

## Notes / caveats

- `my_manifest/etc/my_stock.map` is a shipped build-time block map; it is not
  consumed at boot and was intentionally left untouched.
- `V3_MERGED` has no vendor tree; the vendor fix source is `V2_FINAL/vendor`
  (same convention as V4 fix #2). A V4 repack must include system (V3 tree) and
  vendor (V2 tree).
- No flash/reboot/DSU was performed, so CTS is not yet live-tested. To force a
  re-apply after testing manually: `rm /data/system/starlight-cts.flags` and
  re-run `/vendor/bin/starlight-cts.sh`, then check
  `settings get secure assist_screenshot_enabled` = 1.

## Backups / rollback

- `adb shell` backup dir:
  `/data/DNA/v2_work/assistantscreen-v4-backup-2026-11-03/`
  (4 system/my_stock configs + 2 vendor configs, `cp -a`).
- Rollback: restore those six files, `rm -rf` the AssistantScreen dir in
  V3_MERGED/system/my_stock/app, and delete
  `V2_FINAL/vendor/{bin/starlight-cts.sh,etc/init/starlight-cts.rc}`.
- Donor image mount was read-only; `my_stock.img` was not modified.

## Log
- 18:03 verified device dd89fda1, trees, and that the donor extracted tree has
  no APK.
- 18:04 donor `my_stock.img` is EROFS and contains the APK dirent; extracted
  manifest strings show the package's intent actions.
- 18:18 mounted donor image ro, copied APK+vdex to /data/local/tmp, pulled.
- 18:20 AXML parse = com.coloros.assistantscreen / 17.0.48 / 170000048.
- 18:25 pushed APK+vdex to V3 target; md5 verified.
- 18:26 edited 4 system configs and 2 vendor configs from pulled copies;
  diffs are exactly the added lines.
- 18:27 added `starlight-cts.sh` + `starlight-cts.rc` to V2_FINAL/vendor;
  `sh -n` OK.
- 18:28 restored SELinux contexts, re-verified hashes/line counts.
- 18:30 ctime scan confirms only intended paths changed; fix #1/#2 hashes
  unchanged.
