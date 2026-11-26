# 11 - Sources and what each one verified

Fetched/searched in this session (Oct 2026). URLs are for the agent to re-check; nothing here replaces reading the primary file.

## Android internals
- AOSP init `reboot_utils.cpp` (read in full) - default fatal target `bootloader`; `androidboot.init_fatal_reboot_target` / `androidboot.init_fatal_panic` read from cmdline or bootconfig; `InitFatalReboot()` forks a child that reboots after 5 s, unwinds, optionally writes `c` to sysrq; `InstallRebootSignalHandlers()` comment: reboot-to-bootloader is preferred "on development builds" instead of the default kernel panic: https://android.googlesource.com/platform/system/core/+/main/init/reboot_utils.cpp
- OmniROM "make fatal reboot target configurable": https://gerrit.omnirom.org/plugins/gitiles/android_system_core/+/75e13baf32ae1a54a9e43b7d7d6bdcc6f8d545d7%5E%21
- OmniROM service_parser `critical window= target=`: https://gerrit.omnirom.org/plugins/gitiles/android_system_core/+/45215ae6e5742d9dff5468d744a02013e3efbef7%5E%21
- AOSP init `selinux.cpp` - reads `/vendor/etc/selinux/plat_sepolicy_vers.txt`, mapping CIL, precompiled policy: https://android.googlesource.com/platform/system/core/+/main/init/selinux.cpp
- Android SELinux build docs: https://source.android.com/docs/security/features/selinux/build
- VINTF / FCM (levels, target-level, supported matrices): https://source.android.com/docs/core/architecture/vintf/fcm
- Display cutouts: https://source.android.com/docs/core/display/display-cutouts
- erofs-utils README (mkfs.erofs, dump.erofs, fsck.erofs, erofsfuse): https://android.googlesource.com/platform/external/erofs-utils/+/refs/heads/main/README
- AOSP otatools package (lpmake, lpunpack, simg2img, mkfs.erofs, fsck.erofs): https://android.googlesource.com/platform/build/+/main/tools/otatools_package/Android.bp

## Device
- LineageOS sweet BoardConfig (super 9126805504, group 9122611200, boot/dtbo/recovery sizes, density 440, asserts sweet/sweetin, security patch 2023-11-01): https://github.com/LineageOS/android_device_xiaomi_sweet/blob/lineage-21/BoardConfig.mk
- LineageOS wiki firmware pages for sweet (Global V14.0.9.0.TKFMIXM; India V14.0.1.0.TKFINXM): https://wiki.lineageos.org/devices/sweet/fw_update/variant1/
- Official Global zip (from the LineageOS wiki data): https://bn.d.miui.com/V14.0.9.0.TKFMIXM/miui_SWEETGlobal_V14.0.9.0.TKFMIXM_b774d114f4_13.0.zip
- XM Firmware Updater listings: https://xmfirmwareupdater.com/miui/sweet/ (Global list ends at 14.0.8.0; India 14.0.1.0 newest)
- miuirom.org firmware list: https://miuirom.org/phones/redmi-note-10-pro
- MiFirm Xiaomi.eu hybrid page (14.0.9.0.TKFMIXM, 3.71 GB, MD5): https://mifirm.net/downloadeu/10406
- xiaomi-flashable-firmware-creator: https://github.com/XiaomiFirmwareUpdater/xiaomi-flashable-firmware-creator
- AxionOS sweet notes ("MIUI 14 FW recommended", GMS build is erofs, vanilla ext4, Jan 2026): https://t.me/s/AxionOS_android/399
- Redmi Note 10 Pro channel (A17 ROMs/kernels listing, Oct 2026): https://t.me/s/RedmiNote10ProChannel
- OrangeFox EROFSCompression build for sweet: https://droidwin.com/?p=52217
- Community kernels: https://github.com/RooGhz720/kernel_xiaomi_sm6150 , https://github.com/devestrog/android_kernel_xiaomi_sm6150/releases/tag/v23.2 , XDA DVSTRG thread https://xdaforums.com/t/sweet-kernel-ksun-susfs-root-dvstrg-kernel-for-redmi-note-10-pro.4763966/
- EROFS packing report for sweet (lz4 + legacy compat boots; lz4hc did not): https://t.me/s/tbyool/520

## Donor
- OPPO Find X9 Ultra (Snapdragon 8 Elite Gen 5, launched in China April 21, 2026 with ColorOS 16/Android 16): https://www.91mobiles.com/hub/oppo-find-x9-ultra-x9s-pro-launched-china-price-specifications/ , https://techcabal.com/?p=186848
- OPLUS my_* partition merge scripts by another developer: https://github.com/wileylau/erofs/blob/master/oplus-merge.sh (lists my_bigball, my_carrier, my_company, my_engineering, my_heytap, my_manifest, my_preload, my_product, my_region, my_stock, my_version)

## Tools
- DSU Sideloader (requirements, 40% free space, formats, stock ROM recommended): https://github.com/VegaBobo/DSU-Sideloader , https://www.xda-developers.com/dsu-sideloader-boot-custom-android-gsi/
- DNA Android app (English build / releases): https://github.com/StabilityBrickOS/DNA-Android , https://github.com/slakkystar/DNA-Android ; Chinese original lineage: https://github.com/tinfengyee/dna
- Owner-supplied first-hand material (not on the web): `Big_Research_on_Porting_roms`, `apex.zip`, `vndk30.zip`, `dna_english_extensions.zip`, the scripts and modules listed in `08-asset-catalog.md`, `HANDOFF-coloros17-sweetin-2026-10-24.md`, screenshots `955.png`/`958.png`.
