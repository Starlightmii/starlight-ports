# V4 Fix #5 — remove OPPO camera, engineer camera, engineer mode, OS testing (Issues 5 & 13)

## State
task: 2026-11-03-oppo-camera-logtrial-removal-fix-v4 (V4 batch, fix #5)
status: done — four app dirs removed from the port trees, backup taken, verified;
  no rebuild, no repack, no flash, no DSU, no reboot, no live-partition change
device: dd89fda1 (sweetin), adb root (uid=0), no su
trees: /data/DNA/DNA_V3_MERGED/system (merged 5-part system source)
       /data/DNA/DNA_V2_FINAL (system_ext / product / vendor / odm source)
last_verified:
  `find /data/DNA/DNA_V3_MERGED/system -iname "*OplusCamera*" -o -iname
   "*OplusCommercialEngineer*" -o -iname "*LogTrialCommercial*" | wc -l` -> 0
  `find /data/DNA/DNA_V2_FINAL/system_ext /data/DNA/DNA_V2_FINAL/my_product
   -iname ... | wc -l` -> 0
  GCam sha256 unchanged; CameraExtensionsProxy sha256 unchanged;
  fixes #1/#2/#3/#4 hashes identical to the baseline captured at task start.
next_step: V4 repack. system.img from /data/DNA/DNA_V3_MERGED/system;
  system_ext.img from /data/DNA/DNA_V2_FINAL/system_ext. mkfs.erofs will print
  8 `info: ignored token` lines for system.img and 12 for system_ext.img (the
  orphan config tokens below) — harmless, not errors.

## Path deviation from the task text (important, verified)

The task expected the four dirs under
`/data/DNA/DNA_V3_MERGED/system/{my_product,system_ext}/app/`. The merged tree
has **no system_ext content**: `V3_MERGED/system/system_ext/` is an empty
directory (the merge log's system.img only folds the `my_*` trees into
`/system`; system_ext/product/vendor/odm stay separate).

Also note: `V3_MERGED/system/system/system_ext` (and `.../product`, `.../vendor`)
are **absolute symlinks to the live partitions** (`-> /system_ext`). They were
not followed. All checks below used the real tree paths.

Real locations found:

| App | Real path (source) |
|---|---|
| com.oplus.camera | `V3_MERGED/system/my_product/app/OplusCamera` (hardlinked to `V2_FINAL/my_product/app/OplusCamera`) |
| com.oplus.engineercamera | `V2_FINAL/system_ext/app/OplusCommercialEngineerCamera` (V2 only) |
| com.oplus.engineermode | `V2_FINAL/system_ext/app/OplusCommercialEngineerMode` (V2 only) |
| com.oplus.logtrial (OS Testing) | `V2_FINAL/system_ext/app/LogTrialCommercial` (V2 only) |

`V2_FINAL/system_ext` is the source `V3_MERGED/images/system_ext.img` was packed
from; V3 has no other copy of these three apps. The V2 `my_product` OplusCamera
entry is a hardlink alias of the V3 one, so it was moved as well to keep both
port trees consistent and prevent reintroduction if a build is started from V2.

## Removed (moved, not deleted)

Backup root:
`/data/DNA/v2_work/oppo-camera-logtrial-v4-backup-2026-11-03/` (261M, shared
inodes so OplusCamera is stored once)

| Dir removed from tree | Backup name | Size | Contents |
|---|---|---|---|
| `V3_MERGED/system/my_product/app/OplusCamera` | `OplusCamera/` | 180M | apk 176,098,454 B; apk.prof 20,867 B; oat/arm64/{.art 3,534,864 B, .odex 7,872,688 B, .vdex 604,520 B} |
| `V2_FINAL/my_product/app/OplusCamera` (hardlink alias) | `OplusCamera.V2_FINAL/` | (same inode) | same five files, `nlink=2`, inode 209615 |
| `V2_FINAL/system_ext/app/OplusCommercialEngineerCamera` | `OplusCommercialEngineerCamera/` | 33M | apk 34,125,737 B |
| `V2_FINAL/system_ext/app/OplusCommercialEngineerMode` | `OplusCommercialEngineerMode/` | 13M | apk 13,795,275 B; oat/arm64/.vdex 243,284 B |
| `V2_FINAL/system_ext/app/LogTrialCommercial` | `LogTrialCommercial/` | 36M | apk 36,738,020 B; oat/arm64/.vdex 553,216 B |

Logical payload: ~262 MB (the two OplusCamera dirs share inodes, so disk use is
261M). All modes preserved `0644 root:root`, mtimes 2026-10-05 / 2026-10-04.
No `rm` was used anywhere.

No other camera/camera-adjacent package was removed. In particular
`NfcEngineerTest`, `OplusEngineerNetwork`, `OplusEngineerNetwork` configs and all
`engineermode` service/config files were left untouched (they are not the four
packages above).

## Keep-list confirmed (untouched)

```
sha256 772b6d67bd1f12ee4744f8ca13d3578d22057881aeca7633a4dd2d6e2d9d6960
       /oem/app/GCamera/GCamera.apk      (43,830,430 B, mtime 1230768000)
       package com.google.android.GoogleCameraEngR18F1 -> /oem/app/GCamera/GCamera.apk
sha256 37cf74dcf25c46f6f8c7df077966f5b17799bd7a0c8e3b3e546c7c4cf8f4a322
       V3_MERGED/system/system/app/CameraExtensionsProxy/CameraExtensionsProxy.apk
       package com.android.cameraextensions -> /system/app/CameraExtensionsProxy/...
```

GCam lives on the separate `oem` partition (`V3_MERGED/system/oem` is empty); it
was not touched. `CameraExtensionsProxy` is a normal AOSP app inside the merged
system source and was not touched.

## Config notes (fs_config / file_contexts)

Deletions only — **no config entry was added or removed**, per the task.

Orphan tokens that remain (harmless `info: ignored token` lines at mkfs time):

```
V3_MERGED/config/system_fs_config.merged           8 lines  my_product/app/OplusCamera*
V3_MERGED/config/system_file_contexts.merged       8 lines  /my_product/app/OplusCamera*
V2_FINAL/config/my_product_fs_config              8 lines  my_product/app/OplusCamera*
V2_FINAL/config/my_product_file_contexts          8 lines  /my_product/app/OplusCamera*
V2_FINAL/config/system_ext_fs_config             12 lines  EngineerCamera+EngineerMode+LogTrialCommercial
V2_FINAL/config/system_ext_file_contexts         12 lines  same paths
```

Line counts are unchanged from before this task (V3: 11711 / 11716; V2 system_ext:
3999 / 4000; V2 my_product: 4340 / 4341). Precedent: the V3 `system_mkfs.log`
already carries 423 such ignored-token lines with 0 errors.

Inert package-name references also left alone (keyed lookup tables; a missing
package simply never matches):
`system_ext/etc/Multimedia_Daemon_List.xml`, `system_ext/etc/app_launch_opt_list.xml`,
`system_ext/etc/connectivity_wifi_qoe.xml`, `system_ext/etc/engineermode/*`, and
`system_ext/etc/build.prop` (`ro.oplus.system.camera.name=com.oplus.camera`).
The prop was not edited — task says do not rebuild props (fix #1 stays as-is).

Non-App residual names deliberately kept (config/service, not the four packages):
`my_product/etc/engineermode/`, `my_product/etc/camera/engineer_camera_config.json`,
`my_product/etc/permissions/oplus_engineercamera_default_grant_permissions_list.xml`,
`my_product/res/engineermode/`, `system_ext/etc/engineermode/`,
`system_ext/etc/init/system_engineermode.rc`,
`system_ext/etc/permissions/vendor-oplus-hardware-engineer.xml`,
`system_ext/bin/engineer_system_shell.sh`, and the
`vendor.oplus.hardware.engineer` framework jar/oat.

## Verification (actual output)

```
gone: /data/DNA/DNA_V3_MERGED/system/my_product/app/OplusCamera
gone: /data/DNA/DNA_V2_FINAL/my_product/app/OplusCamera
gone: /data/DNA/DNA_V2_FINAL/system_ext/app/OplusCommercialEngineerCamera
gone: /data/DNA/DNA_V2_FINAL/system_ext/app/OplusCommercialEngineerMode
gone: /data/DNA/DNA_V2_FINAL/system_ext/app/LogTrialCommercial

find V3_MERGED/system -iname "*OplusCamera*" -o -iname "*OplusCommercialEngineer*" \
  -o -iname "*LogTrialCommercial*" | wc -l                 -> 0
find V2_FINAL/system_ext V2_FINAL/my_product -iname ... | wc -l -> 0
du -sh /data/DNA/v2_work/oppo-camera-logtrial-v4-backup-2026-11-03 -> 261M
```

Fixes #1-#4 unchanged (identical to the baseline captured before editing):

```
ebd777d60d4b73b8ea78799e7b12df3b  V3 my_product/build.prop                       (#1)
9684a49198813c03cb1eb15d52118702  V2 vendor/etc/init/dms-hal-2-0.rc               (#2)
c95b503e0ff289e3e80a5728b3b45bc7  V2 vendor/etc/init/vendor.dolby...service.rc   (#2)
d1c21cb803a9624c5451300f7c4ee6d0  V3 my_stock/app/AssistantScreen/...apk          (#3)
92c8ebc3f6b426e9ca92ab434fe95904  V3 .../AssistantScreen/oat/arm64/...vdex        (#3)
ed31dc39f2957e0b0f13bbddb86066ab  V3 my_product/etc/oplus_forceota_dexopt.xml     (#4)
find V3_MERGED/system -iname "*sogou*" | wc -l            -> 0                    (#4)
11711 lines  V3 config/system_fs_config.merged          (unchanged)
11716 lines  V3 config/system_file_contexts.merged      (unchanged)
3625 lines   V2 config/vendor_fs_config                 (unchanged)
3630 lines   V2 config/vendor_file_contexts             (unchanged)
```

Not touched, by design: build.prop (fix #1), vendor files (fix #2),
AssistantScreen (fix #3), Sogou state (fix #4), live `/system`, `/system_ext`,
`/oem`, `/my_product`, the read-only donor/base images, and `/data` outside the
designated backup directory.

## Rollback

```
B=/data/DNA/v2_work/oppo-camera-logtrial-v4-backup-2026-11-03
mv "$B/OplusCamera" /data/DNA/DNA_V3_MERGED/system/my_product/app/OplusCamera
mv "$B/OplusCamera.V2_FINAL" /data/DNA/DNA_V2_FINAL/my_product/app/OplusCamera
mv "$B/OplusCommercialEngineerCamera" /data/DNA/DNA_V2_FINAL/system_ext/app/
mv "$B/OplusCommercialEngineerMode"   /data/DNA/DNA_V2_FINAL/system_ext/app/
mv "$B/LogTrialCommercial"            /data/DNA/DNA_V2_FINAL/system_ext/app/
# ownership/mode/mtime are preserved by mv; no config entries were changed.
```

## Log
- 2026-11-03 18:44 verified adb root; V3/V2 trees present; captured fix #1-#4
  baseline hashes (all match the Sogou-fix record).
- 18:45 path sweep: OplusCamera found in V3 my_product (hardlink to V2);
  system_ext/Engineer/LogTrial found **only** in V2_FINAL/system_ext. V3
  system_ext is empty; `system/system/system_ext` is a live `/system_ext`
  absolute symlink and was not followed.
- 18:46 recorded keep-list (GCam + CameraExtensionsProxy) and config token
  counts (8 / 12 orphan lines).
- 18:47 created backup dir on /data/DNA/v2_work.
- 18:48 moved the four logical dirs (five entries incl. the V2 hardlink alias) to
  the backup; `mv` succeeded.
- 18:49 verified all five paths gone, name sweeps = 0, backup 261M with shared
  inodes, keep-list hashes unchanged, fixes #1-#4 hashes and config line counts
  unchanged.
