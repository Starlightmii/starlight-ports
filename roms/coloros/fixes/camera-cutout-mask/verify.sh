#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"

SRC="source/oplus_framework_res_overlay.display.product.25022.apk"
OUT="patched/oplus_framework_res_overlay.display.product.25022.apk"
APKSIGNER_JAR="${APKSIGNER_JAR:-$HOME/.cache/work/bt/apksigner.jar}"
ZIPALIGN="${ZIPALIGN:-$HOME/.cache/work/bt/zipalign}"

for f in "$SRC" "$OUT" "$APKSIGNER_JAR" "$ZIPALIGN"; do
  [ -f "$f" ] || { echo "ERROR: missing $f" >&2; exit 1; }
done

echo "== signature"
java -jar "$APKSIGNER_JAR" verify --print-certs "$OUT" 2>&1 | \
  grep -E "Signer #1 certificate DN|Signer #1 certificate SHA-256 digest"

echo "== zip alignment (-p 4)"
"$ZIPALIGN" -c -p 4 "$OUT" && echo OK

tmp="$(mktemp -d)"
trap 'rm -rf "$tmp"' EXIT
unzip -q -o "$OUT" -d "$tmp"

echo "== manifest / arsc / corner drawables unchanged"
for n in resources.arsc AndroidManifest.xml \
         res/drawable-xxhdpi-v4/oplus_rc_bottom_left.png \
         res/drawable-xxhdpi-v4/oplus_rc_bottom_right.png \
         res/drawable-xxhdpi-v4/oplus_rc_top_left.png \
         res/drawable-xxhdpi-v4/oplus_rc_top_right.png; do
  a="$(unzip -p "$SRC" "$n" | sha256sum | cut -d' ' -f1)"
  b="$(unzip -p "$OUT" "$n" | sha256sum | cut -d' ' -f1)"
  [ "$a" = "$b" ] || { echo "MISMATCH: $n" >&2; exit 1; }
  echo "  ok $n"
done

echo "== cutout drawable transparent"
python3 - "$tmp" <<'PY'
import sys
from PIL import Image
p = sys.argv[1] + '/res/drawable-xxhdpi-v4/oplus_rc_cutout.png'
bbox = Image.open(p).convert('RGBA').split()[3].getbbox()
print('  alpha bbox:', bbox)
assert bbox is None
PY

echo "== idmap2 mapping (needs adb device; optional)"
if command -v adb >/dev/null 2>&1 && adb get-state >/dev/null 2>&1; then
  adb push "$OUT" /data/local/tmp/camera_cutout_mask.apk >/dev/null
  adb shell 'rm -f /data/local/tmp/camera_cutout_mask.idmap; idmap2 create \
    --target-apk-path /system_ext/framework/oplus-framework-res.apk \
    --overlay-apk-path /data/local/tmp/camera_cutout_mask.apk \
    --idmap-path /data/local/tmp/camera_cutout_mask.idmap --ignore-overlayable && \
    idmap2 dump --idmap-path /data/local/tmp/camera_cutout_mask.idmap | \
    grep -E "oplus_rc_(cutout|top_left)"'
else
  echo "  skipped (no adb device)"
fi

echo "verify OK"
sha256sum "$OUT"
