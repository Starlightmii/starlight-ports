#!/system/bin/sh
TARGET=/my_product/decouping_wallpaper/common/wallpaper_group/00_ColorOS15/ColorOS1506.mp4
DATA=/data/adb/starlight_colorui
MODDIR=$(cd "$(dirname "$0")" && pwd)
for p in com.starlight.about.clear com.starlight.about.clear.default com.starlight.about.clear.base com.starlight.about.clear.big com.starlight.about.clear.galaxy com.starlight.about.clear.pui_v3 com.starlight.about.clear.pui_material com.starlight.hold.stock com.starlight.hold.starlight com.starlight.hold.galaxy com.starlight.hold.base com.starlight.hold.big com.starlight.hold.pui_v3 com.starlight.hold.pui_material; do
  cmd overlay disable "$p" >/dev/null 2>&1
done
umount "$TARGET" 2>/dev/null
if [ -d "$MODDIR/assets/bootanimation/oneplus" ]; then
  mkdir -p "$MODDIR/system/my_product/media/bootanimation"
  cp -af "$MODDIR"/assets/bootanimation/oneplus/*.zip "$MODDIR/system/my_product/media/bootanimation/" 2>/dev/null
fi
# Unmount any boot animation binds we placed and clear the /data/local fallback.
if [ -f "$MODDIR/tools/bootpaths.sh" ]; then
  . "$MODDIR/tools/bootpaths.sh" 2>/dev/null || true
fi
if type boot_detect_targets >/dev/null 2>&1; then
  for t in $(boot_detect_targets 2>/dev/null); do
    umount "$t" 2>/dev/null || umount -l "$t" 2>/dev/null || true
  done
fi
rm -f /data/local/bootanimation.zip /data/local/rbootanimation.zip 2>/dev/null

SLS_STATE=/data/adb/sweet_logo_studio/state.prop
SLS_BAK="$SLS_STATE.starlight-bak"
if [ -f "$SLS_BAK" ] && [ -f "$SLS_STATE" ] &&
   grep -q '^bootanim_active=1$' "$SLS_BAK" 2>/dev/null; then
  if grep -q '^bootanim_active=0$' "$SLS_STATE" 2>/dev/null; then
    sed -i 's/^bootanim_active=0$/bootanim_active=1/' "$SLS_STATE" 2>/dev/null
  fi
  rm -f "$SLS_BAK" 2>/dev/null
fi
rm -rf "$DATA"
exit 0
