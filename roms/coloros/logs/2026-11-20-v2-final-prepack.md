# V2 final pre-pack fixes (2026-11-20)

No `system.img`, `super.img`, `cust.img`, or final ZIP was packed. No flash/reboot/wipe.

## Done in this pass
1. **CTS / GoogleVelvet_CTS restored** from `_removed` to
   `system/my_product/priv-app/GoogleVelvet_CTS/` (APK sha `81b0c2d0…172d5`, oat/vdex kept).
   Added 5 fs_config + 3 file_contexts entries. `starlight-cts.sh` now also sets
   `secure contextual_search_package=com.google.android.googlequicksearchbox`.
   Feature XML `my_product/etc/permissions/feature_contextualsearch.xml` was already present.
2. **boot.img built** (staged, not flashed):
   - kernel `Image.gz` from Reforge KSU-OEM 10112026 (`4.14.357-reforge-gc216b1fe2466`,
     EROFS + KSU present)
   - ramdisk from MIUI Global `boot.img`, fstab patched: system/system_ext/product/odm
     `erofs`, vendor `ext4`, AVB option tokens removed, `mi_ext` + overlay lines removed
   - dtbo from kernel zip; cmdline from firmware + `androidboot.fstab_suffix=default`
   - sha256 `479570dc…78b245`; staged at `_glue_system/boot/boot.img` (0644).
3. **vbmeta images generated** with `avbtool make_vbmeta_image --flags 3`:
   `vbmeta.img` and `vbmeta_system.img` (both sha `53ea4aee…873f3`), staged.
4. **Vendor glue completed**: 8 V8 `fixvideos` media_codecs XMLs staged; perf
   fs_config/contexts corrected; duplicate vendor AOD rc/sh removed. `_glue_vendor` now 25 files.
5. **cust tree staged** from V8 `cust.img.zst` (16 apps + Via + InstallerX), 805 MB at
   `_glue_system/cust/` — ready for `cust.img` build in V2-09.

## Recalculated size (after Velvet)
| Item | Value |
|---|---:|
| Active tree (system+system_ext+product+odm) | **9.383 GB** |
| Estimated packed super (V8 ratios) | **~6.75 GB** |
| super raw | 9.126 GB |
| Slack | **~2.38 GB** |
| Staged cust tree | 805 MB / 1024 MB |

## Still open (not fixable here without your decision/tool)
| Item | Why |
|---|---|
| Torch SystemUI | donor APK is OPlus-platform-signed; V8 patched APK uses a different key. Dex-only assembly needs a matched toolchain; not shipped as a broken APK. |
| About glass banner | needs platform-signed Settings repack; no platform private key. |
| CIL compile-test | `secilc` unavailable on host. |
| Native COS17 Messages 17.62.50 | XDA 403; Google Messages fallback kept. |
| Live lyrics | deferred by you; test live first. |
| IMS/Wi-Fi/BT/camera/CTS runtime | first boot verification only. |

## Status
All safe mods, props, permissions, configs, fixes, vendor glue, boot/vbmeta staging and cust
tree are done. **Ready for V2-09 repack** on your signal.
