#!/usr/bin/env bash
# Build the CTS framework RRO (target: android / framework-res).
#
# Overrides android:string/config_defaultContextualSearchPackageName with the
# GSA package so SystemServer registers ContextualSearchManagerService at boot.
#
# Requirements: aapt2, zipalign, apksigner.jar, a framework-res.apk from the
# target build, and the Starlight overlay keystore (same one used by the other
# Starlight RROs).
set -euo pipefail

HERE=$(cd "$(dirname "$0")" && pwd)
BUILD=${BUILD_DIR:-$HERE/build}
OUT=${OUT_DIR:-$HERE/staged}

AAPT2=${AAPT2:-/tmp/opencode/settings/aapt2}
ZIPALIGN=${ZIPALIGN:-/tmp/opencode/bt/android-14/zipalign}
APKSIGNER_JAR=${APKSIGNER_JAR:-/tmp/opencode/bt/android-14/lib/apksigner.jar}
FRAMEWORK=${FRAMEWORK:-/tmp/opencode/cts6/framework-res.apk}
OVERLAY_KEYSTORE=${OVERLAY_KEYSTORE:-$HOME/.cache/work/keys/overlay.jks}
OVERLAY_KS_PASS=${OVERLAY_KS_PASS:-starlight}
OVERLAY_KEY_PASS=${OVERLAY_KEY_PASS:-starlight}
OVERLAY_KEY_ALIAS=${OVERLAY_KEY_ALIAS:-overlay}

if [ -n "${TARGET_DIR:-}" ]; then
  FRAMEWORK=$TARGET_DIR/framework-res.apk
fi

for f in "$AAPT2" "$ZIPALIGN" "$APKSIGNER_JAR" "$FRAMEWORK" "$OVERLAY_KEYSTORE"; do
  [ -e "$f" ] || { echo "missing required file: $f" >&2; exit 1; }
done

rm -rf "$BUILD"
mkdir -p "$BUILD" "$OUT"

echo "[overlay] compile"
"$AAPT2" compile --dir "$HERE/overlay-src/res" -o "$BUILD/res.zip"

echo "[overlay] link"
"$AAPT2" link \
  -o "$BUILD/unsigned.apk" \
  -I "$FRAMEWORK" \
  --manifest "$HERE/overlay-src/AndroidManifest.xml" \
  --package-id 0x7e --allow-reserved-package-id --no-resource-deduping \
  "$BUILD/res.zip"

"$ZIPALIGN" -p -f 4 "$BUILD/unsigned.apk" "$BUILD/aligned.apk"
java -jar "$APKSIGNER_JAR" sign \
  --ks "$OVERLAY_KEYSTORE" --ks-key-alias "$OVERLAY_KEY_ALIAS" \
  --ks-pass "pass:$OVERLAY_KS_PASS" --key-pass "pass:$OVERLAY_KEY_PASS" \
  --out "$OUT/StarlightCtsFrameworkOverlay.apk" "$BUILD/aligned.apk"

"$ZIPALIGN" -c -p 4 "$OUT/StarlightCtsFrameworkOverlay.apk"
java -jar "$APKSIGNER_JAR" verify --print-certs "$OUT/StarlightCtsFrameworkOverlay.apk"

echo
ls -l "$OUT/StarlightCtsFrameworkOverlay.apk"
sha256sum "$OUT/StarlightCtsFrameworkOverlay.apk"
