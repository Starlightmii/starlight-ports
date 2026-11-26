# TASK-031 — Variable flashlight diagnosis (ColorOS 17, sweetin)

Date: 2026-11-01. Device: dd89fda1 (root), PLQ110_17.0.0.100(SP01CN01), Android 17,
ro.product.device=sweet.

## 1. QS torch test

| Action | Result |
|---|---|
| Tap `flashlight` QS tile (`OplusFlashlightTile`) | Torch ON/OFF works; tile highlights |
| Long-press 1200 ms on the tile | Torch **toggles off**; no slider, dialog or level UI |

Evidence:
- `dumpsys media.camera`: `Torch for camera id 0 turned on for client PID 14076`
  (14076 = com.android.systemui), then `turned off`.
- logcat: `TorchManagerService: onTorchModeChanged, mbTorchMode: true`,
  `OplusScreenOffTorchHelper: onTorchModeChanged cameraId = 0 enabled = true`.
- sysfs at ON: `led:switch_2/brightness` 0 -> 1, `led:torch_0/brightness` 300 -> 200.
  `led:torch_1` is never touched by torch enable.
- `dumpsys activity service com.android.systemui/.SystemUIService`:
  `mAdjustLevelSupport=false`, `memoryFlashLightLevel=2`, `mFlashlightLevel=0`.

Cause of the long-press behaviour, from the shipped SystemUI APK
(`com.oplus.systemui.qs.tiles.OplusFlashlightTile`):

```java
public void handleLongClick(Expandable expandable) {
    if (!((FlashlightControllerImpl) mFlashlightController).mLevelAdjustSupport
            || ActivityManager.isUserAMonkey()) {
        handleClick(expandable);   // <- long-press degenerates to a normal click
        return;
    }
    ...
    viewDialogInteractor.showDialog(mFlashlightDialog); // level/colour dialog
}
```

and `FlashlightControllerImpl.setFlashlightLevel()`:
`if (!mLevelAdjustSupport || i < 1) return;`

## 2. Direct sysfs multi-level test

Nodes (both `max_brightness=500`, unit is torch current in mA):

```
/sys/class/leds/led:torch_0/brightness   system:system 0644, u:object_r:sysfs:s0
/sys/class/leds/led:torch_1/brightness   system:system 0644, u:object_r:sysfs:s0
```

| Write | Read-back |
|---|---|
| torch_0 = 100 | 100 |
| torch_1 = 500 | 500 |
| torch_0 = 500, torch_1 = 500 | 500 / 500 |
| torch_0 = 100 while torch ON | 100 (still 100 after 5 s, HAL does not rewrite) |

- Both LEDs accept arbitrary 0-500 values; writes never failed, no dmesg errors.
- Torch ON via QS writes `led:switch_2=1` and `led:torch_0=200` only. torch_1 keeps
  whatever was last written (driver channel exists but the HAL does not use it).
- Restored to 300/300, switch_2=0 after testing.
- SELinux is Permissive on this port, so a system-uid writer would pass even if a
  policy blocked it later.

## 3. Torch control path

```
OplusFlashlightTile
  -> FlashlightControllerImpl (SystemUI, uid 1000/system_app)
  -> CameraManager.setTorchMode("0", on/off)
  -> cameraserver (media.camera)
  -> QTI camx camera HAL  device@3.5/legacy/0  (/vendor/lib64/hw/camera.qcom.so)
  -> qpnp-flash kernel driver  /sys/class/leds/led:switch_2 (enable)
                                       led:torch_0   (current, mA)
```

Evidence:
- `dumpsys media.camera` flash events name the SystemUI PID as torch client.
- `camxoverridesettings.txt`: `overrideTorchCurrent=200`, `overrideFlashTorchCurrent=500`
  — the HAL uses one fixed torch current (200), which matches the observed
  `torch_0=200` every time torch is enabled.
- `camera.qcom.so` has no `com.oplus.*` vendor tags and no torch-strength keys; the
  only vendor tags on device 0 are `com.qti.*` / `com.xiaomi.*`.
- No `vendor.xiaomi.hardware.torchlight`-style service and no `com.oplus.motor.flashlight`
  package exists on the build (the prop points at a component that was never ported).

## 4. Why intensity is gated off (verified in code + HAL)

`FlashlightControllerImpl.getCameraId()`:

```java
int[] a = characteristics.get(new CameraCharacteristics.Key("com.oplus.flashStrengthEnable", int[].class));
levelAdjust = a[0] > 1;
if (!levelAdjust && SDK > 30) {
    levelAdjust = characteristics.get(FLASH_INFO_STRENGTH_MAXIMUM_LEVEL) > 1;
}
mLevelAdjustSupport = levelAdjust;
mDefaultLevel = characteristics.get(new Key("com.oplus.torchStrengthUIDefaultLevel", int[].class))[0];
```

Hal dump for camera id 0 (back camera with flash):

```
android.flash.info.strengthMaximumLevel      = 1
android.flash.info.strengthDefaultLevel      = 1
android.flash.singleStrengthMaxLevel         = 1
android.flash.torchStrengthMaxLevel          = 1
android.flash.torchStrengthDefaultLevel      = 1
```

Both branches evaluate false, and the OPlus vendor tags do not exist in this HAL,
so `mLevelAdjustSupport=false` and the tile never shows the level dialog.

Secondary facts:
- SystemUI does contain the AOSP strength UI (`com.android.systemui.flashlight.flags.FlashlightStrength`,
  flag `com.android.systemui.flashlight_strength`, default **true**;
  `FlashlightTileWithLevel`, `FlashlightSliderViewModel`, `FlashlightDialogDelegate`,
  `turnOnTorchWithStrengthLevel`), but the QS spec `flashlight` is bound to
  `OplusFlashlightTile`, whose controller only calls `CameraManager.setTorchMode`
  (no strength API). `FlashlightRepositoryImpl` currently dumps `flashlightInfo=ErrorLoading`.
- The OPlus "three flash" colour-temperature path
  (`FlavorOneFeatureOption.isThreeFlashSupport()` = isFlavorOneDevice &&
  `OplusFeatureConfigManager.hasFeature("com.oplus.camera.three.flash.support")`)
  is false on sweetin; `ro.oplus.system.camera.flashlight=com.oplus.motor.flashlight`
  points at a non-existent component.
- Other flags seen: `OplusFlashlightTile.isTileDisable()` uses
  `persist.sys.oplus.camera.open.torch == 0` (unset here, tile enabled);
  `FeatureOption.isSupportMultiModeFlashLight` (multi-mode torch values 1..11).

## 5. What needs to change (options, smallest first)

A. **System-level sysfs control (no HAL work).** A privileged writer running as
   uid 1000/root can drive `led:torch_0` 0-500 directly (verified writable, perms
   `system:system 0644`, SELinux permissive). Implement either a small SystemUI
   patch in `FlashlightControllerImpl.setLevel()` (write `level*5` to
   `led:torch_0/brightness`, keep `switch_2` on, and force `mLevelAdjustSupport=true`)
   or a privileged QS TileService app with its own slider in the tile detail.
   Note the HAL rewrites `torch_0=200` on every torch enable, so the custom path must
   write after enabling and keep ownership while the torch is on.
B. **Wire the AOSP level path.** Point the `flashlight` spec at the AOSP
   `FlashlightTileWithLevel` / `FlashlightRepositoryImpl` path (flag already true),
   so levels go through `CameraManager.turnOnTorchWithStrengthLevel`. Still needs A.
   or C to actually change brightness.
C. **HAL strength levels (upstream-correct).** Make the vendor camera HAL publish
   `android.flash.info.strengthMaximumLevel > 1` (and/or the OPlus vendor tags
   `com.oplus.flashStrengthEnable`, `com.oplus.torchStrengthUIDefaultLevel`).
   This build uses a fixed `overrideTorchCurrent=200` camx override and has no
   torch-strength code in `camera.qcom.so`; this is a vendor HAL change, not a prop.

Recommendation: A is the only route that works on the current images without
touching the vendor camera HAL; C is required if the stock gesture must work
untouched by SystemUI patches.
