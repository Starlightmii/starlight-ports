# TASK-004 — Props and identity (device dd89fda1, tree /data/DNA/DNA_V2_FINAL)

## State
task: TASK-004
status: done
last_verified: 2026-11-01 19:05 IST — all target keys present in their files; forbidden scan over every build.prop in the tree = 0 hits; 5 partitions converted RO→dir; tree du 10,238,442 KB raw; no reboot (uptime 16:55+); 4 erofs mounts left by design.
next_step: TASK-007 rebuild/pack images from the now-writable dirs; then TASK-024 (screenhole/cutout coords, `ro.oplus.display.screenhole.positon` still 1440-space). Optionally record this in roms/coloros/manifest.yaml (not edited here).

## Partitions converted RO erofs → writable dir (5)
| partition | method | files (find | wc -l) | label spot-check |
|---|---|---|---|
| system | cp -a --preserve=cam → umount → mv | 4503→4503 | bin/init init_exec; build.prop system_file (mode 600) |
| system_ext | same | 3999→3999 | Settings.apk system_file |
| product | same | 307→307 | build.prop system_file |
| my_manifest | same | 22→22 | build.prop vendor_file |
| my_region | same | 1815→1815 | build.prop system_file |

Left RO (no target/forbidden keys inside): my_engineering, my_carrier, my_bigball, my_heytap.
Donor images untouched (sizes/mtimes 2026-10-31 unchanged). Original build.props kept as `*.task004.bak` next to each file; pristine host copies in agents/results/TASK-004/before/ (after/ has the new files). Original About video kept as ColorOS1506.mp4.task004.bak.

## build.prop inventory (76 total; only these carried identity/forbidden keys)
Edited: odm/etc, vendor, my_product, my_manifest, my_region, system/system, system_ext/etc, product/etc.
Not edited (verified no identity/forbidden keys): my_stock, my_engineering, my_carrier, my_bigball, my_heytap, system/system_dlkm/etc, my_product/cust/{APC,JP}, my_region/global*, my_product/properties/* (74 per-country carrier overrides).

## Identity — before → after
| key | before | after | file(s) |
|---|---|---|---|
| ro.product.device | OP61BDL1 (my_manifest) / ossi (system) | sweetin | my_manifest, odm, system |
| ro.product.brand | (absent generic) / oplus | Redmi | my_manifest, odm |
| ro.product.manufacturer | OPPO / oplus | Xiaomi | my_manifest, odm, vendor |
| ro.product.name | PMA120 / ossi | sweetin | my_manifest, odm, system, system_ext, product |
| ro.product.model | PMA120 / ossi | M2101K6I | my_manifest, odm, system, system_ext, product |
| ro.product.marketname | absent | Redmi Note 10 Pro Max | my_manifest, odm, vendor, system, product |
| ro.product.vendor.{brand,device,manufacturer,model,name,marketname} | OPPO/OP61BDL1/PMA120 + sweet/sweet_eea | Redmi/sweetin/Xiaomi/M2101K6I/sweetin/Redmi Note 10 Pro Max | vendor + my_manifest |
| ro.product.odm.{brand,device,manufacturer,model,name,marketname} | redmi/sweetin/Redmi/... (manufacturer wrong) overridden by OPPO in my_manifest | Redmi/sweetin/Xiaomi/M2101K6I/sweetin/Redmi Note 10 Pro Max | odm + my_manifest |
| ro.product.system.* / system_ext.* / product.* | oplus/ossi | Redmi/sweetin/Xiaomi/M2101K6I | system, system_ext, product |
| ro.build.display.id | PMA120_17.0.0.106(CN01) / CP2A.260605.016 release-keys | CP2A.260605.016 Starlight test | my_manifest, system, product, odm |
| ro.build.display.id.show | PMA120_17.0.0.106(CN01) | PMA120_17.0.0.106(CN01) Starlight test | my_manifest, odm |
| ro.product.first_api_level | 36 | 30 | my_manifest, odm (vendor already 30) |
| ro.zygote | zygote64_32 | zygote64_32 (already patched 2026-10-31) | odm |
| ro.product.cpu.abilist / abilist32 / abilist64 | generic keys absent (only ro.system/ro.vendor scoped) | arm64-v8a,armeabi-v7a,armeabi / armeabi-v7a,armeabi / arm64-v8a | system, odm, my_manifest |
| ro.sf.lcd_density | 480 (vendor) + 640 (my_product) | 440 | vendor, my_product |
| ro.oplus.resolution.low / .high | 1080,2376 / 1440,3168 | 1080,2400 / key removed | my_product |
| ro.oplus.density.fhd_default | 480 | 440 | my_product |
| ro.density.screenzoom.fdh / qdh | .../380,420,480,510,540 / 500..720 | 380,420,440,480,510,540 / removed | my_product |
| ro.build.fingerprint / ro.odm.build.fingerprint / ro.vendor.build.fingerprint / ro.bootimage.build.fingerprint | OPPO/PMA120/OP61BDL1:17/... | Redmi/sweetin/sweetin:17/CP2A.260605.016/Starlight-test:user/release-keys | my_manifest |
| ro.system_ext.build.fingerprint | oplus/ossi/ossi:17/... | Redmi/sweetin/sweetin:17/... | system_ext |

## Region / memory
| key | before | after | file |
|---|---|---|---|
| persist.sys.timezone | Asia/Shanghai | Asia/Kolkata | my_product, my_region |
| persist.sys.oplus.region | CN | IN | my_product, my_region |
| ro.vendor.oplus.version | cn | export | my_product |
| ro.oplus.pipeline.region | CN | IN | my_region, my_manifest |
| ro.vendor.oplus.regionmark | CN | IN | my_region, my_manifest |
| ro.oplus.image.my_region.type | CN_all | IN_all | my_region, my_manifest |
| ro.oplus.ltw.domestic | true | false | my_region |
| ro.vendor.oplus.radio.cn_* | CN flags | removed | my_region |
| ro.product.locale | zh-CN / en-US | en-IN | my_product, product |
| ro.oplus.memory.size | absent | 6 | odm |
| persist.sys.oplus.lmkd_super_critical_threshold_6g / (default) | absent | 700 / 700 | odm (donor linear profile 8g=800,12g=1000,16g=1200; 6g=700) |
| persist.sys.oplus.wmark_extra_free_kbytes_6g / (default) | absent | 36864 / 36864 | odm (donor uses 36864 for every RAM size) |
8g/12g/16g oem LMK props left intact; ro.lmk.low=1001 / medium=900 etc. unchanged.

## Forbidden — removed (all files)
- NFC: `ro.nfc.port` (system), `persist.nfc.smartcard.recorder.enable` (my_product), nfc tokens in satellite radio lists (my_product)
- UWB: `ro.hardware.uwb_uci=SR100` (system_ext)
- alert slider: `ro.oplus.key.actionbutton=1` (my_product)
- ADFR/VRR: `persist.oplus.display.vrr`, `.vrr.adfr`, `persist.oplus.display.ogfr.exclusive=144` (my_product)
- Dolby Vision: `ro.vendor.oplus.dolby_vision_dpu` (odm); Dolby *audio* DAX props kept (sweet hardware supports Atmos)
- 5G/NR: `ro.oplus.radio.vonr_status`, `dual_nr_enabled`, `hide_nr_switch`, `dual_nr_toggle_enabled`, `sub_slot_support_sa`, `ro.oplus.radio.auto_nr_mode(_sub)` (my_product/my_region); `ro.telephony.default_network` 26,26 → 9,9 (my_product; vendor already 9,9)
- high-res/QHD: `ro.oplus.resolution.high`, `ro.oplus.density.qhd_default`, `ro.density.screenzoom.qdh`
- satellite (donor-only hardware): all `*satellite*` and bd_chip_type props (my_product/my_region)

Verification scan over every `build.prop` in the tree: nfc=0, uwb=0, adfr=0, vrr=0, dolby_vision=0, high_res=0, highres=0, resolution.high=0, dual_nr=0, vonr=0, nr_mode=0, newradio=0, alert_slider=0, qhd=0. Only "5g" string is the Softbank carrier CID in my_region/global (carrier detection list, not a 5G capability prop). Other 20 non-build.prop `*.prop` files: zero forbidden hits.

## Banner
- Generator `roms/coloros/fixes/ims-radio-hidl/banner/make-banner.py` runs deterministically on host → 864x576 PNG, 184024 B, md5 31b14edcb8707bb43dae1b1a9c41615b, identical to existing `module/banner.png` (that file is the KernelSU module banner, not a ROM asset).
- Investigation: the ROM About page (`system_ext/priv-app/Settings`, activity MyDeviceInfoActivity) consumes compiled drawables (`about_device_top_video_last_frame*`, `brand_logo`) + `/my_product/decouping_wallpaper/common/wallpaper_group/00_ColorOS15/ColorOS1506.mp4`. No build/tree file references a `banner.png`; `find` for *banner* in the tree = none.
- Action taken (safe, data-file only): replaced the About MP4 with the previously user-accepted Starlight banner video `roms/coloros/fixes/starlight-about-branding/assets/ColorOS1506.mp4` (1080x1080 h264 30fps 55s, 13,245,870 B, md5 5fbe054c7f4fb6005f2bad9fd1f21f18). Original 3,650,928 B md5 5b021706b5510682b591ec5cf0d41512 kept as `.task004.bak`; revert = `cat <file>.task004.bak > <file>`.
- banner.png itself was NOT copied into the image because nothing consumes it (placing a PNG where Settings expects an MP4 would break the About card). PNG remains available at the repo generator path.

## Log
- 18:42 pulled 13 main build.props to /tmp (now archived in before/)
- 18:43 diffs: odm/vendor already partially patched on 2026-10-31 (NFC gone, zygote, 9,9)
- 18:45 LMK evidence: donor 8g/12g/16g only; live 6GB device ro.oplus.memory.size=6
- 18:48 live device dropped off adb during 207MB exec-out cat → adb reconnect OK, NO reboot (uptime 16:55, mounts intact)
- 18:57 patched odm/vendor/my_product in place (cat > file preserves inode/label)
- 18:59 converted + patched my_manifest (22 files) and my_region (1815)
- 19:00 converted + patched system (4503), system_ext (3999), product (307)
- 19:02 replaced About MP4 with Starlight video (md5 verified)
- 19:03 regenerated banner.png, deterministic md5 match
- 19:05 final scan: 0 forbidden hits in every build.prop; identity consistent in odm/my_manifest/vendor/system/system_ext/product
- du -sk /data/DNA/DNA_V2_FINAL = 10,238,442 KB (was 9,002,411 after TASK-003; +1,236,031 KB from materialising 3 compressed partitions)

## Notes / risks for later tasks
- `ro.oplus.display.screenhole.positon=679,40:762,123` (1440-space) and `ro.oplus.lcd.display.screen.underlightsensor.region` were left untouched — TASK-024 owns cutout/display overlay.
- TASK-002 pack images at /data/DNA/v2_work/pack are stale; rebuild in TASK-007.
- On-device `*.task004.bak` files exist for every edited build.prop + the original About video (3.65 MB). Either exclude `*.bak` at pack time or delete them after TASK-007 verifies. Pristine host copies are in `agents/results/TASK-004/before/`.
- Device was NOT rebooted; nothing runtime-verified (props take effect on next boot only).
- SELinux permissive on the host device during work; label preservation verified by spot checks (init_exec, vendor_file, system_file) and xattr test.
