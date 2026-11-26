# TASK-031 — Variable flashlight (QS tile + init daemon)

Device: dd89fda1 (sweetin). Recovery/sideload only. No reboot, no flash.

## State
task: TASK-031
status: done
last_verified: 2026-11-02 16:3x IST live: daemon maps Settings.Global -> led:torch_0/switch_2
  (250->250/1, 480->480/1, 100->100/1, on=0->switch 0); APK v1.2 installs and
  LevelActivity launches (Status ok, 421 ms) and drives the daemon; QS tile spec
  custom(com.starlight.torch/.TorchTile) present; single service definition in
  vendor/etc/init/starlight-torchd.rc; tree files+configs updated; du -sk = 10370778.
next_step: none. First boot must verify privapp grant, init.svc.starlight-torchd
  = running, and the tile long-press dialog. Rebuild/repack images before flashing.

## Chosen approach
Option B (custom QS tile + vendor daemon). Option A is impossible on this HAL:
provider @2.4, strengthMaximumLevel=1, no com.oplus.flashStrengthEnable vendor
tag, no prop/camxoverride exposes >1 levels, and SystemUI cannot be re-signed.

## Gating evidence
- SystemUI com.android.systemui.statusbar.policy.FlashlightControllerImpl.getCameraId()
  reads com.oplus.flashStrengthEnable[0]; if <=1 (and SDK>30) it falls back to
  FLASH_INFO_STRENGTH_MAXIMUM_LEVEL. mLevelAdjustSupport = value > 1.
- com.oplus.systemui.qs.tiles.OplusFlashlightTile.handleLongClick/handleSecondaryClick
  return handleClick() when !mLevelAdjustSupport; handleUpdateState sets
  dualTarget = mLevelAdjustSupport. So no slider/dialog.
- OPPO multi-mode helper (OplusFlashLightLevelHelper, feature
  com.oplus.systemui.enable_multimode_adjustable_flashlight) only changes level
  mapping, not the gate.
- CameraManager.turnOnTorchWithStrengthLevel(String,I)V exists (hiddenapi 0x0020,
  SDK/TEST-API); ICameraService method exists. HAL caps it at 1.

## Tree changes (/data/DNA/DNA_V2_FINAL)
- system/system/priv-app/StarlightTorch/StarlightTorch.apk  0644 0:0 system_file
  sha256 282ed6bb...b44156 (v1.2, signer Starlight Overlay)
- system/system/etc/permissions/privapp-permissions-com.starlight.torch.xml 0644
  0:0 system_file sha256 f641b868...5433 (WRITE_SECURE_SETTINGS)
- vendor/bin/starlight-torchd.sh  0755 0:0 vendor_qti_init_shell_exec
  sha256 92deb17c...dbc
- vendor/etc/init/starlight-torchd.rc 0644 0:0 vendor_configs_file
  sha256 605ac77d...d76b (service starlight-torchd via /system/bin/sh, late_start,
  user root, group root system, seclabel u:r:init:s0)
- config/system_fs_config + system_file_contexts: app dir/apk/xml entries.
- config/vendor_fs_config + vendor_file_contexts: script/rc entries.
- Removed duplicate earlier product/* attempt (product/priv-app/StarlightTorch,
  product/bin/starlight_torchd.sh, product/etc/init/starlight_torchd.rc,
  product/etc/permissions/privapp-permissions-starlight-torch.xml) and the five
  product config lines; backup at /data/DNA/v2_work/torch-product-dup-backup-20261102.

## Research sources
- https://github.com/nischay12089/OxygenOS-ColorOS-Flashlight-Intensity-Fix
  (same OPPO gate; its fix assumes HAL already exposes a slider, which sweetin
  does not).
- https://lite.duckduckgo.com/lite/?q=ColorOS+16+variable+flashlight+brightness+slider+quick+settings+torch
- https://lite.duckduckgo.com/lite/?q=Redmi+Note+10+Pro+Max+torch+brightness+slider+MIUI+13+14
  (no stock MIUI variable-torch UI found for sweet/sweetin).

## Log
- 16:00 verified CameraManager.turnOnTorchWithStrengthLevel(String,I)V in fwdex/classes2.dex (dexdump), hiddenapi 0x0020.
- 16:00 verified ICameraService turnOnTorchWithStrengthLevel exists (BLOCKED).
- 16:00 dumpsys media.camera: android.flash.info.strengthMaximumLevel = 1, torchStrengthMaxLevel = 1.
- 16:00 lshal: android.hardware.camera.provider@2.4 (no 2.6 strength API).
- 16:00 strings camera.qcom.so: no strength/torchStrength code, only overrideTorchCurrent.
- 16:00 SystemUI jadx: FlashlightControllerImpl.getCameraId(); OplusFlashlightTile gate confirmed above.
- 16:20 daemon live test: 250->250/1, 480->480/1, 100->100/1, on=0->switch 0, on=1->100/1.
- 16:24 APK v1.2 installed (pm install -r Success); am start -W LevelActivity Status ok; drove on=1/lvl=100.
- 16:30 tree integration: pushed final APK/script/rc/xml, chmod/chown/chcon; removed product duplicates and their config lines.
- 16:35 verified single service definition; du -sk /data/DNA/DNA_V2_FINAL = 10370778.
- Repo record: roms/coloros/fixes/torch-variable/{manifest.yaml,revert.sh,files/,src/} and roms/coloros/manifest.yaml entry.
- 16:40 hardened daemon with explicit PATH; re-pushed (sha 92deb17c...dbc), restarted
  live daemon (PID 14839), re-tested 321 -> torch=321/switch=1, off -> switch=0.
  Final tree du -sk = 10370778; single service definition; product/* configs clean.
