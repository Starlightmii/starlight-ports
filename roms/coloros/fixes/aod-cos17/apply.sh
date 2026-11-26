#!/usr/bin/env bash
# Starlight — ColorOS 17 AOD feature gates (sweetin).
#
# Usage:
#   ./apply.sh [serial]            apply the full ColorOS 17 AOD key set
#   ./apply.sh [serial] --override re-apply the runtime all-day AOD flag only
#   ./apply.sh [serial] --revert   restore the legacy AOD menu (gates off)
#   ./apply.sh [serial] --show     print the current values only
#
# The host copy of the secure settings is written to
#   /tmp/aod-secure-backup-<timestamp>.txt
# before anything is changed.

set -euo pipefail

SERIAL="${1:-dd89fda1}"
MODE="${2:-apply}"

die() { printf 'ERROR: %s\n' "$*" >&2; exit 1; }

command -v adb >/dev/null || die "adb not found in PATH"
[[ "$(adb -s "$SERIAL" get-state 2>/dev/null || true)" == "device" ]] || \
  die "adb device $SERIAL is not ready"

put() { adb -s "$SERIAL" shell settings put secure "$1" "$2"; }
del() { adb -s "$SERIAL" shell settings delete secure "$1" >/dev/null; }

show() {
  while IFS='|' read -r k _; do
    printf '%-42s %s\n' "$k" "$(adb -s "$SERIAL" shell settings get secure "$k")"
  done <<'KEYS'
Setting_AodEnable|x
Setting_AodSwitchEnable|x
Setting_AodEnableImmediate|x
Setting_AodUserSetTime|x
Setting_AodUserEnergySavingSet|x
Setting_AodAdditionalTime|x
Setting_AodAdditionalNotification|x
Setting_AodAdditionalBattery|x
Setting_AodAdditionalDate|x
Setting_AodAdditionalLunar|x
Setting_AodAdditionalUV|x
Setting_AodSceneInfoSwitchEnable|x
Setting_AodSceneMusicSwitchEnable|x
Setting_Sub_AodSwitchEnable|x
Setting_Sub_AodEnableImmediate|x
Setting_Sub_AodFullScreen|x
Setting_Sub_AodUserEnergySavingSet|x
oplus_keyguard_panoramic_aod_support|x
oplus_keyguard_panoramic_aod_all_day_support|x
oplus_keyguard_workshop_aod_support|x
  aod_media_support|x
  full_screen_aod|x
  Setting_AodStyleInfo|x
  Setting_AodState|x
  Setting_AodClockModeOriginalType_ONEHZ|x
  panoramic_aod_enable|x
  panoramic_aod_rate|x
  sub_display_aod_on_to_doze_switch|x
KEYS
}

KEYGUARD_SVC='com.android.systemui/.keyguard.KeyguardService'

override_all_day() {
  adb -s "$SERIAL" shell dumpsys activity service "$KEYGUARD_SVC" smt userEnablePanoramicAllDay true >/dev/null 2>&1 || true
  adb -s "$SERIAL" shell dumpsys activity service "$KEYGUARD_SVC" smt UiState x 2>/dev/null \
    | grep -E 'isSupportPanoramic(AllDay)?=' || true
}

case "$MODE" in
  --show) show; exit 0 ;;
  --override)
    override_all_day
    exit 0
    ;;
  --revert)
    put full_screen_aod 0
    put oplus_keyguard_panoramic_aod_support 0
    put oplus_keyguard_panoramic_aod_all_day_support 0
    put oplus_keyguard_workshop_aod_support 0
    put aod_media_support 0
    put Setting_AodState 0
    put panoramic_aod_enable 0
    put Setting_AodStyleInfo '{"type":0,"uuid":""}'
    del Setting_Sub_AodSwitchEnable
    del Setting_Sub_AodEnableImmediate
    del Setting_Sub_AodFullScreen
    del Setting_Sub_AodUserEnergySavingSet
    printf 'Reverted. Restart com.oplus.aod to see the legacy AOD home.\n'
    exit 0
    ;;
  apply|--apply) ;;
  *) die "unknown mode: $MODE (use --show, --override, --revert, or apply)" ;;
esac

STAMP="$(date +%Y%m%d-%H%M%S)"
adb -s "$SERIAL" shell settings list secure > "/tmp/aod-secure-backup-$STAMP.txt"
printf 'Backup: /tmp/aod-secure-backup-%s.txt\n' "$STAMP"

while IFS='|' read -r k v; do
  put "$k" "$v"
done <<'KEYS'
Setting_AodEnable|1
Setting_AodSwitchEnable|1
Setting_AodEnableImmediate|1
Setting_AodUserSetTime|0
Setting_AodUserEnergySavingSet|0
Setting_AodAdditionalTime|1
Setting_AodAdditionalNotification|1
Setting_AodAdditionalBattery|1
Setting_AodAdditionalDate|1
Setting_AodAdditionalLunar|1
Setting_AodAdditionalUV|1
Setting_AodSceneInfoSwitchEnable|1
Setting_AodSceneMusicSwitchEnable|1
Setting_Sub_AodSwitchEnable|1
Setting_Sub_AodEnableImmediate|1
Setting_Sub_AodFullScreen|1
Setting_Sub_AodUserEnergySavingSet|0
oplus_keyguard_panoramic_aod_support|1
oplus_keyguard_panoramic_aod_all_day_support|1
oplus_keyguard_workshop_aod_support|1
aod_media_support|1
full_screen_aod|0
Setting_AodStyleInfo|{"type":2,"uuid":""}
Setting_AodState|2
Setting_AodClockModeOriginalType_ONEHZ|0
panoramic_aod_enable|1
panoramic_aod_rate|2000
sub_display_aod_on_to_doze_switch|1
KEYS

printf '\nRuntime panel-HAL workaround (screen must be awake):\n'
override_all_day

printf '\nApplied. Restart the AOD app to load the ColorOS 17 home:\n'
printf '  adb -s %s shell am force-stop com.oplus.aod\n' "$SERIAL"
printf '  adb -s %s shell am start -n com.oplus.aod/.activity.AodHomeActivity\n' "$SERIAL"
