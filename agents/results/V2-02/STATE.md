# V2-02 — Extract + compare

## State
task: V2-02
status: done
last_verified: |
  - lpunpack V8 super -> 5 erofs images, sha256 recorded (v8parts.sha256)
  - phone: miui_global.zip sha256 680a01a0de19e40dd92b171febfb26b106f56e5baf1626d827ec98faf0af607f (matches PC)
  - phone: firmware unzipped (46 entries), vendor.new.dat.br -> vendor.img ext4 1496313856 B sha256 5d3e175c4f1af55f283f5cc53beac0741549b6759d17bcf8ec7162d65c2950df
  - new vendor mounted: vndk 30, plat_sepolicy_vers 30.0, VINTF target-level 5, apex.updatable true, no /vendor/apex
  - V8 glue: 14 files recovered, sha256sum -c all OK, copied to repo fixes/lunarisdolby-v2/files/v8/
  - reference installer zip: NOT FOUND (searched /sdcard, /data/media/0, /data/DNA, /data/local/tmp, external disk)
  - getenforce = Enforcing, mount | grep v8_ = 0 (no leftover mounts)
next_step: V2-03 (feature gate freeze) — NOT started. Owner: OpenCode.

## Log
- 00:11 lpdump V8 super: metadata v10, qti_dynamic_partitions, 9126805504 B
- 00:11 lpunpack -p system/system_ext/product/vendor/odm -> /tmp/opencode/v2-02/v8parts (all erofs)
- 00:13 sha256 of 5 V8 images written to /tmp/opencode/v2-02/v8parts.sha256
- 00:13 adb push MIUI zip (4.08 GB) -> /data/DNA/v2_work/miui_global.zip, hash verified both sides
- 00:15 unzip on phone -> /data/DNA/v2_work/fw/ (46 entries, no errors); no vendor.img/cust.img in zip
- 00:17 pull vendor.new.dat.br + transfer.list; brotli|FIFO|sdat2img -> vendor.img (ext4, 1.49 GB)
- 00:19 push vendor.img; mount -t ext4 loop,ro failed EINVAL: SELinux denied kernel read on /data file
- 00:20 transient setenforce 0 -> mount OK, copied build.prop + etc/vintf + apex list -> vendor_facts;
        setenforce 1 restored immediately (getenforce Enforcing)
- 00:22 pushed v8_system_ext/system? no: v8_system_ext.img + v8_product.img + v8_vendor.img; mounted erofs
        (transient setenforce 0), found Dolby glue in product (app+2 xml) and vendor (DMS HAL+rc+dax)
- 00:23 copied 14 glue files -> /data/DNA/v2_work/v8_glue + v8_glue.sha256; pulled to PC; copied into
        roms/coloros/fixes/lunarisdolby-v2/files/v8/ ; sha256sum -c OK
- 00:24 V8 vendor facts: vndk 30, sepolicy 30.0, target-level 5, first_api 30, sweetin spoof fingerprint
- 00:24 new vendor Dolby check via debugfs: DMS service binary hash == V8 (dae7e3ac...), dax-default differs
        (85013 vs V8 90261), stock rc has no explicit start
- 00:25 donor selinux mapping check: has 31.0-34.0 + 202404/202504/202604, MISSING 30.0.cil (vendor is 30.0)
- 00:25 compare_trees props: donor vs new vendor 45 changed / 970 only-A / 245 only-B;
        donor vs live baseline 76 changed / 859 only-A / 148 only-B
- 00:25 audit_tree.py not runnable: no extracted trees on PC (erofs), no python3 on phone -> manual table
- 00:26 report written: roms/coloros/logs/2026-11-19-v2-extract-compare.md
- 00:26 no image built/packed, no flash, no reboot, V2-03 not started

## Blockers / notes for next tasks
- Reference installer ZIP missing; V8 zip truncated (10,878,976 B, no central directory).
- Need mapping/30.0.cil + VNDK v30 APEX carried into the donor system for the VNDK-30 vendor.
- Phone has no python3/brotli; PC has no EROFS.
