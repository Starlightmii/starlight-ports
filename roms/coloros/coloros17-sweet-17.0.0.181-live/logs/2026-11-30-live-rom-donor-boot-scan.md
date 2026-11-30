# Live ROM scan — donor identity & how booting was solved

> Device: CPH2573_17.0.0.181(EX01), scanned 2026-11-30.

## Donor = hybrid: OnePlus/ColorOS 17 userspace on Xiaomi sweet vendor

| Layer | Identity | Prop |
|-------|----------|------|
| system/system_ext/product | OnePlus CPH2573, ColorOS 17 / A17 | `ro.build.fingerprint=OnePlus/CPH2573IN/OP595DL1:17/CP2A...`, `ro.system_ext.build.fingerprint=oplus/ossi/ossi:17` |
| vendor/odm | Xiaomi MIUI sweet | `ro.vendor/odm.build.fingerprint=Redmi/sweet_global/sweet:13/V14.0.9.0.TKFMIXM` |
| kernel | 4.14.357-openela-VantomKernel (custom) | `/proc/version` |
| boot image | header v2, androidboot.selinux=enforcing, AVB footer, green/verity | `bootimg_info.py` |

## How booting was solved

1. **Separate `my_*` logical partitions** (not merged into system):
   `/dev/block/mapper/{my_product,my_stock,my_region,my_manifest,my_engineering,my_carrier,my_bigball,my_heytap}` — all EROFS dm-* logical partitions.
2. **Dual ext4/erofs fstab entries** per partition with `wait,logical,first_stage_mount`.
3. **SELinux mapping `202604`** shipped (202404/202504/202604 + 31.0-33.0) matching vendor `plat_sepolicy_vers.txt=202604` → boots under enforcing.
4. **VNDK v34 APEX** present (`com.android.vndk.v34.apex`).
5. **`init.zygote64_32.rc` present** in system (32/64-bit zygote plumbing available); runs zygote64.
6. **Kernel 4.14.357** custom VantomKernel — the boot-carrying kernel.

## Files
- boot image analysis: `../vendor-boot/boot-img/`
- vendor props (sepolicy_vers=202604, zygote, abilist): `../vendor-boot/vendor/props/vendor_build.prop`
- fstab: `../vendor-boot/vendor/fstab.default`
