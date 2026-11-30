# Donor ABI mismatch: 64-bit OnePlus 15 donor vs 32-bit-capable sweet vendor

> Root cause of "OnePlus 15 global ROM not ported": the donor is 64-bit-only, while
> sweet/sweetin's vendor is dual-ABI (needs the 32-bit zygote).

## Donor (OnePlus 15 / CPH2747 / SM8850 / canoe)
- `ro.zygote=zygote64` (32-bit zygote disabled)
- `ro.product.cpu.abilist=arm64-v8a` only
- 32-bit apps cannot run; system ships no 32-bit zygote rc

## sweet/sweetin vendor (live, working)
- `ro.vendor.product.cpu.abilist=arm64-v8a,armeabi-v7a,armeabi`
- `ro.zygote=zygote64_32` (vendor default.prop)
- `/vendor/lib` = 294 32-bit files; `/vendor/lib64` = 619 → the vendor genuinely needs 32-bit HAL libs
- The 32-bit zygote is REQUIRED to run them

## The conflict (proven)
- Donor system = 64-bit only → `init.zygote64_32.rc` missing → 32-bit zygote can't start
- Gluing it onto sweet's dual-ABI vendor forces `ro.zygote=zygote64` → 32-bit apps/HAL libs break
- This was the actual bootloop fix (`logs/2026-11-21-v2-bootloop-fix.md`): they forced zygote64, sacrificing 32-bit apps

## Fix for future ports
1. Add `init.zygote64_32.rc` to the donor system image
2. Set `ro.zygote=zygote64_32` on the system side
3. Restore `ro.product.cpu.abilist=arm64-v8a,armeabi-v7a,armeabi` (+ abilist32/64)
4. Ensure the donor system ships 32-bit shared libs (or 32-bit zygote fails at linker)

## Files
- live vendor props: `../vendor-boot/vendor/props/vendor_build.prop` (abilist + zygote64_32)
- live system ABI (getprop): zygote64, arm64-v8a only
- v1 analysis: `roms/coloros/logs/2026-10-29-coloros17-sweet-v1-port-analysis.md` (§64-bit-only ABI)
- bootloop fix: `roms/coloros/logs/2026-11-21-v2-bootloop-fix.md`
