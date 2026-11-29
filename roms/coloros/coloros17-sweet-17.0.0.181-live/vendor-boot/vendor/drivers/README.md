# Vendor Drivers / HAL Libraries (call, SMS, Bluetooth, Wi-Fi, IR, sensors, firmware)

> Collected from the live build `CPH2573_17.0.0.181(EX01)`. These are the vendor's
> HAL/driver libraries and firmware — the hardware layer that makes the port's calls,
> SMS, Bluetooth, Wi-Fi, IR, audio, camera, fingerprint, sensors, etc. work.

## Contents

| dir | what | size |
|-----|------|------|
| `drivers/lib64-hw/` | 64-bit HAL implementation libs (37) — audio, bluetooth, camera, gatekeeper, gnss, sensors, fingerprint, hwcomposer, vibrator, gralloc, etc. | 18M |
| `drivers/lib-hw/` | 32-bit HAL implementation libs (23) | 3.8M |
| `drivers/ril/` | RIL / telephony libs (89) — radio HAL (1.0–1.5), radio.config, QMI, lib-imscmservice, IMS, cne, qcril | 57M |
| `drivers/bluetooth/` | Bluetooth libs (9) + `bluetooth_audio` HAL | 3M |
| `drivers/wifi/` | Wi-Fi libs (10) — wlan/qcacld, wpa | 2.4M |
| `drivers/firmware/` | vendor firmware (674) — modem_pr/mcfg, wlan/qca_cld, GPU (a615_zap, a618_gmu), awinic, bt_firmware | 147M |

## Key HAL libs (lib64/hw)
`android.hardware.audio@7.0-impl.so`, `audio.primary.sm6150.so`, `audio.bluetooth.default.so`,
`android.hardware.bluetooth@1.0-impl-qti.so`, `android.hardware.camera.provider@2.4-impl.so`,
`camera.qcom.so`, `android.hardware.gatekeeper@1.0-impl-qti.so`,
`android.hardware.gnss@2.1-impl-qti.so`, `vendor.qti.gnss@4.0-impl.so`,
`android.hardware.sensors@1.0-impl.so`, `fingerprint.fpc.sm6150.so`,
`fingerprint.fortsense.sm6150.so`, `hwcomposer.qcom.so`, `hwcomposer.sweet.so`,
`vibrator.default.so`, `com.dsi.ant@1.0-impl.so`, `vendor.qti.hardware.fm@1.0-impl.so`,
`local_time.default.so`, `power.default.so`, `sound_trigger.primary.sm6150.so`.

## RIL / telephony (ril/)
`android.hardware.radio@1.{0-5}.so`, `android.hardware.radio.config@1.{0-2}.so`,
`android.hardware.radio.deprecated@1.0.so`, `libqcrilFramework.so`, `libqcrildatactl.so`,
`libqmi*.so`, `lib-imscmservice.so`, `lib-imscmservice@2.{0-2}.so`, `lib-ims*.so`,
`libcne*.so`, `libdpmqmihal.so`, `libqcril*.so` — the full telephony stack.

## Firmware
- `modem_pr/mcfg/` — modem carrier configs
- `wlan/qca_cld/` — Wi-Fi firmware (WLAN)
- `a615_zap.*`, `a618_gmu.bin`, `a630_sqe.fw` — Adreno GPU firmware
- `awinic/` — haptics/audio amplifier firmware
- `bt_firmware/` — Bluetooth firmware

## Reuse
Copy the relevant HAL libs + RIL libs + firmware into the target vendor when porting so the
corresponding hardware works. These are the exact working binaries from the good ROM.
