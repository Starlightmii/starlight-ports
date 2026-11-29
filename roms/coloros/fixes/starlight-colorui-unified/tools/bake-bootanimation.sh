#!/system/bin/sh
# bake-bootanimation.sh — Bake MP4/GIF into bootanimation.zip + rbootanimation.zip
#
# Usage:
#   sh bake-bootanimation.sh <input> <variant> [style] [intro_seconds] \
#       [loop_seconds] [fps] [palette_colors] [format]
#
# style: oneplus | oppofx | full   (default full for new logos)
# format: jpeg | png                (jpeg default for full/video; png for GIF palette)
#
# The "full" style outputs a fullscreen 1080x2400 cover-cropped animation in
# three phases (intro -> loop -> hold) using compact JPEG frames, inspired by
# the ROG / Tachibana boot animations.

set -euo pipefail

INPUT_MP4="${1:?Usage: $0 <input> <variant> [style] [intro] [loop] [fps] [colors] [format]}"
VARIANT_NAME="${2:?Variant name required}"
STYLE="${3:-full}"
INTRO_DUR="${4:-2.0}"
LOOP_DUR="${5:-3.0}"
FPS="${6:-30}"
PALETTE_COLORS="${7:-64}"
FORMAT="${8:-jpeg}"

SCRIPT_DIR="$(cd "$(dirname "$0")" && pwd)"
MODULE_ROOT="$(dirname "$SCRIPT_DIR")"
OUT_DIR="$MODULE_ROOT/assets/bootanimation/$VARIANT_NAME"
BUILD_DIR="/tmp/bootanim_build_$$"

# Fullscreen canvas follows the running device (universal across ColorOS phones).
FULL_W=${BOOT_W:-}
FULL_H=${BOOT_H:-}
if [ -z "$FULL_W" ] || [ -z "$FULL_H" ]; then
  _ws=$(wm size 2>/dev/null | sed -n 's/.*: *\([0-9][0-9]*\)x\([0-9][0-9]*\).*/\1 \2/p' | tail -n 1)
  FULL_W=$(printf '%s' "$_ws" | cut -d' ' -f1)
  FULL_H=$(printf '%s' "$_ws" | cut -d' ' -f2)
  case "$FULL_W" in ''|*[!0-9]*) FULL_W=1080 ;; esac
  case "$FULL_H" in ''|*[!0-9]*) FULL_H=2400 ;; esac
fi

case "$STYLE" in
  oneplus)
    WIDTH=1272; HEIGHT=423; RBOOT_WIDTH=1272; RBOOT_HEIGHT=423
    OFFSET_BOOT=706; OFFSET_RBOOT=706; NAME_PREFIX="OnePlus_"; MODE=contain
    ;;
  oppofx)
    WIDTH=1256; HEIGHT=677; RBOOT_WIDTH=1216; RBOOT_HEIGHT=177
    OFFSET_BOOT=599; OFFSET_RBOOT=813; NAME_PREFIX="FINDX_"; MODE=contain
    ;;
  full)
    WIDTH=$FULL_W; HEIGHT=$FULL_H; RBOOT_WIDTH=$FULL_W; RBOOT_HEIGHT=$FULL_H
    OFFSET_BOOT=0; OFFSET_RBOOT=0; NAME_PREFIX="frame_"; MODE=cover
    ;;
  *) STYLE=full
     WIDTH=$FULL_W; HEIGHT=$FULL_H; RBOOT_WIDTH=$FULL_W; RBOOT_HEIGHT=$FULL_H
     OFFSET_BOOT=0; OFFSET_RBOOT=0; NAME_PREFIX="frame_"; MODE=cover
     ;;
esac

# GIF uses palette PNG unless jpeg explicitly requested.
case "$INPUT_MP4" in
  *.gif|*.GIF) [ "$FORMAT" = "jpeg" ] || FORMAT=png ;;
esac

if [ "$FORMAT" = "jpeg" ]; then
  FRAME_EXT="jpg"
  if [ "$MODE" = "cover" ]; then
    FRAME_VF="fps=${FPS},scale=${WIDTH}:${HEIGHT}:force_original_aspect_ratio=increase,crop=${WIDTH}:${HEIGHT},format=yuvj420p"
  else
    FRAME_VF="fps=${FPS},scale=${WIDTH}:${HEIGHT}:force_original_aspect_ratio=decrease,pad=${WIDTH}:${HEIGHT}:(ow-iw)/2:(oh-ih)/2:color=black,format=yuvj420p"
  fi
  FRAME_Q="-q:v 3"
else
  FRAME_EXT="png"
  FRAME_VF="color=c=black:size=${WIDTH}x${HEIGHT}:rate=${FPS}[bg];[0:v]fps=${FPS},scale=${WIDTH}:${HEIGHT}:force_original_aspect_ratio=decrease,pad=${WIDTH}:${HEIGHT}:(ow-iw)/2:(oh-ih)/2:color=black,format=rgba[fg];[bg][fg]overlay=0:0:shortest=1,split[a][b];[a]palettegen=max_colors=${PALETTE_COLORS}[p];[b][p]paletteuse=dither=none"
  FRAME_Q=""
fi

RBOOT_VF="color=c=black:size=${RBOOT_WIDTH}x${RBOOT_HEIGHT}:rate=${FPS}[bg];[0:v]fps=${FPS},scale=${RBOOT_WIDTH}:${RBOOT_HEIGHT}:force_original_aspect_ratio=decrease,pad=${RBOOT_WIDTH}:${RBOOT_HEIGHT}:(ow-iw)/2:(oh-ih)/2:color=black,format=rgba[fg];[bg][fg]overlay=0:0:shortest=1,split[a][b];[a]palettegen=max_colors=${PALETTE_COLORS}[p];[b][p]paletteuse=dither=none"

echo "=== Baking boot animation ==="
echo "Input    : $INPUT_MP4"
echo "Variant  : $VARIANT_NAME ($STYLE/$MODE)"
echo "Canvas   : boot ${WIDTH}x${HEIGHT}, rboot ${RBOOT_WIDTH}x${RBOOT_HEIGHT} @ ${FPS}fps"
echo "Format   : $FORMAT"
echo "Intro    : ${INTRO_DUR}s | Loop: ${LOOP_DUR}s"
echo

if [ ! -f "$INPUT_MP4" ]; then
  echo "ERROR: input file not found: $INPUT_MP4" >&2
  exit 1
fi

case "$INPUT_MP4" in
  *.gif|*.GIF) INPUT_PRE="-ignore_loop 0 -stream_loop -1" ;;
  *)           INPUT_PRE="-stream_loop -1" ;;
esac

rm -rf "$BUILD_DIR"
mkdir -p "$BUILD_DIR/boot/part0" "$BUILD_DIR/boot/part1" "$BUILD_DIR/boot/part2" "$BUILD_DIR/rboot/part0" "$BUILD_DIR/rboot/part1" "$OUT_DIR"
rm -f "$OUT_DIR"/bootanimation.zip "$OUT_DIR"/rbootanimation.zip

# ---- Multi-phase extraction ----
echo ">> Intro frames (part0)..."
ffmpeg -loglevel error -y $INPUT_PRE -t "$INTRO_DUR" -i "$INPUT_MP4" \
  -vf "$FRAME_VF" $FRAME_Q -start_number 0 "$BUILD_DIR/boot/part0/${NAME_PREFIX}%03d.$FRAME_EXT"

echo ">> Loop frames (part1)..."
ffmpeg -loglevel error -y $INPUT_PRE -ss "$INTRO_DUR" -t "$LOOP_DUR" -i "$INPUT_MP4" \
  -vf "$FRAME_VF" $FRAME_Q -start_number 0 "$BUILD_DIR/boot/part1/${NAME_PREFIX}%03d.$FRAME_EXT"

if [ "$STYLE" = "full" ]; then
  # Hold = last loop frame, single frame in part2
  LAST_FRAME="$(ls "$BUILD_DIR/boot/part1"/*.$FRAME_EXT | sort | tail -1)"
  if [ -n "$LAST_FRAME" ]; then
    cp "$LAST_FRAME" "$BUILD_DIR/boot/part2/${NAME_PREFIX}000.$FRAME_EXT"
  fi
  cat > "$BUILD_DIR/boot/desc.txt" <<EOF
g ${WIDTH} ${HEIGHT} 0 ${OFFSET_BOOT} ${FPS}

c 1 0 part0
c 1 0 part1
p 1 0 part2
EOF
else
  cat > "$BUILD_DIR/boot/desc.txt" <<EOF
# global width height offsetx offsety fps
#
g ${WIDTH} ${HEIGHT} 0 ${OFFSET_BOOT} ${FPS}

p 1 0 part0
p 0 0 part1
EOF
fi

if [ "$STYLE" = "full" ]; then
  echo ">> Packing bootanimation.zip (stored)..."
  (cd "$BUILD_DIR/boot" && zip -0 -r "$OUT_DIR/bootanimation.zip" desc.txt part0 part1 part2)
else
  echo ">> Packing bootanimation.zip (stored)..."
  (cd "$BUILD_DIR/boot" && zip -0 -r "$OUT_DIR/bootanimation.zip" desc.txt part0 part1)
fi

RBOOT_START="$(awk -v a="$INTRO_DUR" -v b="$LOOP_DUR" 'BEGIN { s = a + b - 1; if (s < 0) s = 0; printf "%.3f", s }')"

echo ">> rboot hold frames from ${RBOOT_START}s..."
ffmpeg -loglevel error -y $INPUT_PRE -ss "$RBOOT_START" -t 1 -i "$INPUT_MP4" \
  -vf "$RBOOT_VF" -start_number 0 "$BUILD_DIR/rboot/part0/${NAME_PREFIX}%03d.png"

LAST_FRAME="$(ls "$BUILD_DIR/rboot/part0"/*.png 2>/dev/null | sort | tail -1)"
if [ -z "$LAST_FRAME" ]; then
  LAST_FRAME="$(ls "$BUILD_DIR/boot/part0"/*.$FRAME_EXT | sort | tail -1)"
fi
cp "$LAST_FRAME" "$BUILD_DIR/rboot/part1/${NAME_PREFIX}000.png"

cat > "$BUILD_DIR/rboot/desc.txt" <<EOF
# global width height offsetx offsety fps
#
g ${RBOOT_WIDTH} ${RBOOT_HEIGHT} 0 ${OFFSET_RBOOT} ${FPS}

p 1 0 part0
p 0 0 part1
EOF

echo ">> Packing rbootanimation.zip (stored)..."
(cd "$BUILD_DIR/rboot" && zip -0 -r "$OUT_DIR/rbootanimation.zip" desc.txt part0 part1)

rm -rf "$BUILD_DIR"

chmod 0644 "$OUT_DIR/bootanimation.zip" "$OUT_DIR/rbootanimation.zip" 2>/dev/null || true
chcon u:object_r:system_file:s0 "$OUT_DIR/bootanimation.zip" "$OUT_DIR/rbootanimation.zip" 2>/dev/null || true

echo
echo "=== Verification ==="
echo "--- bootanimation.zip ---"
unzip -l "$OUT_DIR/bootanimation.zip"
echo
unzip -p "$OUT_DIR/bootanimation.zip" desc.txt
echo
echo "--- rbootanimation.zip ---"
unzip -l "$OUT_DIR/rbootanimation.zip" | head -20
echo
echo "--- Sizes ---"
ls -lh "$OUT_DIR"/*.zip
echo
echo "Done. Baked to: $OUT_DIR"
