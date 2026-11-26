# TASK-007 — Pack the image set + build super.img

## State
task: TASK-007
status: done
last_verified: 2026-11-03 08:10 IST — 13/13 EROFS images built, fsck rc=0,
  final super.img 9,126,805,504 B (allocated 6,519,912 KiB, group max =
  6,669,549,568 = image sum) with 13 partitions, region hashes 13/13 match,
  host pull sha256 match, host lpunpack 13/13 match, tree 19,760 entries /
  du 10,823,032 (unchanged, 0 newer), free 12,688,844 KiB, uptime 2d06h
  (no reboot).
next_step: TASK-008. Stock gsi_tool/DSU only accepts 6 images
  (system, system_ext, product, vendor, odm, userdata); it cannot map the 8
  my_* partitions. Decide recovery super flash vs DSU-specific 6-partition
  layout before installing. Do not reboot without approval.

## Outputs (device)
- /data/DNA/v2_work/pack/images/{system,system_ext,product,vendor,odm,
  my_product,my_stock,my_region,my_manifest,my_engineering,my_carrier,
  my_bigball,my_heytap}.img + SHA256SUMS
- /data/DNA/v2_work/pack/super.img (raw, apparent 9,126,805,504 B,
  allocated 6,519,912 KiB, sha256
  78f28bf9fc2f1823872d21a567ce5bb81f8de47b42dfc071776f93ee0ed98ebb)
- /data/DNA/v2_work/pack/super.lpdump.txt
- logs/: <P>.log, mksuper.log, verify_regions.log
- measure/my_product_v3.img kept (latest reference); other stale measure
  images deleted (~4.03 GiB freed)

## Pinned facts
- system recipe: source `<tree>/system` (SAR root), `--mount-point=/system`,
  `--fs-config-file=config/system_fs_config`, `--file-contexts=config/system_file_contexts`.
  This reproduces donor labels (/init init_exec, /system/bin/init init_exec).
- other partitions: source `<tree>/<P>`, `--mount-point=/<P>`.
- 4 tiny `my_*` images are 1-block EROFS (4–16 KiB); mount with `-t erofs`
  (auto-detect EIO); fstab rows specify erofs.
- lpmake: metadata 65536, slots 2, device 9126805504, block 4096,
  alignment 1048576, group qti_dynamic_partitions:6669549568 (exact image
  sum, per instruction), every partition `readonly`.
- total packed 6,669,549,568 B (6.21 GiB), 2.23 GB under the 8.90 GB budget.
- Device `lpdump` requires an absolute path; a relative path returns rc=66.
- `/system/bin/sh` arithmetic is 32-bit here; compute the multi-GB sum with
  awk (a shell sum wrapped negative and made lpmake exit rc=64).
- Host backup verified against final build:
  /home/starlight/tmp/task007/{super.img (sha match),unpacked/ (13/13 match)}.

## Log
- 22:20 baseline: 19,760 entries, du 10,823,032, free 11,140,372 KiB.
- 22:21 deleted 8 stale measure images (kept my_product_v3.img), created images/.
- 22:22–22:31 built my_manifest, my_engineering, my_carrier, my_bigball,
  my_heytap, odm, my_region, product, vendor, system_ext (all rc=0).
- 22:29 system: mount-point=/ failed (canned fs_config); rebuilt with
  mount-point=/system + source `<tree>/system` → rc=0, donor labels match.
- 22:35 my_product (87 s), my_stock (57 s) built.
- 22:35 first lpmake super.img rc=0 (group max = device size).
- 22:36 lpdump: 13 partitions, 1 MiB starts, sizes exact.
- 22:37 region hash verify: 13/13 MATCH.
- 22:40 label spot-checks pass (StarlightTorch, VNDK30, LunarisDolby,
  starlight-torchd, dax-default, PlayStore, Velvet, moved stock apps).
- 22:47 host lpdump/lpunpack: 13 images extracted, 13/13 sha256 MATCH.
- 22:49 tree unchanged: 0 files newer than 22:15 marker, same count/du.
- 22:50 free 12,645,136 KiB. No reboot/flash.
- 08:04 (Nov 3) first rebuild attempt: shell sum overflowed to -1920385024,
  lpmake rc=64, old super untouched.
- 08:04 rebuild with awk sum + assert: rc=0, group max 6,669,549,568.
- 08:05 device lpdump rc=0: 13 partitions, group max = sum.
- 08:06 region hashes 13/13 MATCH on rebuilt super.
- 08:08 pulled final super to host, sha256 == device (78f28bf9…8ebb).
- 08:12 host lpdump rc=0; lpunpack 13 images; hashes 13/13 MATCH.
- 08:10 tree recheck: 19,760 / 10,823,032 / 0 newer / 4 stubs; free
  12,688,844 KiB; uptime 2d06h → no reboot.
