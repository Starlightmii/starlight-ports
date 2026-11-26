# TASK-028 — Boot image / fstab / SAR / EROFS verification

## State
task: TASK-028
status: done
last_verified: 2026-11-02 00:20 — two full verification passes identical
  (`diff verify-passA.txt verify-passB.txt` clean); live `/dev/block/by-name/boot`
  sha256 == `boot_current.img`; EROFS pack+fsck rc=0 twice with identical sha256
  `c11935017a33e3004ac80d70d1ead7db6f188c58b1320afd7c63dc9a385140fc`.
next_step: TASK-007/boot-rebuild: apply `fstab.default.v2` (16 lines for 8 `my_*`),
  repack ramdisk cpio-newc, `mkbootimg` with unchanged kernel/dtb/cmdline/addresses.
  Do not flash from this task.

## Verdict (short)
- Working v1 boot = `/data/local/tmp/boot_current.img` (== boot_stock_current ==
  Download copy == live boot partition), kernel
  `4.14.357-Vortex-Hybrid-1.3-PORT-gb90ad463cac0` + KSU.
- v1 boot is NOT reusable as-is **for the planned 13-partition EROFS v2**: ramdisk
  `fstab.default` has only system/system_ext/product/vendor/odm (both ext4+erofs);
  all 8 `my_*` are missing because v1 merged them into the system image.
- One edit needed: append 16 lines (8 × ext4+erofs) to `fstab.default` (and
  `fstab.emmc` for parity). Ready file: `fstab.default.v2`.
- SAR holds: image root has `system/` subdir + `init -> /system/bin/init`
  (ELF); 8 empty `my_*` mountpoints exist.
- EROFS: device has mkfs/fsck/dump 1.8.3, kernel CONFIG_EROFS_FS=y (+XATTR/SECURITY/ZIP),
  77 live EROFS mounts; pack/fsck proof passes. Host lacks erofs-utils.
- Rebuild feasibility proven on host: 25,198,592 B (<128 MiB), round-trips.

## Log
- 23:48 pulled boot_current/boot_stock_current/boot_diag5 (all 128 MiB).
- 23:50 boot_current == boot_stock_current == Download copy, sha 6f8d04de…c961d4;
  live boot partition hash identical -> this is the working v1.
- 23:52 kernel 4.14.357-Vortex-Hybrid-1.3-PORT-gb90ad463cac0 + KernelSU.
- 23:55 fstab: 21 entries, 5 logical × {ext4,erofs}; no `my_*`.
- 23:58 live: `/` = dm-2, `/my_*` on same dev as `/` (merged); lpdump = 5 logical.
- 00:00 v2 tree: per-partition config pairs for all `my_*` -> separate-image plan.
- 00:05 EROFS pack my_manifest twice: rc=0, fsck rc=0, identical sha.
- 00:07 scan 13 trees: 0 special files, 0 long names.
- 00:08 reproduced non-ASCII my_product_file_contexts failure (line 3262).
- 00:14 wrote fstab.default.v2 (37 entries, 0 bad fields; +2,784 B).
- 00:16 host mkbootimg candidate 25,198,592 B; header/fstab round-trip OK.
- 00:19 `du -sk /data/DNA/DNA_V2_FINAL` = 10,337,335 KiB.
- 00:20 passA/passB diff clean.

## Artifacts
- `REPORT.md` — full table, verdict, rebuild recipe.
- `fstab.default.v2` — patched fstab (do not flash blindly; rebuild boot).
- `verify.sh`, `verify-passA.txt`, `verify-passB.txt`.

## Notes / risks
- Host missing erofs-utils (device has it).
- 4 stale ro EROFS loop mounts over `my_engineering/my_carrier/my_bigball/my_heytap`
  (loop47-50) — unmount before editing those trees.
- Packed budget tight (TASK-002: 8,742,612 / 8,911,360 KiB).
- No flash, no reboot, no block-device writes performed.
