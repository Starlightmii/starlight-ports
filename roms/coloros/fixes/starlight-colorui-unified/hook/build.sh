#!/bin/sh
# Build the Starlight ColorUI LSPosed hook APK (com.android.settings).
# Requires:
#   - javac (JDK 8+)
#   - Android build-tools (d8, aapt2, zipalign, apksigner)
#   - android.jar for the target SDK
#   - xposed-api-stub.jar (bundled under torch-native/hook/build)
set -eu

HERE=$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)
BT=${BT:-/tmp/opencode/tools/android-14}
AJAR=${AJAR:-/tmp/opencode/tools/android-35/android.jar}
STUB=${STUB:-/home/starlight/Projects/Starlight Ports/roms/coloros/fixes/torch-native/hook/build/xposed-api-stub.jar}
KS=${KS:-$HOME/.cache/work/keys/overlay.jks}
KSP=${KSP:-starlight}
ALIAS=${ALIAS:-overlay}
VERSION=${VERSION:-2.0}
OUT=${OUT:-$HERE/StarlightColorUIHook-v$VERSION.apk}

[ -f "$AJAR" ] || { echo "missing android.jar: $AJAR (set AJAR)" >&2; exit 1; }
[ -f "$STUB" ] || { echo "missing xposed stub: $STUB" >&2; exit 1; }
[ -f "$KS" ]   || { echo "missing keystore: $KS (set KS)" >&2; exit 1; }
[ -x "$BT/d8" ] && [ -x "$BT/aapt2" ] && [ -x "$BT/zipalign" ] && [ -x "$BT/apksigner" ] \
    || { echo "missing build-tools under $BT (set BT)" >&2; exit 1; }

rm -rf "$HERE/build/hook-classes" "$HERE/build/dex" "$HERE/build/apk"
mkdir -p "$HERE/build/hook-classes" "$HERE/build/dex" "$HERE/build/apk"

echo "== javac"
javac -source 8 -target 8 -Xlint:-options \
    -cp "$AJAR:$STUB" \
    -d "$HERE/build/hook-classes" \
    "$HERE/src/com/starlight/colorui/SettingsHook.java"

echo "== d8"
( cd "$HERE" && find build/hook-classes -name '*.class' -print0 |
    xargs -0 "$BT/d8" --release --min-api 27 --lib "$AJAR" --output build/dex )

echo "== aapt2 link"
"$BT/aapt2" link -o "$HERE/build/apk/unsigned.apk" \
    -I "$AJAR" --manifest "$HERE/AndroidManifest.xml"

echo "== package (manifest + classes.dex + assets/xposed_init)"
python3 - "$HERE/build/apk/unsigned.apk" "$HERE/build/dex/classes.dex" \
    "$HERE/assets/xposed_init" "$HERE/build/apk/withdex.apk" <<'PY'
import sys, zipfile
base, dex, xinit, out = sys.argv[1:5]
zin = zipfile.ZipFile(base)
zout = zipfile.ZipFile(out, 'w', zipfile.ZIP_DEFLATED, compresslevel=6)
for info in zin.infolist():
    zout.writestr(info, zin.read(info.filename))
for name, path in (('classes.dex', dex), ('assets/xposed_init', xinit)):
    zi = zipfile.ZipInfo(name, date_time=(2026, 11, 27, 0, 0, 0))
    zi.compress_type = zipfile.ZIP_DEFLATED
    zi.external_attr = 0o644 << 16
    zout.writestr(zi, open(path, 'rb').read())
zout.close()
print('entries:', len(zipfile.ZipFile(out).namelist()))
PY

echo "== zipalign"
"$BT/zipalign" -p -f 4 "$HERE/build/apk/withdex.apk" "$HERE/build/apk/aligned.apk"

echo "== sign"
"$BT/apksigner" sign --ks "$KS" --ks-key-alias "$ALIAS" \
    --ks-pass "pass:$KSP" --key-pass "pass:$KSP" \
    --out "$OUT" "$HERE/build/apk/aligned.apk"

echo "== verify"
"$BT/apksigner" verify --print-certs "$OUT" | sed -n '1,3p'
unzip -l "$OUT" | head -20
echo "built: $OUT"
