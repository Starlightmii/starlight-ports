# V2 boot-loop work — current state (2026-11-21)

## New artifact (not yet tested)
`build-v2/ColorOS17-Starlight-V2-final-v8boot.zip` (staged in `/tmp/opencode/ColorOS17-Starlight-V2-final-v8boot.zip`)
- SHA-256 `46ce55c6e8c1804ee2448b401e544896c205b0eb72bcc56a0fd32b4aa4d66985`
- Built from:
  - original **full V8 ZIP** in repo: `roms/coloros/build/final/ColorOS-17-Starlight-V8.zip`
    (verified intact; contains boot 128 MB / 20.8 MB kernel / 4 MB ramdisk,
     dtbo 32 MB, vbmeta 128 KB, V8 updater + zstd binaries)
  - V2 `super.img.zst` (sha `bee1a434…`)
  - V8 `cust.img.zst`
  - V2 super byte patches (mode bytes + zygote) applied by updater script
- Rationale: all previous test boots used wrong/incomplete boot images. This is the
  first test with the **actual known-working V8 boot** against the V2 super.

## Root-cause isolation so far
- V8 and V2 system images have identical outer-SAR root layout (verified by mounting both).
- Original full V8 ZIP was found in repo (external backup copy was truncated).
- V8 boot fstab has both ext4 and erofs lines for all logical partitions with AVB flags;
  V2 super has EROFS system/system_ext/product/odm and ext4 vendor — compatible.
- Failed tests: MIUI ramdisk boot, bad test boot with kernel in ramdisk, fix1/fix2/fixall,
  cmdline fix, AOSP backup boot (ext4 fstab), base dtbo alone. None is the real V8 boot.

## Next step when device returns to recovery
1. Flash `ColorOS17-Starlight-V2-final-v8boot.zip` (6.25 GB) via `twrp install`.
2. Reboot to system. If it boots, V2 port is alive; then run V2-11 bug loop.
3. If it still loops, next suspect is **Kaorios patched framework.jar/services.jar**
   baked into V2 system. Original jars preserved in pre-pack backup at
   `_glue_system/kaorios/framework/original/` (sha `33b57c17…` / `016c7b84…`).
   Plan: restore originals, rebuild system.img + super, reflash.

## Device state
Currently offline (still bootlooping). Cannot use adb until user returns it to recovery.
