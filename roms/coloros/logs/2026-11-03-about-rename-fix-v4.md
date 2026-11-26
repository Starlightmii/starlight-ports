# V4 Issue 6 — About-device version rename ("Starlight test" -> "Starlight build")

## State
task: 2026-11-03-about-rename-fix-v4
status: done — tree edit only; no rebuild, no repack, no flash, no DSU, no reboot
device: dd89fda1 (sweetin), adb root uid=0, no su
trees: /data/DNA/DNA_V3_MERGED (system 5-part merged), /data/DNA/DNA_V2_FINAL (full source)
last_verified: 2026-11-03 19:52 — new prop values present in all 6 build.prop paths;
  `grep -rn "Starlight test" --include=build.prop` -> none; fixes #1-#7 md5 identical
  to pre-edit; `find -newerct "2026-11-03 19:47:00"` lists exactly the 10 intended paths
next_step: V4 repack (system from V3 tree, vendor from V2 tree); then boot-check
  `getprop persist.sys.oplus.ota_ver_display` = `PMA120_17.0.0.106(CN01) Starlight build`

## Change

About-device reads `ro.build.display.id.show` for the visible version line and the
OTA stack mirrors it into the persisted property `persist.sys.oplus.ota_ver_display`.
Both carried the word "test". The visible string is now "Starlight build"; codename /
version numbers are unchanged and the identity stays sweetin (M2101K6I).

### Prop files edited (old -> new)

| File | Line | Old | New |
|---|---|---|---|
| V3 `system/my_manifest/build.prop` | 55 | `ro.build.display.id.show=PMA120_17.0.0.106(CN01) Starlight test` | `...Starlight build` |
| V3 `system/my_manifest/build.prop` | 73 | `ro.build.display.id=CP2A.260605.016 Starlight test` | `...Starlight build` |
| V3 `system/system/build.prop` | 33 | `ro.build.display.id=CP2A.260605.016 Starlight test` | `...Starlight build` |
| V2 `my_manifest/build.prop` | 55/73 | (hardlink of V3 my_manifest) | same new values |
| V2 `system/system/build.prop` | 33 | (hardlink of V3 system/system) | same new value |
| V2 `product/etc/build.prop` | 30 | `ro.build.display.id=CP2A.260605.016 Starlight test` | `...Starlight build` |
| V2 `odm/etc/build.prop` | 172/173 | `ro.build.display.id` + `.show` = `... Starlight test` | `... Starlight build` |

V3 `system/my_manifest/build.prop` was hardlinked to `V2_FINAL/my_manifest/build.prop`
(ino 212536); `system/system/build.prop` likewise (ino 210459). Each was replaced via
a new inode (mode/owner/SELinux ctx/mtime preserved) and then re-linked with `ln -f`,
so both trees now share one new inode each (ino 69095 and 68803, links=2) and are
guaranteed identical. `product` and `odm` build.props were independent files.

Resulting sizes: my_manifest 5673 -> 5675 B; system/system 11864 -> 11865 B
(the expected +1 byte per "test" -> "build").

### Persisted `persist.sys.oplus.ota_ver_display`

The prop has **no static definition** anywhere in either tree (only APK strings and
`system_ext/etc/obrain/config/midas.conf` ota_version entries; `grep -rIl ota_ver`
returned nothing else). It is written by the OTA stack and persisted in
`/data/property`, so a build.prop default is ignored once set. Added a boot-time
setter following the fix #2 / fix #3 vendor pattern:

- **NEW** `V2_FINAL/vendor/bin/starlight-about.sh` — 0755 root:root,
  `u:object_r:vendor_qti_init_shell_exec:s0`, md5 `76bead3b03a278866f1c67e85f84a6a8`
  - on `sys.boot_completed=1`, compares `getprop persist.sys.oplus.ota_ver_display`
    with `PMA120_17.0.0.106(CN01) Starlight build`; if different calls `setprop`
    and logs to tag `starlight-about`. No marker: it is a no-op in steady state and
    deliberately corrects an upgraded `/data/property` value once. `sh -n` passes.
- **NEW** `V2_FINAL/vendor/etc/init/starlight-about.rc` — 0644 root:root,
  `u:object_r:vendor_configs_file:s0`, md5 `59c51a229008d79d731462964f908370`
  - `service starlight-about /system/bin/sh /vendor/bin/starlight-about.sh`
    (`user root`, `group root system`, `seclabel u:r:init:s0`, `disabled`,
    `oneshot`), started by `on property:sys.boot_completed=1`.
- `/system/bin/{getprop,setprop,log,sh}` confirmed present in the merged tree.

No `ro.*` prop is set at boot (impossible after init); the build.prop handles those.

### Config entries (match sibling starlight-* style)

- `V2_FINAL/config/vendor_fs_config` (+2 lines, 3625 -> 3627):
  - `vendor/bin/starlight-about.sh 0 0 0755`
  - `vendor/etc/init/starlight-about.rc 0 0 0644`
- `V2_FINAL/config/vendor_file_contexts` (+2 lines, 3630 -> 3632):
  - `/vendor/bin/starlight-about.sh u:object_r:vendor_qti_init_shell_exec:s0`
  - `/vendor/etc/init/starlight-about.rc u:object_r:vendor_configs_file:s0`
- Both configs kept root:root 0666, `u:object_r:system_data_root_file:s0` (append
  in place, inode/mode unchanged).

## Verification (real output)

- `grep -n ro.build.display.id` on all six build.prop files -> every value ends
  `Starlight build`; `.show` = `PMA120_17.0.0.106(CN01) Starlight build`,
  `.id` = `CP2A.260605.016 Starlight build`.
- `grep -rn "Starlight test" /data/DNA/... --include=build.prop` -> **none**.
- `diff -u` backup vs current: exactly the hunk(s) shown above, nothing else.
- `find ... -name "*.abouttmp"` -> none (no temp files left).
- New script/rc perms/contexts as listed; `sh -n` -> ok.
- Fixes #1-#7 md5 unchanged (pre == post):
  - `ebd777d6...` V3 my_product/build.prop (#1 screenhole)
  - `9684a491...` dms-hal-2-0.rc, `c95b503e...` vendor.dolby...service.rc (#2)
  - `30671382...` starlight-cts.sh, `e3f09cfa...` starlight-cts.rc (#3)
  - `ed31dc39...` oplus_forceota_dexopt.xml (#4 sogou)
  - OplusCamera/SogouInput dirs still absent (#4/#5)
  - `b105b482...` starlight-torchd.sh, `acdb5584...` starlight-torchd.rc,
    `4357fccb...` torch privapp-permissions (#6)
  - `38b3923a...` compatibility_matrix.device.xml (V3+V2), `f18c0c85...`
    vendor compatibility_matrix.xml (#7)
- `find /data/DNA/DNA_V3_MERGED /data/DNA/DNA_V2_FINAL -newerct "2026-11-03 19:47:00" -type f`
  -> exactly 10 paths: 6 build.prop files, 2 new vendor files, 2 vendor configs.

## Backup / rollback

Backup dir: `/data/DNA/v2_work/about-rename-v4-backup-2026-11-03/`
(6 build.props + 2 vendor configs, `cp -a`; the two hardlink pairs are stored as
separate copies `V3_*` / `V2_*`).

Rollback: copy the 6 backups back over their paths (then `ln -f V3 V2` for the two
pairs if the hardlink should be restored), remove
`V2_FINAL/vendor/{bin/starlight-about.sh,etc/init/starlight-about.rc}`, and remove
the 2+2 appended config lines.

## Notes / caveats

- No flash/reboot/DSU was performed, so the About line is not live-tested. The live
  device is on the main ColorOS OS (`PLQ110_...`), not the V3 DSU, so `getprop`
  there is not evidence.
- The V4 repack must take **system** from `/data/DNA/DNA_V3_MERGED/system` and
  **vendor** from `/data/DNA/DNA_V2_FINAL/vendor` (V3 has no vendor tree).
- If a future OTA write lands after `sys.boot_completed=1`, the About line could be
  reverted for that boot; current OTA stack writes from the (already fixed) build.prop
  at boot, and the setter runs at boot_completed. Re-run
  `/vendor/bin/starlight-about.sh` where root is available to fix it live.
