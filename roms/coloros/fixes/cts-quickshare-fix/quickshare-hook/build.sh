#!/usr/bin/env bash
# Build Starlight-QuickShare-Hook.apk from source.
#
# Usage:
#   BUILD_TOOLS=/path/to/android-15 ANDROID_JAR=/path/to/android.jar \
#     KS=/path/to/debug.keystore ./build.sh
#
# Defaults match the Starlight build host. The APK is built with a hand-written
# Xposed API stub set (the upstream xposed-api.jar on this host was a corrupt
# 404 page). Keep the stubs' method descriptors identical to the real
# de.robv.android.xposed API: a wrong return type compiles fine but fails at
# runtime with NoSuchMethodError.

set -euo pipefail
cd "$(dirname "$0")"

BUILD_TOOLS="${BUILD_TOOLS:-/tmp/sdk/bt/android-15}"
ANDROID_JAR="${ANDROID_JAR:-/tmp/opencode/r2/tools/android.jar}"
KS="${KS:-/tmp/opencode/r2/tools/debug.keystore}"
KS_PASS="${KS_PASS:-android}"
KS_ALIAS="${KS_ALIAS:-androiddebugkey}"
OUT="${OUT:-build/Starlight-QuickShare-Hook.apk}"

command -v javac >/dev/null
for f in "$ANDROID_JAR" "$BUILD_TOOLS/aapt2" "$BUILD_TOOLS/d8" \
         "$BUILD_TOOLS/zipalign" "$BUILD_TOOLS/apksigner" "$KS"; do
  [ -e "$f" ] || { echo "missing: $f" >&2; exit 1; }
done

rm -rf build && mkdir -p build/stubout build/out build/dex build/base build/assets
cp assets/xposed_init build/assets/xposed_init
# d8 writes build/dex/classes.dex; the APK needs classes.dex at the archive root.

# 1. Xposed API stubs (compile-time only; not packaged).
javac -source 8 -target 8 -nowarn -cp "$ANDROID_JAR" \
  -d build/stubout $(find stubs -name '*.java')

# 2. Module code.
javac -source 8 -target 8 -nowarn -cp "$ANDROID_JAR:build/stubout" \
  -d build/out $(find src -name '*.java')

# 3. Dex (all classes, including anonymous inner classes such as Hook$1).
#    Omitting inner classes produces NoClassDefFoundError at hook install time.
"$BUILD_TOOLS/d8" --release --min-api 26 --lib "$ANDROID_JAR" \
  --output build/dex $(find build/out -name '*.class')

# 4. Binary manifest + resources.arsc.
"$BUILD_TOOLS/aapt2" link -I "$ANDROID_JAR" --min-sdk-version 29 \
  --target-sdk-version 35 --manifest AndroidManifest.xml -o build/base/base.apk
unzip -o -q build/base/base.apk AndroidManifest.xml resources.arsc -d build/base

# 5. Package: binary manifest first, compressed code/assets, stored arsc.
rm -f build/unsigned.apk
( cd build/base && zip -q -X ../../build/unsigned.apk AndroidManifest.xml )
cp build/dex/classes.dex build/classes.dex
( cd build && zip -q -X -9 unsigned.apk classes.dex assets/xposed_init )
( cd build/base && zip -q -X -0 ../../build/unsigned.apk resources.arsc )

# 6. Align + sign.
mkdir -p "$(dirname "$OUT")"
"$BUILD_TOOLS/zipalign" -f -p 4 build/unsigned.apk build/aligned.apk
"$BUILD_TOOLS/apksigner" sign --ks "$KS" --ks-pass "pass:$KS_PASS" \
  --key-pass "pass:$KS_PASS" --ks-key-alias "$KS_ALIAS" \
  --min-sdk-version 29 --out "$OUT" build/aligned.apk
"$BUILD_TOOLS/apksigner" verify --min-sdk-version 29 --print-certs "$OUT" | head -3
sha256sum "$OUT"
