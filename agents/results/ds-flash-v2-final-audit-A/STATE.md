## State
task: ds-flash-v2-final-audit-A
status: done
last_verified: 2026-11-02 read-only audit of /data/DNA/DNA_V2_FINAL via adb dd89fda1; 79 build.prop / 99 *.prop scanned; 35 /system/apex hash-identical to live; v30 VNDK apex hash-identical; 30.0.cil present in system/system_ext/product
next_step: none (report delivered; no files changed, no reboot/flash)

## Log (verified evidence)
- adb devices -> dd89fda1 device; tree du -sk = 10,823,032 KB; 16 dirs.
- identity matrix: system/system_ext/product/vendor/odm/my_manifest = sweetin / M2101K6I / Redmi / Xiaomi / Redmi Note 10 Pro Max; my_product + my_region = no ro.product.* identity (extension partitions).
- display.id: "CP2A.260605.016 Starlight test" in system, product, my_manifest, odm (4 files).
- density: 440 only my_product:86 + vendor:619 (no 480 leftover in tree).
- zygote: odm:9 + vendor/default.prop:6 = zygote64_32; app_process32 + system/system/lib + init.zygote64_32.rc present.
- first_api_level: my_manifest:21, odm:162, vendor:3 = 30.
- default_network: vendor:99 + my_product:166 = 9,9; system/system:85 = 26,26 (CONFLICT). Live precedence proof: live my_product density 480 beats live vendor 440 -> my_product wins, so tree effective = 9,9.
- forbidden props: grep -rniE "nfc|uwb|adfr|vrr|dolby_vision|alert_slider|high.?res" over all *.prop -> 0 hits. Only 5G token: my_region/global/build.prop:2 Softbank5G carrier CID.
- APEX: 35/35 system/system/apex sha256 == live; system_ext 3/3 == live (vndk.v30 114,761,728 B, apex-info v30 active); product 1/1 == live.
- sepolicy mappings: system 126,395 B; system_ext 12,834 B; product 1,448 B; vendor plat_sepolicy_vers.txt = 30.0; ro.vndk.version=30 (vendor/default.prop:4); ro.apex.updatable=true (system:289, vendor:433); ro.treble.enabled=true (system:222).
- vendor: EEA fp vendor:385 Redmi/sweet_eea/sweet:13/...V14.0.5.0.TKFEUSF; passwd 291 B / group 171 B present; vendor/etc/selinux precompiled_sepolicy 897,350 B + vendor_sepolicy.cil 814,760 B; vendor/overlay/FrameworksResTarget.apk 16,877 B + config fs/context entries.
- stale flags: qti/qssi fingerprints in system/system:17/product:14; PMA120 OTA/display ids; SM8850 cpuinfo/device_family/kernel 6.1.141; REALME cuptsm; android-oppo clientidbase; system_ext brand=oppo; vendor fp shadowed by my_manifest; vendor patch 2023-10-01 vs my_manifest 2026-09-01.
- tree labels are inherited system_data_root_file; correct labels exist only in config/*_file_contexts -> pack must relabel.
