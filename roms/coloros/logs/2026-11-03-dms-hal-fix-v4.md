# V4 Fix #2 — Dolby DMS HAL auto-start (lunarisdolby-v2 v4_required)

## State
task: 2026-11-03-dms-hal-fix-v4 (V4 batch, fix #2)
status: done — 4 tree files changed + backup; NO rebuild, no repack, no flash, no DSU, no reboot
device: dd89fda1 (sweetin), adb root uid=0 (u:r:su:s0), no su, USB stable this session
last_verified: 2026-11-03 17:59 — `find /data/DNA/DNA_V2_FINAL -newermt "2026-11-03 17:50"`
  returns exactly 4 paths (below); binaries/labels/entries re-checked (see Verification)
next_step: repack vendor.img for V4 from /data/DNA/DNA_V2_FINAL/vendor with
  /data/DNA/DNA_V2_FINAL/config/vendor_{fs_config,file_contexts} (same as the V3
  build), then boot-check `getprop init.svc.dms-hal-2-0` = running and re-run the
  LunarisDolby live test.

## Discrepancy vs task prompt (important)

The prompt says the tree is `/data/DNA/DNA_V3_MERGED` and asks to inspect
`/data/DNA/DNA_V3_MERGED/vendor/etc/init/`. **That vendor tree does not exist.**
V3_MERGED contains only `system/`, `config/` (system_* configs only), `images/`
(5 EROFS), `logs/`, `SHA256SUMS.images`.

Ground truth from the V3 build: `logs/vendor_mkfs.log` inside V3_MERGED references
`/data/DNA/DNA_V2_FINAL/config/vendor_fs_config`, i.e. the V3 `vendor.img` was built
from **`/data/DNA/DNA_V2_FINAL/vendor`**. goal.md §9 calls DNA_V2_FINAL the
"pristine v2 port tree (fix source; hardlink-mirrored into V3)". Verified by
loop-mounting `DNA_V3_MERGED/images/vendor.img` read-only: it contains the same
`vendor/etc/init/vendor.dolby.hardware.dms@2.0-service.rc` (md5
51bd4be7c2bb16593f4063002e3a59ac) and the same HAL binary (11752 B, 0755) as the
V2_FINAL vendor tree. The fix was therefore applied to the **vendor fix-source
tree** (`DNA_V2_FINAL/vendor` + `DNA_V2_FINAL/config`), which is what a V4 vendor
repack consumes. `DNA_V3_MERGED` itself was not modified by this task.

Also note: the device is currently booted on the **main ColorOS 17 OS** (restored
2026-11-03), not on the V3 DSU (no `/system/my_product`, /vendor fingerprint is
the Xiaomi one). So no live end-to-end check of this fix was possible or done.

## Root cause (refined against live evidence)

The shipped rc **already defines** `dms-hal-2-0` (it is not missing). On the live
boot the service is registered — probe: `stop dms-hal-2-0` succeeds and
`getprop init.svc.dms-hal-2-0` then reads `stopped`, while `stop no-such-svc-xyz`
prints "Unable to stop service". But `init.svc.dms-hal-2-0` was empty (never
transitioned) and no process existed: `class_start hal` (init.rc:2223, in `on boot`)
never started it on this vendor. Fix: explicit start after boot completes, plus an
`interface` line so hwservicemanager can lazy-start the HAL on the first IDms
request.

## Files changed (all under /data/DNA/DNA_V2_FINAL)

Backup: `/data/DNA/v2_work/dms-hal-v4-backup-2026-11-03/`

1. **NEW** `vendor/etc/init/dms-hal-2-0.rc` — 787 B, 0644 root:root,
   `u:object_r:vendor_configs_file:s0` (md5 9684a49198813c03cb1eb15d52118702)
2. `vendor/etc/init/vendor.dolby.hardware.dms@2.0-service.rc` — service block
   removed (moved to #1), `on post-fs-data mkdir /data/vendor/dolby` kept;
   215 B, 0644 root:root (md5 c95b503e0ff289e3e80a5728b3b45bc7; was 186 B,
   51bd4be7c2bb16593f4063002e3a59ac)
3. `config/vendor_fs_config` — 1 line appended (3622 -> 3623 lines)
4. `config/vendor_file_contexts` — 1 line appended (3627 -> 3628 lines)

### vendor/etc/init/dms-hal-2-0.rc (full contents)

```
# Starlight - Dolby DMS HAL auto-start (V4 fix #2, lunarisdolby-v2)
# org.lunaris.dolby binds vendor.dolby.hardware.dms@2.0::IDms at boot; if the
# HAL is absent DolbyEffectService crash-loops.
# The shipped vendor.dolby.hardware.dms@2.0-service.rc defines dms-hal-2-0, but
# on the V3 boot init knew the service and class_start hal still never started
# it, so start it explicitly once boot completes (same late-stage intent as
# starlight-torchd.rc). The interface line also lets hwservicemanager lazy-start
# it on the first IDms request.
service dms-hal-2-0 /vendor/bin/hw/vendor.dolby.hardware.dms@2.0-service
    class late_start
    user media
    group audio media
    interface vendor.dolby.hardware.dms@2.0::IDms default

on property:sys.boot_completed=1
    start dms-hal-2-0
```

### vendor/etc/init/vendor.dolby.hardware.dms@2.0-service.rc (now)

```
# Service definition moved to dms-hal-2-0.rc (V4 fix #2) so init starts it after
# boot completes; keeps the /data/vendor/dolby directory creation here.
on post-fs-data
    mkdir /data/vendor/dolby 0770 media media
```

### config/vendor_fs_config (appended at EOF, line 3623)

```
vendor/etc/init/dms-hal-2-0.rc 0 0 0644
```

### config/vendor_file_contexts (appended at EOF, line 3628)

```
/vendor/etc/init/dms-hal-2-0.rc u:object_r:vendor_configs_file:s0
```

Both match the sibling style of the torch entry
(`vendor/etc/init/starlight-torchd.rc 0 0 0644` +
`/vendor/etc/init/starlight-torchd.rc u:object_r:vendor_configs_file:s0`).

## HAL binary

- Path (tree): `/data/DNA/DNA_V2_FINAL/vendor/bin/hw/vendor.dolby.hardware.dms@2.0-service`
  — exists, 11752 B, tree mode 0644 (extraction mode).
- Executable-ness: `config/vendor_fs_config:193` pins it to `0 2000 0755`, and the
  V3 image/live copy is `-rwxr-xr-x root shell u:object_r:hal_dms_default_exec:s0`
  -> executable in every built image. No tree chmod needed or applied.
- SELinux label entry already present and unchanged:
  `config/vendor_file_contexts:193  /vendor/bin/hw/vendor.dolby.hardware.dms@2.0-service u:object_r:hal_dms_default_exec:s0`
  (the v4_required "add file_contexts for the HAL binary" item was already
  satisfied by the v2 tree — the V3 live test's "unlabeled" observation was wrong).
- The old rc path keeps its pre-existing entries
  (fs_config:752, file_contexts:750), so no config line was removed.

## Verification (real output)

- `diff -u` fs_config vs backup -> one hunk, exactly `+vendor/etc/init/dms-hal-2-0.rc 0 0 0644`.
- `diff -u` file_contexts vs backup -> one hunk, exactly
  `+/vendor/etc/init/dms-hal-2-0.rc u:object_r:vendor_configs_file:s0`.
- `diff -u` old rc vs backup -> only the 5-line service block replaced by 2 comment
  lines; `on post-fs-data` + `mkdir` untouched.
- `grep -n "service dms-hal-2-0"` -> `9:service dms-hal-2-0 /vendor/bin/hw/vendor.dolby.hardware.dms@2.0-service`
- `grep -n "start dms-hal-2-0"` -> `16:    start dms-hal-2-0`
- `grep -n interface` -> `13:    interface vendor.dolby.hardware.dms@2.0::IDms default`
- `find /data/DNA/DNA_V2_FINAL -newermt "2026-11-03 17:50"` -> exactly the 4 files above.
- `find /data/DNA/DNA_V3_MERGED -newermt "2026-11-03 17:50"` -> only
  `system/my_product` (directory mtime from V4 fix #1 at 17:52; not this task).
- V2_FINAL backup md5s: rc 51bd4be7…, fs_config ee7a845e…, file_contexts f336134f…
- /vendor loop mount removed; /data/local/tmp temp copies removed.

## Notes / risks

- `interface vendor.dolby.hardware.dms@2.0::IDms default` is the standard HIDL
  instance form (same style as `android.hardware.atrace@1.0::IAtraceDevice default`).
- Class is `late_start` per the task; even if a build ever removes the
  boot_completed trigger, hwservicemanager lazy start still applies.
- The rc is only effective after the next vendor.img repack — this task is
  tree-edit only, so nothing was rebuilt and no running state was altered
  (the `stop` probes are no-ops: the service was not running).
- V4 fix #1 (`system/my_product/build.prop` screenhole) was not touched.
- No files under `/data/DNA/DNA_V3_MERGED/images/` were modified.
