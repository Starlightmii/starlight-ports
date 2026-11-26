# State
task: aod-cos17-settings-entry
status: done
last_verified: 2026-11-06 17:59 — applied `sweet-rom-porting/scripts/fixed-aod-fix.sh` to device dd89fda1; AodHomeActivity now renders the ColorOS 17 layout ("Full-screen AOD / Partial screen / Display settings / Seamless"); screen-off (`input keyevent 26`) enters `mWakefulness=Dozing`, AOD clock/date/battery/notification visible in screencap; `pidof com.android.systemui`=11459 and `pidof com.oplus.aod`=9592 after the test; logcat has no new FATAL/ANR for either package.
next_step: none for the live device. Optional next build: bake `roms/coloros/fixes/aod-cos17/starlight-aod.{sh,rc}` into vendor (reuse the starlight-cts init-service pattern) so a data wipe does not lose the keys.

## Root cause
ColorOS 17 AOD is **not** a Settings fragment and **not** a different APK activity. `com.oplus.aod` chooses between the legacy AOD home and the ColorOS 17 home from secure feature gates. On this port the gates were 0, so even the newer APK (17.001.0024) rendered the legacy layout.

Verified gate behaviour (AodHomeActivity, app force-stopped + relaunched after each write):
| secure key | value | result |
|---|---|---|
| `oplus_keyguard_panoramic_aod_support` | 1 | new home: "Full-screen AOD / Partial screen", "Display settings" |
| `oplus_keyguard_workshop_aod_support` | 1 | adds the "Seamless" section |
| `full_screen_aod` | 1 (alone) | no UI change |
| all 26 keys from `fixed-aod-fix.sh` | full set | complete ColorOS 17 AOD home |

## Why the APK/entry route was a red herring
- `com.android.settings` has no AOD fragment/activity. Its dex references `com.oplus.aod` only in `FlipScreenFeatureRecommendedController`, `HomepagePreSearchRecommend`, `RecoveryDataHelper`, `SearchRecommendKeyIdMapper`.
- Settings → "Home screen, Lock screen & style" opens `com.oplus.wallpapers/.personal.PersonalActivity`; its `AODCardView.e0` hardcodes `com.oplus.aod.activity.AodEntryActivity` → `AodHomeActivity` (or `RamlessHomeActivity`).
- Settings search "aod" also resolves to `com.oplus.aod/.activity.AodHomeActivity`.
- 17.001.0021 and 17.001.0024 have identical activities and identical AodHomeActivity UI (temporary downgrade test, `/tmp/screen_old_home.png` vs `/tmp/screen2.png`). 0024 is restored as the active updated system app.

## Applied change (device, 26 keys)
`sweet-rom-porting/scripts/fixed-aod-fix.sh` (the authoritative copy; `My Collected data/aod-fix.sh` has the first two commands glued):
- AOD enable/prefs: `Setting_AodEnable`, `Setting_AodSwitchEnable`, `Setting_AodEnableImmediate`, `Setting_AodUserSetTime`, `Setting_AodUserEnergySavingSet`, `Setting_AodAdditional{Time,Notification,Battery,Date,Lunar,UV}`, `Setting_AodScene{Info,Music}SwitchEnable`
- sub-display: `Setting_Sub_Aod{SwitchEnable,EnableImmediate,FullScreen,UserEnergySavingSet}`
- ColorOS 17 gates: `oplus_keyguard_panoramic_aod_support`, `oplus_keyguard_panoramic_aod_all_day_support`, `oplus_keyguard_workshop_aod_support`, `aod_media_support`, `full_screen_aod`, `panoramic_aod_enable`, `panoramic_aod_rate`, `sub_display_aod_on_to_doze_switch`
- style: `Setting_AodStyleInfo={"type":2,"uuid":""}`

## Evidence (commands)
- `adb shell settings list secure | grep -iE 'aod|panoramic|keyguard'` → before/after snapshots, `/tmp/aodwork/before_all_aod.txt`.
- `adb shell am start -n com.oplus.aod/.activity.AodHomeActivity` + screencap → `/tmp/screen_panoramic_fresh.png` (panoramic only), `/tmp/screen_pano_workshop.png` (+ workshop), `/tmp/screen_final_aod.png` (full set).
- `adb shell input keyevent 26; dumpsys power | grep mWakefulness=` → `mWakefulness=Dozing`; screencap `/tmp/screen_aod_lockscreen.png` shows the AOD clock.
- `adb shell pidof com.android.systemui` → 11459 (alive); `logcat -b crash` shows only an unrelated old `com.oplus.aiunit` crash.

## Log
- 2026-11-06 device online, root uid=0; pm list shows com.android.settings + com.oplus.aod only
- 2026-11-06 AodSettingsDisplayActivity launches fine, RESUMED
- 2026-11-06 Settings dex has no AOD fragment; entry route is wallpapers AOD card / Settings search → AodHomeActivity
- 2026-11-06 downgrade to /oem 17.001.0021 → same UI; restore 17.001.0024
- 2026-11-06 12 gates on → new ColorOS 17 home; restore → legacy home (gate hypothesis proven)
- 2026-11-06 `full_screen_aod=1` alone → no change
- 2026-11-06 `oplus_keyguard_panoramic_aod_support=1` alone → Full-screen/Partial screen home
- 2026-11-06 `oplus_keyguard_workshop_aod_support=1` → Seamless section appears
- 2026-11-06 applied full fixed-aod-fix.sh → all 26 keys read back correctly
- 2026-11-06 screen-off test → Dozing, AOD renders, SystemUI/AOD alive, no new crashes
