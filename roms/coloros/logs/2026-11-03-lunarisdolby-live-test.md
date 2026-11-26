# LunarisDolby live test on V3 DSU — 2026-11-03

## State
task: lunarisdolby-live-test
status: done
last_verified: 2026-11-03 15:58 — device dd89fda1 still on same boot (`sys.boot_completed=1`,
  no reboot/flash); `pm list packages | grep lunaris` empty; no `dms@` process;
  `/data` free 239M. Test evidence captured with the app installed + HAL manually run.
device: ColorOS 17 DSU V3, CP2A.260605.016 "Starlight test", Android 17, SELinux Permissive
artifacts: agents/results/lunarisdolby-live-test/ (EVIDENCE.md + 3 screenshots + dap_chain.txt)
next_step: bake the vendor-side DMS HAL start fix (see Recommendations) before enabling the
  APK on any bootable image; then repeat this test after a boot with
  `getprop init.svc.dms-hal-2-0` = running.

## Log
- 15:45 zip APK extracted, sha256 25efb4f8…; pushed to /data/local/tmp.
- 15:46 `pm install -r` -> INSTALL_FAILED_INVALID_APK "persistent app, not updateable".
- 15:47 `cmd package install-existing org.lunaris.dolby` -> success; pm path
  `/product/priv-app/LunarisDolby/LunarisDolby.apk` (37,189,305 B, sha 2e719472…).
- 15:48 app opens fine (`DolbyActivity` focused). Toggle ON -> DolbyEffectService
  crash-loop: `AudioEffect: set/get parameter error` -> checkStatus throws.
- 15:49 root cause: DMS HAL not running (`connectDolbyService failed`; hwservicemanager
  can't start `vendor.dolby.hardware.dms@2.0::IDms/default`; `start dms-hal-2-0` -> not
  found). Vendor dax-default.xml is already the 3.4 file (sha 794964ee…).
- 15:50 stopped crash loop (`pm uninstall --user 0`), then manually ran
  `/vendor/bin/hw/vendor.dolby.hardware.dms@2.0-service` -> IDms registered.
- 15:51 reinstall-existing + launch + toggle ON -> service created, param sets accepted,
  UI "On", Dynamic profile, no crash. OFF->ON cycle repeated clean at 15:54/15:56.
  `dumpsys media.audio_flinger` shows DAP_offload with 6 clients from the app pid.
- 15:57 restored pre-task state: `pm uninstall --user 0`, killed the manual HAL, removed
  temp files. No reboot, no flash, /data untouched otherwise.

## Findings
1. APK is good. It opens, attaches to the vendor DAP effect, applies profiles, and
   toggling works as soon as `IDms` is registered. Branding "LunarisDolby · Starlight" OK.
2. Install path on a live ROM = `cmd package install-existing` (system APK already baked).
   The zip APK cannot be `pm install`-ed: package is PERSISTENT and key differs.
3. Blocker is the vendor DMS HAL not auto-starting on this DSU. The app degrades into a
   persistent crash loop when the HAL is absent (it retries in DolbyEffectService.onCreate).
4. The 41f6c0f4 AudioEffect error in logs is `com.oplus.persist.multimedia`, not Dolby.
5. SELinux on this DSU is Permissive (pre-existing, goal wants enforcing).

## Recommendations (bake into tree)
- `vendor/etc/init/vendor.dolby.hardware.dms@2.0-service.rc`: add
  `interface vendor.dolby.hardware.dms@2.0::IDms default` so hwservicemanager can lazy
  start it; and make sure init actually registers `dms-hal-2-0` (currently
  `getprop init.svc.dms-hal-2-0` is empty / `start` fails).
- Add a `vendor_file_contexts` entry for `/vendor/bin/hw/vendor.dolby.hardware.dms@2.0-service`
  (currently unlabeled → matters once SELinux is Enforcing).
- Gate the APK on boot: verify `getprop init.svc.dms-hal-2-0` is running before enabling
  (the APK itself is already correct in the V3 tree).
- Optional hardening: rebuild the APK without `android:persistent="true"` so a HAL failure
  cannot crash-loop a persistent process; failure would then be a non-working toggle only.
