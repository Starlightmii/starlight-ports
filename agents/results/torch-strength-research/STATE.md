## State
task: torch-strength-research
status: done
last_verified: 2026-11-02 adb dumpsys media.camera -> 9 cameras, every strengthMaximumLevel=1, torchStrengthMaxLevel=1, singleStrengthMaxLevel=1; lshal -> only android.hardware.camera.provider@2.4 HIDL; /vendor/lib64/hw has only camera.provider@2.4-impl.so + camera.qcom.so; camera.qcom.so strings have set_torch_mode/HandleTorch but no strength; LineageOS android_device_xiaomi_sweet proprietary-files.txt L92 imports vendor/lib64/hw/camera.qcom.so, L246 camxoverridesettings.txt; LineageOS 24 SystemUI FlashlightRepository.kt L106-110 gates slider on maxLevel>1
next_step: none (research complete). Implementation already exists in roms/coloros/fixes/torch-variable v1.2 (Starlight Torch tile + starlight-torchd sysfs daemon, verified live).

## Log
- 2026-11-02 v1: HIDL 2.4 camx reports strength=1; sysfs 0-500 mA works; OPPO SystemUI slider gated on strength>1.
- 2026-11-02 v2: AOSP AidlProviderInfo.cpp L756-771 forwards turnOnTorchWithStrengthLevel to AIDL ICameraDevice; HidlProviderInfo.cpp L824-830 returns INVALID_OPERATION; HIDL ICameraDevice@3.5/3.6/3.7 have no torch methods.
- 2026-11-02 v2: CameraProviderManager.cpp L1715-1795 defaults FLASH_INFO_* and FLASH_SINGLE/TORCH_STRENGTH_* to 1; CameraService.cpp L2960 maps INVALID_OPERATION(-ENOSYS) to ERROR_ILLEGAL_ARGUMENT.
- 2026-11-02 v2: ICameraDevice.aidl L276-349 defines setTorchMode / turnOnTorchWithStrengthLevel / getTorchStrengthLevel; level linear 1..N, resets to default on off.
- 2026-11-02 v2: FlashDim Camera.kt L33/L67/L86 uses FLASH_INFO_STRENGTH_MAXIMUM_LEVEL and turnOnTorchWithStrengthLevel; Tiramisu MainFragment.kt L80-84 hides slider unless >1.
- 2026-11-02 v2: FlashDim issue #2 maintainer: "most custom OSs do not seem to support flashlight dimming"; LineageOS user reports only 1 level after switching.
- 2026-11-02 v2: root/sysfs apps: GodlyTorch Utils/Utils.kt L33/L53/L60 uses libsuperuser Shell.SU + max_brightness; TorchElos PocoSysfsTorchEngine.kt L15-36 writes led:torch_0 + led:switch_0 via execSu; Opflashcontrol 0-500 root app.
- 2026-11-02 v2: QTI camera-kernel cam_flash_dev.h L135-152 only has flash_op_current/flash_max_current/torch_op_current/torch_max_current; camxflashdata.cpp L294-299 builds CSLFlashInfoCmd; no strength field in the kernel interface.
- 2026-11-02 v2: device sysfs recheck: torch_0 max=500 brightness=500, torch_1 max=500 brightness=300, switch_2=1, trigger=switch2_trigger, nodes system:system 0644 (not 0664).
- 2026-11-02 v2: device went offline again (adb: no devices) after the 9-camera dumpsys; no further on-device checks possible.
- 2026-11-02 verdict: no published AOSP/LineageOS/GSI sweet ROM reports >1; the API path is HIDL-blocked and metadata defaults to 1. Variable torch on sweet is real but sysfs-only (0-500 mA). No prop/camx override/vendor tag can enable the API; faking max>1 yields a dead slider. Our port's Starlight Torch is the correct implementation.
