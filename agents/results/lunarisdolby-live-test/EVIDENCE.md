# LunarisDolby live test — raw evidence (2026-11-03, device dd89fda1)

Device: ColorOS 17 DSU V3, CP2A.260605.016 "Starlight test", boot_completed=1.
Pre-test state: `org.lunaris.dolby` NOT installed for user 0; codePath
`/product/priv-app/LunarisDolby` (system pkg present, uninstalled for user).

## 1. Install attempts
```
$ pm install -r /data/local/tmp/lunaris.apk      # zip APK 47,835,220 B sha256 25efb4f8…
Failure [INSTALL_FAILED_INVALID_APK: Package org.lunaris.dolby is a persistent app.
Persistent apps are not updateable.]

$ cmd package install-existing org.lunaris.dolby
Package org.lunaris.dolby installed for user: 0
$ pm path org.lunaris.dolby
package:/product/priv-app/LunarisDolby/LunarisDolby.apk   # 37,189,305 B sha256 2e719472…
```
The on-device baked APK is the Starlight-signed v2.0 rebuild already recorded in
`roms/coloros/fixes/lunarisdolby-v2/`. The zip APK cannot replace it: (a) package is
flagged PERSISTENT, (b) different signing key.

## 2. UI opens, toggle crashes when the Dolby DMS HAL is not running
`am start -W -n org.lunaris.dolby/.ui.DolbyActivity` -> Status: ok (screenshot 01).
Tapping "Use Dolby Atmos" ON produced:

```
11-03 15:48:49.236 27657 E AndroidRuntime: FATAL EXCEPTION: main
11-03 15:48:49.236 27657 E AndroidRuntime: Process: org.lunaris.dolby, PID: 27657
11-03 15:48:49.236 27657 E AndroidRuntime: java.lang.RuntimeException: Unable to create
  service org.lunaris.dolby.service.DolbyEffectService
  Caused by: java.lang.IllegalStateException: AudioEffect.checkStatus unavailable via reflection
    at org.lunaris.dolby.audio.HiddenAudioEffectApi.checkStatus(HiddenAudioEffectApi.kt:112)
    at org.lunaris.dolby.audio.DolbyAudioEffect.setIntParam(DolbyAudioEffect.kt:53)
    at org.lunaris.dolby.audio.DolbyAudioEffect.setDsOn(DolbyAudioEffect.kt:37)
    at org.lunaris.dolby.data.DolbyRepository.applySavedState(DolbyRepository.kt:131)
    at org.lunaris.dolby.service.DolbyEffectService.onCreate(DolbyEffectService.kt:76)
  Caused by: java.lang.RuntimeException: AudioEffect: set/get parameter error
    at android.media.audiofx.AudioEffect.checkStatus(AudioEffect.java:1510)
```
Persistent process restarted and crashed repeatedly:
`ActivityManager: Process org.lunaris.dolby has crashed too many times, killing!`

Root cause in the same window:
```
E DlbEffectContext: connectDolbyService : Connect to Dolby Native Service failed
E DlbDapEffectContext: Failed to connect dolby service
hwservicemanager: Tried to start vendor.dolby.hardware.dms@2.0::IDms/default as a lazy
  service, but was unable to.
init: Control message: Could not find 'vendor.dolby.hardware.dms@2.0::IDms/default'
  for ctl.interface_start
```
`getprop init.svc.dms-hal-2-0` is empty and `start dms-hal-2-0` -> "Unable to start
service 'dms-hal-2-0'". The rc file exists at
`/vendor/etc/init/vendor.dolby.hardware.dms@2.0-service.rc` but declares no `interface`
line and init has not registered it.

## 3. Manual HAL start fixes everything
```
$ setsid /vendor/bin/hw/vendor.dolby.hardware.dms@2.0-service &
I DolbyManagerService: onFirstRef
I HidlServiceManagement: Registered vendor.dolby.hardware.dms@2.0::IDms/default
I DolbyManagerSvc: Registered IDms vendor service success!
```
Reinstall existing APK, launch, toggle ON:
```
D DolbyEffectService: Dolby effect service created
D DolbyEffectService: Devices added: [M2101K6I ×8]
D DolbyEffectService: Device state memory disabled, applying saved state
I AudioEffect(5888): set() 0x… OK effect: DAP_offload id: 92635 … pid 5888
D DlbDlbEffect: handle_EFFECT_CMD_SET_PARAM()
```
No exception, no tombstone, app stays foreground, UI reads "On", profile "Dynamic"
(screenshots 02, 03). OFF→ON cycle repeated without crash.

Live effect chain while playing:
```
dumpsys media.audio_flinger
  - name: DAP_offload
  - implementor: Dolby Laboratories
    6 Clients: 5888 100 yes yes / … 
    Input/Output: 01920 frames 48000 Hz 3 ch PCM_FLOAT
```
(pid 5888 = org.lunaris.dolby, so the DAP effect is attached to the active output.)

Vendor side was already up to date: `/vendor/etc/dolby/dax-default.xml` on the DSU is
the 3.4 file, sha256 `794964eedb92…` (matches the LunarisDolby v2 zip). The APK alone is
correct; nothing needed to be written to read-only /vendor.

## 4. Not LunarisDolby
`AudioEffect: set(): AudioFlinger could not create effect 41f6c0f4-…` belongs to
`com.oplus.persist.multimedia` (pid 7063), OPLUS Audiox, and is present independently.
SELinux is `Permissive` on this DSU (goal requires enforcing) — pre-existing.
`traced` crash loop + `/system/bin/init second_stage` tombstones are pre-existing.

## 5. Final state restored
`pm uninstall --user 0 org.lunaris.dolby` -> Success; HAL process killed;
`/data/local/tmp/lunaris.apk` + temp dumps removed; `/data` free 239M.
