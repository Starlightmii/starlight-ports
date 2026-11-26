#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"

# Replaces ONE stored PNG inside the donor RRO and re-signs the APK.
# Everything else in the archive (resources.arsc, manifest, other drawables,
# entry names, resource IDs) is preserved byte-for-byte. This matters because
# the overlay is a static RRO: we only want the cutout mask to change.

SRC="source/oplus_framework_res_overlay.display.product.25022.apk"
OUT="patched/oplus_framework_res_overlay.display.product.25022.apk"
PNG="patch/oplus_rc_cutout.png"
ENTRY="res/drawable-xxhdpi-v4/oplus_rc_cutout.png"

APKSIGNER_JAR="${APKSIGNER_JAR:-$HOME/.cache/work/bt/apksigner.jar}"
ZIPALIGN="${ZIPALIGN:-$HOME/.cache/work/bt/zipalign}"
KEYSTORE="${OVERLAY_KEYSTORE:-$HOME/.cache/work/keys/overlay.jks}"
KEYALIAS="${OVERLAY_KEYALIAS:-overlay}"
KEYPASS="${OVERLAY_KEYPASS:-starlight}"

for f in "$SRC" "$PNG" "$APKSIGNER_JAR" "$ZIPALIGN" "$KEYSTORE"; do
  [ -f "$f" ] || { echo "ERROR: missing $f" >&2; exit 1; }
done

WORK="$(mktemp -d)"
trap 'rm -rf "$WORK"' EXIT

cp "$SRC" "$WORK/unsigned.apk"
mkdir -p "$WORK/stage/$(dirname "$ENTRY")"
cp "$PNG" "$WORK/stage/$ENTRY"
( cd "$WORK/stage" && zip -q -X -0 "$WORK/unsigned.apk" "$ENTRY" )

LIBDIR="$(dirname "$ZIPALIGN")/lib64"
if [ -d "$LIBDIR" ]; then
  LD_LIBRARY_PATH="$LIBDIR${LD_LIBRARY_PATH:+:$LD_LIBRARY_PATH}" \
    "$ZIPALIGN" -f -p 4 "$WORK/unsigned.apk" "$WORK/aligned.apk"
else
  "$ZIPALIGN" -f -p 4 "$WORK/unsigned.apk" "$WORK/aligned.apk"
fi

mkdir -p "$(dirname "$OUT")"
java -jar "$APKSIGNER_JAR" sign --ks "$KEYSTORE" \
  --ks-pass "pass:$KEYPASS" --key-pass "pass:$KEYPASS" \
  --ks-key-alias "$KEYALIAS" --out "$OUT" "$WORK/aligned.apk"
java -jar "$APKSIGNER_JAR" verify --print-certs "$OUT"

# --- verify ---------------------------------------------------------------
check="$(mktemp -d)"
trap 'rm -rf "$WORK" "$check"' EXIT
unzip -q -o "$OUT" -d "$check"

python3 - "$check" <<'PY'
import sys
from PIL import Image
d = sys.argv[1]
bbox = Image.open(d + '/res/drawable-xxhdpi-v4/oplus_rc_cutout.png').convert('RGBA').split()[3].getbbox()
assert bbox is None, f'cutout still has opaque pixels: {bbox}'
print('cutout drawable: fully transparent (alpha bbox None)')
PY

for n in resources.arsc AndroidManifest.xml \
         res/drawable-xxhdpi-v4/oplus_rc_bottom_left.png \
         res/drawable-xxhdpi-v4/oplus_rc_bottom_right.png \
         res/drawable-xxhdpi-v4/oplus_rc_top_left.png \
         res/drawable-xxhdpi-v4/oplus_rc_top_right.png; do
  a="$(unzip -p "$SRC" "$n" | sha256sum | cut -d' ' -f1)"
  b="$(unzip -p "$OUT" "$n" | sha256sum | cut -d' ' -f1)"
  [ "$a" = "$b" ] || { echo "ERROR: $n changed ($a -> $b)" >&2; exit 1; }
done
echo "resources.arsc, manifest and corner drawables byte-identical"

echo "built $OUT"
sha256sum "$OUT"
