# Custom cust.img build — 2026-11-05

## State
- task: custom-cust-build (no task id supplied)
- status: done (image built + offline verified; not flashed, not booted)
- last_verified: `e2fsck -fn` rc=0; loop-mount `ls -laZ` shows 16/16 apps, 30 files,
  all `u:object_r:system_file:s0`, root:root, dirs 0755 / apks 0644; every in-image
  APK sha256 equals the staged source APK; zst decompresses to the same sha256.
- next_step: boot-time validation — flash/flash-via-recovery the image to the `cust`
  partition and confirm PackageManager scans `/oem/app` (or `/cust/app`) and the 10
  added packages appear. No reboot/flash was performed in this task.

## Inputs
- Base cust (pristine donor image, read-only loop mount):
  `/data/media/0/DNA/DNA_DNA_WORKING_COS_17_SEP/cust.img`
  (`tune2fs`: ext4, 4096 B blocks, 256 B inodes, label `cust`, 128 inodes, no
  has_journal/resize_inode/metadata_csum/64bit/flex_bg).
- New APKs: `/sdcard/Download/Nekogram/`
- File contexts: `/data/DNA/DNA_V2_FINAL/config/cust_file_contexts`
  (4954 B, 79 lines, **NUL-separated** — repaired, see Issues)
- fs_config: `/data/DNA/DNA_V2_FINAL/config/cust_fs_config`
- Device: `dd89fda1`, uid=0, Android 17/OP6113L1, SELinux currently Permissive.
- Build executed entirely on-device under `/data/DNA/DNA_CUST_BUILD/`
  (tree/ = staged root, config/ = repaired policy files, out/ = work image).

## Included (16 apps, 828,727,091 B of APKs)
| App dir | APK | Package (from binary AndroidManifest) | Version | Bytes |
|---|---|---|---|---|
| ARCore | ARCore.apk | com.google.ar.core | 0 | 1,159,816 |
| Aod | Aod.apk | com.oplus.aod | 17.001.0021 | 41,527,589 |
| Colorx | Colorx.apk | com.oplus.colorx | 17.0.22 | 23,293,196 |
| DigitalWellBeing | DigitalWellBeing.apk | com.coloros.digitalwellbeing | 17.6.5 | 23,165,587 |
| FileEncryption | FileEncryption.apk | com.oplus.encryption | 17.3.5 | 16,551,209 |
| OplusOperationManual | OplusOperationManual.apk | com.coloros.operationManual | 17.20.23 | 28,045,761 |
| Documents | Documents.apk | andes.oplus.documentsreader | 17.1.34 | 125,725,146 |
| Translate | Translate.apk | com.coloros.translate | 17.3.4 | 108,094,113 |
| Weather | Weather.apk | com.coloros.weather2 | 17.9.10 | 78,632,921 |
| IRRemote | IRRemote.apk | com.oplus.consumerIRApp | 17.0.35 | 36,084,525 |
| ScreenSharing | ScreenSharing.apk | com.coloros.sharescreen | 17.0.45 | 35,890,655 |
| MotionWallpaper | MotionWallpaper.apk | com.android.wallpaper.livepicker | 17.0.27 | 34,129,448 |
| Screencast | Screencast.apk | com.oplus.cast | 17.0.020 | 17,534,868 |
| PersonalityClocks | PersonalityClocks.apk | com.oplus.keyguard.personality.clocks | 17.00.060 | 16,948,694 |
| Widgets | Widgets.apk | com.oplus.keyguard.style.widgets | 17.00.060 | 11,644,576 |
| Notes | Notes.apk | com.oneplus.note | 17.0.30 | 230,298,987 |

Base apps copied with their `lib/` and `oat/` (Aod: 5 .so + Aod.vdex; Colorx,
DigitalWellBeing, FileEncryption: .vdex; FileEncryption: libopluslog.so).
`/cust` (empty dir) retained.

### etc/ included
`business.prop`, `business_prop_white_keys_list`, `cust_apps_config`,
`cust_apps_request_config` — all base region configs.

### Excluded (deliberately)
`GCamera` (225 MB incl. `GCamera.apk.bak`), `LatinImeGoogle`/Gboard (67 MB) — already
in V8 super; `ariseconfiginfo`; partner placeholders `Bing_rooa7a2.txt`,
`.booking.data.aid`, `tripcom.prop.txt`; `pre_install.appsflyer` (ad tracking).

All 16 APKs passed `unzip -t`: "No errors detected in compressed data".
All 16 manifests parsed as `split=<base>` (no split/config APKs).

## Commands actually used

Config repair + additions:
```sh
tr -d '\000' < /data/DNA/DNA_V2_FINAL/config/cust_file_contexts > config/cust_file_contexts
# appended /cust/app/<D> and /cust/app/<D>/<D>\.apk -> system_file        (10 apps)
# appended cust/app/<D> 0 0 0755 and cust/app/<D>/<D>.apk 0 0 0644      (10 apps)
# result: 99 file_contexts lines, 98 fs_config lines, 0 NUL bytes
```

1 GiB filesystem (features exactly match the donor cust.img):
```sh
truncate -s 1073741824 out/cust.work.img
mke2fs -t ext4 -b 4096 -I 256 -m 0 -N 4096 -L cust \
  -O ^has_journal,^resize_inode,^metadata_csum,^64bit,^flex_bg,^orphan_file,^metadata_csum_seed,^quota,^project,^encrypt,^casefold,^verity,^ea_inode,^bigalloc \
  -F out/cust.work.img
```

Populate as `/cust` with SELinux labels:
```sh
mount --bind /data/DNA/DNA_CUST_BUILD/config/cust_file_contexts \
             /system/etc/selinux/plat_file_contexts
e2fsdroid -e -a /cust \
  -f /data/DNA/DNA_CUST_BUILD/tree \
  -C /data/DNA/DNA_CUST_BUILD/config/cust_fs_config \
  -S /nonexistent \
  out/cust.work.img
umount /system/etc/selinux/plat_file_contexts
```
(the bind mount exists only for the duration of e2fsdroid; verified no mount left)

Shrink + final check:
```sh
resize2fs -M out/cust.work.img     # -> 203815 x 4096 B
e2fsck -fn out/cust.work.img       # rc=0
cp out/cust.work.img /data/DNA/DNA_V7_MERGED/images/cust.img
e2fsck -fn /data/DNA/DNA_V7_MERGED/images/cust.img   # rc=0
```

No AVB/vbmeta needed: `cust` is not AVB-verified on this build
(verifiedbootstate=orange). `super`/V8 was not touched.

## Verification results
- `e2fsck -fn` final: `cust: 72/3584 files (12.5% non-contiguous), 203699/203815 blocks`, rc=0.
- `tune2fs`: label `cust`, features `ext_attr dir_index filetype extent sparse_super
  large_file huge_file uninit_bg dir_nlink extra_isize` (matches donor; **no**
  `shared_blocks`), state clean.
- loop mount `ls -laZ`: 16 app dirs, 30 files, 16 APKs. Every entry:
  `u:object_r:system_file:s0`; dirs `root root 0755`; APKs `root root 0644`.
  Sample:
  `drwxr-xr-x 2 root root u:object_r:system_file:s0 4096 Documents`
  `-rw-r--r-- 1 root root u:object_r:system_file:s0 230298987 Notes.apk`
- In-image APK sha256 == staged source sha256 for all 16 (MATCH each).
- Forbidden content check: no GCamera, no LatinIme, no ariseconfiginfo/Bing/booking/tripcom.
- Fit: image 834,826,240 B vs `cust` partition 1,073,741,824 B
  (`blockdev --getsize64 /dev/block/sda33`), 238,915,584 B headroom.
- zst: `zstd -t` OK; `zstd -d | sha256sum` == raw sha256.
- Raw image also pulled to host and independently hashed: same sha256.

## Outputs
| File (on device) | Size (bytes) | SHA-256 |
|---|---|---|
| `/data/DNA/DNA_V7_MERGED/images/cust.img` | 834,826,240 | `13f9484f884cca6b0b5c2a72679ac4024c0a9d54de995fc5741d17049147a974` |
| `/data/DNA/DNA_V7_MERGED/images/cust.img.zst` | 475,387,947 | `521afa304ef414d580ae51b94d7046bcf1da633b03adf10228f4d7523e8aa5b1` |

`/data/DNA/DNA_V7_MERGED/images/SHA256SUMS.cust` contains both lines.
(Existing `SHA256SUMS.images` was not modified.)

## Issues / notes
1. **NUL bytes in cust_file_contexts.** Source is NUL-separated (`\0\n`); libselinux
   cannot consume it. Repaired with `tr -d '\000'` (99 lines, verified 0 NUL bytes).
2. **Device e2fsdroid ignores `-S`.** `/system/bin/e2fsdroid` (1.47.2) loads the
   running system's `plat_file_contexts` even when `-S` is supplied (verified with
   `-S /nonexistent`, which still labeled from `/system/etc/selinux`). Workaround:
   bind-mount the repaired `/cust` contexts over `/system/etc/selinux/plat_file_contexts`
   for the e2fsdroid run, then unmount. No persistent system change; `mount` check after
   the run shows no leftover bind/loop mount.
3. **`e2fsdroid -s` adds `shared_blocks`.** The first image was built with `-s`; it
   produced the read-only-compat `shared_blocks` feature (dedup), which the donor and
   the target kernel should not need. Rebuilt without `-s`; final features match donor.
4. **Package-name/size corrections.** The earlier decision note
   (`2026-11-05-custom-cust-final.md`) lists guessed package names (e.g.
   `com.coloros.colorx`, `com.oplus.weather`) and sizes. The actual manifest package
   names/versions and byte sizes are the table above. Actual APK total is
   **828,727,091 B** (not 827.6 MB; the 230,298,987 B Notes APK accounts for the delta).
   zst is 475,387,947 B (these APKs are already deflated, so ~57% of raw, not ~330 MB).
5. **Duplicate package shadowing risk (not a packaging error).** Current userdata/system
   state already has: `com.coloros.sharescreen` at `/my_stock/app/ShareScreen/ShareScreen.apk`,
   `com.android.wallpaper.livepicker` at `/my_stock/app/WallpaperChooser/WallpaperChooser.apk`,
   and data-app copies of Translate/Weather/IRRemote/Screencast/PersonalityClocks/Widgets.
   Partition priority normally keeps the higher-priority `/system*` copy; the copy in
   `cust` is then ignored (not installed twice). No action taken per the task contents.
6. **business.prop references excluded files** (`/cust/etc/tripcom.prop.txt`,
   `/cust/etc/.booking.data.aid`, `/cust/etc/Bing_rooa7a2.txt`,
   `/cust/etc/ariseconfiginfo`). These props are set by the base config but the partner
   placeholder files were excluded per the task; harmless unless a partner app reads them.
7. **SELinux label policy note.** The supplied `cust_file_contexts` labels `/cust/**`
   `system_file`, and the donor image stores `system_file` too. The running plat policy
   maps `/oem(/.*)?` to `oemfs`, so if the target mounts this partition at `/oem` and
   runs `restorecon`, labels may become `oemfs` at boot. This matches donor behaviour.
8. Not done (out of scope/forbidden here): no reboot, no flash, no `gsi_tool`, no
   write to V8 `super`, no `/data` wipe.
