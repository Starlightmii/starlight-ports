#!/system/bin/sh
# Fixed version of the owner's aod-fix.sh. The original had the first two commands glued on one line
# ("settings put secure Setting_AodEnable 1 settings put secure Setting_AodSwitchEnable 1"), which passes
# garbage arguments to `settings` and sets neither key correctly.
# Run as root or via adb shell on the booted ROM. AOD on sweet is AMOLED-capable; these keys are OPLUS Settings keys.
put() { settings put secure "$1" "$2"; }
put Setting_AodEnable 1
put Setting_AodSwitchEnable 1
put Setting_AodEnableImmediate 1
put Setting_AodUserSetTime 0
put Setting_AodUserEnergySavingSet 0
put Setting_AodAdditionalTime 1
put Setting_AodAdditionalNotification 1
put Setting_AodAdditionalBattery 1
put Setting_AodAdditionalDate 1
put Setting_AodAdditionalLunar 1
put Setting_AodAdditionalUV 1
put Setting_AodSceneInfoSwitchEnable 1
put Setting_AodSceneMusicSwitchEnable 1
put Setting_Sub_AodSwitchEnable 1
put Setting_Sub_AodEnableImmediate 1
put Setting_Sub_AodFullScreen 1
put Setting_Sub_AodUserEnergySavingSet 0
put oplus_keyguard_panoramic_aod_support 1
put oplus_keyguard_panoramic_aod_all_day_support 1
put oplus_keyguard_workshop_aod_support 1
put aod_media_support 1
put full_screen_aod 1
put Setting_AodStyleInfo '{"type":2,"uuid":""}'
put panoramic_aod_enable 1
put panoramic_aod_rate 2000
put sub_display_aod_on_to_doze_switch 1
echo "AOD settings written. Reboot or toggle Settings > Lock screen > Always-on display."
