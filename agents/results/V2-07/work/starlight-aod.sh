#!/system/bin/sh
# Starlight - ColorOS 17 AOD enabler + panel-HAL workaround (sweetin).
# Runs at sys.boot_completed=1 from starlight-aod.rc.
#
# Two jobs:
#   1) one-time ColorOS 17 AOD feature gates (marker-guarded, keeps the user's
#      later AOD choices).
#   2) every boot: keep the "all-day panoramic AOD" runtime flag set.
#
# Why (2) exists: SmoothTransitionController derives isSupportPanoramicAllDay
# from panel-feature 217 of vendor.oplus.hardware.displaypanelfeature. That HAL
# is not present on the Xiaomi vendor partition, so the flag is always false and
# AodUpdateManager arms a 5000 ms hide alarm: the AOD disappears 5 s after
# screen-off. The flag lives in SystemUI memory only, so it is re-applied every
# 30 s (this also covers SystemUI restarts). The dumpsys needs SystemUI's main
# thread; while the panel is dozing SystemUI is frozen and the call times out,
# which is harmless - the loop simply retries.

MARKER=/data/system/starlight-aod.done
SECURE() { settings put secure "$1" "$2"; }

# ---- one-time ColorOS 17 AOD feature gates ----
if [ ! -f "$MARKER" ]; then
  SECURE Setting_AodEnable 1
  SECURE Setting_AodSwitchEnable 1
  SECURE Setting_AodEnableImmediate 1
  SECURE Setting_AodUserSetTime 0
  SECURE Setting_AodUserEnergySavingSet 0
  SECURE Setting_AodAdditionalTime 1
  SECURE Setting_AodAdditionalNotification 1
  SECURE Setting_AodAdditionalBattery 1
  SECURE Setting_AodAdditionalDate 1
  SECURE Setting_AodAdditionalLunar 1
  SECURE Setting_AodAdditionalUV 1
  SECURE Setting_AodSceneInfoSwitchEnable 1
  SECURE Setting_AodSceneMusicSwitchEnable 1
  SECURE Setting_Sub_AodSwitchEnable 1
  SECURE Setting_Sub_AodEnableImmediate 1
  SECURE Setting_Sub_AodFullScreen 1
  SECURE Setting_Sub_AodUserEnergySavingSet 0
  SECURE oplus_keyguard_panoramic_aod_support 1
  SECURE oplus_keyguard_panoramic_aod_all_day_support 1
  SECURE oplus_keyguard_workshop_aod_support 1
  SECURE aod_media_support 1
  SECURE Setting_AodStyleInfo '{"type":2,"uuid":""}'
  SECURE panoramic_aod_rate 2000
  SECURE sub_display_aod_on_to_doze_switch 1
  # Full-screen (panoramic) AOD, 60 Hz and no 1 Hz LTPO attempts. The LTPO
  # request goes through the same missing panel HAL and throws
  # NoSuchElementException on every transition.
  SECURE Setting_AodState 2
  SECURE panoramic_aod_enable 1
  SECURE full_screen_aod 0
  SECURE Setting_AodClockModeOriginalType_ONEHZ 0
  touch "$MARKER"
fi

# Every boot: no 1 Hz LTPO (safe for classic/workshop/panoramic alike).
SECURE Setting_AodClockModeOriginalType_ONEHZ 0

# Keep the panoramic style if the AOD settings preview restored an older value.
# Never override an explicit classic-AOD choice (type 0).
case "$(settings get secure Setting_AodState)" in
  0) ;;
  *)
    SECURE Setting_AodState 2
    SECURE panoramic_aod_enable 1
    SECURE full_screen_aod 0
    ;;
esac

# ---- all-day panoramic AOD flag, kept alive for the whole uptime ----
KEYGUARD_SVC=com.android.systemui/.keyguard.KeyguardService
while true; do
  if [ "$(getprop sys.boot_completed)" = "1" ]; then
    dumpsys activity service "$KEYGUARD_SVC" smt userEnablePanoramicAllDay true >/dev/null 2>&1
  fi
  sleep 30
done
