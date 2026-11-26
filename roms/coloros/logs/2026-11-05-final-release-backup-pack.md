# 2026-11-05 — Final release packaging + backup (ColorOS 17 Starlight V8, sweetin)

Device: dd89fda1, main OS, adb root uid=0 (no su), USB flaky (two reconnects handled).
No reboot, no flash, no gsi_tool, no /data wipe. Uptime unchanged across the task.

## 1. Deep scan summary

Device `/data` at start: 107 GiB total, 1.1 GiB free (99%).
`/data/DNA` unique ~52.8 GiB:

| Tree | Size | Disposition |
|---|---|---|
| DNA_V2_FINAL | 10 G | backed up, deleted from device |
| DNA_V3_MERGED | 6.3 G tree + 6.2 G images | tree backed up + deleted; images kept (not backed up) |
| DNA_V7_MERGED | 7.2 G | kept (cust is release source; images superseded by V8) |
| DNA_V8_MERGED | 16 G | kept (release + DSU) |
| DNA_CUST_BUILD | 1.5 G | backed up, deleted |
| DNA_DNA_PORT_ROM | 11 G | corrupt extracted donor tree — kept (hard rule: donor tree, ask) |
| v2_work | 638 M | backed up (minus `pack/`), deleted; `pack/` kept |
| DNA_V2_FINAL_build / STARLIGHT_V2 / V4 | 172 M | backed up, deleted |

Donor EROFS images (`/data/media/0/DNA/DNA_DNA_PORT_ROM`, 12 G) — authoritative, untouched.
Protected media ZIPs (`ColorOS-17-Sweet-V1.zip` 4.56 G, V2 DSU 4.54 G) — untouched.

PC Data Storage at start: 266 G, 1.3 G free (100%). `opencode-v8super` 25 G,
`StarlightPorts-backup` 26 G, personal folders untouched.

## 2. Verified release images (before packaging)

| file | sha256 | decompressed sha256 |
|---|---|---|
| super.img.zst (5,100,022,629 B) | 3fffad3d7d63842006ad9402b88a492900e863563e7ec23d37581965e50828ce | 79775c427460428b43c54733da6612dfbf79caa2036667c053dfd6d77a197124 (super.img) |
| cust.img.zst (475,387,947 B) | 521afa304ef414d580ae51b94d7046bcf1da633b03adf10228f4d7523e8aa5b1 | 13f9484f884cca6b0b5c2a72679ac4024c0a9d54de995fc5741d17049147a974 (cust.img) |
| boot.img (134,217,728 B) | 6f8d04deea1f496d03a026096e0c13ad5f2633484f8ca29cd4ed0b78e8c961d4 | — (matches V8 DSU boot expectation) |
| dtbo.img (33,554,432 B) | c3138d83d3e70795661a891991c1d2583d0e24a47e1b9d8a788f8f52f99032ff | — |
| vbmeta.img (131,072 B) | 5ff588159c75d0be87ee21328e515eb31bbdaca1770c3b82832174ad735b93f7 | — |
| vbmeta_system.img (131,072 B) | a8f2844ba7e48b7f31974b65f3fadc15ef03fbde5c79e29dbd2ff7bfe6372526 | — |

V8 raw partitions (device and PC identical):
system `5906fc0c…4c81ec1`, system_ext `002bc268…4ef0de`, product `4bb23eab…e08eee`,
vendor `b502adc2…d6b85a`, odm `b7f10f32…4f1a6`.

`boot/dtbo/vbmeta/vbmeta_system` were dumped read-only from the live block devices.

## 3. PC space freed (redundant staging only)

Deleted from `opencode-v8super/` (raw `.img` and `super.img` retained):

| file | bytes |
|---|---|
| system.img.zst | 3,609,673,870 |
| system_ext.img.zst | 662,432,847 |
| product.img.zst | 135,124,122 |
| vendor.img.zst | 689,833,428 |
| odm.img.zst | 2,930,728 |
| verify/super.img.zst (duplicate) | 5,100,022,629 |
| verify/cust_decomp.img (derived) | 834,826,240 |
| **total** | **11,034,843,864 (10.28 GiB)** |

No personal file, no SEP tree, no SEP.tar, no donor tree was deleted.

## 4. Backups written to PC

`/run/media/starlight/Data Storage/StarlightPorts-backup/ports/`

| archive | bytes | uncompressed | sha256 |
|---|---|---|---|
| DNA_V2_FINAL.tar.zst | 5,278,812,125 | 10.71 GB | 64da18102be89fbb1bac6fa41548ad8562ee4c547f30a9260bc03bf8f0c5082b |
| DNA_CUST_BUILD.tar.zst | 1,027,646,661 | 1.84 GB | 76a129b5690afb16e56701bd377447125ce638d5d646d95efa3d637ac2a4bda7 |
| DNA_V3_MERGED-system.tar.zst | 3,716,472,290 | 7.03 GB | e713d0163c38831ca7adb9f4a1d7766cb98647e9d8858ea38b96d3d17159b3ea |
| v2_work-nopack.tar.zst | 343,377,522 | 327 MiB | 91a142e437dc7e209a026a23cd7ce50932763386492f11499f8bb9ec8315f6c9 |
| configs-logs-small.tar.zst | 53,482,547 | 51 MiB | 1a728796cf1c81e2da21f296a9e2cb0093e73cf9ef5e8bc3d6c9bc7d4877d3a6 |

`SHA256SUMS.backup` lists all five. Verification: all five `zstd -t` OK; member counts
(V3 system 11,639; v2_work 934, no `pack/` entries); spot-checked file hashes
(V2 `config/system_fs_config`, CUST `manifests/ARCore.xml`, V3
`my_product/etc/extension/com.oplus.oplus-feature.xml`) match the live tree.

Already on PC before this task: V8 raw partitions + `super.img` + `super.img.zst`
(`opencode-v8super/`), and the V8 verification copies.

## 5. Device cleanup (only after backup + verification)

Deleted from device:
- `DNA_V8_MERGED/images/compressed/{system,system_ext,product,vendor,odm}.img.zst` — 5,099,994,995 B (super.img.zst kept)
- `DNA_V2_FINAL` — after 10.71 GB tar backup
- `DNA_CUST_BUILD` — after 1.84 GB tar backup
- `DNA_V3_MERGED/system` — after 7.03 GB tar backup
- `DNA_V2_FINAL_build`, `STARLIGHT_V2`, `DNA_V4_MERGED` — backed up
- everything in `v2_work/` except `pack/` — backed up

Kept on device (backed-up items or release):
- `DNA_V8_MERGED/` — 5 raw partitions + `super.img` (9,126,805,504, sha 79775c42…) + `compressed/super.img.zst` (sha 3fffad3d…)
- `DNA_V7_MERGED/` — `cust.img` (sha 13f9484f…) + `cust.img.zst` (sha 521afa30…), raw partitions, logs
- `v2_work/pack/` — `dsu-v8` (hardlinks to V8 images), `dsu-v7`, `dsu`
- `DNA_V3_MERGED/` — images + config + logs (tree removed after backup)
- `DNA_DNA_PORT_ROM/` — corrupt extracted donor tree (kept; see deviations)
- `/data/media/0/DNA/DNA_DNA_PORT_ROM/` — authoritative donor EROFS images (untouched)

Final device free: **4.3 GiB** (from 1.1 GiB at start), with the raw `super.img` restored.

## 6. Final recovery ZIP

Path: `/sdcard/ColorOS-17-Starlight-V8.zip`
Size: **5,746,312,130 B**
sha256: **e7529ced36b59bea25ef0ba80a295d5c4c9c20a328ce8e4a44358b1e0b67392a**

| entry | bytes | sha256 |
|---|---|---|
| META-INF/com/google/android/update-binary | 1,212 | custom (no-wipe) |
| META-INF/com/bomb/busybox | 1,474,120 | 7cb6805ff2eaf6ef45d8f50a3b46d07a430be0172f10c72e91c4a37fc5178b3e |
| bin/android/zstd | 1,390,080 | b2b5618b51c0a9c5913b7d67a6fd2f50edc57293d8eb6a6c270cf994f9601720 |
| images/super.img.zst | 5,100,022,629 | 3fffad3d7d63842006ad9402b88a492900e863563e7ec23d37581965e50828ce |
| images/cust.img.zst | 475,387,947 | 521afa304ef414d580ae51b94d7046bcf1da633b03adf10228f4d7523e8aa5b1 |
| images/boot.img | 134,217,728 | 6f8d04deea1f496d03a026096e0c13ad5f2633484f8ca29cd4ed0b78e8c961d4 |
| images/dtbo.img | 33,554,432 | c3138d83d3e70795661a891991c1d2583d0e24a47e1b9d8a788f8f52f99032ff |
| images/vbmeta.img | 131,072 | 5ff588159c75d0be87ee21328e515eb31bbdaca1770c3b82832174ad735b93f7 |
| images/vbmeta_system.img | 131,072 | a8f2844ba7e48b7f31974b65f3fadc15ef03fbde5c79e29dbd2ff7bfe6372526 |
| SHA256SUMS | 512 | (lists the six images) |

Installer: adapted from the other dev's V1 ZIP format (update-binary + busybox + bundled
zstd, no updater-script), but **no wipe**: writes boot → dtbo → vbmeta → vbmeta_system →
cust (zstd) → super (zstd) to `/dev/block/by-name/*` (falls back to `bootdevice/by-name`).
No `/cust` or dalvik wipe. `sh -n` passes.

## 7. Verification results

- `unzip -t` on PC and on device → **No errors detected** (all entries OK).
- ZIP sha256 identical on PC and device: `e7529ced…b67392a`.
- Stored hashes read back from inside the ZIP match `SHA256SUMS` for all six images.
- End-to-end decompression from inside the ZIP:
  - `unzip -p … super.img.zst | zstd -dc | sha256sum` → `79775c42…197124` ✅
  - `unzip -p … cust.img.zst | zstd -dc | sha256sum` → `13f9484f…47a974` ✅
- Device `super.img` restored and re-hashed → `79775c42…197124`.
- V8 raw partitions re-hashed on device → all match the build log.
- All five backup archives `zstd -t` OK; spot checks match.
- No reboot (uptime continuous), no flash, no gsi_tool, no `/data` wipe.

## 8. Deviations / retained items (safety)

Full literal backup of every tree was **not possible**: device unique port data is ~52.8 GiB
and PC Data Storage had 1.3 GiB free. Even after the 10.28 GiB safe cleanup, only ~12 GiB
was available; the final ZIP needed 5.7 GiB too.

Not backed up, therefore **kept on device** (not deleted):
- `DNA_V3_MERGED/images/` — 6.2 G (V3 EROFS outputs; superseded by V8; tree/config/logs are backed up)
- `DNA_V7_MERGED/` — 7.2 G (V7 EROFS; superseded by V8 except cust, which is in the ZIP and backed up)
- `DNA_DNA_PORT_ROM/` — 11 G (corrupt extracted donor tree; authoritative EROFS donor images remain on `/data/media/0/DNA`)

The single verified release ZIP now lives on the device (`/sdcard`); the PC staging copy was
removed after the device copy verified, because the PC had no room to keep both it and the
backups.

To fully clean the device, the safe candidates are `SEP.tar` (9 G, duplicate of
`DNA_DNA_WORKING_COS_17_SEP`) and/or the forbidden SEP tree (9 G) — **not deleted without
explicit approval**, per the project hard rule. Deleting either would also allow V7/V3 images
to be backed up before removal.
