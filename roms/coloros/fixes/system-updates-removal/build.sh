#!/bin/sh
# Build StarlightSettingsOverlay.apk — static RRO for com.android.settings that
# hides the System-software-update entries (V4 fix 9).
set -eu
HERE=$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)
AAPT2=${AAPT2:-aapt2}
ZIPALIGN=${ZIPALIGN:-zipalign}
FRAMEWORK=${FRAMEWORK:?set FRAMEWORK to framework-res.apk}
SETTINGS_APK=${SETTINGS_APK:?set SETTINGS_APK to the target Settings.apk}
KEYSTORE=${KEYSTORE:-$HOME/.cache/work/keys/overlay.jks}
KS_PASS=${KS_PASS:-starlight}
OUT=${OUT:-$HERE/build}

run_apksigner() {
  if [ -n "${APKSIGNER_JAR:-}" ]; then
    java -jar "$APKSIGNER_JAR" "$@"
  else
    "${APKSIGNER:-apksigner}" "$@"
  fi
}

mkdir -p "$OUT"
"$AAPT2" compile --dir "$HERE/src/res" -o "$OUT/res.zip"
"$AAPT2" link -o "$OUT/unsigned.apk" \
  -I "$FRAMEWORK" -I "$SETTINGS_APK" \
  --manifest "$HERE/src/AndroidManifest.xml" \
  --package-id 0x7e --allow-reserved-package-id --no-resource-deduping \
  "$OUT/res.zip"
"$ZIPALIGN" -p -f 4 "$OUT/unsigned.apk" "$OUT/aligned.apk"
run_apksigner sign --ks "$KEYSTORE" --ks-key-alias overlay \
  --ks-pass "pass:$KS_PASS" --key-pass "pass:$KS_PASS" \
  --out "$OUT/StarlightSettingsOverlay.apk" "$OUT/aligned.apk"
run_apksigner verify --print-certs "$OUT/StarlightSettingsOverlay.apk"
echo "built $OUT/StarlightSettingsOverlay.apk"
