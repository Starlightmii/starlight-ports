#!/system/bin/sh
# Starlight AOD — late service stage.
#
# starlight-aod.sh does two jobs:
#   1) one-time (marker-guarded) OPLUS secure AOD feature gates;
#   2) every 30 s: re-assert the in-memory all-day panoramic AOD flag, because
#      the panel-feature HAL that normally derives it is absent on sweetin.
# It loops forever, so it is started in the background here.

MODDIR=${0%/*}
i=0
while [ "$(getprop sys.boot_completed)" != "1" ] && [ "$i" -lt 90 ]; do
    sleep 2
    i=$((i + 1))
done
[ "$(getprop sys.boot_completed)" = "1" ] || exit 0
sleep 5

( /system/bin/sh "$MODDIR/starlight-aod.sh" ) &
