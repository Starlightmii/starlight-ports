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

## Live ROM donor + ABI confirmation (2026-11-30 scan)

**Donor model:** `CPH2573` = **OnePlus 12 family** (ColorOS 17, `OP595DL1`, `oplus/ossi`, `flagship_series`, SM8650-class). System fingerprint `OnePlus/CPH2573IN/OP595DL1:17/CP2A.260605.016/...`.

**ROM ABI type: 64-bit only**
- `ro.zygote=zygote64` (no 32-bit zygote)
- `ro.product.cpu.abilist=arm64-v8a` only; `abilist32` empty
- system/lib (32-bit)=46, system_ext/lib (32-bit)=0, product/lib (32-bit)=2; all lib64 heavy
- framework has arm64 only (no arm32)

**Hybrid mismatch:** 64-bit OnePlus 12 ColorOS system on sweet's dual-ABI Xiaomi vendor (vendor/lib 32-bit=294). Zygote64_32 rc files exist but system runs zygote64.

## Why the 64-bit OS boots on sweet (2026-11-30)

- sweet/sweetin SoC (SM7150) is **arm64** (`uname -m=aarch64`, `abilist64=arm64-v8a`) — fully 64-bit capable, NOT 32-bit-only.
- Xiaomi vendor is **dual-ABI**: `/vendor/lib64` (64-bit)=619 files, `/vendor/lib` (32-bit)=294 files.
- The 64-bit ColorOS system uses the **64-bit vendor HALs** (bluetooth/camera/audio/hwcomposer all PRESENT in lib64) → runs natively.
- The 32-bit vendor libs exist only for 32-bit apps; a 64-bit-only OS (zygote64) simply doesn't use them.
- So there is no conflict: 64-bit system + 64-bit vendor libs on arm64 hardware = works. The 32-bit copies are unused for this build.
