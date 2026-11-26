#!/usr/bin/env bash
set -euo pipefail

HERE=$(cd "$(dirname "$0")" && pwd)
BUILD=${BUILD_DIR:-$HERE/build}
AAPT2=${AAPT2:-aapt2}
ANDROID_JAR=${ANDROID_JAR:-android.jar}
D8_JAR=${D8_JAR:-d8.jar}
APKSIGNER_JAR=${APKSIGNER_JAR:-apksigner.jar}
KEYSTORE=${KEYSTORE:-$HERE/debug.keystore}

rm -rf "$BUILD"
mkdir -p "$BUILD/classes" "$BUILD/dex"

"$AAPT2" compile --dir "$HERE/res" -o "$BUILD/res.zip"
"$AAPT2" link \
  -o "$BUILD/unsigned.apk" \
  -I "$ANDROID_JAR" \
  --manifest "$HERE/AndroidManifest.xml" \
  --min-sdk-version 26 \
  --target-sdk-version 34 \
  "$BUILD/res.zip"

javac -source 8 -target 8 -Xlint:-options \
  -classpath "$ANDROID_JAR" \
  -d "$BUILD/classes" \
  "$HERE"/src/com/starlight/aboutlink/*.java

java -cp "$D8_JAR" com.android.tools.r8.D8 \
  --lib "$ANDROID_JAR" \
  --min-api 26 \
  --output "$BUILD/dex" \
  "$BUILD"/classes/com/starlight/aboutlink/*.class

(cd "$BUILD/dex" && zip -q -j "$BUILD/unsigned.apk" classes.dex)

if [ ! -f "$KEYSTORE" ]; then
  keytool -genkeypair -v \
    -keystore "$KEYSTORE" \
    -storepass starlight \
    -keypass starlight \
    -alias starlight \
    -keyalg RSA \
    -keysize 2048 \
    -validity 10000 \
    -dname "CN=Starlight, OU=Starlight Ports, O=Starlight, L=Unknown, ST=Unknown, C=US" \
    >/dev/null 2>&1
fi

java -jar "$APKSIGNER_JAR" sign \
  --ks "$KEYSTORE" \
  --ks-pass pass:starlight \
  --key-pass pass:starlight \
  --out "$BUILD/StarlightAboutLink.apk" \
  "$BUILD/unsigned.apk"

java -jar "$APKSIGNER_JAR" verify --verbose "$BUILD/StarlightAboutLink.apk" | head -5
ls -lh "$BUILD/StarlightAboutLink.apk"
