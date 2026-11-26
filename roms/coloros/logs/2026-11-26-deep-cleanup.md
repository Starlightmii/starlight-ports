# Deep cleanup — 2026-11-26

Performed while the device was being sideloaded (no device operations).

## Kept (explicit user keep-list)

| Path | Size | Reason |
|---|---|---|
| `roms/coloros/base/108a920669ac416ea67ea492150575d9.zip` | 9.9 G | Untouched OPLUS/OPPO base ROM + firmware |
| `roms/coloros/build/final/ColorOS-17-Starlight-V8.zip` | 5.4 G | Current V8 release |
| `roms/coloros/build/v10-boot-backup/` | 162 M | V10 boot/dtbo/vbmeta backup (moved out of `.tmp-work`) |
| `roms/coloros/fixes/` (all fixes) | ~761 M | ROM-specific fixes |
| `roms/coloros/logs/` + `assets/` + `diffs/` | ~39 M | All reports, screenshots, OTA-vs-V10 diffs |
| `release/`, `out/`, `docs/`, `tools/`, `agents/`, `sweet-rom-porting/`, `.opencode/` | ~230 M | Release kit, kernel outputs, docs, tooling, agent state |
| `/home/starlight/Downloads/*.zip` | — | OTA zips, firmware zips, kernel/module zips (left untouched) |

## Preserved from `/tmp/opencode` into the repo before deletion

| Destination | Contents |
|---|---|
| `roms/coloros/fixes/cos-keybox-loader/` | Zygisk keybox hook source + built module + flashable zip |
| `roms/coloros/fixes/v10-oplus-hal-integrity/` | OPLUS HAL/keybox module source |
| `roms/coloros/fixes/cos17-ota-integrity/` | COS17 OTA integrity module source + `system/` files |
| `roms/coloros/logs/assets/integrity-scripts/` | `patch_sepolicy.sh`, `set_ota_identity.sh`, `susfs_setup.sh`, `bind_kb.sh`, `pif-props.sh`, `v10_update-binary.sh` |
| `roms/coloros/logs/assets/cos-keybox-decompiled/` | jadx output of `cos-keybox.jar` |
| `roms/coloros/logs/assets/keyboxes/` | da993 / OTA / live keybox XML copies |

## Deleted

| Path | Size | Reason |
|---|---|---|
| `build-v2/` (incl. `ColorOS17-Starlight-V2-sweetin-recovery.zip`, `images/`) | 6.8 G | Superseded V2 build artifacts; V8 and the OTA/base zip are retained |
| `.tmp-work/` | 161 M | Temp work dir; only useful item (V10 boot backup) was relocated |
| `/tmp/opencode/` | ~6.8 G tmpfs | All temp extracts (OTA tree, NDK, deltas, screenshots, dumps); unique artifacts copied to repo first |

## Result

- Root filesystem free space: **2.3 G -> 9.0 G**
- `/tmp` free space: **4.9 G -> 12 G**
- Project tree now contains only releases, base/firmware reference, fixes, logs, docs and tooling.

## V9 removal (follow-up)
- Deleted all 11 `v9`-named log files under `roms/coloros/logs/` (V9 prep/build/final-pack/boot-firmware/CTS/selinux/camera/baked-integrity/deep-audit/banner reports).
- No V9 ROM zips, build dirs, or active-doc references existed in the project or Downloads.
- Verified: `du -ah | grep -i v9` returns nothing; 176 log reports remain.
