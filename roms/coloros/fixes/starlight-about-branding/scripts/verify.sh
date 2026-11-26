#!/system/bin/sh
# Read-only verification for the Starlight About branding.
set -u

TARGET=${TARGET_PACKAGE:-com.android.settings}
NAME=${OVERLAY_NAME:-StarlightAbout}
VIDEO=${VIDEO_PATH:-/my_product/decouping_wallpaper/common/wallpaper_group/00_ColorOS15/ColorOS1506.mp4}
HELPER_PKG=com.starlight.aboutlink
HELPER_SVC=$HELPER_PKG/$HELPER_PKG.AboutLinkService

case "${1:-}" in
  -h|--help)
    echo "Usage: su -c 'sh verify.sh'"
    exit 0
    ;;
esac

echo "Target: $TARGET"
echo "Overlay: com.android.shell:$NAME"
cmd overlay list | grep -A3 -B1 -i "$NAME" || true
echo
echo "String:"
cmd overlay lookup "$TARGET" "$TARGET:string/about_phone_already_last_version" 2>&1 || true
echo
echo "Drawables:"
for r in drawable/about_device_top_bg_normal drawable/about_device_top_video_last_frame_17 drawable/about_device_top_video_placeholder_17 drawable/brand_logo; do
  printf '%-60s ' "$r"
  cmd overlay lookup "$TARGET" "$TARGET:$r" 2>&1 || true
done
echo
echo "GitHub link helper:"
pm path "$HELPER_PKG" 2>&1 || true
printf 'enabled_accessibility_services: '
settings get secure enabled_accessibility_services 2>&1 || true
printf 'accessibility_enabled: '
settings get secure accessibility_enabled 2>&1 || true
dumpsys accessibility 2>/dev/null | grep -A2 -B1 -i "Starlight About Link" || true
echo
echo "Video (root namespace):"
if [ -e "$VIDEO" ]; then
  ls -lh "$VIDEO"
  md5sum "$VIDEO"
else
  echo "missing $VIDEO"
fi
echo
echo "Video (zygote64 namespace):"
Z=$(pidof zygote64 2>/dev/null || true)
if [ -n "$Z" ] && command -v nsenter >/dev/null 2>&1; then
  nsenter -t "$Z" -m -- ls -lh "$VIDEO" 2>&1 || true
  nsenter -t "$Z" -m -- md5sum "$VIDEO" 2>&1 || true
else
  echo "zygote64 or nsenter unavailable"
fi
