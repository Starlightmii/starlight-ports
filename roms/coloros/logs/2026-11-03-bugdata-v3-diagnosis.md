# V3 bug-data diagnosis — 2026-11-03

## State
task: bugdata-v3-2026-11-03
status: done
mode: READ-ONLY on live DSU system (serial dd89fda1); no reboot/flash/config change
artifact_dir: /data/DNA/v2_work/bugdata-v3-2026-11-03 (on device)
build: CP2A.260605.016 Starlight test — ro.gsid.dsu_slot=dsu, gsid.image_running=1,
  sys.boot_completed=1, uptime 52 min at start
last_verified: adb shell id -> uid=0(root); getprop ro.build.fingerprint (all 7 partitions
  identical); dumpsys statusbar -> mIcons=; vintf/Build.java -> verifyBuildAtBoot
next_step: apply tree changes listed per issue; recover/locate the V2 build tree
  (/data/DNA/DNA_V2_FINAL is NOT present on the device any more — see RISK)

## Critical environment findings
- /data/DNA/DNA_V2_FINAL does NOT exist on the device now (`ls /data/DNA` -> only v2_work).
  Only pulled fragments remain on host: /tmp/opencode/v2 (952M: props, APKs, framework.jar).
- /data/media/0/DNA/DNA_DNA_PORT_ROM is also absent on the device (no donor *.img).
- Logcat main buffer wraps every 1-2 min because org.lunaris.dolby crashes ~2x/second,
  so boot-time messages are gone; /sys/fs/pstore is empty.
- Clock/RTC is inconsistent across boot phases (entries at 01-01-1970, 03-16-1973,
  2026-11-03). Cosmetic in logs, but breaks time-based correlation.

## Issue 1 — "Internal problem with your device" dialog
Evidence:
- All seven fingerprints are identical:
  Redmi/sweetin/sweetin:17/CP2A.260605.016/Starlight-test:user/release-keys
  (ro.build / system / vendor / product / odm / system_ext / bootimage).
- Non-issue: ro.bootimage.build.type=userdebug vs ro.build.type=user (Build.isBuildConsistent
  in this ROM does not compare types/fingerprints at all).
- Decompiled framework (/tmp/opencode/v2/fw_build/sources/android/os/Build.java:375):
  `isBuildConsistent()` -> `VintfObject.verifyBuildAtBoot()`; on failure logs
  "Vendor interface is incompatible, error=N" and ActivityManagerService shows the dialog.
- Current logcat has no such line (rotated); dmesg shows repeated VINTF/control-message
  failures: vendor.dolby.hardware.dms@2.0::IDms, vendor.qti.hardware.perf2.IPerf,
  android.hardware.secure_element@1.2::ISecureElement/SIM1,
  aidl/vendor.qti.gnss.ILocAidlGnss, aidl/vendor.oplus.hardware.cwb.ICwbService.
Diagnosis: the dialog is NOT a fingerprint mismatch any more; it is VINTF
  (framework compatibility matrix vs device manifest) failing on donor-vs-sweet HALs.
Tree change: align VINTF — either add the missing HAL entries to
  vendor/etc/vintf/manifest.xml (where the HAL exists) or relax/remove the requirements
  in system/etc/vintf/compatibility_matrix.xml (donor matrix). Capture the error number at
  next boot: `logcat -b all | grep "Vendor interface is incompatible"`.
  Not fixable by props; `persist.sys.agingtest` suppresses it but is not a fix.

## Issue 2 — status bar: battery "not showing", right icons missing
Evidence:
- Screenshot 00-current: clock left, no wifi/signal/battery at right; green charging
  capsule near the punch-hole (AC powered=true, level 88).
- Shade screenshot 02: same status bar shows "4G", signal bars, battery 88 + charging
  bolt, right-aligned -> the icon views exist and are laid out correctly.
- `dumpsys statusbar` -> mIcons= (no notification icons); mDisabled1=0x0.
- On light backgrounds clock turns black but the right cluster stays white -> invisible.
Diagnosis: right-side system icons are tinted white regardless of light-status-bar
  appearance (dark-icon tint region not applied to the right cluster); the green pill is
  the ColorOS charging capsule at the cutout, not the battery icon.
Tree change: inspect SystemUI light-bar/dark-icon handling and the status-bar overlays
  (oplus.frameworkres.overlay.display.product, StarlightAnimOverlay); verify the custom
  cutout overlay (49dp circle) does not truncate the tint area. No prop fix.

## Issue 3 — LunarisDolby crash loop
Evidence (789 dropbox crashes; restarts ~2x/s; keeps com.qti.phone/system_server busy):
  java.lang.RuntimeException: Unable to create service
    org.lunaris.dolby.service.DolbyEffectService
  Caused by: java.lang.RuntimeException: AudioEffect: set/get parameter error
    at android.media.audiofx.AudioEffect.checkStatus(AudioEffect.java:1510)
    at org.lunaris.dolby.audio.HiddenAudioEffectApi.checkStatus(HiddenAudioEffectApi.kt:112)
    at ...DolbyAudioEffect.setIntParam(...) / setDsOn(...)
    at ...DolbyRepository.applySavedState(...) / DolbyEffectService.onCreate(...)
  apk: /product/priv-app/LunarisDolby/LunarisDolby.apk (persistent, auto-restart)
Diagnosis: same v2 root cause — audio_effects.xml exposes only DAP_offload (libhwdap,
  no dap_cpdp_*), app uses CPDP setParameter -> IllegalStateException. libswdap has the
  CPDP handlers but a different effect UUID, so a direct swap is rejected.
Tree change: remove/disable org.lunaris.dolby for V4 (or ship a matching DAP effect);
  removing it alone reclaims most of the CPU/lag and 789 crash records.

## Issue 4 — torch only on/off, no variable torch
Evidence:
- settings global starlight_torch_on=0, starlight_torch_level=65;
  init.svc.starlight-torchd=running; /vendor/bin/starlight-torchd.sh supports 1..500
  and applies led:torch_0 + led:switch_2; current sysfs 200/300, switch_2=0.
- /system/priv-app/StarlightTorch (com.starlight.torch v1.2) HAS a LevelActivity with
  SeekBar writing starlight_torch_level; it is both LAUNCHER and QS_TILE_PREFERENCES.
- QS tile com.starlight.torch/.TorchTile is in the tile list (custom(...)); tapping only
  toggles. Drawer icon is a blank white square (missing/broken icon resource).
Diagnosis: variable brightness exists, but only in LevelActivity (app icon / long-press
  tile); the tile itself is on/off. The blank icon makes the app undiscoverable.
Tree change: fix the app icon (ic_torch), add explicit "brightness" affordance to the
  tile (long-press already resolves to LevelActivity), and consider reading the level via
  `settings get global` rather than stat/polling settings_global.xml (SettingsProvider
  flush latency can make slider changes appear ignored).

## Issue 5 — remove OPPO camera
Evidence: com.oplus.camera = /my_product/app/OplusCamera/OplusCamera.apk; launched
  com.oplus.camera/.Camera -> immediate crash:
  java.lang.NoClassDefFoundError: Lcom/oplus/ocs/camera/appinterface/adapter/CameraAdapterUtils;
  (CameraUnitUtils.java:2) -> "has crashed too many times" (5 dropbox crashes).
  Working camera: com.google.android.GoogleCameraEngR18F1 (/oem/app/GCamera) — launches,
  live preview confirmed (screenshot 05b).
Tree change: delete /my_product/app/OplusCamera; also remove
  com.oplus.engineercamera (/system_ext/app/OplusCommercialEngineerCamera) and
  com.oplus.engineermode (/system_ext/app/OplusCommercialEngineerMode); keep
  com.android.cameraextensions (AOSP CameraExtensionsProxy). Leave GCam as default.

## Issue 6 — remove "Starlight test" from About
Evidence: About device shows "PMA120_17.0.0.106(CN01) Starlight test".
  Props:
  - ro.build.display.id.show = PMA120_17.0.0.106(CN01) Starlight test   <- About line
  - persist.sys.oplus.ota_ver_display = PMA120_17.0.0.106(CN01) Starlight test
  - ro.build.display.id = CP2A.260605.016 Starlight test
  (fingerprint build-id tag is "Starlight-test", valid and separate)
Tree change: set ro.build.display.id.show (my_manifest/build.prop) to
  "PMA120_17.0.0.106(CN01)" (or a release tag), and clear/replace
  persist.sys.oplus.ota_ver_display — persisted props live in /data/property, so the
  build.prop default is ignored once set; add a boot-time reset or clear it before release.
  Optionally set ro.build.display.id = CP2A.260605.016.

## Issue 7 — Circle to Search not working
Evidence: com.google.android.googlequicksearchbox (Velvet) installed at
  /my_product/priv-app/Velvet, enabled; `am start -a android.intent.action.ASSIST`
  opens GoogleAppActivity. BUT:
  - `settings get secure assistant` -> null
  - `dumpsys role`: android.app.role.ASSISTANT has no holders (only fallback_enabled=true)
Diagnosis: no app holds the ASSISTANT role, so long-press-home / CTS has no target.
Tree change: grant ASSISTANT role to com.google.android.googlequicksearchbox at first boot
  (default-role config in framework overlay / RoleManager config, or a setup step), and
  verify the nav-bar long-press gesture is mapped to assist in SystemUI config.

## Issue 8 — remove CN keyboard, keep Gboard
Evidence: `ime list -a -s` -> com.sohu.inputmethod.sogouoem/.SogouIME and
  com.google.android.inputmethod.latin/...LatinIME; default = Gboard. Sogou running
  (175 MB RSS) and present in enabled_input_methods.
  apk: /my_product/app/SogouInput_U_Product/SogouInput_U_Product.apk
  Also installed: com.oplus.securitykeyboard (/my_stock/app/OplusSecurityKeyboard) —
  not an IME, leave it unless the security keyboard UI is unwanted.
Tree change: delete /my_product/app/SogouInput_U_Product and remove the Sogou entry from
  enabled_input_methods defaults; keep /oem/app/LatinImeGoogle.

## Issue 9 — remove System updates from Settings
Evidence: Settings -> System & update page (Settings$SystemDashboardActivity) shows
  "System updates / Update device"; About device shows "Version up to date".
  Packages: com.oplus.ota (/system_ext/app/OTA), com.oplus.sau
  (/system_ext/app/SystemAppUpdateService), com.oplus.sauhelper
  (/system_ext/app/SAUHelper), com.oplus.cota (/my_stock/priv-app/Cota).
  Settings fragments/keys: res/xml/system_dashboard_fragment.xml ->
  software_update_category, system_update_settings; res/xml/system_settings_preference.xml
  -> pref_software_update; res/xml/oplus_uss_system_update_fragment.xml;
  com.oplus.settings.IsGotaOrOtaActivity.
  (android.settings.SYSTEM_UPDATE_SETTINGS currently resolves to
  com.google.android.gms/.update.SystemUpdateActivity.)
Tree change: delete the four OTA packages and remove the update preferences/entries from
  Settings res/xml (system_dashboard_fragment.xml, system_settings_preference.xml) and
  the About-page update card, or hide them via config overlay.

## Issue 10 — remove Screen-off gestures (Gestures & Motion)
Evidence: Settings -> System & update shows a "Gestures" entry; gesture dashboard is
  res/xml/gestures.xml (fragments: DoubleTapPowerSettings, DoubleTapScreenSettings,
  DoubleTwistGestureSettings, PickupGestureSettings, PreventRingingGestureSettings,
  TapScreenGestureSettings, SystemNavigationGestureSettings, ...), key gesture_settings
  in system_dashboard_fragment.xml. Backing app: com.oplus.gesture
  (/system_ext/app/OplusGestureUI) exposing ScreenOffGestureList / AONGestureMenuActivity.
Tree change: remove the "Gestures" entry (gesture_settings) from
  system_dashboard_fragment.xml and/or the screen-off items from res/xml/gestures.xml;
  optionally delete com.oplus.gesture (dead entries otherwise remain).

## Issue 11 — HD calls / IMS
Evidence:
- SIM1 Vi India LTE HOME (IN_SERVICE); IMS vendor daemons running (ims_rtp_daemon,
  imsdatadaemon, imsqmidaemon, vsimservice).
- org.codeaurora.ims/.ImsService crashCount=6; process not running; startRequested=true.
- Crashes inside com.qti.phone process:
  java.lang.RuntimeException: Unable to create service org.codeaurora.ims.ImsService
  Caused by: java.lang.IllegalStateException: telephony service is null.
  (partial stack: ImsRadioHalFactory.isAidlHalAvailable:45 -> newImsRadioHal:60 ->
   ImsSenderRxr.<init>:1014 -> ImsSubController -> ImsService.setup:42)
- `ImsServiceProxy is not ready to accept commands` in ImsManagerIM.
Diagnosis: the AIDL IMS service crashes at boot before telephony is published; no IMS
  module is installed (/data/adb empty). Identical to the v1 issue fixed by the
  sweetin_coloros17_ims_radio_hidl v1.4 module (hybrid ims.apk + patched
  libimsmedia_jni.so bound into com.qti.phone's zygote namespace).
Tree change: bake the v1.4 hybrid IMS APK + patched lib into the tree (or make
  com.qti.phone start after telephony and retry); a prop change alone will not fix it.

## Issue 12 — CPU/GPU/RAM (lag)
Evidence: load 5.14/5.13/5.22 (8 cores); swap 1.0 GB used, 143 MB free RAM;
  `dumpsys cpuinfo`: system_server 47% (33u/14k), surfaceflinger 27%, launcher 10%,
  logd 7.7%, audioserver 7.1%, SystemUI 6.8%, kswapd0 1.6%, kworker threads ~1.5%.
  governors: schedutil on cpu0..7.
Diagnosis: lag is dominated by the Dolby crash loop (2 restarts/s + 789 dropbox writes)
  and memory pressure/kswapd, not by GPU throttling.
Tree change: remove Dolby (issue 3); re-check load after removal. Consider debloating
  background apps (Sogou, themestore, sceneservice) for RAM.

## Issue 13 — remove "OS Testing" app
Evidence: drawer icon "OS Testing" (ColorOS logo) -> package com.oplus.logtrial
  = /system_ext/app/LogTrialCommercial/LogTrialCommercial.apk (v17.13.12);
  strings: "OS Testing is an app that lets you submit feedback...".
Tree change: delete /system_ext/app/LogTrialCommercial.

## Issue 14 — additional bugs
- init SIGABRT loop every ~5 s: /system/bin/init second_stage, 89 tombstones; dmesg shows
  the matching 5 s cadence of `Control message: Could not find
  vendor.dolby.hardware.dms@2.0::IDms/default` -> init forks/execs a missing Dolby DMS HAL
  registration. Removing the Dolby stack also removes this loop.
- Missing HALs at runtime (VINTF): vendor.qti.hardware.perf2.IPerf,
  android.hardware.secure_element@1.2::ISecureElement/SIM1, ILocAidlGnss,
  vendor.oplus.hardware.cwb.ICwbService (also issue 1).
- StarlightTorch launcher icon renders as a blank white square (drawer screenshot).
- com.android.se SecureElementService had an ANR at boot (dumpsys "Last ANR service").
- 789 org.lunaris.dolby + 5 com.oplus.camera system_app_crash records in dropbox.
- RTC timestamp jumps (1970-01-01 / 1973-03-16 / 2026-11-03) across logs.

## Screenshots (device paths)
/data/DNA/v2_work/bugdata-v3-2026-11-03/screenshots/
  00-current-135442.png        home: status bar with missing right icons + green capsule
  02-statusbar-shade.png       shade: 4G/signal/battery+bolt present at right
  03-dolby.png                 after Dolby launch -> back to launcher (crash)
  05-oppo-camera.png           after OPPO camera launch -> launcher (crash)
  05b-gcam.png                 GCam live preview (working camera)
  05c-appdrawer.png            app drawer: OS Testing, Camera, blank Starlight Torch icon
  06-about-phone.png           About device: PMA120_17.0.0.106(CN01) Starlight test
  07-assist-test.png           ASSIST intent -> Google app (no role holder)
  09-system-update.png         SYSTEM_UPDATE_SETTINGS -> GMS update activity
  09-10-system-update-gestures.png  Settings System & update page (System updates + Gestures)
  10-gestures.png              mis-tap landed on Repair mode
  13-os-testing.png / 13b-after-tap.png  OS Testing (com.oplus.logtrial)

## Log/evidence files (device)
/data/DNA/v2_work/bugdata-v3-2026-11-03/logs/
  fingerprints.txt, statusbar.txt, role-assistant.txt, settings-assist-ime.txt,
  cpuinfo.txt, meminfo.txt, ims-service.txt
