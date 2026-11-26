#!/system/bin/sh
# Revert the runtime Starlight About overlay and video bind mount.
set -u

TARGET=${TARGET_PACKAGE:-com.android.settings}
NAME=${OVERLAY_NAME:-StarlightAbout}
VIDEO=${VIDEO_PATH:-/my_product/decouping_wallpaper/common/wallpaper_group/00_ColorOS15/ColorOS1506.mp4}
HELPER_PKG=com.starlight.aboutlink
HELPER_SVC=$HELPER_PKG/$HELPER_PKG.AboutLinkService
STAGE=/data/local/tmp/sweetin_starlight_about
LOG=/data/adb/sweetin_starlight_about.log

case "${1:-}" in
  -h|--help)
    echo "Usage: su -c 'sh remove.sh'"
    echo "Disables the overlay and helper service; keeps the helper APK installed."
    exit 0
    ;;
esac

log() { echo "$(date '+%Y-%m-%d %H:%M:%S') $*" >> "$LOG" 2>/dev/null; }
[ "$(id -u)" = "0" ] || { echo "root is required" >&2; exit 1; }

current=$(settings get secure enabled_accessibility_services 2>/dev/null || true)
[ "$current" = "null" ] && current=""
case ":$current:" in
  *":$HELPER_SVC:"*)
    new=$(printf '%s' "$current" | sed "s|$HELPER_SVC||; s|::|:|g; s|^:||; s|:$||")
    if [ -n "$new" ]; then
      settings put secure enabled_accessibility_services "$new" >/dev/null 2>&1 || true
    else
      settings delete secure enabled_accessibility_services >/dev/null 2>&1 || true
      settings put secure accessibility_enabled 0 >/dev/null 2>&1 || true
    fi
    log "disabled $HELPER_SVC"
    ;;
esac

cmd overlay disable --user 0 "com.android.shell:$NAME" 2>/dev/null || true
am force-stop "$TARGET" >/dev/null 2>&1 || true
umount "$VIDEO" 2>/dev/null || true
Z=$(pidof zygote64 2>/dev/null || true)
if [ -n "$Z" ] && command -v nsenter >/dev/null 2>&1; then
  i=0
  while [ "$i" -lt 4 ] && nsenter -t "$Z" -m -- umount "$VIDEO" 2>/dev/null; do i=$((i+1)); done
fi
rm -rf "$STAGE"
log "disabled $NAME and removed $STAGE"
echo "Removed Starlight About branding."
