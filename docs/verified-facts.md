# Verified Facts Log

Every entry here was confirmed by inspecting real artifacts — not memory, not assumption.
Update this file whenever a new fact is verified.

## 2026 — Base Firmware Inspection

**Artifact:** `base-firmware/sweetin/miui_SWEETININGlobal_V14.0.1.0.TKFINXM_022ce09a45_13.0.zip`

| Fact | Value | Where verified |
|------|-------|----------------|
| Device | sweetin | `updater-script` device assert |
| Base Android | 13 (SDK 33) | `META-INF/com/android/metadata` |
| Build ID | V14.0.1.0.TKFINXM | `post-build` |
| Build fingerprint | Redmi/sweetin/sweetin:13/TKQ1.221013.002/V14.0.1.0.TKFINXM:user/release-keys | `post-build` |
| Security patch | 2023-03-01 | `post-security-patch-level` |
| OTA type | BLOCK | `ota-type=BLOCK` |
| Dynamic group | qti_dynamic_partitions, max 9,122,611,200 B | `dynamic_partitions_op_list` |
| Logical partitions | system, vendor, product, odm, system_ext, mi_ext | `dynamic_partitions_op_list` |
| boot.img size | 134,217,728 B | zip listing |
| Firmware-update images | dtbo, logo, vbmeta, vbmeta_system + radio blobs | zip listing |

**Still NOT verified (this base section):**
- HyperOS 4 target ROM metadata (Android version, kernel, build ID, partition op list)
- Whether the target ROM's partition sizes fit the 9.1 GB group limit
- Exact files copied from base into target
- Whether the merged ROM boots
- AVB/signing configuration for the ported build

## 2026 — ColorOS 17 Target Inspection

**Artifact:** `roms/coloros/base/108a920669ac416ea67ea492150575d9.zip`

| Fact | Value | Where verified |
|------|-------|----------------|
| Package type | A/B payload OTA (`payload.bin`) | zip listing |
| Target device | OPPO/OnePlus PMA120, `ossi`, `OP61BDL1` | payload/OTA metadata |
| Target Android | 17 (SDK 37) | `/system/build.prop`: `ro.build.version.release=17`, `ro.build.version.sdk=37` |
| Build ID | `CP2A.260605.016` | `/system/build.prop` |
| Security patch | 2026-09-01 | `/system/build.prop` |
| Build date | 2026-10-04 10:04:25 CST | `/system/build.prop` |
| Target filesystems | EROFS (LZ4) | `file` / erofs-utils on extracted images |
| Target partition sizes | system 1.0 GB; system_ext 934 MB; product 160 MB; odm ~4.3 GB; my_product 1.5 GB; my_stock 4.7 GB; vendor 461 MB; vendor_dlkm 52 MB; system_dlkm 14 MB (rounded `payload-dumper-go -l` listing) | `payload-dumper-go -l` output |
| Target VINTF | 369 HAL entries in `compatibility_matrix.device.xml`; FCM 7/8/202404/202504/202604 | target `system/etc/vintf` |
| Base kernel EROFS | No EROFS support found in the base 4.14.190 kernel | kernel string scan |
| Base vendor VINTF | `target-level="5"`, sepolicy 30.0, `<kernel target-level="5"/>` | `debugfs cat /etc/vintf/manifest.xml` on base `vendor.img` |
| Base vendor device matrix | Requires HIDL schedulerservice, sensorservice, hidl.allocator/manager/memory/token, wifi.keystore; `vendor-ndk` 30, `system-sdk` 30 | `vendor.img:/etc/vintf/compatibility_matrix.xml` |
| Base fstab | ext4, AVB flags, `mi_ext` overlays, f2fs userdata | base `vendor.img:/etc/fstab.default` and boot ramdisk |

**ColorOS build artifacts validated on host (not on device):**
- `build/super.img` is a sparse image with logical size 9,122,611,200 B and
  eight logical partitions.
- Extracted `system` from `super.img` matches the built `system.img` SHA-256
  and passes `e2fsck`; minimal VINTF matrices are present.
- All rebuilt ext4 images pass `e2fsck -fn`.
- `boot.img` unpacks with header v2, the patched fstab, and
  `androidboot.selinux=permissive`.
- `super.img` vendor partition contains the emptied vendor device matrix; the
  target system manifest lacks several HIDL HALs that matrix required.

**Still NOT verified (ColorOS):**
- Long-term boot stability and the full ColorOS setup-wizard path; the port is
  booted and Android framework services are running, but coverage is partial.
- Whether the Android 13 vendor HALs satisfy the Android 17 system.
- Camera, audio, fingerprint, Wi-Fi/BT, sensors, keymaster, and OPPO service
  behaviour.
- Outgoing IMS/VoLTE call setup and SMS over IMS. Registration on both SIMs,
  the status-bar HD icon, and incoming calls are verified with
  `roms/coloros/fixes/ims-radio-hidl` v1.3; the HD icon is real IMS
  registration, and incoming calls were confirmed by the user on 2026-10-28.
- Whether the physical super partition accepts the 9,122,611,200 B sparse image
  on a real device.
- AVB/bootloader acceptance of the unsigned disabled vbmeta.


## 2026 — ColorOS 17 IMS/VoLTE On-Device Verification

| Fact | Value | Where verified |
|------|-------|----------------|
| IMS/VoLTE registration | Registered on both SIMs | `logcat`: `VOLTE ims registered` for SUB0 and SUB1 |
| HD status-bar icon | Real IMS registration, not a notification | `SystemUi--Statusbar`: `imsRegistered=true`, `voiceCapable=true` |
| Incoming calls | Working | User confirmation on 2026-10-28 |
| KSU Next banner | `banner=banner.png` at module root; 864×576 PNG; Starlight banner confirmed showing | `ksud module list`, installed Vortex module, and user confirmation |
| Recovery package | Stages `modules_update` + active `update` marker; does not write `/system_ext` | Host smoke test of `update-binary` |
