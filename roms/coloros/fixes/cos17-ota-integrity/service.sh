#!/system/bin/sh
MODDIR=${0%/*}
NM=/data/adb/modules/nomount/bin/nm
[ -x "$NM" ] && "$NM" module load "$MODDIR" >/dev/null 2>&1 || true
chcon u:object_r:ion_device:s0 /dev/ion 2>/dev/null || true
chcon -R u:object_r:vendor_audio_data_file:s0 /data/vendor/dolby 2>/dev/null || true
setenforce 1 2>/dev/null || true
if ! pidof oplus_hal_stubs >/dev/null 2>&1; then
  /system/bin/oplus_hal_stubs >/dev/null 2>&1 &
fi
exit 0
