# Torch intensity diagnosis (ColorOS 17 sweetin)

## State
task: torch-intensity-diag
status: done
last_verified:
- `adb -s dd89fda1 shell dumpsys activity service com.android.systemui/.SystemUIService` ->
  FlashlightController state: mCameraId=0, mFlashlightEnabled=false, mTorchAvailable=true,
  mFlashlightLevel=0, mAdjustLevelSupport=false, memoryFlashLightLevel=2
- `dumpsys media.camera` device 0 -> android.flash.info.strengthMaximumLevel = 1
- `input tap` on QS flashlight tile -> cameraserver "Torch for camera id 0 turned on for
  client PID 14076" (systemui); sysfs led:switch_2 0->1, led:torch_0 500->200
- sysfs write matrix 100/500 on both torch_* nodes -> read-back exact, no errors
- long-press (1200 ms) on tile -> torch OFF, no slider/dialog (mAdjustLevelSupport=false)
- restored led:torch_0=300 led:torch_1=300, switch_2=0

next_step: none — diagnosis complete; see FINDINGS.md for the change options.

## Log
- 17:13 adb root uid=0, build PLQ110_17.0.0.100(SP01CN01), device sweet
- 17:13 baseline led:torch_0=200 led:torch_1=300 max=500/500
- 17:15 `cmd statusbar click-tile` builtin flashlight -> no-op (only TileServices work)
- 17:15 UI tap on OplusFlashlightTile -> torch ON (pid 14076); switch_2=1, torch_0=200
- 17:16 long-press 1200ms -> torch OFF, no level UI
- 17:16-17:20 sysfs writes 100/500 both nodes -> exact read-back; HAL rewrites torch_0=200 on enable and never touches torch_1
- 17:21 SystemUI.apk dex grep -> FlashlightControllerImpl / OplusFlashlightTile / FlashlightTileEx / FlashlightRepositoryImpl present
- 17:22 jadx FlashlightControllerImpl.getCameraId(): mLevelAdjustSupport = FLASH_INFO_STRENGTH_MAXIMUM_LEVEL > 1, else vendor tag com.oplus.flashStrengthEnable > 1
- 17:23 jadx OplusFlashlightTile.handleLongClick(): `if (!mLevelAdjustSupport) { handleClick(); return; }`
- 17:24 camxoverridesettings.txt: overrideTorchCurrent=200, overrideFlashTorchCurrent=500 (fixed single current)
- 17:25 grep camera.qcom.so -> no com.oplus.* vendor tags, no TorchStrength keys
- 17:27 flag com.android.systemui.flashlight_strength default true (AOSP slider path, not the wired tile)
- 17:28 node perms: led:torch_0/brightness system:system 0644, SELinux Permissive
- 17:29 write while torch ON 100 -> still 100 after 5 s (HAL does not rewrite)
- 17:30 restored 300/300, torch off, QS collapsed, /data/local/tmp/cam_dump.txt removed
