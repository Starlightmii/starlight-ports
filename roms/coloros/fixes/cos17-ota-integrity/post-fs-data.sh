#!/system/bin/sh
MODDIR=${0%/*}
RP=/data/adb/ksu/bin/resetprop
[ -x "$RP" ] || RP=resetprop
D=/data/misc/oplus_hal
mkdir -p "$D"
touch "$D/.cos_sweet_pkgcache_v16"
chown root:root "$D" 2>/dev/null || true
chmod 644 "$D/.cos_sweet_pkgcache_v16" 2>/dev/null || true
[ -f "$MODDIR/appcompat-props.sh" ] && . "$MODDIR/appcompat-props.sh"
NM=/data/adb/modules/nomount/bin/nm
[ -x "$NM" ] && "$NM" module load "$MODDIR" >/dev/null 2>&1 || true
exit 0
