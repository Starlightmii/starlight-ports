#!/usr/bin/env bash
set -euo pipefail

HERE=$(cd "$(dirname "$0")" && pwd)
MOD=$(cd "$HERE/.." && pwd)
BUILD=${BUILD_DIR:-/tmp/opencode/starlight_rro_build}
AAPT2=${AAPT2:-}
APKSIGNER=${APKSIGNER:-apksigner}
FFPROBE=${FFPROBE:-ffprobe}
KEYSTORE=${KEYSTORE:-$MOD/../starlight-about-branding/helper/debug.keystore}
KS_PASS=${KS_PASS:-starlight}
FRAMEWORK_RES=${FRAMEWORK_RES:-/tmp/opencode/framework-res.apk}
TARGET_PACKAGE=${TARGET_PACKAGE:-com.android.settings}
PRIORITY=${PRIORITY:-600}

if [ -z "$AAPT2" ]; then
  if command -v aapt2 >/dev/null 2>&1; then
    AAPT2=aapt2
  elif [ -x /tmp/opencode/colorui_merge/tools/aapt2bin/aapt2 ]; then
    AAPT2=/tmp/opencode/colorui_merge/tools/aapt2bin/aapt2
  else
    echo "aapt2 not found; set AAPT2" >&2
    exit 1
  fi
fi

if [ ! -f "$FRAMEWORK_RES" ]; then
  echo "Pulling framework-res.apk from device..."
  adb pull /system/framework/framework-res.apk "$FRAMEWORK_RES" >/dev/null
fi

if [ ! -f "$KEYSTORE" ]; then
  echo "Missing keystore: $KEYSTORE" >&2
  exit 1
fi

rm -rf "$BUILD"
mkdir -p "$BUILD"

manifest() {
  local pkg=$1
  cat <<EOF
<manifest xmlns:android="http://schemas.android.com/apk/res/android"
    package="$pkg"
    android:versionCode="1"
    android:versionName="1.0">
    <uses-sdk android:minSdkVersion="31" android:targetSdkVersion="37" />
    <application android:hasCode="false" android:extractNativeLibs="false" />
    <overlay android:priority="$PRIORITY"
        android:targetPackage="$TARGET_PACKAGE"
        android:isStatic="false" />
</manifest>
EOF
}

build_rro() {
  local pkg=$1
  local resdir=$2
  local out=$3
  local work="$BUILD/$pkg"
  mkdir -p "$work"
  manifest "$pkg" > "$work/AndroidManifest.xml"
  "$AAPT2" compile --dir "$resdir" -o "$work/res.zip"
  "$AAPT2" link -o "$work/unsigned.apk" \
    -I "$FRAMEWORK_RES" \
    --manifest "$work/AndroidManifest.xml" \
    "$work/res.zip"
  "$APKSIGNER" sign --ks "$KEYSTORE" \
    --ks-pass "pass:$KS_PASS" \
    --key-pass "pass:$KS_PASS" \
    --out "$out" "$work/unsigned.apk"
  "$APKSIGNER" verify --print-certs "$out" >/dev/null
  rm -f "$out.idsig"
  echo "built $out ($(stat -c%s "$out") bytes)"
}

# --- Transparent About drawables (lets the bound wallpaper video show) ------
build_about_clear() {
  local res="$BUILD/about_clear_res"
  mkdir -p "$res/drawable"
  cp "$MOD"/rro/assets/clear/*.png "$res/drawable/"
  build_rro "com.starlight.about.clear" "$res" \
    "$MOD/system/product/overlay/StarlightAboutClear.apk"
}

build_about_clear

# --- Per-video About-clear RROs (transparent during playback + that video's last frame)
build_about_clear_variant() {
  local name=$1
  local pkg="com.starlight.about.clear.$name"
  local res="$BUILD/about_clear_${name}_res"
  local src="$MOD/rro/assets/clear/variants/$name"
  mkdir -p "$res/drawable"
  cp "$src"/*.png "$res/drawable/"
  build_rro "$pkg" "$res" "$MOD/system/product/overlay/StarlightAbout$name.apk"
}
for n in default base big galaxy pui_v3 pui_material; do
  build_about_clear_variant "$n"
done

# --- Hold video RROs --------------------------------------------------------
build_hold() {
  local pkg=$1
  local name=$2
  local video=$3
  [ -f "$video" ] || { echo "Missing hold video $name: $video" >&2; return 1; }
  local audio_streams
  audio_streams=$("$FFPROBE" -v error -select_streams a -show_entries stream=index -of csv=p=0 "$video" 2>/dev/null | tr -d '[:space:]')
  [ -z "$audio_streams" ] || { echo "Refusing to build hold video $name: $video has audio stream(s)" >&2; return 1; }
  local res="$BUILD/hold_${name}_res"
  mkdir -p "$res/raw"
  cp "$video" "$res/raw/about_device_easter_egg_video.mp4"
  build_rro "$pkg" "$res" \
    "$MOD/system/product/overlay/StarlightHold${name}.apk"
}

build_hold com.starlight.hold.stock Stock "$MOD/assets/hold/stock.mp4"
build_hold com.starlight.hold.starlight Starlight "$MOD/assets/hold/starlight.mp4"
build_hold com.starlight.hold.galaxy Galaxy "$MOD/assets/hold_full/galaxy.mp4"
build_hold com.starlight.hold.base Base "$MOD/assets/hold_full/base.mp4"
build_hold com.starlight.hold.big Big "$MOD/assets/hold_full/big.mp4"
build_hold com.starlight.hold.pui_v3 PuiV3 "$MOD/assets/hold_full/pui_v3.mp4"
build_hold com.starlight.hold.pui_material PuiMaterial "$MOD/assets/hold_full/pui_material.mp4"

echo
echo "RROs written to $MOD/system/product/overlay"
ls -lh "$MOD"/system/product/overlay/Starlight*.apk
