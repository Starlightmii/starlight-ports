#!/usr/bin/env bash
# Rebuild engstub.jar from source. Requires javac + d8 + an android.jar.
#
#   ANDROID_JAR=/path/to/android.jar BUILD_TOOLS=/path/to/build-tools ./build.sh
set -euo pipefail
cd "$(dirname "$0")"

ANDROID_JAR="${ANDROID_JAR:-/tmp/opencode/r2/tools/android.jar}"
BUILD_TOOLS="${BUILD_TOOLS:-/tmp/sdk/bt/android-15}"
OUT="${OUT:-../engstub.jar}"

for f in "$ANDROID_JAR" "$BUILD_TOOLS/d8"; do
  [ -e "$f" ] || { echo "missing: $f" >&2; exit 1; }
done

rm -rf build && mkdir -p build/classes build/dex
javac -source 8 -target 8 -nowarn -cp "$ANDROID_JAR" \
  -d build/classes $(find src -name '*.java')
"$BUILD_TOOLS/d8" --release --min-api 26 --lib "$ANDROID_JAR" \
  --output build/dex $(find build/classes -name '*.class')
rm -f build/engstub.jar
( cd build/dex && zip -q -X ../engstub.jar classes.dex )
cp build/engstub.jar "$OUT"
echo "built $OUT"
unzip -l "$OUT"
