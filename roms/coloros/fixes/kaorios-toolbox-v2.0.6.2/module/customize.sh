#!/system/bin/sh
# Starlight Integrity (Kaorios Toolbox 2.0.6.2) — install-time setup
set_perm_recursive() { chmod -R "$4" "$1" 2>/dev/null; }
set_perm() { chmod "$3" "$1" 2>/dev/null; }
ui_print() { echo "$1"; }
ui_print "[Starlight] Installing Integrity patch (Kaorios Toolbox 2.0.6.2)"
ui_print "[Starlight] Patched framework.jar (hooks + Android 17 Build spoof) + services.jar"

MODDIR=${0%/*}
MODDIR=$(cd "$MODDIR" && pwd)
[ -d "$MODDIR/system" ] && set_perm_recursive "$MODDIR/system" 0 0 0755 0644
[ -d "$MODDIR/system/bin" ] && set_perm_recursive "$MODDIR/system/bin" 0 0 0755 0755
[ -f "$MODDIR/system/priv-app/KaoriosToolbox/KaoriosToolbox.apk" ] && set_perm "$MODDIR/system/priv-app/KaoriosToolbox/KaoriosToolbox.apk" 0 0 0644
[ -f "$MODDIR/system/etc/permissions/com.kousei.kaorios.xml" ] && set_perm "$MODDIR/system/etc/permissions/com.kousei.kaorios.xml" 0 0 0644
[ -f "$MODDIR/service.sh" ] && set_perm "$MODDIR/service.sh" 0 0 0755
[ -f "$MODDIR/action.sh" ] && set_perm "$MODDIR/action.sh" 0 0 0755
[ -f "$MODDIR/post-fs-data.sh" ] && set_perm "$MODDIR/post-fs-data.sh" 0 0 0755
[ -f "$MODDIR/starlight_test.sh" ] && set_perm "$MODDIR/starlight_test.sh" 0 0 0755
if command -v chcon >/dev/null 2>&1; then
  chcon -R u:object_r:system_file:s0 "$MODDIR" 2>/dev/null
fi
ui_print "[Starlight] Done. A reboot is required to mount the overlay and load the hooks."
