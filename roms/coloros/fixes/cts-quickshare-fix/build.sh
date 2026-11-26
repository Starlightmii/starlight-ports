#!/usr/bin/env bash
# Build the Quick Share static RRO (target: android / framework-res).
# Sets android:string/config_defaultNearbySharingComponent for OPPO's
# IntentResolver. Optional: quickshare/starlight-quickshare.sh is the runtime
# alternative and the two are redundant.
#
# Env: FRAMEWORK, AAPT2, ZIPALIGN, APKSIGNER_JAR, OVERLAY_KEYSTORE,
#      OVERLAY_KS_PASS, OVERLAY_KEY_PASS, OVERLAY_KEY_ALIAS.
set -euo pipefail

HERE=$(cd "$(dirname "$0")" && pwd)
BUILD=${BUILD_DIR:-$HERE/build}
OUT=${OUT_DIR:-$HERE/staged}
AAPT2=${AAPT2:-/tmp/sdk/bt/android-15/aapt2}
ZIPALIGN=${ZIPALIGN:-zipalign}
APKSIGNER_JAR=${APKSIGNER_JAR:-}
FRAMEWORK=${FRAMEWORK:-${TARGET_DIR:-}/framework-res.apk}
OVERLAY_KEYSTORE=${OVERLAY_KEYSTORE:-$HOME/.cache/work/keys/overlay.jks}
OVERLAY_KS_PASS=${OVERLAY_KS_PASS:-starlight}
OVERLAY_KEY_PASS=${OVERLAY_KEY_PASS:-starlight}
OVERLAY_KEY_ALIAS=${OVERLAY_KEY_ALIAS:-overlay}

command -v "$AAPT2" >/dev/null || { echo "missing aapt2: $AAPT2" >&2; exit 1; }
[ -f "$FRAMEWORK" ] || { echo "missing framework-res.apk (set FRAMEWORK/TARGET_DIR)" >&2; exit 1; }
[ -f "$OVERLAY_KEYSTORE" ] || { echo "missing keystore: $OVERLAY_KEYSTORE" >&2; exit 1; }
[ -n "$APKSIGNER_JAR" ] || { echo "set APKSIGNER_JAR to apksigner.jar" >&2; exit 1; }

rm -rf "$BUILD"; mkdir -p "$BUILD" "$OUT"
"$AAPT2" compile --dir "$HERE/overlay-src/res" -o "$BUILD/res.zip"
"$AAPT2" link -o "$BUILD/unsigned.apk" -I "$FRAMEWORK" \
  --manifest "$HERE/overlay-src/AndroidManifest.xml" \
  --package-id 0x7e --allow-reserved-package-id --no-resource-deduping \
  "$BUILD/res.zip"
"$ZIPALIGN" -p -f 4 "$BUILD/unsigned.apk" "$BUILD/aligned.apk"
java -jar "$APKSIGNER_JAR" sign \
  --ks "$OVERLAY_KEYSTORE" --ks-key-alias "$OVERLAY_KEY_ALIAS" \
  --ks-pass "pass:$OVERLAY_KS_PASS" --key-pass "pass:$OVERLAY_KEY_PASS" \
  --out "$OUT/StarlightQuickShareOverlay.apk" "$BUILD/aligned.apk"
"$ZIPALIGN" -c -p 4 "$OUT/StarlightQuickShareOverlay.apk"
java -jar "$APKSIGNER_JAR" verify --print-certs "$OUT/StarlightQuickShareOverlay.apk"
ls -l "$OUT/StarlightQuickShareOverlay.apk"; sha256sum "$OUT/StarlightQuickShareOverlay.apk"
