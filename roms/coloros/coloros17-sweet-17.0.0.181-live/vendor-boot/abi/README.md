# ABI assets — 32-bit vs 64-bit evidence (CPH2573_17.0.0.181(EX01))

Collected 2026-11-30 from live device `dd89fda1` (product `OP595DL1`, vendor base `sweet`,
build SDK 37 / Android 17). Read-only ops: `getprop`, `cat`, `ls`, `adb pull`.

## Key finding

**System is 64-bit-only, vendor is dual-ABI.**

| layer | abilist | abilist32 | abilist64 | zygote |
|-------|---------|-----------|-----------|--------|
| system (`/system/build.prop`) | `arm64-v8a` | (empty) | `arm64-v8a` | `zygote64` (run-time) |
| vendor (`/vendor/build.prop`) | `arm64-v8a,armeabi-v7a,armeabi` | `armeabi-v7a,armeabi` | `arm64-v8a` | `zygote64_32` (build.prop) |
| runtime `getprop` | `arm64-v8a` | (empty) | `arm64-v8a` | `zygote64` |

Runtime wins: the shipped system runs `zygote64` only, while the vendor pool still carries
32-bit HAL libraries so 32-bit vendor daemons can run.

## Contents

| path | what |
|------|------|
| `abi_props.txt` | device getprops + per-partition `cpu.abilist*` / `ro.zygote` / API-level lines |
| `build-props/` | raw pulled `build.prop` for system, vendor, my_product, my_stock, my_region, my_manifest |
| `zygote-rc/` | `init.zygote32.rc`, `init.zygote64.rc` from `/system/etc/init/hw/` |
| `lib-inventory.txt` | 32 vs 64 counts, dual-ABI / 64-only / 32-only HAL lists, full hw dirs |

Companion binary pools live one level up:
- `../vendor/lib-hw/` — all 23 32-bit `/vendor/lib/hw` HAL impl libs (3.8M)
- `../vendor/lib-deps-32/` — 120 small (<2 MB) 32-bit `/vendor/lib` NEEDED deps (18M)

## Counts (from `lib-inventory.txt`)

```
/vendor/lib64/hw   37 entries (37 .so)
/vendor/lib/hw     23 entries (23 .so)
/vendor/lib64     619 entries (612 .so)
/vendor/lib       294 entries (286 .so)
/system/lib64     938 entries (931 .so)
/system/lib        46 entries ( 45 .so)
/odm/lib64         20 entries ( 20 .so)
/odm/lib            6 entries (  5 .so)

/vendor/lib64/hw vs /vendor/lib/hw: dual=22  64-only=15  32-only=1
```

- Dual-ABI HALs (22): audio@7.0, audio.effect@7.0, camera.provider@2.4, gnss@2.1, graphics
  mapper 3.0/4.0, sensors@1.0, hidl.memory, audio primaries/usb/bluetooth/r_submix,
  gralloc, hwcomposer qcom/sweet, local_time, power, sound_trigger, vibrator, vulkan.adreno.
- 64-only (15): bluetooth@1.0 impl, gatekeeper@1.0 impl, camera.qcom, com.dsi.ant,
  com.qti.chi.override, fingerprint fortsense/fpc sm6150, gnss@4.0 impl,
  qti alarm/bt-config/sar/fm/soter/capabilityconfigstore impls.
- 32-only (1): `vendor.qti.hardware.bluetooth_audio@2.1-impl.so`.

## Framework

`/system/framework` contains only `arm64` (no `arm`) — 64-bit-only framework.
`/system/lib` has 46 entries (32-bit compat/stub libs) but `abilist32` is empty.

## Gaps

- `/system_ext/build.prop`, `/product/build.prop`, `/odm/build.prop` do not exist on this
  build (verified `ls`: No such file or directory). Props are aggregated in `/system` + `/my_*`.
- `init.zygote64_32.rc` and a boringssl zygote rc do not exist in `/system/etc/init/hw/`.
- Did not pull whole partitions; per-file limit respected (all files < 100 MB).
