# HOS4 vs ColorOS Device-Layer Comparison

**Task:** `TASK-20261023T170102Z-compare-hos4-and-coloros-device-layers`
**Agent:** opencode
**Date:** 2026-10-23
**Scope:** Read-only comparison of the current ColorOS build, the base MIUI layer, and the HOS4 reference.

## Conclusion

The current ColorOS port is not a clean A17-to-A17 port. It pairs ColorOS 17 userspace with the base MIUI 14 Android 13 vendor and the base 4.14 kernel. HOS4 uses the same broad model — A17 system with an A13 vendor — but pairs it with a custom kernel, HOS4 boot ramdisk, HOS4 dtbo, and the HOS4 `V14.0.9.0` vendor/ODM. HOS4 is therefore the better-known device layer.

The first variable to change is **not** the ColorOS system. It is the device layer:

- boot: HOS4 kernel/dtb/init + ColorOS fstab
- dtbo: HOS4
- vendor/ODM: HOS4 `V14.0.9.0`
- fstab: ColorOS layout with `my_product`, `my_region`, `my_manifest`
- super: rebuild at the full 9,126,805,504-byte geometry

This is Candidate B. Baseline A (current test boot) already uses HOS4 kernel/dtb and HOS4 dtbo, but still uses the older base vendor/ODM.

## Boot comparison

| Property | Current ColorOS build | HOS4 reference |
|---|---|---|
| Boot image size | 22,253,568 B | 134,217,728 B (128 MiB padded) |
| Kernel size | 18,156,599 B | 20,854,957 B |
| DTB size inside boot | 3,276,863 B | 347,465 B |
| Ramdisk | 809,931 B, gzip | 1,793,740 B, uncompressed cpio |
| `init` | base MIUI | 1,782,776 B |
| Header | v2 | v2 |
| AVB footer | none | none |
| Current test boot | HOS4 kernel/dtb/init + ColorOS fstab | original HOS4 boot |
| Test boot hash | `0952a5b2563434295cc752f5bd646267f60ebaf344daed566f57dd9fcebe61eb` | `e1e4577ece96e25605a7df85b4166fc1aa0c194ff0466b8c8dc51db1d65b7f81` |
| HOS4 dtbo hash | `526c2b5b030761c75ac26856e6b482718b18dee37a4c95e93a97bc075e4468c7` | same |

The current ColorOS build's boot image keeps the base MIUI kernel. The HOS4 boot is materially different in kernel, dtb, ramdisk format, and init. The HOS4 boot is also 128 MiB padded, but HOS4 works without an AVB footer, so padding alone is not the failure cause.

## Vendor and ODM comparison

| Property | Base MIUI layer used by ColorOS | HOS4 reference |
|---|---|---|
| Vendor SDK | 30 / Android 13 | 30 / Android 13 |
| Vendor fingerprint | `Redmi/sweet_global/sweet:13/.../V14.0.1.0.TKFINXM` (base) | `Redmi/sweet_global/sweet:13/RKQ1.210614.002/V14.0.9.0.TKFMIXM` |
| Vendor security patch | base MIUI 14.0.1.0 | `2025-05-01` |
| Vendor size | 1,361,305,600 B | approximately 1.83 GB |
| ODM | ColorOS-minimal, 16,777,216 B | HOS4 ODM, approximately 14 MB |
| System SDK | 37 / Android 17 | 37 / Android 17 |
| Known pairing | untested | HOS4 works on sweetin per user |

HOS4 proves that `sweetin` can run an A17 system with an A13 vendor. The base vendor is not automatically wrong because it is A13. The important differences are the newer HOS4 vendor, its matching ODM, and its known-working pairing with the HOS4 kernel.

## Fstab comparison

ColorOS build fstab:

- mounts `system`, `system_ext`, `product`, `vendor`, `odm`
- mounts `my_product`, `my_region`, `my_manifest`
- removes `mi_ext`
- removes AVB flags
- used by the current test boot

HOS4 boot fstab:

- base-style `system`, `system_ext`, `product`, `vendor`, `odm`
- keeps AVB flags
- does not mount ColorOS `my_*`
- is paired with HOS4 vendor/ODM

Candidate B must keep the ColorOS fstab, not the HOS4 fstab. Using the HOS4 fstab would leave the ColorOS `my_*` partitions unmounted. The HOS4 vendor's own fstab files should be checked after extraction; they may expect the base layout even though the boot fstab controls first-stage mounting.

## Partition layout

Current ColorOS super is valid:

| Partition | Sectors | Size |
|---|---:|---:|
| system | 3,686,400 | 1,887,436,800 B |
| system_ext | 3,891,200 | 1,992,294,400 B |
| product | 368,168 | 188,502,016 B |
| vendor | 2,658,800 | 1,361,305,600 B |
| odm | 32,768 | 16,777,216 B |
| my_product | 5,120,000 | 2,621,440,000 B |
| my_region | 43,896 | 22,474,752 B |
| my_manifest | 3,792 | 1,941,504 B |

HOS4 super is a raw 9,126,805,504 B image. Its vendor is approximately 1.83 GB and its ODM approximately 14 MB. Replacing the current vendor with HOS4 vendor adds roughly 0.47 GB to the logical layout. The ColorOS system partitions plus HOS4 vendor/ODM should still fit inside the full super, but the exact `lpmake` calculation must be checked before building.

Candidate B should use:

- ColorOS `system`, `system_ext`, `product`, `my_product`, `my_region`, `my_manifest`
- HOS4 `vendor`, HOS4 `odm`
- no `mi_ext` unless testing proves a dependency
- full device size 9,126,805,504

## VINTF comparison

Current ColorOS build changes:

- target VINTF device matrix replaced with a minimal matrix
- target level-7 matrix replaced with a minimal matrix
- base vendor target-level raised 5 → 7
- base vendor device compatibility matrix reduced to an empty matrix
- SELinux permissive for bring-up

HOS4 reference:

- system is Android 17 / SDK 37
- vendor is Android 13 / SDK 30
- exact HOS4 vendor VINTF manifest and target-level have not yet been extracted
- HOS4 works with its own system/vendor pairing

Do not assume the current ColorOS VINTF patches are correct for HOS4 vendor. When Candidate B is built, extract HOS4 `/vendor/etc/vintf/manifest.xml` and its compatibility matrices, then compare target levels and HAL entries before deciding whether to keep, patch, or replace them. This is the main unverified area in the device-layer comparison.

## Candidate B changes

1. Keep ColorOS `system`, `system_ext`, `product`, `my_product`, `my_region`, `my_manifest`.
2. Replace base vendor and ColorOS-minimal ODM with HOS4 vendor/ODM.
3. Keep the current HOS4 kernel/dtb/init + ColorOS fstab boot image; rebuild it only if the fstab or boot header needs adjustment.
4. Keep HOS4 dtbo.
5. Rebuild the super image at 9,126,805,504 B and validate every ext4 image with `e2fsck -fn`.
6. Keep unsigned vbmeta flags=3 and permissive SELinux for the first test.
7. Package the result as a recovery ZIP; do not use fastboot.

## Risks and unknowns

- HOS4 vendor VINTF manifest and target-level are not yet inspected.
- HOS4 vendor/ODM may depend on firmware versions newer than the base firmware currently assumed.
- HOS4 vendor may include kernel modules or firmware that the HOS4 kernel expects.
- The HOS4 vendor may contain HyperOS-specific services, while the ColorOS system expects OPPO services; boot may succeed while hardware or framework services fail.
- The current test boot's result is still unknown because the device was not visible on USB after reboot.
- Disk space is tight: root is about 94% used and `/tmp` about 80% used. Do not create extra raw images without freeing space.

## Evidence

- `PROJECT.md` — current goal, constraints, flashed state, port architecture.
- `roms/coloros/README.md` and `roms/coloros/manifest.yaml` — current build sources and patches.
- `/tmp/opencode/hos4-boot.img`, `/tmp/opencode/hos4-dtbo.img` — extracted HOS4 boot/dtbo references.
- `/tmp/opencode/test-boot.img` — current HOS4-kernel + ColorOS-fstab test boot.
- `/run/media/starlight/TINY11 2311/Hyper os 4/HOS4.0.0.9_CN_Sweet_A17-v1(HotFix).zip` — HOS4 reference package.
- Current ColorOS super: sparse `6459984fababb65f4a7edcfd34183b6658b32d516df7455bacb7a04e95ee4b75`; raw `d34487d95e44703972ab9b7410ed05e14b4d17fb73a2aaf85eef36a804b6c78e`.

## Recommended next step

Build Candidate B only after extracting and checking HOS4 vendor/ODM and their VINTF metadata. The first test should change the vendor/ODM layer, not the ColorOS system.
