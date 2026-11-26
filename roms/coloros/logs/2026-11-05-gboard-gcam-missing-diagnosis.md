# Gboard / GCam missing on ColorOS 17 Starlight V8 — diagnosis and recovery options

## State
- task: gboard-gcam-missing-diagnosis
- status: done (read-only; no device/ROM change, no reboot, no flash)
- last_verified: 2026-11-05
  - live super sha256 `79775c42…197124` equals the staged raw `super.img`
    (`3fffad3d…` zst) and the ZIP's `images/super.img.zst`;
  - live `/my_stock/app` = 58 dirs, none of the two apps; live `pm list
    packages -u` = no Gboard/GCam; deep `find /` = no APK names;
  - ZIP cust zst `521afa30…` = `verify/cust.img.zst` (raw `13f9484f…`), 16 apps,
    no GCamera/LatinImeGoogle; live `/oem/app` = same 16 dirs;
  - `resize2fs` growth test on a copy of the cust image: OK (795 MiB -> 1 GiB,
    239,243,264 B free) even without `resize_inode`.
- next_step: owner chooses Option A/B/C below. Nothing is staged or modified.

## Log
- 2026-11-05 live `sha256sum /dev/block/by-name/super` -> `79775c42…197124`;
  equals staged raw super and ZIP `super.img.zst` after decompression.
- 2026-11-05 `lpdump` V8 super -> `odm, product, system, system_ext, vendor`
  only; no `my_stock` partition.
- 2026-11-05 live `/my_stock/app` -> 58 dirs, no GCamera/LatinImeGoogle;
  `/oem/app` -> 16 dirs, same set; `pm list packages -u` -> no targets.
- 2026-11-05 `find /` (excl. /proc /sys /dev) -> only Orion `libjni_latinime.so`,
  `/product/lib64/libjni_latinime.so`, and `vendor.oplus.hardware.engcamera`
  HAL libs; no target APK.
- 2026-11-05 `debugfs` on ZIP/verify cust -> 16 app dirs, no targets;
  raw cust sha256 `13f9484f…`; ZIP cust zst `521afa30…`.
- 2026-11-05 tar greps `DNA_V2_FINAL`, `DNA_V3_MERGED-system`,
  `DNA_CUST_BUILD`, `v2_work-nopack` -> no target app dirs.
- 2026-11-05 PC backup `cust/app/{GCamera,LatinImeGoogle}` -> hashes/sizes
  recorded in §1; GCamera needs external `lib/arm64`.
- 2026-11-05 host `resize2fs` on a copy -> 262,144 blocks, 58,409 free,
  `e2fsck -fn` clean; live cust partition `blockdev` -> 1,073,741,824 B.
- 2026-11-05 `ro.crypto.state` -> `unsupported` (no FBE; recovery can read
  `/data/media/0`).

## 0. Bottom line

Gboard and GCam are **not anywhere on the phone** — not installed, not on any
read-only partition, not left in `/data`, not in the final super, not in the
final cust. They existed only in the **old cust image** at
`/oem/app/{LatinImeGoogle,GCamera}`. The new custom cust (2026-11-05) excluded
them because the build note said "already in V8 super". That premise was false:
the V8 super never contained either app. The final ZIP then overwrote the old
cust with the 16-app cust, so the only copies were destroyed.

This is **not** a debloat removal, **not** a package-scan failure, and **not** a
missing partition. The other 16 cust apps scan and install correctly.

## 1. Where they actually lived

| App | Package | Historical path | Size | SHA-256 |
|---|---|---|---|---|
| GCamera | `com.google.android.GoogleCameraEngR18F1` | `/oem/app/GCamera/GCamera.apk` + `/oem/app/GCamera/lib/arm64/*.so` | APK 43,830,430 B; libs 149,360,472 B; dir without `.bak` 193,190,902 B | `772b6d67bd1f12ee4744f8ca13d3578d22057881aeca7633a4dd2d6e2d9d6960` |
| Gboard | `com.google.android.inputmethod.latin` | `/oem/app/LatinImeGoogle/LatinImeGoogle.apk` | 71,057,554 B | `76df4f9ad4a42442c9455e2a4a46d6bd66dd539662ec1354d9e6735794c6fbce` |

Source on the PC backup (not the forbidden v2 system tree):

```
/run/media/starlight/Data Storage/StarlightPorts-backup/
  DNA_DNA_WORKING_COS_17_SEP/cust/app/GCamera/
    GCamera.apk                 43,830,430 B   sha 772b6d67…
    GCamera.apk.bak             43,605,582 B   sha 4da884e0…   <-- stale, do not ship
    lib/arm64/*.so (22 files)  149,360,472 B
  DNA_DNA_WORKING_COS_17_SEP/cust/app/LatinImeGoogle/
    LatinImeGoogle.apk          71,057,554 B   sha 76df4f9a…
```

Log evidence that this was their real home:

- `2026-11-03-sogou-removal-fix-v4.md`: "Gboard is on the **separate oem
  partition** … `/oem/app/LatinImeGoogle/LatinImeGoogle.apk` (71,057,554 B)".
- `2026-11-03-bugdata-v3-diagnosis.md`: "Working camera:
  `com.google.android.GoogleCameraEngR18F1` (`/oem/app/GCamera`)".
- `2026-11-05-remaining-mods-for-cust.md` §0: "**Only GCamera (225.8 M) and
  Gboard (67.8 M) are unique to cust**"; the other six base apps are duplicated
  in V8 `/my_stock`.

## 2. What the final artifacts actually contain

### 2.1 Final super (the flashed one)

- ZIP `images/super.img.zst` sha256 `3fffad3d7d63842006ad9402b88a492900e863563e7ec23d37581965e50828ce`
  (5,100,022,629 B) decompresses to `79775c42…197124`, byte-identical to the live
  `/dev/block/by-name/super` (9,126,805,504 B).
- `lpdump` has only: `odm`, `product`, `system`, `system_ext`, `vendor`.
  There is **no my_stock partition**; `my_stock` is a directory inside
  `system.img` (system-as-root).
- `grep -aoc` on the raw 9.1 GB super:
  - `LatinImeGoogle` = 0
  - `GCamera` = 20 (all string fragments inside compressed/uncompressed file
    contents, e.g. `GCamera2`, `GCamera:MicroVideo`; no app dir)
  - `GoogleCameraEngR18F1` = 0
  - `LatinImeGoogle.apk` = 0
  - `GCamera.apk` = 0
- Live `/my_stock/app` = 58 dirs; neither `GCamera` nor `LatinImeGoogle`.
- The PC source trees confirm the same:
  - `DNA_V2_FINAL.tar.zst`: `grep '/(GCamera|LatinImeGoogle)(/|$)'` -> NONE.
  - `DNA_V3_MERGED-system.tar.zst`: same grep -> NONE (0 entries).
  - Only unrelated shared libs match: `system_ext/lib*/vendor.oplus.hardware.engcamera@1.0.so`,
    `product/lib64/libjni_latinime.so`.

### 2.2 Final cust (the flashed one)

- ZIP `images/cust.img.zst` sha256 `521afa304ef414d580ae51b94d7046bcf1da633b03adf10228f4d7523e8aa5b1`
  = `StarlightPorts-backup/verify/cust.img.zst`; raw sha256
  `13f9484f884cca6b0b5c2a72679ac4024c0a9d54de995fc5741d17049147a974`.
- `debugfs -R "ls -l /app"` on that image: exactly 16 dirs
  (ARCore, Aod, Colorx, DigitalWellBeing, Documents, FileEncryption, IRRemote,
  MotionWallpaper, Notes, OplusOperationManual, PersonalityClocks, ScreenSharing,
  Screencast, Translate, Weather, Widgets). No GCamera, no LatinImeGoogle.
- Build note that caused it (`2026-11-05-custom-cust-final.md` and
  `2026-11-05-custom-cust-build.md`): "GCamera, Gboard — already in V8 super"
  → both deliberately excluded ("Forbidden content check: no GCamera, no
  LatinIme").

### 2.3 Device state (read-only)

```
# deep find / (excluding /proc /sys /dev)
/data/app/~~jJ2FFJFMhkWHBMvOc5kxOw==/com.orion.kboard-1pNBr0DuaTBRvLjcYAddCQ==/lib/arm64/libjni_latinime.so
/product/lib64/libjni_latinime.so
/system_ext/lib/vendor.oplus.hardware.engcamera@1.0.so
/system_ext/lib64/vendor.oplus.hardware.engcamera@1.0.so
```

Those are the Orion keyboard's JNI lib, a system JNI lib, and the Oplus camera
HAL lib — **not** the apps. `grep -rl` for the two package names under
`/data/system /data/app /data/local/tmp /data/media/0` -> no hits.
`pm list packages -u | grep -Ei 'inputmethod|googlecamera|gboard'` -> NONE.
`ime list -a -s` -> only `com.orion.kboard` (Orion, installed as a user APK);
`com.oplus.securitykeyboard` is present but is not an IME.

`/oem` is `/dev/block/sda33` (cust, ext4): 795 M filesystem, 795 M used, 464 K
free, 100%. The 16 app dirs are exactly the custom-cust set; no target apps.

Historical donor paths are gone from the device: `/data/DNA` and
`/data/media/0/DNA` do not exist (current `/data` is a fresh 107 GB f2fs with
3.3 GB used). The PC backup is the only surviving source.

## 3. Mounted layout (confirmed)

| Path | Backing | Notes |
|---|---|---|
| `/` | `/dev/block/dm-2` EROFS (system image, system-as-root) | **contains `/my_stock`, `/my_product`, `/my_region` at root** |
| `/system_ext` | dm-3 EROFS | separate super partition |
| `/product` | dm-1 EROFS | separate super partition |
| `/vendor` | dm-4 EROFS | separate super partition |
| `/odm` | dm-0 EROFS | separate super partition |
| `/oem` | `/dev/block/sda33` ext4 rw | **cust** partition; PackageManager scans `/oem/app` |
| `/data` | `/dev/block/sda34` f2fs rw | 107 GB, fresh |

There is **no separate `/my_stock` mount** and no `/system/my_stock` directory.
`/my_stock` is a real directory inside the system EROFS at root. The other
`/my_*` dirs are empty stubs (27-byte dirs) except `my_product`, `my_region`,
`my_stock`, and a small `my_manifest`.

Consequence: you cannot "copy APKs into /system" from recovery — the system
image is EROFS/read-only and is embedded in the 9.1 GB `super` partition. The
only writable, package-scanned location available without rebuilding an image is
`/oem` (cust).

## 4. Root cause chain

1. GCamera and Gboard were **cust-only** (`/oem/app/...`), never in `my_stock`.
2. The 2026-11-05 custom-cust build excluded them on the false assumption that
   V8 super already had them. The same day's research doc said the opposite:
   they were the only two apps unique to cust.
3. The final ZIP wrote both `super.img.zst` (no apps) and the new 16-app
   `cust.img.zst` (no apps), overwriting the old cust that held the only copies.
4. `/data` was also reset, so any stale `/data/app` copies are gone too.
5. Not a scan bug: the 16 custom-cust apps do scan — 9 resolve to `/oem/app`,
   the other 7 are present but shadowed by newer `/data/app` copies. Not a
   debloat step: TASK-003 removed CN apps, not these, and they were never in the
   tree it edited. Not a missing partition: the super layout is exactly as
   designed.

## 5. Recovery / fix options

### Option A — quick recovery-side copy into `/oem` (no host rebuild)

This is possible because `/oem` is ext4 rw and PackageManager scans `/oem/app`
at boot. The filesystem must first be grown to the 1 GiB partition and ~25 MB
must be freed (current image has only 464 K free; after growth free is
239,243,264 B, but both app dirs need 264,248,456 B).

Tested on a host copy of the exact cust image: `e2fsck -f` + `resize2fs`
grows it from 203,815 to 262,144 4K blocks (795 MiB -> 1 GiB, 58,409 free
blocks), even though the image was built with `^resize_inode`. So the recovery
script below is viable. The live partition is exactly 1,073,741,824 B
(`blockdev --getsize64 /dev/block/sda33`), and `/data` is **not** encrypted
(`ro.crypto.state=unsupported`), so recovery can read `/data/media/0` without
decryption.

Stage on internal storage first (from the PC backup), excluding the `.bak`:

```sh
adb push "…/DNA_DNA_WORKING_COS_17_SEP/cust/app/GCamera" /sdcard/Download/gboard-gcam/
adb push "…/DNA_DNA_WORKING_COS_17_SEP/cust/app/LatinImeGoogle" /sdcard/Download/gboard-gcam/
adb shell rm -f /sdcard/Download/gboard-gcam/GCamera/GCamera.apk.bak
```

Recovery script (run in OrangeFox shell / as a small sideload ZIP; `/oem` must
be unmounted for resize):

```sh
#!/sbin/sh
set -e
BY=/dev/block/by-name; [ -d "$BY" ] || BY=/dev/block/bootdevice/by-name
SRC=/data/media/0/Download/gboard-gcam

umount /oem 2>/dev/null || true
e2fsck -f -y "$BY/cust"
resize2fs "$BY/cust"
mount -t ext4 "$BY/cust" /oem
mount /data 2>/dev/null || true    # /data is unencrypted; /sdcard = /data/media/0

# free ~139 MB by dropping the 6 apps that already exist in /my_stock/app
for a in Aod ARCore Colorx DigitalWellBeing FileEncryption OplusOperationManual; do
  rm -rf "/oem/app/$a"
done

cp -a "$SRC/GCamera" "$SRC/LatinImeGoogle" /oem/app/
rm -f /oem/app/GCamera/GCamera.apk.bak
chown -R 0:0 /oem/app/GCamera /oem/app/LatinImeGoogle
find /oem/app/GCamera /oem/app/LatinImeGoogle -type d -exec chmod 0755 {} +
find /oem/app/GCamera /oem/app/LatinImeGoogle -type f -exec chmod 0644 {} +
chcon -R u:object_r:system_file:s0 /oem/app/GCamera /oem/app/LatinImeGoogle || true
sync
umount /oem
```

After reboot, PackageManager scans `/oem/app`; then:

```sh
pm path com.google.android.inputmethod.latin
pm path com.google.android.GoogleCameraEngR18F1
ime enable com.google.android.inputmethod.latin/com.android.inputmethod.latin.LatinIME
ime set    com.google.android.inputmethod.latin/com.android.inputmethod.latin.LatinIME
cmd role add-role-holder android.app.role.CAMERA com.google.android.GoogleCameraEngR18F1
```

Space notes:
- Delete the six duplicates above = 138,946,350 B freed; after growth
  239,243,264 + 138,946,350 = 378,189,614 B free; add 264,248,456 B ->
  ~113.9 MB headroom. The six apps remain available from `/my_stock/app`
  (Aod, ARCore, Colorx, DigitalWellBeing, FileEncryption,
  OplusOperationManual). Verify them after boot.
- If you do **not** want to rely on `/my_stock` duplicates, delete `IRRemote`
  instead (36.1 MB): after growth 275.3 MB free, add 264.2 MB -> ~11.1 MB
  headroom (tight but fits). `Aod` (45.9 MB) gives ~21 MB headroom. Keep the
  script's delete list configurable.
- Do not copy into `/system` or `/my_stock`: both are EROFS/read-only.
- Do not ship `GCamera.apk.bak`.

Caveats: recovery must have `resize2fs`/`e2fsck`; if not, use Option B. The
manual copy changes the live cust from the released image (but is reversible by
reflashing the ZIP cust).

### Option B — rebuild the lean cust image (recommended permanent fix)

Build a new cust with the 10 non-duplicate apps plus the two restored apps
(12 apps total):

- Keep: Documents, IRRemote, MotionWallpaper, Notes, PersonalityClocks,
  ScreenSharing, Screencast, Translate, Weather, Widgets.
- Drop: Aod, ARCore, Colorx, DigitalWellBeing, FileEncryption,
  OplusOperationManual — these are already in V8 `/my_stock/app`
  (verified live; the same six are the duplicated ones in the research log).
- Add: `GCamera` (without `.bak`) and `LatinImeGoogle` from the PC backup.

Measured size:

```
current cust image            834,826,240 B
- six duplicate dirs          138,946,350 B   (45,970,729 + 1,159,816 +
                                               23,352,456 + 23,501,047 +
                                               16,916,541 + 28,045,761)
+ GCamera (no .bak)           193,190,902 B
+ LatinImeGoogle               71,057,554 B
=                             960,128,346 B   < 1,073,741,824 B
headroom                      113,613,478 B
```

Build with the same procedure as `2026-11-05-custom-cust-build.md`:

1. Stage `tree/app/` with the 12 dirs (copy `GCamera/lib/` and the two APKs;
   drop `GCamera.apk.bak`).
2. Add fs_config and file_contexts entries for **every** new path:
   - `cust/app/GCamera` 0755; `cust/app/GCamera/GCamera.apk` 0644;
     `cust/app/GCamera/lib` 0755; `cust/app/GCamera/lib/arm64` 0755;
     every `*.so` 0644.
   - `cust/app/LatinImeGoogle` 0755; `LatinImeGoogle.apk` 0644.
   - SELinux: `u:object_r:system_file:s0` for both trees.
3. `mke2fs` a 1 GiB ext4 image with the same options as the release image
   (4K blocks, 256 B inodes, `-N 4096`, `^has_journal,^resize_inode,
   ^metadata_csum,^64bit,^flex_bg,^orphan_file,^metadata_csum_seed,^quota,
   ^project,^encrypt,^casefold,^verity,^ea_inode,^bigalloc`).
4. `e2fsdroid -e -a /cust -f tree -C cust_fs_config -S /nonexistent`
   (bind-mount the repaired NUL-free `cust_file_contexts` over
   `/system/etc/selinux/plat_file_contexts` as before).
5. `resize2fs -M`, `e2fsck -fn`, `zstd -19`, verify hashes.
6. Replace `images/cust.img.zst` in the ZIP (plus `SHA256SUMS`) or make a
   cust-only sideload ZIP. Reflash **cust only** in recovery; no data wipe.

This restores the historical paths `/oem/app/GCamera` and
`/oem/app/LatinImeGoogle`, keeps the release's 1 GiB budget, and avoids
on-device resize/delete risk. It depends on the six apps still installing from
`/my_stock`; verify with `pm path com.oplus.aod` etc. after boot.

### Option C — immediate APK install (current boot, no recovery)

**Gboard works as a plain user app** because its APK is self-contained
(`lib/arm64-v8a/*.so` inside the APK):

```sh
adb install -r "…/DNA_DNA_WORKING_COS_17_SEP/cust/app/LatinImeGoogle/LatinImeGoogle.apk"
adb shell ime enable com.google.android.inputmethod.latin/com.android.inputmethod.latin.LatinIME
adb shell ime set    com.google.android.inputmethod.latin/com.android.inputmethod.latin.LatinIME
```

**GCam does not work as a plain APK install.** `GCamera.apk` contains only
`res/raw/libhalide_hexagon_remote_skel_signed_by_testsig.so`; the camera needs
149,360,472 B of `lib/arm64/*.so` from the app dir. `pm install`/`adb install`
of the single APK will install the package but the camera will fail to load its
native libraries. Quick test only (not recommended as the permanent fix):
install the APK, create `<appdir>/lib/arm64`, push the 22 `.so` files there,
`chown 1000:1000`, `chmod 0755`, `chcon u:object_r:apk_data_file:s0` (the
Orion app's lib dir uses exactly this label/ownership). PairIP/signature checks
may still reject a user-installed copy, so treat this as a test, not the fix.

If you only need a working camera immediately, use a self-contained GCam port
APK instead; the known-working `/oem` build is the backup copy above.

### Option D — put both apps in `/my_stock` (no cust change)

If the owner specifically wants them in the super (matching the original
belief):

1. Add `GCamera` (no `.bak`) and `LatinImeGoogle` under
   `DNA_V8_MERGED/system/my_stock/app/`.
2. Add fs_config/file_contexts entries (dirs 0755, files 0644,
   `u:object_r:system_file:s0`).
3. Rebuild `system.img` (EROFS) and `super.img` with the same lpmake geometry;
   system has ~716 MB raw headroom before compression, so ~264 MB raw fits.
4. Reflash `super` only (9.1 GB raw / 5.1 GB zst). No data wipe.

More invasive than A/B (full super write) but keeps all 16 cust apps and puts
the apps exactly at `/my_stock/app/...`.

## 6. Recommended path

1. **Now, no reboot:** install Gboard with `adb install` (Option C) so the user
   has a keyboard immediately.
2. **Permanent:** Option B (lean cust image, 12 apps) flashed cust-only in
   recovery. It is deterministic, fits 1 GiB with ~114 MB headroom, restores the
   tested `/oem/app` paths, and does not depend on resizing a live filesystem.
3. If a host rebuild is not possible, Option A is the next best: grow `/oem`,
   delete the six `/my_stock` duplicates (or `IRRemote`), copy both dirs, fix
   labels, reboot.
4. For GCam right now, do not expect `adb install GCamera.apk` to work; it needs
   the whole app dir (APK + `lib/arm64`). Option A/B is the working path.

## 7. Verification checklist after the fix

```sh
pm path com.google.android.inputmethod.latin
# expect /oem/app/LatinImeGoogle/LatinImeGoogle.apk (Option B/A)
pm path com.google.android.GoogleCameraEngR18F1
# expect /oem/app/GCamera/GCamera.apk
ls -lZ /oem/app/GCamera /oem/app/LatinImeGoogle
df -h /oem
ime list -a -s
settings get secure default_input_method
dumpsys package com.google.android.GoogleCameraEngR18F1 | grep -E "versionName|codePath"
# if the six duplicates were dropped:
pm path com.oplus.aod com.google.ar.core com.oplus.colorx \
        com.coloros.digitalwellbeing com.oplus.encryption \
        com.coloros.operationManual
```

## 8. Risks / open decisions

- **Owner approval for reuse:** `2026-11-05-remaining-mods-for-cust.md` notes the
  no-reuse rule names the v2 *system* tree; cust is a separate decision. The
  two APKs above are from the other developer's cust backup. If reuse is not
  approved, substitute official Gboard and a self-contained GCam port; keep the
  same paths.
- **`/my_stock` duplicate scan:** dropping the six duplicates from cust assumes
  the `/my_stock` copies install. They are present (58 dirs) and are the same
  apps, but verify after boot. If not, keep them and free space by dropping
  `Notes` (230 MB) or `IRRemote` (36 MB) instead.
- **`resize2fs` in recovery:** tested on a host copy, not on the device. If the
  recovery binary refuses, use Option B.
- **GCam external libs:** the single APK is not self-contained; do not treat
  `pm install` as a working GCam fix.
- **AVB:** cust is not AVB-verified on this build (`verifiedbootstate=orange`),
  so no vbmeta change is needed for a cust-only change.
- The device currently has no `/data/DNA` donor tree; all restore sources are in
  the PC backup paths above.
