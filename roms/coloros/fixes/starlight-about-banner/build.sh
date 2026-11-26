#!/usr/bin/env bash
# Build the Starlight About banner RRO + the About link helper.
#
# Requires: aapt2, zipalign, apksigner (jar), d8.jar, javac, android.jar,
# framework-res.apk and Settings.apk from the target ColorOS build.
#
# Defaults point at the tools/target files used for the V4 build. Override any
# of them with environment variables.
set -euo pipefail

HERE=$(cd "$(dirname "$0")" && pwd)
BUILD=${BUILD_DIR:-$HERE/build}
OUT=${OUT_DIR:-$HERE/staged}

AAPT2=${AAPT2:-/tmp/opencode/settings/aapt2}
ZIPALIGN=${ZIPALIGN:-/tmp/opencode/bt/android-14/zipalign}
APKSIGNER_JAR=${APKSIGNER_JAR:-/tmp/opencode/bt/android-14/lib/apksigner.jar}
D8_JAR=${D8_JAR:-/tmp/opencode/bt/android-14/lib/d8.jar}
ANDROID_JAR=${ANDROID_JAR:-/tmp/opencode/bt/android-35/android.jar}
FRAMEWORK=${FRAMEWORK:-/tmp/opencode/v4fix/framework-res.apk}
SETTINGS_APK=${SETTINGS_APK:-/tmp/opencode/v4fix/Settings.apk}
OVERLAY_KEYSTORE=${OVERLAY_KEYSTORE:-$HOME/.cache/work/keys/overlay.jks}
OVERLAY_KS_PASS=${OVERLAY_KS_PASS:-starlight}
OVERLAY_KEY_PASS=${OVERLAY_KEY_PASS:-starlight}
OVERLAY_KEY_ALIAS=${OVERLAY_KEY_ALIAS:-overlay}
HELPER_KEYSTORE=${HELPER_KEYSTORE:-$HERE/helper-src/debug.keystore}
HELPER_KS_PASS=${HELPER_KS_PASS:-starlight}
HELPER_KEY_PASS=${HELPER_KEY_PASS:-starlight}
HELPER_KEY_ALIAS=${HELPER_KEY_ALIAS:-starlight}

# Allow the target APKs to be supplied from a pulled directory instead of the
# hard-coded /tmp path above. Explicit TARGET_DIR wins over the defaults.
if [ -n "${TARGET_DIR:-}" ]; then
  FRAMEWORK=$TARGET_DIR/framework-res.apk
  SETTINGS_APK=$TARGET_DIR/Settings.apk
fi

for f in "$AAPT2" "$ZIPALIGN" "$APKSIGNER_JAR" "$D8_JAR" "$ANDROID_JAR" \
         "$FRAMEWORK" "$SETTINGS_APK" "$OVERLAY_KEYSTORE" "$HELPER_KEYSTORE"; do
  [ -e "$f" ] || { echo "missing required file: $f" >&2; exit 1; }
done

rm -rf "$BUILD"
mkdir -p "$BUILD/overlay" "$BUILD/helper/res" "$BUILD/helper/classes" "$BUILD/helper/dex" "$OUT"

echo "[overlay] compile"
"$AAPT2" compile --dir "$HERE/overlay-src/res" -o "$BUILD/overlay/res.zip"
echo "[overlay] link"
"$AAPT2" link \
  -o "$BUILD/overlay/unsigned.apk" \
  -I "$FRAMEWORK" -I "$SETTINGS_APK" \
  --manifest "$HERE/overlay-src/AndroidManifest.xml" \
  --package-id 0x7e --allow-reserved-package-id --no-resource-deduping \
  "$BUILD/overlay/res.zip"
"$ZIPALIGN" -p -f 4 "$BUILD/overlay/unsigned.apk" "$BUILD/overlay/aligned.apk"
java -jar "$APKSIGNER_JAR" sign \
  --ks "$OVERLAY_KEYSTORE" --ks-key-alias "$OVERLAY_KEY_ALIAS" \
  --ks-pass "pass:$OVERLAY_KS_PASS" --key-pass "pass:$OVERLAY_KEY_PASS" \
  --out "$OUT/StarlightAboutOverlay.apk" "$BUILD/overlay/aligned.apk"
java -jar "$APKSIGNER_JAR" verify --print-certs "$OUT/StarlightAboutOverlay.apk" >/dev/null

echo "[helper] compile/link"
"$AAPT2" compile --dir "$HERE/helper-src/res" -o "$BUILD/helper/res.zip"
"$AAPT2" link \
  -o "$BUILD/helper/unsigned.apk" \
  -I "$ANDROID_JAR" \
  --manifest "$HERE/helper-src/AndroidManifest.xml" \
  --min-sdk-version 26 --target-sdk-version 34 \
  "$BUILD/helper/res.zip"
javac -source 8 -target 8 -Xlint:-options \
  -classpath "$ANDROID_JAR" \
  -d "$BUILD/helper/classes" \
  "$HERE"/helper-src/src/com/starlight/aboutlink/*.java
java -cp "$D8_JAR" com.android.tools.r8.D8 \
  --lib "$ANDROID_JAR" --min-api 26 \
  --output "$BUILD/helper/dex" \
  "$BUILD"/helper/classes/com/starlight/aboutlink/*.class
touch -t 200901010000 "$BUILD/helper/dex/classes.dex"
(cd "$BUILD/helper/dex" && zip -q -j -X "$BUILD/helper/unsigned.apk" classes.dex)
"$ZIPALIGN" -p -f 4 "$BUILD/helper/unsigned.apk" "$BUILD/helper/aligned.apk"
java -jar "$APKSIGNER_JAR" sign \
  --ks "$HELPER_KEYSTORE" --ks-key-alias "$HELPER_KEY_ALIAS" \
  --ks-pass "pass:$HELPER_KS_PASS" --key-pass "pass:$HELPER_KEY_PASS" \
  --out "$OUT/StarlightAboutLink.apk" "$BUILD/helper/aligned.apk"
java -jar "$APKSIGNER_JAR" verify --print-certs "$OUT/StarlightAboutLink.apk" >/dev/null

echo
ls -l "$OUT"/StarlightAboutOverlay.apk "$OUT"/StarlightAboutLink.apk
sha256sum "$OUT"/StarlightAboutOverlay.apk "$OUT"/StarlightAboutLink.apk
