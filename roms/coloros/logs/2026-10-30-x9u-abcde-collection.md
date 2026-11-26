# 2026-10-30 — X9U ColorOS 17 DSU: A–E data collection

- **Agent:** opencode
- **Device:** Redmi Note 10 Pro Max (sweet/sweetin)
- **DSU:** OPPO Find X9 Ultra ColorOS 17 (`PMA120` / `OP61BDL1`), Android 17 / SDK 37
- **Status:** A/B/C/D/E captured, plus focused DSU/mount and `my_*` addenda. Device
  was temporarily unreachable at the old IP and was found at
  `172.20.10.14:8022`.

Raw captures are in `/tmp/opencode/x9u_collect_2026-10-30b/`:
`A_identity_packages_oppo.txt`, `B_hal_hardware_perf.txt`,
`C_packages_activity_logs_init.txt`, `D_full_file_inventory.txt`,
`E_kernel_apex_firmware_dsu.txt`, `F_dsu_mounts.txt`,
`G_my_partitions.txt`, `summary.txt`, `REPORT.md`.

## Architecture

This is an OPPO system on a sweet vendor:

- `system` / `product` = `qti/qssi/qssi`
- `system_ext` = `oplus/ossi/ossi`
- `vendor` / `odm` / top-level = OPPO PMA120
- Vendor/HAL side is Xiaomi/sweet: `sm6150` / `SM7150`, Xiaomi sensors,
  `vendor.xiaomi.hardware.citsensorservice`, stale Xiaomi fingerprint extension

`/my_product`, `/my_stock`, and the other `my_*` directories are on the
6.9 GiB root filesystem (dm-6), not separate partitions. The build must merge
or fit them into `system`/`product`.

## Kernel / images

- Kernel: `4.14.357-Vortex-Hybrid-1.3-PORT` (not the base 4.14.190 kernel)
- `CONFIG_EROFS_FS=y` and `CONFIG_EROFS_FS_ZIP=y`; EROFS system/product images
  can be kept if this kernel is used
- `CONFIG_USER_NS` and `CONFIG_PID_NS` are not set; `CONFIG_ANDROID_BINDERFS=y`
- 39 system APEX, 3 system_ext APEX, 1 product APEX; no vendor/odm APEX
- `dumpsys apex` unavailable
- `gsi_tool status`: `running`, `installed`, `disabled`, slot `[0] dsu`

## Inventory

- `pm list packages`: 416 (417 dump entries)
- `com.oplus` 139, `com.coloros` 30, `com.google` 21, `com.qualcomm` 15,
  `com.nearme` 2, `com.android` 158
- OPPO files: 178 APKs, 3 jars, 225 libs
- `lshal --all`: 328 HIDL entries (295 hwbinder, 33 passthrough); no AIDL
- Service list: 386
- Camera: 9 devices; provider 2.4 legacy; HAL 3.5 legacy
- Display: 1080x2400, 480 dpi, 120/60 Hz, HDR types [2,3,4], cutout 84x160
- Sensors: 39 h/w, 40 running; sweet sensor stack
- NFC HIDL 1.0/1.1/1.2 and NXP NFC 1.0/1.1 time out

## Confirmed breakages

- Missing AIDL: `vendor.qti.gnss.ILocAidlGnss/default`,
  `vendor.oplus.hardware.cwb.ICwbService/default`,
  `vendor.qti.hardware.perf2.IPerf/default`,
  `vendor.oplus.hardware.transmessage.ITransmessge/default`
- OPPO Camera: `CameraAdapterUtils` missing 58x. The permission XML declares
  jars under `/product/framework/`, but they exist only under
  `/my_product/product_overlay/framework/`.
  - `com.oplus.camera.unit.sdk.jar` SHA-256
    `3873cc99d2bd8af0f14d8e1c4d5c5fcd750686ae39ef6df99e391baf2041933f`
  - `com.oplus.camera.unit.sdk.adapter.jar` SHA-256
    `5ddf19ea569cd414c762052a4919f4e0c20b62ab543258b2029fe5535879937d`
  - permission XML SHA-256
    `fcde0d8a1595591d6dc679d2c3681b550e9e4609e9a65ab45733bd52ea694072`
- AOD duplicates: `/oem/app/Aod/Aod.apk` (41.5 MB) wins over
  `/my_stock/app/Aod/Aod.apk` (39.6 MB)
- Display cutout is an 84x160 rectangle, not sweet's punch-hole
- DSU `/data`: 1.9 GiB, ~0.6 MiB (604 KiB) free; dmesg logs
  `charge_logger: Write error: No space left on device`
- `mi_ric_run` restarted after the earlier `ctl.stop`; it was stopped again
  during this collection. The mitigation is runtime-only.
- SELinux permissive; dmesg still shows many `avc: denied ... permissive=1`

## IMS module state

KSU reports v1.4, versionCode 5, `enabled=true`, `mount=false`, `update=true`.
Log shows the v1.3 multi-zygote bind failure at 19:52, then v1.4 selecting
zygote 975 and binding successfully at 20:05. Both SIMs remain IMS-registered;
reboot persistence and `update=true` promotion are untested.

## Remaining

- Host-side DSU image metadata (`/data/gsi/dsu` from normal COS17/recovery)
- Firmware match against sweet blobs
- Free/expand DSU userdata
- Reboot test of v1.4
- Outgoing VoLTE, SMS-over-IMS, NFC, camera, AOD validation
