# vendor-boot boot resources + ABI collection (2026-11-30)

## State
task: 2026-11-30-vendor-boot-abi-collect
status: done
last_verified: 2026-11-30 — key files non-zero (init 3169952 B, fstab 10737/10724 B, cmdline 939 B, kernel_features 1799 B); lib-hw ELF32 ARM / lib64-hw ELF64 AArch64; 120 deps32 (18M)
next_step: none

## Log
- created dirs vendor-boot/{boot-img/ramdisk,abi/zygote-rc,vendor/lib-hw}
- zstd -dc boot.img.zst -> /tmp/opencode/vb/boot.img; bootimg_info header v2, ramdisk gzip
- bootimg_info --ls: only init, fstab.default, fstab.emmc, second_stage_resources (empty); NO prop.default
- extracted ramdisk; copied init + 2 fstabs into vendor-boot/boot-img/ramdisk/
- saved cmdline.txt (939 B) from device /proc/cmdline
- pulled /proc/config.gz (36683 B); filtered 12 features -> boot-img/kernel_features.txt; DM_LINEAR = target in CONFIG_BLK_DEV_DM
- vintf target-level=7; first_api_level=30, board.first_api_level empty, vndk.version empty, vendor.api_level=30, sdk=37
- pulled build.prop: system/vendor/my_product/my_stock/my_region/my_manifest; system_ext/product/odm have none
- pulled zygote rc: init.zygote32.rc + init.zygote64.rc only (no 64_32/boringssl)
- lib inventory: vendor lib64/hw 37 vs lib/hw 23; system lib64 938 vs lib 46; dual=22, 64only=15, 32only=1
- pulled all 23 /vendor/lib/hw -> vendor/lib-hw/ (3.8M)
- pulled 120 small (<2MB) /vendor/lib NEEDED deps -> vendor/lib-deps-32/ (18M)
- /system/framework has only arm64 (64-bit-only framework)
- updated vendor-boot/README.md + new abi/README.md

## Notes / gaps
- prop.default absent from ramdisk; second_stage_resources empty
- /system_ext,/product,/odm build.prop absent at expected path
- No files > 100MB added (existing firmware-boot/modem.img + recovery.img pre-existed)
