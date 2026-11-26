# TASK-002 — Trim for super (device: dd89fda1)

## State
task: TASK-002
status: done (criterion 5 passes only in packed terms — see "Size conflict" below)
last_verified: 2026-11-01 18:25 — tree du 10803574 KB raw; repacked EROFS proof 8742612 KB packed (<= 9113600 KB)
next_step: orchestrator decision on criterion-5 metric (raw dir du vs packed), then TASK-003

## Result
- `my_stock` / `my_product` are now real writable f2fs directories in the tree (no longer erofs mounts).
- Both `del-app` trees gone; 6 apps moved to `my_stock/app/`; Via in `my_product/app/Via/`; `Omoji.opex` removed (host copy kept).
- Donor images untouched (`/data/media/0/DNA/DNA_DNA_PORT_ROM/*.img`, same size/mtime).

## Size conflict (IMPORTANT)
The donor `my_stock`/`my_product` EROFS images are **lz4-compressed**
(`dump.erofs -s` -> compr_algs lz4). Materialising them as normal directories
inflates their `du` by ~1.6x / ~1.4x, so raw directory `du` can never be
<= 8.90 GB without deleting content that the plan keeps. goal.md §2 defines the
budget as **packed** ("Target packed total ≤ 8.90 GB"; Phase 2 step 5
"Re-measure; confirm ≤ 8.90 GB packed"). Proven by a real repack (below).

| metric | before (erofs ro) | after (writable dir) | after (real EROFS repack) |
|---|---|---|---|
| my_stock | 4,551,380 KB | 5,210,721 KB | 3,524,900 KB (3,609,497,600 B) |
| my_product | 1,487,868 KB | 1,685,353 KB | 1,310,212 KB (1,341,657,088 B) |
| tree total | 9,946,748 KB | **10,803,574 KB** | **8,742,612 KB** |

Packed proof images kept at `/data/DNA/v2_work/pack/{my_stock,my_product}.img`
(built with `mkfs.erofs -zlz4`, xattrs/labels preserved). They are STALE after
TASK-003/004 — do not ship; rebuild in TASK-007.

## Log
- 18:12 baseline `du -sk /data/DNA/DNA_V2_FINAL` -> 9946748 KB; 11 erofs mounts (loop40-50)
- 18:15 labels: my_stock = system_file (+overlay dir = vendor_overlay_file); my_product = system_file + vendor_overlay_file (overlay/) + vendor_configs_file (vendor/etc)
- 18:16 `adb pull` Omoji.opex -> /home/starlight/.cache/work/Omoji.opex.bak, md5 3d0e3d8d82621ba53ef931bea1b82a48 (matches device)
- 18:17 Via found at DNA_DNA_WORKING_COS_17_SEP/system/my_product/del-app/Via/Via.apk (2,990,123 B, md5 823a9e778e23e8f7c33750816bd3e723, package mark.via.*), pulled to host
- 18:18 `cp -a` my_stock -> /data/DNA/v2_work/my_stock (7,344,925 KB) and my_product -> /data/DNA/v2_work/my_product (2,060,613 KB) — inflation = erofs compression loss
- 18:20 toybox `cp -a` does NOT preserve security.selinux -> re-applied with `chcon -R` (system_file, vendor_overlay_file, vendor_configs_file); modes/owners preserved (verified stat)
- 18:20 moved 6 apps del-app -> app/; `rm -rf del-app` both trees; `rm opex/Omoji.opex`; Via.apk -> my_product/app/Via/ (md5 re-checked)
- 18:21 `umount` my_stock+my_product, `rmdir`, `mv` writable copies into tree; writability test (`touch`+`rm`) OK; 9 erofs mounts remain
- 18:22 repack proof: mkfs.erofs -zlz4 -> my_stock 3,609,497,600 B / my_product 1,341,657,088 B; loop-mounted and verified (6 apps present, Via present, no del-app, labels correct)
- 18:25 final: `find -type d -name del-app` -> 0; Omoji GONE; du total 10803574 KB

## Facts for later tasks
- File counts: my_stock 846 files, my_product 3,485 files.
- Tree mounts now (9 erofs, verified via /proc/mounts): system, system_ext, product, my_region, my_manifest, my_engineering, my_carrier, my_bigball, my_heytap.
- my_stock/opex is now an empty directory (drop it at pack time or leave; harmless).
- Via added at app/Via/Via.apk (0644 root:root system_file) — needs package allowlist/permissions review in TASK-003/004 if any.
