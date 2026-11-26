#!/bin/sh
# Build the Starlight Native Torch LSPosed module APK.
# Requires: javac, /tmp/opencode/tools/android-14 (build-tools), android.jar.
set -eu

HERE=$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)
BT=${BT:-/tmp/opencode/tools/android-14}
AJAR=${AJAR:-/tmp/opencode/tools/android-35/android.jar}
STUB="$HERE/build/xposed-api-stub.jar"
KS=${KS:-$HOME/.cache/work/keys/overlay.jks}
KSP=${KSP:-starlight}
VERSION=${VERSION:-2.0}
OUT=${OUT:-$HERE/StarlightNativeTorch-v$VERSION.apk}

[ -f "$AJAR" ] || { echo "missing android.jar: $AJAR" >&2; exit 1; }
[ -f "$STUB" ] || { echo "missing xposed stub: $STUB" >&2; exit 1; }
[ -f "$KS" ]   || { echo "missing keystore: $KS" >&2; exit 1; }

rm -rf "$HERE/build/hook-classes" "$HERE/build/dex" "$HERE/build/apk"
mkdir -p "$HERE/build/hook-classes" "$HERE/build/dex" "$HERE/build/apk"

echo "== javac"
javac -source 8 -target 8 -Xlint:-options \
    -cp "$AJAR:$STUB" \
    -d "$HERE/build/hook-classes" \
    "$HERE/src/com/starlight/torchnative/Hook.java"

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
    zi = zipfile.ZipInfo(name, date_time=(2026, 11, 10, 0, 0, 0))
    zi.compress_type = zipfile.ZIP_DEFLATED
    zi.external_attr = 0o644 << 16
    zout.writestr(zi, open(path, 'rb').read())
zout.close()
print('entries:', len(zipfile.ZipFile(out).namelist()))
PY

echo "== zipalign"
"$BT/zipalign" -p -f 4 "$HERE/build/apk/withdex.apk" "$HERE/build/apk/aligned.apk"

echo "== sign"
"$BT/apksigner" sign --ks "$KS" --ks-key-alias overlay \
    --ks-pass "pass:$KSP" --key-pass "pass:$KSP" \
    --out "$OUT" "$HERE/build/apk/aligned.apk"

echo "== verify"
"$BT/apksigner" verify --print-certs "$OUT" | sed -n '1,3p'
unzip -l "$OUT"
echo "built: $OUT"
