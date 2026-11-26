# 2026-11-04 — V5 Task 2: Dolby DMS SELinux fix applied to vendor tree

## State
task: 2026-11-04-v5-task2-dolby-applied
status: done
device: dd89fda1, MAIN OS (ro.gsid.image_running=0), adb root uid=0
  (u:r:su:s0), no reboot / no flash / no gsi_tool
last_verified: 2026-11-04 16:33 — apply.sh rc=0; md5s match the staged
  tree-patched set; exactly 4 files modified; second run rc=0 and md5s
  unchanged (idempotent)
next_step: repack vendor.img with config/vendor_fs_config +
  config/vendor_file_contexts, then boot and check
  `getprop init.svc.dms-hal-2-0` = running and `lshal | grep -i dms`

## What was applied

`roms/coloros/fixes/lunarisdolby-v2/dms-selinux-fix/apply.sh` was pushed to
`/data/local/tmp/dms-apply.sh` (md5 c48e6b6b…, matches repo) and run on-device:

```
sh /data/local/tmp/dms-apply.sh /data/DNA/DNA_V2_FINAL/vendor /data/DNA/DNA_V2_FINAL/config
```

The script pins the DMS HAL service to the existing valid `hal_audio_default`
domain, relabels its executable to the existing `hal_audio_default_exec` type
and maps its hwservice interface to `hal_audio_hwservice`. No policy
recompilation.

### Files changed (4)

1. `vendor/etc/init/dms-hal-2-0.rc`
   - added inside the `service dms-hal-2-0` block after `group audio media`:
     ```
     seclabel u:r:hal_audio_default:s0
     ```

2. `config/vendor_file_contexts`
   - removed old line 193 (`hal_dms_default_exec` — undefined type)
   - appended at EOF (line 3632):
     ```
     /vendor/bin/hw/vendor.dolby.hardware.dms@2.0-service u:object_r:hal_audio_default_exec:s0
     ```

3. `vendor/etc/selinux/vendor_file_contexts`
   - appended at EOF (line 872) the same `hal_audio_default_exec` mapping

4. `vendor/etc/selinux/vendor_hwservice_contexts`
   - appended at EOF (line 122):
     ```
     vendor.dolby.hardware.dms@2.0::IDms u:object_r:hal_audio_hwservice:s0
     ```

Unchanged: `config/vendor_fs_config` (rc entry already at line 3623 from V4
fix #2). The HAL binary itself was not edited; its image label comes from
`file_contexts` at repack time. The host-extracted copy's xattr
(`system_data_root_file`) is an extraction artifact and is not used by the
build.

## Backup

`/data/DNA/v2_work/v5-fix-backups-2026-11-04/dms/` (tar-preserved paths + mode):

```
vendor/etc/init/dms-hal-2-0.rc          md5 9684a49198813c03cb1eb15d52118702
config/vendor_file_contexts             md5 3e78af5fabce00ecba863e170f391d91
vendor/etc/selinux/vendor_file_contexts md5 1ccf278492e4b9cf3e23aae368a15f23
vendor/etc/selinux/vendor_hwservice_contexts md5 8bcdedba59cd2b286d57636f1ea69641
config/vendor_fs_config                 md5 44a48d98bde23e73541e412c3b3dcb7c
```

`MD5SUMS-before.txt` is stored alongside. The script also left in-tree
`*.bak-2026-11-04` copies; `revert.sh` restores them.

## Verification (real output)

```
$ cd /data/DNA/DNA_V2_FINAL && md5sum <4 files>
ec0e4eabef45ec98e6c0d2e7698ed802  vendor/etc/init/dms-hal-2-0.rc
e86e1c8a04b7ee81b6590bf08989ce65  config/vendor_file_contexts
31702ba9dbf5d92e6fdf65e7b9646766  vendor/etc/selinux/vendor_file_contexts
810481bad58ed46aa8269a437af9259f  vendor/etc/selinux/vendor_hwservice_contexts
```

All four equal `dms-selinux-fix/backup-2026-11-04/tree-patched/MD5SUMS`.

```
$ grep -n seclabel vendor/etc/init/dms-hal-2-0.rc
13:    seclabel u:r:hal_audio_default:s0

$ grep -n "vendor.dolby.hardware.dms@2.0-service " <fc files>
vendor/etc/selinux/vendor_file_contexts:872:... u:object_r:hal_audio_default_exec:s0
config/vendor_file_contexts:3632:... u:object_r:hal_audio_default_exec:s0

$ grep -n "dms@2.0::IDms" vendor/etc/selinux/vendor_hwservice_contexts
122:vendor.dolby.hardware.dms@2.0::IDms u:object_r:hal_audio_hwservice:s0

$ grep -rn hal_dms_default <4 files>
NONE (good)

$ diff <backup>/<file> <tree>/<file>
+ rc: 1 line added (seclabel)
+ config fc: 1 old line removed, 1 new line appended
+ tree fc: 1 line appended
+ hwservice: 1 line appended
+ fs_config: no diff

$ find /data/DNA/DNA_V2_FINAL -type f -mmin -15
(only the 4 files above)
```

Idempotency: a second run printed `rc: seclabel already present` and
`fs_config: entry already present`, rc=0, and the four md5s were unchanged.

## Constraints honoured

- Main OS, no DSU; adb root uid=0.
- No reboot, no flash, no `gsi_tool`, no `/data` wipe/format.
- No ROM images/donor trees/ZIPs deleted or modified.
- No other task performed; only the DMS fix files were written.

## Remaining (not done here)

Repack `vendor.img` using the build config (`config/vendor_fs_config`,
`config/vendor_file_contexts`) and the tree, then boot and verify
`init.svc.dms-hal-2-0=running` + `IDms/default`. Enforcing caveat from the
diagnosis log still applies.
