#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"

SRC="source/android_framework_res_overlay.display.product.24851.apk"
OUT="patched/android_framework_res_overlay.display.product.24851.apk"
PATCH="patch/strings.xml"

APKTOOL_JAR="${APKTOOL_JAR:-$HOME/.cache/work/apktool.jar}"
APKSIGNER_JAR="${APKSIGNER_JAR:-$HOME/.cache/work/bt/apksigner.jar}"
ZIPALIGN="${ZIPALIGN:-$HOME/.cache/work/bt/zipalign}"
KEYSTORE="${OVERLAY_KEYSTORE:-$HOME/.cache/work/keys/overlay.jks}"
KEYALIAS="${OVERLAY_KEYALIAS:-overlay}"
KEYPASS="${OVERLAY_KEYPASS:-starlight}"

for f in "$SRC" "$PATCH" "$APKTOOL_JAR" "$APKSIGNER_JAR" "$ZIPALIGN"; do
  [ -f "$f" ] || { echo "ERROR: missing $f" >&2; exit 1; }
done

WORK="$(mktemp -d)"
trap 'rm -rf "$WORK"' EXIT

java -jar "$APKTOOL_JAR" d -f -o "$WORK/dec" "$SRC" >/dev/null
cp "$PATCH" "$WORK/dec/res/values/strings.xml"
java -jar "$APKTOOL_JAR" b -o "$WORK/unsigned.apk" "$WORK/dec" >/dev/null

LIBDIR="$(dirname "$ZIPALIGN")/lib64"
if [ -d "$LIBDIR" ]; then
  LD_LIBRARY_PATH="$LIBDIR${LD_LIBRARY_PATH:+:$LD_LIBRARY_PATH}" \
    "$ZIPALIGN" -f -p 4 "$WORK/unsigned.apk" "$WORK/aligned.apk"
else
  "$ZIPALIGN" -f -p 4 "$WORK/unsigned.apk" "$WORK/aligned.apk"
fi

if [ ! -f "$KEYSTORE" ]; then
  mkdir -p "$(dirname "$KEYSTORE")"
  keytool -genkeypair -keystore "$KEYSTORE" -alias "$KEYALIAS" \
    -keyalg RSA -keysize 2048 -validity 10000 \
    -storepass "$KEYPASS" -keypass "$KEYPASS" \
    -dname "CN=Starlight Overlay, OU=Ports, O=Starlight, C=IN"
fi

mkdir -p "$(dirname "$OUT")"
java -jar "$APKSIGNER_JAR" sign --ks "$KEYSTORE" \
  --ks-pass "pass:$KEYPASS" --key-pass "pass:$KEYPASS" \
  --ks-key-alias "$KEYALIAS" --out "$OUT" "$WORK/aligned.apk"
java -jar "$APKSIGNER_JAR" verify "$OUT"

echo "built $OUT"
sha256sum "$OUT"
