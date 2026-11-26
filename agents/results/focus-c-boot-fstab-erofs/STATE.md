# Focus C — Boot image, fstab, partition layout, EROFS readiness

## State
task: focus-c-boot-fstab-erofs
status: done
last_verified: 2026-11-02 22:0x — v2 kernel == boot_v1_backup 1.3 (gzip 7b16f51d…,
  raw 1867c9bc…); FDT d00dfeed + sdmmagpie; 16 my_* fstab lines/file; SAR correct;
  device mkfs/fsck.erofs 1.8.3; 0 non-ASCII filenames in 19,772 entries;
  packed total 8.291 GB vs 8.90 GB; /data free 5.10 GB (same-dir build not feasible).
next_step: owner decision on build layout: per-partition build on device -> pull to
  host -> lpmake on host (feasible now). For DSU, free ~4–5 GB (e.g. v2_work/pack
  10.61 GB, needs approval). Full detail in REPORT.md.

## Verdict
- 1 Boot image: PASS. v2 boot 25,202,688 B, sha256 3f6eceb0…; header v2 identical
  to v1 working; kernel 4.14.357-Vortex-Hybrid-1.3-PORT byte-identical to
  boot_v1_backup.img; other dev's v1 tree is Hybrid 1.0 (expected mismatch).
  dtb FDT d00dfeed/sdmmagpie (347,465 B, sha256 78341c2a…); dtbo carries SWEET.
  fstab.default/emmc: 16 my_* lines each = 8 mountpoints × ext4+erofs; + 5 standard.
- 2 SAR: PASS. root system/ has real system/ dir; init -> /system/bin/init,
  etc -> /system/etc, bin -> /system/bin; system/bin/init 2,876,040 B;
  system/system/etc real; /apex empty, /system/apex 35 APEX/349 MiB.
- 3 EROFS: PASS on device (mkfs/fsck/dump 1.8.3, lz4/lz4hc/deflate); host missing
  mkfs.erofs/fsck.erofs. Kernel CONFIG_EROFS_FS_ZIP=y + compr_cfgs/big_pcluster
  symbols; 9/9 measure images fsck RC=0. 0 non-ASCII/odd filenames, 0 special files.
  cust_file_contexts still has 79 non-ASCII lines (cust not in v2 super).
  my_stock.img is uncompressed EROFS.
- 4 Sizes: PASS. raw 11.047 GB -> packed 8.2905 GB (with Velvet 1.599 GB my_product);
  budget 8.90 GB => ~609 MB headroom; super 9,126,805,504 => ~797 MiB margin.
  manifest 8.008 GB is stale (no Velvet).
- 5 Space: /data free 5,103,984,640 B (4.75 GiB). Same-dir build peak 16.58–17.42 GB
  => NOT feasible. Per-partition build (largest 3.61 GB) -> adb pull -> host lpmake
  (host / 43 GB free) is feasible now.

## Log
- 2026-11-02 adb devices -> dd89fda1 device (sweet_global)
- 2026-11-02 ls /data/DNA -> DNA_V2_FINAL, DNA_V2_FINAL_build, v2_work, donor dirs
- 2026-11-02 command -v -> unpack_bootimg, mkbootimg, lz4, simg2img OK; mkfs.erofs/fsck.erofs MISSING on host
- 2026-11-02 pulled boot.img/boot_v1_backup.img/v1 boot+kernel to /tmp/opencode/focusC
- 2026-11-02 unpack_bootimg v2: header v2, kernel 20,833,815, ramdisk 4,010,496, dtb 347,465
- 2026-11-02 sha256 v2 kernel gzip 7b16f51d… == boot_v1_backup; raw 1867c9bc…; v1 tree 1.0
- 2026-11-02 kernel strings -> 4.14.357-Vortex-Hybrid-1.3-PORT-gb90ad463cac0 (v2 and v1b)
- 2026-11-02 dtb -> FDT d00dfeed v5, sdmmagpie, sha 78341c2a…; dtbo -> d7b7ab1e, SWEET
- 2026-11-02 fstab.default/emmc -> 16 my_* lines each, 8 unique mountpoints + 5 standard
- 2026-11-02 mkbootimg repr diff v2 vs v1w -> empty (header args identical)
- 2026-11-02 SAR: system/system real; system/etc symlink; system/bin/init 2,876,040
- 2026-11-02 device mkfs.erofs/fsck.erofs/dump.erofs 1.8.3; host missing mkfs/fsck
- 2026-11-02 fsck.erofs RC=0 on system, system_ext, product, vendor, odm, my_product_v3,
  my_stock, my_region, my_manifest
- 2026-11-02 filename scan 19,772 entries -> 0 non-ASCII / 0 bad UTF-8 / 0 odd / 0 special
- 2026-11-02 configs -> my_product_file_contexts/fs_config 0 non-ASCII; cust_file_contexts 79
- 2026-11-02 du -sb 13 partitions -> raw 11,047,078,059; packed (measure + Velvet) 8,290,488,320
- 2026-11-02 df -k /data -> 5,115,432 KiB avail; stat -f 1,246,090 blocks = 5,103,984,640 B
- 2026-11-02 wrote REPORT.md; no device write, no reboot, no flash
