# V2 full recheck — sizes, vendor/kernel status, remaining work (2026-11-20)

No super, `system.img`, `cust.img`, or final ZIP was packed. No flash/reboot/wipe.

## 1. Recalculated sizes (after Tasks 1–3)

| Item | Bytes | GB |
|---|---:|---:|
| `system` (incl. merged `my_*`, Starlight camera, charging frames) | 7,224,895,621 | 7.225 |
| `system_ext` | 1,608,259,663 | 1.608 |
| `product` | 208,946,005 | 0.209 |
| `odm` | 6,436,365 | 0.006 |
| **Active tree total** | **9,048,537,654** | **9.049** |
| `_removed` | 8,002,465,338 | 8.002 |
| `_glue_system` (staged) | 352,248,869 | 0.352 |
| `_glue_vendor` (staged, now 25 files) | ~35,800,000 | 0.036 |

Applying V8's measured EROFS image/tree ratios:

| Partition | Tree | Ratio | Packed estimate |
|---|---:|---:|---:|
| system | 7.225 GB | 0.639 | 4.62 GB |
| system_ext | 1.608 GB | 0.493 | 0.79 GB |
| product | 0.209 GB | 0.99 | 0.21 GB |
| vendor (new fw + glue) | 1.496 GB | 0.61 | 0.91 GB |
| odm | 0.006 GB | ~0.8 | 0.005 GB |
| **packed total** | | | **~6.53 GB** |
| super raw | | | 9.126 GB |
| **slack** | | | **~2.59 GB** |

EROFS is mandatory (9.05 GB tree > 9.126 GB raw once overhead counted). `cust` is separate:
V8 content 827.6 MB + Via + InstallerX ≈ 836 MB of 1024 MB; V2 cust has **not been built**.

## 2. Vendor verification — DONE / staged, not assembled
- New vendor from MIUI Global V14.0.9.0: `vendor.img` ext4 1,496,313,856 B, sha `5d3e175c…50df`.
- Facts: `ro.vndk.version=30`, `plat_sepolicy_vers=30.0`, VINTF target-level 5,
  `ro.apex.updatable=true` with no `/vendor/apex`, first_api 30, `ro.sf.lcd_density=440`.
- `_glue_vendor` now contains 25 files: patched RIL `libril-qc-hal-qmi.so`, 14 Dolby/DMS
  files, VINTF compatibility matrix, `init.qcom.rc`, `mi_ric.rc`, perf script/rc,
  **8 fixvideos media_codecs XMLs** (newly staged), file_contexts/fs_config `.add` files.
- Fixed today: perf entries were accidentally put in `vendor_file_contexts.add`; moved to
  correct files with `/vendor/` prefixes. Removed duplicate vendor AOD rc/sh (system copy is
  authoritative).

## 3. Kernel verification — staged, boot.img NOT built
- Zip `reforge_KSU-OEM-stable-10112026-1208.zip` is an **AnyKernel3** package:
  `Image.gz`, `dtbo.img`, `dtb.img`, magiskboot, no boot.img/ramdisk.
- Kernel: `Linux version 4.14.357-reforge-gc216b1fe2466` (Nov 10 2026); EROFS symbols
  present; KSU symbols present.
- Vendor modules vermagic `4.14.190-perf-g7da93debc0ee` ≠ kernel vermagic — expected for
  Reforge (drivers built in; V8 used the same pattern successfully).
- Still to do: build a real `boot.img` = new kernel + firmware/MIUI ramdisk patched with
  ColorOS fstab (`my_*` mounts, `mi_ext` removed, no AVB flags), correct cmdline. Tools
  `unpack_bootimg`, `mkbootimg`, `magiskboot` available.

## 4. Remaining items (still open)
| Item | Status | Note |
|---|---|---|
| Boot.img build | **missing** | kernel + patched ramdisk, not built |
| vbmeta / vbmeta_system flags=3 | missing | `avbtool` available; plan in `selinux-enforcing/v2/avb-plan.txt` |
| CIL compile-test | missing | no `secilc` installed |
| CTS / GoogleVelvet_CTS 332 MB | in `_removed` | gap audit says restore for CTS; affordable with 2.59 GB slack |
| Torch SystemUI | blocked | platform-signing / dex-only toolchain issue |
| About glass banner | blocked | needs platform-signed Settings repack |
| Native COS17 Messages 17.62.50 | unavailable | Google Messages fallback kept |
| Live lyrics | deferred | user will test live first |
| cust.img | not built | V8 16-app list + Via + InstallerX |
| IMS/HIDL, Wi-Fi/BT, camera HAL, charging UI | unverified | first boot only |
| Release ZIP / manifest / checksums | V2-12 | not started |

## 5. Suggestions (safe, no packing)
1. Restore `GoogleVelvet_CTS` from `_removed` and its feature XML/setting — the user wanted
   CTS working and 332 MB is affordable. This is the highest-value missing item.
2. Build `boot.img` now (kernel + patched ramdisk) and `vbmeta*.img` flags=3 — both are
   partition images, not the flashable ZIP, so they can be prepared before your packing gate.
3. Build the cust tree from V8's 16-app list into a staging directory.
4. Decide: skip torch/banner in v1 (document as known issues) OR supply a platform key so
   they can be baked properly. Do not use the V8-signed APKs as-is.
5. Install `secilc` (or use AOSP prebuilt) to compile-test the staged CIL before packing.
6. First boot after packing: verify IMS/VoLTE/SMS, camera, cutout (expanded + collapsed island),
   charging UI, CTS, and `getenforce`.