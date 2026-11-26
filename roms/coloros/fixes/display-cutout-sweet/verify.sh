#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"

APK="patched/android_framework_res_overlay.display.product.24851.apk"
APKTOOL_JAR="${APKTOOL_JAR:-$HOME/.cache/work/apktool.jar}"
APKSIGNER_JAR="${APKSIGNER_JAR:-$HOME/.cache/work/bt/apksigner.jar}"
EXPECTED="79841bb52fa09dc50994bccfa8c2496baecf66f2227cbb65fd7ef69999740532"

[ -f "$APK" ] || { echo "ERROR: missing $APK" >&2; exit 1; }
[ -f "$APKTOOL_JAR" ] || { echo "ERROR: missing $APKTOOL_JAR" >&2; exit 1; }
[ -f "$APKSIGNER_JAR" ] || { echo "ERROR: missing $APKSIGNER_JAR" >&2; exit 1; }

java -jar "$APKSIGNER_JAR" verify "$APK"
echo "signature OK"

WORK="$(mktemp -d)"
trap 'rm -rf "$WORK"' EXIT
java -jar "$APKTOOL_JAR" d -f -o "$WORK/dec" "$APK" >/dev/null

grep -Fq 'M -24.5 51.75 a 24.5 24.5 0 1 0 49 0 a 24.5 24.5 0 1 0 -49 0 Z' \
  "$WORK/dec/res/values/strings.xml" || { echo "ERROR: cutout path mismatch" >&2; exit 1; }
grep -Fq 'M 0,0 H -33 V 93 H 33 V 0 H 0 Z' \
  "$WORK/dec/res/values/strings.xml" || { echo "ERROR: rect approximation mismatch" >&2; exit 1; }
grep -Fq 'android:isStatic="true"' "$WORK/dec/AndroidManifest.xml" || { echo "ERROR: not static" >&2; exit 1; }
grep -Fq 'android:priority="700"' "$WORK/dec/AndroidManifest.xml" || { echo "ERROR: priority mismatch" >&2; exit 1; }
grep -Fq 'android:targetPackage="android"' "$WORK/dec/AndroidManifest.xml" || { echo "ERROR: target mismatch" >&2; exit 1; }
echo "manifest OK"

sum="$(sha256sum "$APK" | cut -d' ' -f1)"
if [ "$sum" = "$EXPECTED" ]; then
  echo "sha256 OK: $sum"
else
  echo "NOTE: sha256 $sum (rebuild differs from shipped $EXPECTED)"
  [ "${STRICT_SHA:-0}" = 1 ] && { echo "ERROR: sha256 mismatch" >&2; exit 1; }
fi
