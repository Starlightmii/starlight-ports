# Camera tint fix (TASK-019)

**Status: documented, not applied — not applicable to this 108 MP unit.**

`My Collected data/sweetin_camera_tint_fix.zip`
(6,990,252 B, sha256 `0f337afe9a826e12ee424e705741b60c7175160dfc942d2648f943551aa37c3d`)
is a **Magisk/MMT-Extended module** for the **Samsung S5KGW3 64 MP** main
sensor. This port runs on a **Samsung S5KHM2 108 MP** unit, so the module has
no target payload here and was not baked into `/data/DNA/DNA_V2_FINAL`.

## What the zip does

It overlays ten files under `vendor/lib/camera/` and `vendor/lib64/camera/`:

| File | Bytes | Role |
|---|---:|---|
| `com.qti.sensor.sweet_s5kgw3.so` | 4,760 / 11,008 | Qualcomm sensor driver shim (32/64-bit) |
| `com.qti.sensormodule.sweet_ofilm_s5kgw3.bin` | 1,069,512 | per-module sensor data (Ofilm) |
| `com.qti.sensormodule.sweet_sunny_s5kgw3.bin` | 1,069,624 | per-module sensor data (Sunny) |
| `com.qti.tuned.sweet_ofilm_s5kgw3_wide.bin` | 26,830,440 | wide chromatix/AWB tuning (Ofilm) |
| `com.qti.tuned.sweet_sunny_s5kgw3_wide.bin` | 26,830,440 | wide chromatix/AWB tuning (Sunny) |

Each exists in both `lib/` and `lib64/`; the five entries above are therefore
ten files. `module.prop` says:

```text
id=sweetintintfix
name=Sweetin camera tint fix
version=v1.0 / versionCode=100
author=Avik_Sweetin
description=Fix camera tint on global-vendor based ROMs on 64MP sweetin
```

There is **no** prop write, init script, HAL patch, APK, or SELinux policy.
`customize.sh` is the stock MMT Extended template (`REPLACE=""`, no
`set_permissions()`), and `update-binary` is the standard Magisk v20+
installer. The module's only job is to replace those vendor camera files at
runtime.

Why that fixes a tint: the S5KGW3 driver plus its `tuned.*_wide.bin`
chromatix data are what the Qualcomm camera HAL loads for the 64 MP main
sensor. A global (HM2-oriented) vendor can ship missing or mismatched GW3
tuning, producing a green/pink cast. The zip supplies GW3-matched driver +
tuning. `strings` on the `.so` confirms `S5KGW3`.

Both this port and the stock vendor run
`android.hardware.camera.provider@2.4-service_64` + `camera.qcom.so`. The
zip does **not** touch that provider or `camera.qcom.so`; it only replaces
the sensor plugin/`.bin` payloads that camx/CHIUSECASE loads inside it.

## Why it does not apply to this port

| Check | Result |
|---|---|
| Bootloader identity `ro.boot.cert` | `M2101K6I` — Redmi Note 10 Pro Max, 108 MP |
| `ro.boot.hwc` / `ro.boot.product.hardware.sku` | `INDIA` / `pro` |
| `persist.vendor.camera.mi.module.info` | `WIDE=Samsung_s5khm2_I;...` |
| Camera HAL log (`CHIUSECASE`) | `physical camera 0 name WIDE=Samsung_s5khm2_I;` |
| Tree HM2 tuning | `com.qti.tuned.sweet_{ofilm,sunny}_s5khm2_wide.bin` present (39.7 MB each) |
| Tree GW3 wide tuning | absent |
| Zip HM2 payload | none |

The unified sweet vendor ships **both** `*s5kgw3*` and `*s5khm2*` sensor
libraries on every variant. Finding `s5kgw3` with `ls /vendor/lib64/camera`
is therefore **not** proof of 64 MP hardware; use `ro.boot.cert` or the
`CHIUSECASE ... physical camera 0 name` line instead. (The reference docs
were corrected accordingly.)

Applying the zip here would:
- add ~54 MB of GW3 tuning that the HM2 camera never reads,
- replace a GW3 sensor driver that is never loaded,
- change no HM2 behaviour.

It cannot fix a tint on an HM2 unit; the HM2 tuning is already in the base.
If a tint is observed on this unit, diagnose the S5KHM2 path (AWB/chromatix
or the capture app), not this zip.

## What to do instead (post-ROM)

- **64 MP S5KGW3 unit:** install `sweetin_camera_tint_fix.zip` as a
  KSU/Magisk module after first boot. It is reversible by uninstalling the
  module (reboot only with owner approval).
- **This 108 MP unit:** nothing. Do not install or bake it.

Before installing on any unit, confirm the hardware:

```sh
adb shell getprop ro.boot.cert                    # M2101K6I => 108 MP, do not use
adb shell logcat -d -b all | grep CHIUSECASE      # want WIDE=Samsung_s5kgw3_I
```

## If a dedicated 64 MP build is ever made

A folder of copied files is not an image. For that build only:

1. Back up the ten originals in `vendor/lib[64]/camera/`.
2. Copy the zip payload to the same paths, mode `0644`, owner `root:root`,
   label `u:object_r:vendor_file:s0` (the `vendor_file_contexts` value used
   by all camera siblings; the extracted tree on `/data` shows the host
   `system_data_root_file` label until the image is packed).
3. Add fs_config and file_contexts entries for the two new
   `*_s5kgw3_wide.bin` files in both `lib/` and `lib64/` (see
   `manifest.yaml` for the exact lines; the sensor/module files already have
   entries).
4. Repack the vendor image with the real build tool and re-verify the image
   (AVB/SELinux), not with a loose folder.

The full hashes and per-file tree status are in `manifest.yaml`.

## Verification performed (this unit)

```text
adb shell getprop ro.boot.cert
M2101K6I
adb shell getprop persist.vendor.camera.mi.module.info
WIDE=Samsung_s5khm2_I;FRONT=Sony_imx471_I;ULTRA=Sony_imx355_I;
adb shell logcat -d -b all | grep CHIUSECASE
... GetModuleName() physical camera 0 name WIDE=Samsung_s5khm2_I;
adb shell du -sk /data/DNA/DNA_V2_FINAL
10823032
```

No reboot, no flash, no image/tree modification.
