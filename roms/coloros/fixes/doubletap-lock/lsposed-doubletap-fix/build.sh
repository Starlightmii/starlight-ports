#!/usr/bin/env bash
# Build the Starlight Falling Star LSPosed module.
#
# Requirements (host, not the device):
#   - JDK 8+ (javac, keytool)
#   - Android SDK build-tools (aapt2, d8, zipalign, apksigner)
#   - Android platform android.jar (API 29+)
#   - Xposed API jar (api-82.jar from api.xposed.info)
#
# Environment overrides:
#   ANDROID_JAR   path to android.jar          (default: $SDK/platforms/android-35/android.jar)
#   BUILD_TOOLS   path to build-tools dir      (default: $SDK/build-tools/35.0.0)
#   XPOSED_JAR    path to api-82.jar           (default: ./libs/api-82.jar)
#   OUT           output directory             (default: ./out)
set -euo pipefail

here="$(cd "$(dirname "$0")" && pwd)"
SDK="${ANDROID_SDK_ROOT:-${ANDROID_HOME:-/tmp/sdk}}"
ANDROID_JAR="${ANDROID_JAR:-$SDK/platforms/android-35/android.jar}"
BUILD_TOOLS="${BUILD_TOOLS:-$SDK/build-tools/35.0.0}"
XPOSED_JAR="${XPOSED_JAR:-$here/libs/api-82.jar}"
OUT="${OUT:-$here/out}"

# Local temporary SDK layout used while bootstrapping on this workstation.
if [ ! -f "$ANDROID_JAR" ] && [ -f /tmp/sdk/pf/android-35/android.jar ]; then
    ANDROID_JAR=/tmp/sdk/pf/android-35/android.jar
fi
if [ ! -x "$BUILD_TOOLS/aapt2" ] && [ -x /tmp/sdk/bt/android-15/aapt2 ]; then
    BUILD_TOOLS=/tmp/sdk/bt/android-15
fi
if [ ! -f "$XPOSED_JAR" ] && [ -f /tmp/sdk/api-82.jar ]; then
    XPOSED_JAR=/tmp/sdk/api-82.jar
fi

for f in "$ANDROID_JAR" "$XPOSED_JAR"; do
    [ -f "$f" ] || { echo "missing: $f" >&2; exit 1; }
done
for t in aapt2 d8 zipalign apksigner; do
    [ -x "$BUILD_TOOLS/$t" ] || { echo "missing build-tool: $BUILD_TOOLS/$t" >&2; exit 1; }
done

rm -rf "$OUT"
mkdir -p "$OUT/res" "$OUT/gen" "$OUT/classes" "$OUT/dex"

echo "[1/6] aapt2 compile"
"$BUILD_TOOLS/aapt2" compile --dir "$here/res" -o "$OUT/res/compiled.zip"

echo "[2/6] aapt2 link"
"$BUILD_TOOLS/aapt2" link \
    -o "$OUT/unsigned.apk" \
    -I "$ANDROID_JAR" \
    --manifest "$here/AndroidManifest.xml" \
    -A "$here/assets" \
    -R "$OUT/res/compiled.zip" \
    --java "$OUT/gen" \
    --min-sdk-version 29 \
    --target-sdk-version 35 \
    --auto-add-overlay

echo "[3/6] javac"
# The repo path contains spaces; xargs -0 keeps each path as one argv entry.
find "$here/src" "$OUT/gen" -name '*.java' -print0 \
    | xargs -0 javac -source 8 -target 8 -Xlint:-options \
        -classpath "$ANDROID_JAR:$XPOSED_JAR" \
        -d "$OUT/classes"

echo "[4/6] d8"
( cd "$OUT/classes" && find . -name '*.class' -print0 \
    | xargs -0 "$BUILD_TOOLS/d8" --release --min-api 29 --lib "$ANDROID_JAR" --output "$OUT/dex" )

echo "[5/6] package + align"
( cd "$OUT/dex" && zip -q -u "$OUT/unsigned.apk" classes.dex )
"$BUILD_TOOLS/zipalign" -f 4 "$OUT/unsigned.apk" "$OUT/aligned.apk"

echo "[6/6] sign"
if [ ! -f "$here/debug.keystore" ]; then
    keytool -genkeypair -keystore "$here/debug.keystore" -alias starlight \
        -keyalg RSA -keysize 2048 -validity 10000 \
        -storepass android -keypass android \
        -dname "CN=Starlight Ports, O=Starlight, C=IN" >/dev/null 2>&1
fi
"$BUILD_TOOLS/apksigner" sign \
    --ks "$here/debug.keystore" --ks-key-alias starlight \
    --ks-pass pass:android --key-pass pass:android \
    --out "$here/starlight-doubletap-fix.apk" "$OUT/aligned.apk"
"$BUILD_TOOLS/apksigner" verify --print-certs "$here/starlight-doubletap-fix.apk" | head -3

echo "built: $here/starlight-doubletap-fix.apk"
