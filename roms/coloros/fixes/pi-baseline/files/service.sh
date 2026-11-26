#!/system/bin/sh
# Late re-assert of the baseline lock-state properties.
MODDIR=${0%/*}
export PATH=/data/adb/ksu/bin:/data/adb/ap/bin:/data/adb/magisk:/system/bin:$PATH
i=0
while [ "$i" -lt 8 ]; do
    sleep 15
    [ "$(resetprop ro.boot.flash.locked)" = "1" ] || resetprop -n ro.boot.flash.locked 1 2>/dev/null
    [ "$(resetprop ro.boot.verifiedbootstate)" = "green" ] || resetprop -n ro.boot.verifiedbootstate green 2>/dev/null
    [ "$(resetprop ro.boot.vbmeta.device_state)" = "locked" ] || resetprop -n ro.boot.vbmeta.device_state locked 2>/dev/null
    [ "$(resetprop ro.boot.veritymode)" = "enforcing" ] || resetprop -n ro.boot.veritymode enforcing 2>/dev/null
    [ "$(resetprop ro.secureboot.lockstate)" = "locked" ] || resetprop -n ro.secureboot.lockstate locked 2>/dev/null
    [ "$(resetprop sys.oem_unlock_allowed)" = "0" ] || resetprop -n sys.oem_unlock_allowed 0 2>/dev/null
    i=$((i + 1))
done
exit 0
