#!/usr/bin/env bash
# sign-theme-apks.sh — re-sign all theme overlay APKs with a dev keystore.
#
# The shipped overlay APKs carry a v3 APK signature block that no longer
# matches their contents (they were edited after being signed), so Android
# rejects them and the material/normal theme silently fails to apply. This
# script re-signs every APK under assets/theme/{material,normal} so idmap2
# and the overlay manager accept them again.
#
# The keystore is a local developer key (NOT committed). Overlay signature
# policy is enforced by the framework; if a specific system overlayable
# resource still requires the platform signature, those mappings are dropped
# by idmap2 while the rest still apply.

set -euo pipefail

HERE=$(cd "$(dirname "$0")" && pwd)
MODULE_ROOT=$(dirname "$HERE")
KEYSTORE=${STARLIGHT_KS:-$HOME/.starlight-theme.keystore}
KS_PASS=starlight
ALIAS=starlight
APKSIGNER=${APKSIGNER:-apksigner}

if ! command -v "$APKSIGNER" >/dev/null 2>&1; then
  echo "ERROR: apksigner not found (set APKSIGNER or install build-tools)" >&2
  exit 1
fi
if ! command -v keytool >/dev/null 2>&1; then
  echo "ERROR: keytool not found (JDK required)" >&2
  exit 1
fi

if [ ! -f "$KEYSTORE" ]; then
  keytool -genkeypair -keystore "$KEYSTORE" -storepass "$KS_PASS" \
    -keypass "$KS_PASS" -alias "$ALIAS" -keyalg RSA -keysize 2048 \
    -validity 10000 -dname "CN=Starlight ColorUI, O=Starlight, C=IN" \
    >/dev/null 2>&1
  echo "Generated keystore: $KEYSTORE"
fi

TMP=$(mktemp -d)
trap 'rm -rf "$TMP"' EXIT
count=0
for apk in "$MODULE_ROOT"/assets/theme/material/*.apk "$MODULE_ROOT"/assets/theme/normal/*.apk; do
  [ -f "$apk" ] || continue
  out="$TMP/$(basename "$apk")"
  "$APKSIGNER" sign --ks "$KEYSTORE" --ks-pass "pass:$KS_PASS" \
    --key-pass "pass:$KS_PASS" --ks-key-alias "$ALIAS" \
    --out "$out" "$apk" >/dev/null 2>&1
  "$APKSIGNER" verify --print-certs "$out" >/dev/null 2>&1 \
    || { echo "ERROR: sign verification failed for $apk" >&2; exit 1; }
  cp -f "$out" "$apk"
  echo "signed: ${apk#"$MODULE_ROOT"/}"
  count=$((count + 1))
done
echo "Signed $count theme APKs"
