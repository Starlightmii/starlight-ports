# Variable flashlight / torch strength — research report

Task: determine whether variable flashlight is a real OPPO/ColorOS feature, whether
sweet/sweetin can do it, what prior art exists, and which route our ColorOS 17 port
should take.

Device under test (read-only): `dd89fda1`, `ro.product.device=sweet`,
ColorOS `V17.0.0` / `PLQ110_17.0.0.100(SP01CN01)`,
fingerprint `OnePlus/PLQ110/OP6113L1:17/CP2A.260605.016/...`, Android 17.
Vendor side is the Xiaomi sweet vendor (HyperOS, Android 15, `persist.vendor.camera.mi.*`).

---

## 0. TL;DR

* **Yes, variable flashlight is a real OPPO/OnePlus feature.** OPlus SystemUI ships a
  4-step (or 50-step in "multi-mode") torch slider that opens from the flashlight QS tile.
  Confirmed on OnePlus 12/15 by users; the ColorOS 17 donor ROM we port from contains
  the exact code path.
* **But it is gated by the camera HAL, and our HAL cannot support it.** sweet's camera
  provider is HIDL 2.4 (`android.hardware.camera.provider@2.4-service_64`). AOSP's
  camera service explicitly refuses variable torch strength for HIDL HALs
  (`HidlProviderInfo::turnOnTorchWithStrengthLevel` returns `INVALID_OPERATION`).
  No prop or vendor tag fixes that.
* **The LED hardware itself is fully capable:** `led:torch_0/1` accept 0–500 mA in 1 mA
  steps (`max_brightness=500`, node is `system:system 0664`), flash up to 1500 mA.
  A userspace daemon can dim it today.
* **Recommendation:** Option B (daemon + custom tile/app) is the only route that works
  on sweet without a framework/SystemUI hack. If the *native* OPPO slider UI is a hard
  requirement, it needs an LSPosed hook of SystemUI (force `mLevelAdjustSupport=true`,
  redirect the strength call to the daemon) — not a HAL/prop change.

---

## 1. OPPO / ColorOS variable flashlight

### 1.1 Is it a real feature? Yes — it lives in OPlus SystemUI

Decompiled `SystemUI.apk` from our own donor build
(`/system_ext/priv-app/SystemUI/SystemUI.apk`, 98.7 MB, ColorOS 17 / Android 17):

`com.android.systemui.statusbar.policy.FlashlightControllerImpl.getCameraId()`
(classes2.dex):

```java
// try OPlus vendor tag first
int[] iArr = (int[]) cameraCharacteristics.get(
        new CameraCharacteristics.Key("com.oplus.flashStrengthEnable", int[].class));
z = iArr[0] > 1;                       // slider supported?
if (!z && OplusBuild.VERSION.SDK_VERSION > 30) {
    iIntValue = cameraCharacteristics.get(
        CameraCharacteristics.FLASH_INFO_STRENGTH_MAXIMUM_LEVEL);
    z = iIntValue > 1;                 // AOSP fallback
}
this.mLevelAdjustSupport = z;
```

`com.oplusos.systemui.common.flashlight.OplusFlashLightLevelHelper`
(classes4.dex):

```java
maxFlashLightLevel = FeatureOption.isSupportMultiModeFlashLight ? 50 : 4;
superSaveLightLevel = mapToLevel(1.0f, 0.5f);   // -> 2
defaultLightLevel   = mapToLevel(1.0f, 0.5f);
```

Level setter (`classes7.dex`, `FlashlightControllerImpl$$ExternalSyntheticLambda1`):

```java
if (FlashlightControllerImpl.mStrengthMaxLevel.get() > 4) {
    if (i == 2) i = 6;  else if (i == 3) i = 16;  else if (i == 4) i = 26;
}
cameraManager.turnOnTorchWithStrengthLevel(cameraId, i);
// catch IllegalArgumentException -> only logs, UI keeps the new level
// catch CameraAccessException     -> dispatchListeners(1,false) i.e. torch off
```

* The slider view (`OplusQSFlashlightLevelView`, name per prior art) is shown when the flashlight QS tile is
  long-pressed (same UX the prior-art repo documents as "Quick Settings → long-press
  Flashlight").
* On OPPO/OnePlus hardware the OPlus camera HAL publishes
  `com.oplus.flashStrengthEnable` and translates the UI steps into tuned LED currents.
* On a foreign HAL the code falls back to AOSP
  `FLASH_INFO_STRENGTH_MAXIMUM_LEVEL`; if that is > 1 the slider appears anyway.
* `mStrengthMaxLevel > 4` remaps UI steps 1/2/3/4 to HAL levels 1/6/16/26 (an
  OPPO tuned curve). If max ≤ 4 the steps are passed through as 1/2/3/4.

### 1.2 Device confirmations

| Device | Evidence |
|---|---|
| OnePlus 12 (OxygenOS 14+) | r/oneplus "OnePlus 12 flashlight variable brightness" — https://www.reddit.com/r/oneplus/comments/1e95bts/oneplus_12_flashlight_variable_brightness/ (search snippet: "thought Oneplus didn't have this feature…") |
| OnePlus 12/13 family | r/oneplus "TIL: You can adjust the brightness of the flashlight" — https://www.reddit.com/r/oneplus/comments/1i3b8e2/til_you_can_adjust_the_brightness_of_the/ ("been there a long time… was there in 14") |
| OnePlus flagships | OnePlus Community "Adjust Flashlight Brightness" https://community.oneplus.com/threads/adjust-flashlight-brightness.1073307/ and "Flashlight brightness control" https://community.oneplus.com/threads/flashlight-brightness-control.1485631/ |
| OnePlus 15 | YouTube "How To Adjust Torch Brightness On OnePlus 15" https://www.youtube.com/watch?v=4AIc3yLpbg8 |
| ColorOS 17 donor (OnePlus PLQ110) | our own decompiled SystemUI above; build `PLQ110_17.0.0.100(SP01CN01)` |

**Find X9 Ultra specifically:** no independent public report of the slider was found in
this session (search engines returned only generic Find X9 pages). What *is* verifiable:
the ColorOS 17 SystemUI we ship (same OPlus codebase used across OPPO/OnePlus) contains
the slider, and the OPPO camera HAL is the component that publishes
`com.oplus.flashStrengthEnable`. So it is a platform feature enabled per-device by the
camera HAL, not a per-model SystemUI fork.

### 1.3 Where it is *not* available

The prior-art repo's own README documents the port failure mode (see §3.1): on a port
with a foreign camera HAL the tag lookup throws, SystemUI falls back to the AOSP key,
and the slider either hides (max = 1) or drives every step to the same dim current.

---

## 2. Xiaomi sweet / sweetin

### 2.1 Stock MIUI/HyperOS

* No torch-brightness control in stock MIUI/HyperOS on this device; users ask for it and
  are pointed at third-party apps:
  * https://www.reddit.com/r/Xiaomi/comments/b4viqe/is_there_a_way_to_control_the_brightness_of_my/
  * https://www.reddit.com/r/Xiaomi/comments/11domeq/do_you_know_easier_way_to_control_flashlight/
  * XDA (Xiaomi Mi 11 Lite 5G NE, same era of HAL): https://xdaforums.com/t/xiaomi-mi-11-lite-5g-ne-flashlight-intensity.4543329/
* On our own device (Xiaomi vendor), `dumpsys media.camera` reports for every camera:
  `android.flash.info.strengthMaximumLevel = 1`,
  `android.flash.torchStrengthMaxLevel = 1`,
  `android.flash.singleStrengthMaxLevel = 1`.

### 2.2 Custom ROMs (LineageOS/AOSP)

* sweet's camera HAL is the legacy HIDL stack (`android.hardware.camera.provider@2.4-service_64`,
  `camera.qcom.so`). AOSP camera service refuses torch strength for HIDL:

  `frameworks/av/services/camera/libcameraservice/common/hidl/HidlProviderInfo.cpp`
  https://android.googlesource.com/platform/frameworks/av/+/refs/heads/main/services/camera/libcameraservice/common/hidl/HidlProviderInfo.cpp

  ```cpp
  status_t HidlProviderInfo::HidlDeviceInfo3::turnOnTorchWithStrengthLevel(int32_t) {
      ALOGE("%s HIDL does not support turning on torch with variable strength", __FUNCTION__);
      return INVALID_OPERATION;   // -ENOSYS -> CameraService ERROR_ILLEGAL_ARGUMENT
  }
  ```

  And `CameraProviderManager::ProviderInfo::DeviceInfo3::fixupTorchStrengthTags()`
  injects `1` when the HAL does not publish a value
  (https://android.googlesource.com/platform/frameworks/av/+/refs/heads/main/services/camera/libcameraservice/common/CameraProviderManager.cpp).
* Consequence: no LineageOS/AOSP build on sweet can expose >1 levels through the standard
  API, even if the app asks. `turnOnTorchWithStrengthLevel` fails; only plain
  `setTorchMode(on/off)` works. Any custom ROM that dims the torch does it with a
  userspace sysfs writer (same trick as §3), not through the camera API.

### 2.3 Hardware capability (verified, read-only)

```
$ adb shell cat /sys/class/leds/led:torch_0/max_brightness        -> 500   (mA)
$ adb shell cat /sys/class/leds/led:flash_0/max_brightness        -> 1500  (mA)
$ adb shell cat /sys/class/leds/led:torch_0/brightness            -> 278   (default/leftover)
$ adb shell cat /sys/class/leds/led:torch_1/brightness            -> 300
```

Device tree (`/sys/firmware/devicetree/base/soc/qcom,spmi@c440000/qcom,pm6150l@5/qcom,leds@d300`):

```
qcom,torch_0/qcom,max-current      = 0x1F4  = 500 mA
qcom,torch_1/qcom,max-current      = 0x1F4  = 500 mA
qcom,flash_0/qcom,max-current      = 0x5DC  = 1500 mA
qcom,torch_0/qcom,current-ma       = 0x12C  = 300 mA (default)
qcom,thermal-derate-current        = 200 / 500 / 1000 mA
qcom,led_switch_0/qcom,led-mask    = 0x1   -> led:torch_0
qcom,led_switch_1/qcom,led-mask    = 0x2   -> led:torch_1
qcom,led_switch_2/qcom,led-mask    = 0x3   -> both channels
```

Permissions (important):

```
-rw-r--r-- 1 root   root   u:object_r:sysfs:s0  /sys/class/leds/led:flash_0/brightness
-rw-r--r-- 1 system system u:object_r:sysfs:s0  /sys/class/leds/led:torch_0/brightness
getenforce -> Permissive
```

So a daemon running as `user system` (no root) can write the **torch** nodes exactly as
the prior-art daemon does; the flash node is root-only. There is no kernel module to
load (`/sys/module` has no flash/led module) — this is the built-in Qualcomm
qpnp-flash-led v2 driver for PM6150L.

**Conclusion:** the LED/driver supports true analog dimming (0–500 mA per channel), but
no stock or AOSP/LineageOS software path on sweet uses it.

---

## 3. Prior art

### 3.1 `nischay12089/OxygenOS-ColorOS-Flashlight-Intensity-Fix` (the key one)

https://github.com/nischay12089/OxygenOS-ColorOS-Flashlight-Intensity-Fix
(commits: initial 2026-09-24, `seclabel` fix 2026-10-27)

Approach: **prebuilt native daemon + init .rc**; no Xposed, no SystemUI patch, no module.

* `flashlightd` registers an `android.hardware.ICameraServiceListener` with `cameraserver`
  over raw `libbinder_ndk`.
* On `onTorchStrengthLevelChanged` / torch-on at level 1–4 it writes the mapped current
  to `/sys/class/leds/led:torch_N/brightness` behind the camera's LED switch.
  Levels 5–100 (third-party apps) are left to the HAL.
* It never writes 0 (that would detach the camera driver's LED trigger until reboot).
* Step curve: sustained limit × 2^(step−steps) → 19/38/75/150 mA per channel on their
  test device; it discovers channels from `led:switch_0`'s `qcom,led-mask` and limits
  from `max_brightness` + the Xiaomi `xiaomi,currents-with-time` derate table.
* Shipped as `/vendor/bin/flashlightd` (arm64) + `/vendor/etc/init/flashlightd.rc`;
  runs as `user system`, `seclabel u:r:init:s0` (permissive ports); pinned to Android 16
  `ICameraService` transaction codes (addListener=5, turnOnTorchWithStrengthLevel=17,
  getTorchStrengthLevel=18; listener 3/4).
* **Critical precondition:** their port's HAL already advertised
  `strengthMaximumLevel` > 1 (they measured 100), so the OPPO slider was **visible** and
  the camera API accepted the step; the daemon only corrected the *current*. Their README
  states the HAL maps 0.6 mA/level with a 6 mA floor, which is why all four steps were 6 mA.

That precondition does **not** hold on sweet (see §4), so this repo cannot be dropped in
unchanged.

### 3.2 `Bartixxx32/Opflashcontrol-app` (OnePlus Flash Control)

https://github.com/Bartixxx32/Opflashcontrol-app

Root app for OnePlus dual-tone LEDs: master brightness 0–500 plus independent white/yellow
channel sliders, a QS tile that cycles levels, thermal guards (auto-drop above 120/255
after 20 s, 5 s cooldown for max mode). Non-root fallback uses the Android 13
`CameraManager` strength API. This is the "app + sysfs" variant of the same idea and
confirms 0–500 is the natural current scale on Qualcomm torch nodes.

### 3.3 AOSP API contract

https://source.android.com/docs/core/camera/torch-strength-control

* `CameraManager.turnOnTorchWithStrengthLevel(cameraId, strength)`, `getTorchStrengthLevel()`
  (API 33+), no camera permission needed.
* `FLASH_INFO_STRENGTH_MAXIMUM_LEVEL` / `FLASH_INFO_STRENGTH_DEFAULT_LEVEL`.
* **"The camera HAL advertises this feature by setting a value greater than 1."**
* Reference implementation is the AIDL camera HAL (`ICameraDevice.aidl`,
  `EmulatedCameraDeviceHWLImpl`), validated by VTS `VtsAidlHalCameraProvider_TargetTest`
  and CTS `FlashlightTest`.
* Runtime evidence in AOSP: `CameraProviderManager.cpp` defaults both tags to 1 when the
  HAL omits them; `HidlProviderInfo` has no strength implementation at all.

---

## 4. Our hardware / port: exact state

```
$ adb shell dumpsys media.camera | grep -A1 strengthMaximumLevel
  android.flash.info.strengthDefaultLevel (50003): int32[1]
        [1 ]
  android.flash.info.strengthMaximumLevel (50002): int32[1]
        [1 ]
  android.flash.torchStrengthMaxLevel   (40009): int32[1]  [1]
  android.flash.torchStrengthDefaultLevel(4000a): int32[1] [1]
  android.flash.singleStrengthMaxLevel  (40007): int32[1]  [1]
```

* Provider: `android.hardware.camera.provider@2.4-service_64` (HIDL 2.4). This is the
  hard blocker: no `turnOnTorchWithStrengthLevel` in the HIDL interface.
* `camera.qcom.so` (Xiaomi camx) contains only fixed-current knobs, no strength support:
  strings include `HandleTorch`, `ReserveTorchForCamera`, `PropertyIDSensorFlashCurrent`,
  `Invalid argument 1 for set_torch_mode()`; no `strength` symbol.
* `/vendor/etc/camera/camxoverridesettings.txt` (68 lines):
  ```
  overrideFlashTorchCurrent=500
  overrideTorchCurrent=200
  overrideFrontSnapFlashCurrent=75
  overrideFrontVideoFlashCurrent=150
  ```
  These set **one fixed current per mode**, not levels. They are the only torch-related
  "props" in the vendor tree.
* `ro.oplus.auto.control.flashlight=1` (OPPO system prop) does not affect strength; it is
  an OPPO auto-flashlight policy flag.
* No vendor tag `com.oplus.flashStrengthEnable` exists in the Xiaomi HAL (string absent
  from all vendor libs; SystemUI's lookup throws and falls back to the AOSP key = 1).

### Can a prop/tag make `strengthMaximumLevel > 1`?

No, not usefully:

1. The value is **static camera metadata from the HAL**, not a property. It is set in
   `camera.qcom.so`/camx and, if absent, defaulted to 1 by
   `CameraProviderManager::fixupTorchStrengthTags()`.
2. Even if the metadata were patched to, say, 100, the slider would appear, but
   `turnOnTorchWithStrengthLevel` would hit `HidlProviderInfo::turnOnTorchWithStrengthLevel`
   → `INVALID_OPERATION` → `ERROR_ILLEGAL_ARGUMENT` → Java `IllegalArgumentException`,
   which SystemUI catches and ignores. Result: the slider moves, the light does **not**
   change (or the torch turns off if the error maps to `CameraAccessException`).
3. Adding an OPPO-style vendor tag (`com.oplus.flashStrengthEnable`) requires the HAL to
   register and publish a vendor tag section; the Xiaomi camx has no such tag and there is
   no runtime override.
4. The only real fix at HAL level would be an AIDL camera provider wrapper around the
   HIDL HAL with a strength implementation — a large separate project.

---

## 5. Recommendation for the port

**Do not chase Option A via a HAL metadata/prop hack.** On sweet it cannot work: the
camera service has no strength path for HIDL HALs, so enabling the slider only produces a
dead control (or a toggle that turns the torch off).

Two viable routes:

### Option B — daemon + custom surface (recommended for reliability)

* Port the `flashlightd` idea (binder listener is optional on sweet since strength events
  never fire): a small init service in `/vendor` or a KSU module that owns
  `/sys/class/leds/led:torch_{0,1}/brightness` and exposes a 4-step control.
* UI: a custom QS tile (long-press opens a 4-step panel) or a small app. Use channels
  `led:torch_0` + `led:torch_1` (switch_2 mask 0x3), cap at the sustained derate value —
  DT says 200/500/1000 mA thresholds and `max_brightness=500`; a safe 4-step curve is
  ~19/38/75/150 mA per channel, matching prior art.
* Runs as `user system` (node is `system:system 0664`); on enforcing builds add a
  `sysfs` write rule, on this permissive port it works as-is.
* No signature, SystemUI or framework risk.

### Option A′ — native OPPO slider look (only if the UI must be the OPPO one)

* Requires an LSPosed/Xposed hook in SystemUI:
  1. force `FlashlightControllerImpl.mLevelAdjustSupport = true` (and
     `mStrengthMaxLevel` if you want the 1/6/16/26 mapping), or hook `getCameraId()` to
     return a level > 1;
  2. replace/short-circuit the `turnOnTorchWithStrengthLevel` call in the level lambda with a
     call into the daemon (binder service or `su` helper);
  3. keep `setTorchMode` for on/off.
* This preserves the genuine `OplusQSFlashlightLevelView` slider and QS long-press UX, but
  adds an Xposed dependency and is brittle across SystemUI updates.

**Not viable:** patching `SystemUI.apk` dex (it is platform-signed; re-signing breaks
signature-level permissions). Patching `framework.jar`'s `CameraCharacteristics`/`CameraManager`
is technically possible (unsigned boot jar) but is a deep, high-risk change for a feature
that a 200-line daemon + tile already delivers.

---

## 6. Commands used (read-only)

```
adb shell dumpsys media.camera | grep -A1 'strengthMaximumLevel\|torchStrengthMaxLevel'
adb shell cat /sys/class/leds/led:torch_0/max_brightness          # 500
adb shell cat /sys/class/leds/led:flash_0/max_brightness          # 1500
adb shell ls -lZ /sys/class/leds/led:torch_0/brightness           # system:system 0664
adb shell od -An -tx1 .../qcom,led_switch_2/qcom,led-mask         # 00 00 00 03
adb shell grep -iE 'flash|torch' /vendor/etc/camera/camxoverridesettings.txt
adb pull /system_ext/priv-app/SystemUI/SystemUI.apk ; jadx --single-class ...
```
