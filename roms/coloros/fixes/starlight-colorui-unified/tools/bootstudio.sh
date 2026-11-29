#!/system/bin/sh
# bootstudio.sh — boot animation studio backend (ported from Sweet Logo Studio).
#
# Supports two import types:
#   1. bootanimation.zip import (adopt as-is, recenter, repack STORED)
#   2. GIF -> frames upload -> build STORED multipart bootanimation.zip
#
# Uses a hand-rolled STORED zip writer (bootanim decoder refuses deflated zips).
# Runs under busybox sh for a POSIX-safe printf.
#
# Usage:
#   sh bootstudio.sh zipimport ZIP NAME
#   sh bootstudio.sh build JOB FPS MODE NAME FRAMES SOURCE
set -eu

MODDIR=${MODDIR:-/data/adb/modules/starlight_colorui_unified}
DATA=/data/adb/starlight_colorui
ANIM_W=${STARLIGHT_BOOT_W:-}
ANIM_H=${STARLIGHT_BOOT_H:-}
if [ -z "$ANIM_W" ] || [ -z "$ANIM_H" ]; then
  _ws=$(wm size 2>/dev/null | sed -n 's/.*: *\([0-9][0-9]*\)x\([0-9][0-9]*\).*/\1 \2/p' | tail -n 1)
  ANIM_W=$(printf '%s' "$_ws" | cut -d' ' -f1)
  ANIM_H=$(printf '%s' "$_ws" | cut -d' ' -f2)
  case "$ANIM_W" in ''|*[!0-9]*) ANIM_W=1080 ;; esac
  case "$ANIM_H" in ''|*[!0-9]*) ANIM_H=2400 ;; esac
fi
ANIM_MAX_FRAMES=1800
ANIM_MAX_FRAME_BYTES=4194304
ANIM_MAX_SECONDS=10

file_size() { stat -c %s "$1" 2>/dev/null || echo 0; }
file_sha() { sha256sum "$1" | cut -c1-64; }
hex_at() { dd if="$1" bs=4096 iflag=skip_bytes,count_bytes skip="$2" count="$3" 2>/dev/null | od -An -v -tx1 | tr -d ' \n'; }

zip_is_anim() {
  _names=$(unzip -l "$1" 2>/dev/null || true)
  _c=$(printf '%s\n' "$_names" | awk '{print $4}' | grep -icE '(^|/)desc\.txt$')
  [ "$_c" -ge 1 ]
}

# ---- stored zip writer ----
le16() { printf "\\$(printf %03o $(($1 & 255)))\\$(printf %03o $((($1 >> 8) & 255)))"; }
le32() { le16 $(($1 & 65535)); le16 $((($1 >> 16) & 65535)); }
ZN=0
zip_add_stored() {
  _zz=$1; _zn=$2; _zs=$3; _za=$4
  _zcrc=$(busybox crc32 "$_zs" 2>/dev/null | cut -d' ' -f1)
  case "$_zcrc" in ''|*[!0-9a-fA-F]*) return 1 ;; esac
  _zcrc=$((0x$_zcrc)); _zus=$(file_size "$_zs"); _zoff=$(file_size "$_zz"); _znl=${#_zn}
  { printf 'PK\003\004'; le16 10; le16 0; le16 0; le16 0; le16 33
    le32 "$_zcrc"; le32 "$_zus"; le32 "$_zus"; le16 "$_znl"; le16 0; printf '%s' "$_zn"
  } >> "$_zz"
  cat "$_zs" >> "$_zz"
  { printf 'PK\001\002'; le16 798; le16 10; le16 0; le16 0; le16 0; le16 33
    le32 "$_zcrc"; le32 "$_zus"; le32 "$_zus"; le16 "$_znl"; le16 0; le16 0; le16 0; le16 0
    le32 "$_za"; le32 "$_zoff"; printf '%s' "$_zn"
  } >> "$TMP/cd"
  ZN=$((ZN + 1))
}
zip_end() {
  _cdo=$(file_size "$1"); _cds=$(file_size "$TMP/cd")
  cat "$TMP/cd" >> "$1"
  { printf 'PK\005\006'; le16 0; le16 0; le16 "$ZN"; le16 "$ZN"; le32 "$_cds"; le32 "$_cdo"; le16 0; } >> "$1"
}

parse_header() {
  _l=$(printf '%s\n' "$1" | tr -d '\r' | sed -e 's/#.*//' -e '/^[[:space:]]*$/d' | head -n 1)
  set -- $_l
  if [ "$1" = g ]; then shift; fi
  G_W=${1:-0}; G_H=${2:-0}; G_FPS=${3:-30}
  G_OX=0; G_OY=0
  if [ "$#" -ge 5 ]; then G_OX=${3:-0}; G_OY=${4:-0}; G_FPS=$5; fi
  case "$G_FPS" in ''|*[!0-9]*) G_FPS=30 ;; esac
}

center_desc() {
  _src=$1; _out=$2
  _desc=$(unzip -p "$_src" desc.txt 2>/dev/null | tr -d '\r')
  [ -n "$_desc" ] || return 1
  parse_header "$_desc"
  [ "$G_W" -gt 0 ] 2>/dev/null && [ "$G_H" -gt 0 ] 2>/dev/null || return 1
  _ox=0; _oy=0
  if [ "$ANIM_W" -gt "$G_W" ]; then _ox=$(( (ANIM_W - G_W) / 2 )); fi
  if [ "$ANIM_H" -gt "$G_H" ]; then _oy=$(( (ANIM_H - G_H) / 2 )); fi
  {
    printf 'g %s %s %s %s %s\n' "$G_W" "$G_H" "$_ox" "$_oy" "$G_FPS"
    printf '%s\n' "$_desc" | sed -n '2,$p'
  } > "$_out"
}

sanitize_name() { printf '%s' "$1" | tr -cd 'A-Za-z0-9._-' | cut -c1-40; }

install_boot() {
  _bn=$1
  _dir="$MODDIR/assets/bootanimation/$_bn"
  mkdir -p "$MODDIR/assets/bootanimation"
  rm -rf "$_dir"; mkdir -p "$_dir"
  cp -f "$TMP/bootanimation.zip" "$_dir/bootanimation.zip"
  cp -f "$TMP/bootanimation.zip" "$_dir/rbootanimation.zip"
  chmod 0644 "$_dir"/*.zip 2>/dev/null
  chcon u:object_r:system_file:s0 "$_dir"/*.zip 2>/dev/null
}

TMP=/data/adb/starlight_colorui/tmp/bootstudio_$$
mkdir -p "$TMP"; : > "$TMP/cd"; : > "$TMP/bootanimation.zip"; ZN=0

CMD=${1:-}; shift || true

case "$CMD" in
  zipimport)
    _z=$1; _nm=${2:-}
    [ -f "$_z" ] || { echo '{"ok":false,"error":"no_file"}'; exit 1; }
    zip_is_anim "$_z" || { echo '{"ok":false,"error":"not_anim"}'; exit 1; }
    _desc=$(unzip -p "$_z" desc.txt 2>/dev/null | tr -d '\r')
    [ -n "$_desc" ] || { echo '{"ok":false,"error":"empty_desc"}'; exit 1; }
    parse_header "$_desc"
    _parts=$(printf '%s\n' "$_desc" | tr -d '\r' | sed -e 's/#.*//' | awk 'NR>1 && ($1=="p"||$1=="c") {print $4}')
    [ -n "$_parts" ] || { echo '{"ok":false,"error":"no_parts"}'; exit 1; }
    _nf=0
    for _p in $_parts; do
      _c=$(unzip -l "$_z" 2>/dev/null | awk '{print $4}' | grep "^$_p/" | grep -vc '/$')
      _nf=$((_nf + _c))
    done
    [ "$_nf" -ge 1 ] || { echo '{"ok":false,"error":"no_frames"}'; exit 1; }
    [ "$_nf" -le "$ANIM_MAX_FRAMES" ] || { echo '{"ok":false,"error":"too_many"}'; exit 1; }
    _xd="$TMP/x"; rm -rf "$_xd"; mkdir -p "$_xd"
    unzip -o -q "$_z" -d "$_xd" 2>/dev/null || { echo '{"ok":false,"error":"extract"}'; exit 1; }
    center_desc "$_z" "$_xd/desc.txt" || { echo '{"ok":false,"error":"center"}'; exit 1; }
    zip_add_stored "$TMP/bootanimation.zip" desc.txt "$_xd/desc.txt" 2175008768 || { echo '{"ok":false,"error":"zip_desc"}'; exit 1; }
    for _p in $_parts; do
      [ -d "$_xd/$_p" ] || continue
      for _f in $(ls "$_xd/$_p" | sort); do
        zip_add_stored "$TMP/bootanimation.zip" "$_p/$_f" "$_xd/$_p/$_f" 2175008768 || { echo '{"ok":false,"error":"zip_frame"}'; exit 1; }
      done
    done
    zip_end "$TMP/bootanimation.zip"
    [ -z "$_nm" ] && _nm=$(basename "$_z" .zip)
    _name=$(sanitize_name "$_nm"); [ -n "$_name" ] || _name=imported
    install_boot "$_name"
    _sha=$(file_sha "$TMP/bootanimation.zip"); _size=$(file_size "$TMP/bootanimation.zip")
    rm -rf "$TMP"
    echo "{\"ok\":true,\"name\":\"$_name\",\"frames\":$_nf,\"fps\":$G_FPS,\"size\":$_size,\"sha256\":\"$_sha\"}"
    ;;
  build)
    _job=$1; _fps=$2; _mode=${3:-loop}; _name=$4; _frames=$5; _src=${6:-}
    _jd="$DATA/tmp/anim_$_job"
    [ -d "$_jd/part0" ] || { echo '{"ok":false,"error":"no_upload"}'; exit 1; }
    case "$_fps" in ''|*[!0-9]*) echo '{"ok":false,"error":"bad_fps"}'; exit 1 ;; esac
    case "$_mode" in loop|loopboot|hold) ;; *) echo '{"ok":false,"error":"bad_mode"}'; exit 1 ;; esac
    [ "$_frames" -ge 1 ] 2>/dev/null && [ "$_frames" -le "$ANIM_MAX_FRAMES" ] 2>/dev/null || { echo '{"ok":false,"error":"bad_frames"}'; exit 1; }
    _have=$(ls "$_jd/part0" | grep -c '^[0-9]\{5\}\.jpg$')
    [ "$_have" = "$_frames" ] || { echo "{\"ok\":false,\"error\":\"frames_missing\",\"have\":$_have,\"want\":$_frames}"; exit 1; }
    _maxf=$ANIM_MAX_FRAMES
    if [ "$_mode" != loopboot ]; then
      _maxf=$((ANIM_MAX_SECONDS * _fps)); [ "$_maxf" -gt "$ANIM_MAX_FRAMES" ] && _maxf=$ANIM_MAX_FRAMES
    fi
    if [ "$_frames" -gt "$_maxf" ]; then _frames=$_maxf; fi
    _last=$(ls "$_jd/part0" | sort | tail -n 1)
    if [ "$_mode" = hold ]; then
      mkdir -p "$_jd/part1"; cp -f "$_jd/part0/$_last" "$_jd/part1/00000.jpg"
      printf 'g %s %s 0 0 %s\nc 1 0 part0\np 0 0 part1\n' "$ANIM_W" "$ANIM_H" "$_fps" > "$_jd/desc.txt"
      _parts="part0 part1"
    elif [ "$_mode" = loopboot ] || [ "$_mode" = loop ]; then
      cp -rf "$_jd/part0" "$_jd/part1"
      printf 'g %s %s 0 0 %s\nc 1 0 part0\np 0 0 part1\n' "$ANIM_W" "$ANIM_H" "$_fps" > "$_jd/desc.txt"
      _parts="part0 part1"
    else
      printf 'g %s %s 0 0 %s\np 0 0 part0\n' "$ANIM_W" "$ANIM_H" "$_fps" > "$_jd/desc.txt"
      _parts="part0"
    fi
    zip_add_stored "$TMP/bootanimation.zip" desc.txt "$_jd/desc.txt" 2175008768 || { echo '{"ok":false,"error":"zip_desc"}'; exit 1; }
    for _p in $_parts; do
      [ -d "$_jd/$_p" ] || continue
      for _f in $(ls "$_jd/$_p" | sort); do
        zip_add_stored "$TMP/bootanimation.zip" "$_p/$_f" "$_jd/$_p/$_f" 2175008768 || { echo '{"ok":false,"error":"zip_frame"}'; exit 1; }
      done
    done
    zip_end "$TMP/bootanimation.zip"
    _name2=$(sanitize_name "$_name"); [ -n "$_name2" ] || _name2=gif_import
    install_boot "$_name2"
    _sha=$(file_sha "$TMP/bootanimation.zip"); _size=$(file_size "$TMP/bootanimation.zip")
    rm -rf "$TMP" "$_jd"
    echo "{\"ok\":true,\"name\":\"$_name2\",\"frames\":$_frames,\"fps\":$_fps,\"mode\":\"$_mode\",\"size\":$_size,\"sha256\":\"$_sha\",\"source\":\"$_src\"}"
    ;;
  *)
    echo '{"ok":false,"error":"usage"}'
    exit 1
    ;;
esac
