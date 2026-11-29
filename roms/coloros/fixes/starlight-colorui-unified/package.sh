#!/usr/bin/env bash
set -euo pipefail
HERE=$(cd "$(dirname "$0")" && pwd)
cd "$HERE"
VER=$(grep '^version=' module.prop | cut -d= -f2-)
OUT="$HERE/release/Starlight-ColorUI-Unified-${VER}.zip"
mkdir -p "$HERE/release"
rm -f "$OUT"
BOOT_VARIANT=""
if [ -f "$HERE/config.bootanim" ]; then
  BOOT_VARIANT=$(tr -d '[:space:]' < "$HERE/config.bootanim" 2>/dev/null || true)
fi
case "$BOOT_VARIANT" in
  ''|*[!A-Za-z0-9_-]*) BOOT_VARIANT=oneplus ;;
esac
if [ ! -f "$HERE/assets/bootanimation/$BOOT_VARIANT/bootanimation.zip" ] ||
   [ ! -f "$HERE/assets/bootanimation/$BOOT_VARIANT/rbootanimation.zip" ]; then
  BOOT_VARIANT=oneplus
fi
mkdir -p system/product/overlay
rm -f system/product/overlay/{Launcher,SystemUI,Setting,BannerSet,Battery,BatteryColors,Notificationmanager,PhoneManager}.apk 2>/dev/null || true
for apk in "$HERE"/assets/theme/material/*.apk; do
  [ -f "$apk" ] && cp -af "$apk" system/product/overlay/ 2>/dev/null || true
done

# Verify every theme overlay is properly signed (else the theme silently fails).
if command -v apksigner >/dev/null 2>&1; then
  for apk in "$HERE"/assets/theme/{material,normal}/*.apk; do
    [ -f "$apk" ] || continue
    apksigner verify "$apk" >/dev/null 2>&1 || { echo "ERROR: overlay APK signature invalid: $(basename "$apk")" >&2; exit 1; }
  done
fi

# Verify boot animations: desc must be LF (no CR) and every entry STORED.
for z in "$HERE"/assets/bootanimation/*/*.zip; do
  [ -f "$z" ] || continue
  if unzip -p "$z" desc.txt 2>/dev/null | grep -q $'\r'; then
    echo "ERROR: bootanimation desc.txt contains CRLF: $z" >&2
    exit 1
  fi
  if unzip -lv "$z" 2>/dev/null | awk '{print $2}' | grep -q '^Defl'; then
    echo "ERROR: bootanimation must be STORED (found deflated): $z" >&2
    exit 1
  fi
done
mkdir -p my_product/media/bootanimation system/my_product/media/bootanimation
for d in my_product/media/bootanimation system/my_product/media/bootanimation; do
  rm -f "$d"/*.zip 2>/dev/null || true
  cp -af "$HERE/assets/bootanimation/$BOOT_VARIANT"/*.zip "$d/" 2>/dev/null || true
done
zip -q -r -9 "$OUT" . \
  -x 'rro/*' 'release/*' '*.idsig' 'active_wallpaper.mp4' 'config.*' \
  'rro' 'release' '.git*' '*.pyc' 'build/*' 'assets/wallpapers/*'
if [ ! -s "$OUT" ]; then
  echo "ERROR: expected output zip was not created or is empty: $OUT" >&2
  exit 1
fi
SZ=$(stat -c%s "$OUT")
SHA=$(sha256sum "$OUT" | cut -d' ' -f1)
echo "zip=$OUT"
echo "bootanim=$BOOT_VARIANT"
echo "size=$SZ"
echo "sha256=$SHA"
