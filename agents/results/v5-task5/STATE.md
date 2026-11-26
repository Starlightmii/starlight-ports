## State
task: v5-task5 (About banner RRO + density consistency)
status: done (tree applied; boot/visual verification pending)
last_verified: V2_FINAL/system_ext overlay+helper+privapp installed with expected sha256; idmap2 create/dump rc=0 with 6 mappings; V2 vendor/build.prop vendor.display.lcd_density=440; early_boot 1080 branch=440; backups present
next_step: repack system.img/system_ext.img/vendor.img, sideload, boot, run fixes/starlight-about-banner/scripts/verify-on-device.sh

## Log
- 2026-11-04 read logs/2026-11-04-about-screen-fixes.md and fixes/starlight-about-banner
- 2026-11-04 adb shell id -> uid=0(root), device dd89fda1
- 2026-11-04 /data/DNA: V2_FINAL, V3_MERGED, V4_MERGED present (main OS, no DSU)
- 2026-11-04 V3/system/system_ext empty; system_ext.img pack source = DNA_V2_FINAL/system_ext (MERGE_PLAN.md)
- 2026-11-04 backups created under /data/DNA/v2_work/v5-fix-backups-2026-11-04/about/ (old overlay, early_boot, vendor build.prop, V3 my_product build.prop, V2 system_ext configs)
- 2026-11-04 installed overlay 44cacff5.., helper 9177eace.., privapp XML 029e08ba.. into V2_FINAL/system_ext and V3 stub; labels vendor_overlay_file/system_file, 0644 root:root
- 2026-11-04 added StarlightAboutLink + permission paths to V2 system_ext file_contexts/fs_config
- 2026-11-04 idmap2 create/dump V2 and V3 overlay -> rc=0, 6 mappings (device_info/string/drawables)
- 2026-11-04 patched V2 vendor/bin/init.qcom.early_boot.sh line 81 480->440 (line 227 untouched)
- 2026-11-04 appended vendor.display.lcd_density=440 to V2 vendor/build.prop (ro.sf already 440)
- 2026-11-04 wrote logs/2026-11-04-v5-task5-about-density-applied.md; updated fix + ROM manifests status tree-applied-pending-boot
- 2026-11-04 no reboot, no flash, no gsi_tool, no /data/media access
