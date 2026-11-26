# Archive deep scan (general subagents) — 2026-11-26

Method: 3 `general` subagents, read-only, streaming `unzip -l/-t/-p | sha256sum`. No extraction to disk, no device/adb access, no deletions except the empty PNG noted below.

## Results summary

| Archive | Size | CRC test | Entries | Verdict |
|---|---|---|---|---|
| `Downloads/ColorOS17-sweet-v176-20261124.zip` (full OTA) | 8,465,650,030 B (7.9 GiB) | **PASS** | 22 | Clean, no duplicates |
| `roms/coloros/build/final/ColorOS-17-Starlight-V8.zip` | 5,746,310,804 B (5.4 GiB) | **PASS** | 10 | Clean; all `SHA256SUMS` verify |
| `roms/coloros/base/108a920669ac416ea67ea492150575d9.zip` | 10,550,794,396 B (9.82 GiB) | **PASS** | 5 | Clean; signed by SignApk |
| `Downloads/fw_sweet_miui_...V14.0.8.0..._13.0.zip` | 88,667,412 B | **PASS** | 27 | Clean; 18 firmware images hashed |
| `Downloads/fw_sweetin_miui_...V14_0_1_0...13.zip` | 88,633,125 B | **PASS** | 27 | Clean; 18 firmware images hashed |

Whole-archive hashes:
- Full OTA: `b76e595cbf5b59b9bd9602db2e485fa49254917ef2b2a85bd60a6655f18aa44d`
- V8 release: `SHA256SUMS` itself `2d0cab2a0abbb817b029c618d46bc9674c9c63c8a0e3ab4a3afd837e58c45e20`; all 6 image hashes inside verified byte-for-byte.
- Base OTA: `c545aa84fd082804178884342c453cde435f979a2ddb284819649e80d43d8ace`; `payload.bin` `6be0248b6f0075aaeaed18c9b0af65a89102216074d1e8db2c7e10075a88a86b`
- fw_sweet: `4d96b7aa9562df9506776979a2d107a2ba36176cdeb4297580956a8fe8b8efe0`
- fw_sweetin: `96375630a35aa09e983b8b403cf34f7399f647bbf1018b203fbc14f0fd5762b0`

## Full OTA zip detail
Block OTA (`ota-type=BLOCK`, `CPH2573_11.H.83_3830_202611242000`), all entries Stored (0% compression), no duplicates/CRC issues. Partitions: system 807M, system_ext 936M, product 148M, my_product 2.45G, my_stock 3.36G, vendor 577M, boot 134M, dtbo 33M, vbmeta×3, plus smaller my_* / odm. Streamed hashes:
- `boot.img` `3d75aa572f08f95be8cedf4b124665a529c06cf9736af770748329d7c50477b5`
- `firmware-update/dtbo.img` `a71f23deadc497c6acaece3c26a78e2764938af13a91819765ebc6a51b5ca261`
- `vbmeta.img` `6e097ae1a356397c22d319448b069be86aaf80698d2305a838f3968f7d9db945`
- `vbmeta_system.img` `edf944230e8ee45bcd084fe633be127ba3dd01f51fb72c0a05f8c4591b03a90b`
- `vbmeta_vendor.img` `fa43239bcee7b97ca62f007cc68487560a39e19f74f3dde7486db3f98df8e471`
- `update-binary` `d4d533211f831d1f77cdc6b147829640c3a9bfe122bcd4a8daf65d4f3d378fc3`
- `updater-script` `dce523861a38bb7b5026447800addf5d6f608272b7126e3ad59887f741c0108b`
- `metadata` `b186df49aa8b7704a731884ed1b0525c8aa49048b1b5bf6b6f3082d8ea64c286`
- `dynamic_partitions_op_list` `bc226b3f426fd7eca0653fa3a4d8cff37ebcc26aaa768076f531148b70745ccb`

`cos_attest.xml`, `cos-keybox.jar`, `plat_sepolicy.cil`, `plat_file_contexts`, `plat_property_contexts`, `build.prop`, `oplus_hal_stubs`, `libcppcose_rkp.so`, `vendor_sepolicy.cil` are **inside** `system.img`/`vendor.img`/`product.img`, not standalone ZIP entries. Only a cosmetic binary ZIP comment (~20 B) was noted.

## V8 release detail
Entries: `images/boot.img` 134M, `images/dtbo.img` 33M, `images/vbmeta*.img` 131K each, `images/super.img.zst` 5.10G, `images/cust.img.zst` 475M, plus `SHA256SUMS`, `update-binary`, `bin/android/zstd`, `META-INF/com/bomb/busybox`. No V9, temp, `.bak`, `.old`, draft or WIP entries. Anomaly worth noting: nonstandard `META-INF/com/bomb/busybox` path (likely intentional build quirk). Mixed entry timestamps are consistent with staged build.

## Base + firmware detail
- Base is an AB OTA payload (`payload.bin` with all partitions inside; `android_version=17`, `oplus_rom_version=V17.0.0`, target `PMA120_11.C.20_1200_202610051631`, patch `2026-09-01`). No loose tz/hyp/modem images; a payload dumper would be needed to enumerate them.
- Both MIUI firmware zips contain 18 firmware images each (tz.mbn, hyp.mbn, NON-HLOS.bin, km41.mbn, devcfg, cmnlib, BTFM, imagefv, xbl, uefi_sec, dspso, qupv3fw, aop, abl, storsec). **sweet and sweetin firmware have different hashes/builds — do not interchange.** Base is Android 17 while these firmware zips are MIUI 13 — verify before mixing.

## V9 / keep-items / cleanup
- No v9-named entries inside any scanned ZIP; no v9 files in the project tree or Downloads.
- V9 remnants exist only **inside backup tarballs on the Windows Data Storage drive**: `SEP.tar`, `DNA_V2_FINAL.tar.zst`, `v2-prepack/rest.tar.zst` (contain `*-V9-ndk.so` libraries), and `ports/v2_work-nopack.tar.zst` (contains `v9-cts-systemui-backup/`). Left untouched — user data, needs explicit approval to modify.
- Keep-items confirmed: base zip, V8 zip, V10 boot backup (`boot.img`, `dtbo.img`, `vbmeta*.img`), both firmware zips, 4.0G MIUI SWEETGlobal zip on Data Storage.
- Removed one useless 0-byte file: `roms/coloros/logs/v10-cutout-move-down4-more.png`.
- Data Storage and Windows SSD remain ~100% full (1.3G / 2.6G free).
