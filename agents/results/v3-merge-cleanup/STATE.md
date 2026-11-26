# v3-merge-cleanup — state

## State
task: v3-merge-cleanup (clean failed v2, prep merged v1-style build)
status: done (assessment + cleanup + plan; no build, no reboot, no flash)
last_verified: 2026-11-03 11:10 IST, device dd89fda1 online/root, sys.boot_completed=1,
  ro.build.display.id=PLQ110_17.0.0.100(SP01CN01); live super = 5-partition v1 layout;
  free /data = 6,938,942 x 4096 B = 28,421,906,432 B (26.47 GiB)
next_step: owner go -> run MERGE_PLAN.md §4.1-4.5 (build V3 merged EROFS images only);
  DSU install is a separate approval.

## Log
- recon: /data 107G, 7.1G avail; live super 9,126,805,504 B, 5 partitions
  (odm 51072, product 330768, system 10175704, system_ext 3515784, vendor 3638864 sectors).
- mounts: / = dm-2 ext4; /my_* are directories inside system, not mounts.
- v1 boot ramdisk fstab: ext4+erofs rows for system/system_ext/product/vendor/odm,
  NO my_* rows. v2 boot (3f6eceb0) adds 9 my_* rows -> the reason v2 needed a boot flash.
- live /system/bin/gsid = a1dfbbd5... (patched). V2_FINAL/system/system/bin/gsid =
  9d6983... (STOCK) -> must be replaced in the merged build.
- hash check: live boot first 128M = 6f8d04de... == backup boot 6f8d04de...
  live super sha bfe17fa4... != backup super e5242700...; first 64 MiB of both =
  1078b453... identical (used metadata/LBA start). The live super was mounted with
  discard/trim (ro ext4 discard) after restore, so free blocks differ; layout and
  boot match and the OS is booted. Backup still archived to host before deletion.
- pulled live-backup to host: /home/starlight/tmp/live-backup-2026-11-03/ (4 files,
  9,261,027,054 B); host sha256 super e5242700..., boot 6f8d04de... = stored values.
- archived v2 pack scripts/logs/dsu/sha to host:
  /home/starlight/tmp/v2-failure-artifacts/v2-pack-small.tgz (209,799 B).
- deleted /data/DNA/v2_work/pack (11G) and live-backup-2026-11-03 (8.6G), sync:
  free 7.1G -> 26G (df -h); exact 6,892,484 x 4096 = 28,231,614,464 B.
- deleted /data/DNA/v2_work/apex_stale_2026-11-01 (182M); exact free after =
  6,938,942 x 4096 = 28,421,906,432 B (26.47 GiB / 28.42 GB).
- donor loop-mount proof: mount -t erofs -o loop,ro .../system.img -> MOUNT_OK,
  989M used, UMOUNT_OK. Donor images EROFS (magic e2e1f5e0); no vendor.img (expected).
- wrote MERGE_PLAN.md (host repo + pushed to /data/DNA/v2_work/MERGE_PLAN.md,
  sha256 3497d1ec... both copies match).

## Base build files confirmed present (untouched)
- /data/media/0/DNA/DNA_DNA_PORT_ROM/ 12 images: system 1,044,234,240; system_ext
  934,453,248; product 160,296,960; my_product 1,531,662,336; my_stock 4,713,422,848;
  my_region 7,254,016; my_manifest 712,704; my_engineering 335,872; my_carrier
  335,872; my_bigball 335,872; my_heytap 335,872; odm 4,268,466,176. (no vendor.img)
- /data/DNA/DNA_DNA_PORT_ROM/ extracted trees 11G (flagged corrupt in goal.md;
  images authoritative).
- /data/DNA/DNA_DNA_WORKING_COS_17_SEP/ 8.9G (v1 tree; patched gsid + v1 configs;
  vendor 1.7G, odm 8.0M).
- /data/DNA/DNA_V2_FINAL/ 10G (port tree + all fixes; kept).
- /data/DNA/DNA_V2_FINAL_build/ 152M (boot.img v2 25,202,688; boot_v1_backup 128M).
- /data/DNA/BASE_MIXM/ 1.3G (vendor.img 1,496,313,856).
- /data/DNA/STARLIGHT_V2/ 19M.
