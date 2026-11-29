# Boot animation bind clobbered by Mountify overlay (2026-11-27)

## State
task: 2026-11-27-bootanim-bind-clobber
status: done (read-only analysis; no module/ROM files changed)
last_verified: >
  adb dd89fda1 online (CPH2573 / OP595DL1, ColorOS 17, KernelSU 3.0.0,
  Mountify v2.0.5). Live /my_product/media/bootanimation/bootanimation.zip is
  2,130,482 B, sha256 b155e10c... (old OnePlus, desc "g 1272 423 0 706 60").
  Module root my_product file is 9,425,128 B, sha256 a2c3044f... (oppofx,
  desc "g 1080 2400 0 0 60"). Module system/my_product file is 2,130,482 B,
  sha256 b155e10c... . Mountify overlays /my_product/media with lowerdir
  /mnt/vendor/mountify/my_product/media:/my_product/media. Bind mounts on the
  two zip paths have mount IDs 2000000000/2; the overlay has ID 2000000018 and
  is mounted later, hiding the binds. post-fs-data.log mtime 09:34:03.902
  (pre-NTP clock) ~= 7.4 s uptime; mountify/metamount starts 7.791 s; bootanim
  starts 12.789 s.
next_step: >
  Apply the recommended patch in post-fs-data.sh + ctl.sh (sync selected zips
  into $MODDIR/system/my_product/media/bootanimation/ before Mountify copies
  system/), then repackage; optional late rebind in service.sh.

## Root cause
Mountify copies only the module's `system/` tree into its tmpfs
(metamount.sh: BASE_DIR="$TARGET_DIR/system"; cp -af). It then mounts an
overlay on `/my_product/media` from `system/my_product/media`. The module's
post-fs-data/ctl scripts update the *root* `my_product/media/bootanimation/`
and bind those files over `/my_product/media/bootanimation/*.zip`. Mountify's
overlay is mounted on the parent `/my_product/media` after those binds, so it
hides them and serves the stale packaged `system/my_product/...` (old OnePlus).
`/system/media` is not a fallback: it does not exist on this device and the
binary's primary path is `/my_product/media/bootanimation/`.

## Evidence
- `mount | grep my_product`:
  overlay on /my_product/media lowerdir=/mnt/vendor/mountify/my_product/media:/my_product/media
  /dev/block/dm-53 on /my_product/media/bootanimation/bootanimation.zip (bind)
- `/proc/self/mountinfo`: bind IDs 2000000000/2, overlay ID 2000000018, all
  parent 65 (/my_product); overlay mounted after the binds.
- hashes: live b155e10c... == module system/my_product b155e10c... != module
  root my_product a2c3044f...
- dmesg: KernelSU post-fs-data 7.349; mountify start 7.791; processing
  starlight 7.834; finished 8.743; bootanim 12.789.
- post-fs-data.log: `boot:bootanimation.zip -> 9425128 (src 9425128)` (correct
  at bind time, before the overlay); live file later 2,130,482.
- release zip: `system/my_product/.../bootanimation.zip` is the stale
  2,130,482 old OnePlus; package.sh only refreshes root my_product.
- ctl.sh apply_bootanim line 176 `cmp -s` gate means service.sh's apply is a
  no-op when post-fs-data already copied the asset to root my_product; it never
  rebinds after the overlay.
- service.sh starts ~12.5 s (wall 17:23:20) vs bootanim 12.789 s; late rebind
  is a race for bootanimation.zip, reliable for rbootanimation.zip (shutdown).

## Recommended patch (not applied)
1. post-fs-data.sh lines 51-56: replace `$MODDIR/system/media` target with
   `$MODDIR/system/my_product/media/bootanimation`; copy the selected zips
   there (Mountify source). Keep the bind loop as a non-Mountify fallback.
2. ctl.sh install_bootanim (359-366): also copy selected zips to
   `$MODDIR/system/my_product/media/bootanimation/`.
3. ctl.sh apply_bootanim (186-193): replace `system/media` block with
   `system/my_product/media/bootanimation`; make the bind unconditional or
   compare against the live target, not `$dest`, so service.sh rebinds.
4. package.sh (9-10): seed `system/my_product/media/bootanimation/` with the
   same default, or remove the stale shipped file.
5. Optional: service.sh late rebind after `ctl.sh apply` (helps shutdown
   animation; boot animation only if it wins the race).
6. Manager install not required: Mountify already mounts system/my_product.
   A manager install alone does not fix the stale source path.

## Log
- read post-fs-data.sh, ctl.sh, package.sh, service.sh, module tree
- adb read-only: getprop, mounts, mountinfo, ls/stat/sha256sum, unzip desc,
  dmesg, ksu logs, mountify metamount.sh, module list
- confirmed live file == module system/my_product, not module root my_product
- confirmed Mountify tmpfs copy source is system/ only, overlay mounted after
  starlight post-fs-data binds
- no repo/module/device files modified; no reboot/flash
