# V2 boot-fix handoff (2026-11-21 16:45)

## Current state
- Device is offline (bootlooping) and cannot be reached by adb. Do not keep rebooting.
- Need user to boot into OrangeFox recovery (Volume Up + Power), then connect USB.

## Ready-to-flash ZIP (built, verified, NOT yet tested)
`/tmp/opencode/ColorOS17-Starlight-V2-final-v8boot.zip` (5.9 GB)
SHA-256 `46ce55c6e8c1804ee2448b401e544896c205b0eb72bcc56a0fd32b4aa4d66985`
Contents:
- original working V8 `boot.img`, `dtbo.img`, `vbmeta.img`, `vbmeta_system.img`
  from the intact full V8 ZIP in repo (`roms/coloros/build/final/ColorOS-17-Starlight-V8.zip`)
- V2 `super.img.zst`
- V8 `cust.img.zst`
- V8-style update-binary (writes boot/dtbo/vbmeta/cust/super)
- V2 super byte patches applied during install (system dir modes + zygote)

This is the first test that uses the **actual working V8 boot** with the V2 super.

## What was learned
- Full V8 ZIP in repo was found; external backup copy was truncated.
- V8 and V2 system images have identical outer-SAR root layout.
- V8 fstab has both ext4 and erofs lines; V2 super (EROFS system etc, ext4 vendor) is compatible.
- All prior boot tests used wrong/incomplete boot images; this one uses the real V8 boot.

## When device is back in recovery
1. `adb devices` must show `recovery`.
2. Push ZIP: `adb push /tmp/opencode/ColorOS17-Starlight-V2-final-v8boot.zip /sdcard/`
3. `adb shell "twrp install /sdcard/ColorOS17-Starlight-V2-final-v8boot.zip"`
4. `adb shell "twrp reboot"` (note: earlier `twrp reboot` sometimes returned "no value" but did reboot)
5. Wait 5-15 min, check boot.

## If still bootlooping
Next suspect: baked Kaorios framework.jar/services.jar in V2 system.
Original jars are preserved in the pre-pack backup:
`_glue_system/kaorios/framework/original/{framework.jar,services.jar}`
sha: framework `33b57c1750189a76a58ed00563fa5fa7bfe7860187055754fc32ad32b7db89dc`,
services `016c7b843d52c69531f4713361076b40228f2fe49d0404f76e2bd4f5c7483306`.
Plan: restore originals into tree, rebuild system.img + super, repackage with V8 boot.

## Important
Do not wipe/format data again unless explicitly approved. No fastboot.
