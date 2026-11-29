#!/system/bin/sh
MODDIR=$(cd "$(dirname "$0")" && pwd)
DATA=/data/adb/starlight_colorui
CFG=$DATA/config.conf
IMPORTS=$DATA/imports
LOGS=$DATA/logs
LOG_FILE=$LOGS/starlight.log
MAX_LOG_SIZE=524288
LIVE_DIR=$MODDIR/assets/live
LIVE_DIR_MUTED=$MODDIR/assets/live_muted
MOD_MP_BASE=$MODDIR/my_product/decouping_wallpaper/common/wallpaper_group/00_ColorOS15
BOOT_BIND_TARGETS="/my_product/media/bootanimation /product/media /system/product/media /system/media"
[ -f "$MODDIR/tools/bootpaths.sh" ] && . "$MODDIR/tools/bootpaths.sh"
[ -f "$MODDIR/tools/soundpaths.sh" ] && . "$MODDIR/tools/soundpaths.sh"
detect_banner_target() {
  for p in \
    /my_product/decouping_wallpaper/common/wallpaper_group/00_ColorOS15/ColorOS1506.mp4 \
    /my_product/decouping_wallpaper/common/wallpaper_group/00_ColorOS15/ColorOS1506_land.mp4 \
    /product/decouping_wallpaper/common/wallpaper_group/00_ColorOS15/ColorOS1506.mp4 \
    /system/media/bootanimation.mp4 \
    /vendor/media/bootanimation.mp4 ; do
    [ -e "$p" ] && { echo "$p"; return 0; }
  done
  echo "/my_product/decouping_wallpaper/common/wallpaper_group/00_ColorOS15/ColorOS1506.mp4"
}
TARGET=$(detect_banner_target)
TARGET_LAND="${TARGET%.mp4}_land.mp4"
HOLD_PKGS="com.starlight.hold.stock com.starlight.hold.starlight com.starlight.hold.galaxy com.starlight.hold.base com.starlight.hold.big com.starlight.hold.pui_v3 com.starlight.hold.pui_material"
ABOUT_CLEAR_VARIANTS="com.starlight.about.clear.default com.starlight.about.clear.base com.starlight.about.clear.big com.starlight.about.clear.galaxy com.starlight.about.clear.pui_v3 com.starlight.about.clear.pui_material"

mkdir -p "$DATA" "$IMPORTS" "$LOGS" "$DATA/disabled"

log_msg() {
  level="$1"
  msg="$2"
  ts=$(date '+%Y-%m-%d %H:%M:%S')
  printf '[%s] [%s] %s\n' "$ts" "$level" "$msg" >> "$LOG_FILE"
  if [ -f "$LOG_FILE" ] && [ "$(wc -c < "$LOG_FILE")" -gt "$MAX_LOG_SIZE" ]; then
    tail -n 200 "$LOG_FILE" > "$LOG_FILE.tmp"
    mv -f "$LOG_FILE.tmp" "$LOG_FILE"
    printf '[%s] [INFO] Log file rotated\n' "$ts" >> "$LOG_FILE"
  fi
}

# ---- super-permissive debug logging ----
DEBUG=${DEBUG:-1}
DEBUG_LOG=$LOGS/debug.log
debug() {
  [ "$DEBUG" = "1" ] || return 0
  ts=$(date '+%Y-%m-%d %H:%M:%S')
  printf '[%s] [DBG] %s\n' "$ts" "$*" >> "$DEBUG_LOG"
  # mirror into the main log at INFO so nothing is lost
  printf '[%s] [INFO] %s\n' "$ts" "$*" >> "$LOG_FILE"
  # mirror to logcat as well (super-permissive; readable via `adb logcat -s StarlightColorUI`)
  command -v log >/dev/null 2>&1 && log -t StarlightColorUI "$*" 2>/dev/null
  if [ "$(wc -c < "$DEBUG_LOG" 2>/dev/null || echo 0)" -gt "$MAX_LOG_SIZE" ]; then
    tail -n 400 "$DEBUG_LOG" > "$DEBUG_LOG.tmp"
    mv -f "$DEBUG_LOG.tmp" "$DEBUG_LOG"
  fi
}
trap 'debug "EXIT rc=$?"' EXIT

read_logs() {
  echo "=== Starlight logs $(date) ==="
  found=0
  for lf in starlight.log service.log post-fs-data.log overlay_check.log; do
    if [ -f "$LOGS/$lf" ]; then
      echo "--- $lf ---"
      tail -n 100 "$LOGS/$lf" 2>/dev/null
      found=1
    fi
  done
  [ "$found" = "0" ] && echo "No logs found yet."
}

if [ ! -f "$CFG" ]; then
  for old in theme wallpaper bootanim; do
    [ -f "$MODDIR/config.$old" ] && cp -af "$MODDIR/config.$old" "$DATA/config.$old"
  done
  ot=$(cat "$DATA/config.theme" 2>/dev/null)
  ow=$(cat "$DATA/config.wallpaper" 2>/dev/null)
  ob=$(cat "$DATA/config.bootanim" 2>/dev/null)
  cat > "$CFG" <<EOF
theme=${ot:-material}
wallpaper=${ow:-galaxy}
hold=theme
bootanim=${ob:-oneplus}
sounds=1
pui=1
gestural=1
EOF
fi

[ -f "$CFG" ] && sed -i '/^about=/d' "$CFG" 2>/dev/null

get() { grep -m1 "^$1=" "$CFG" 2>/dev/null | cut -d= -f2-; }
setv() {
  k=$1; v=$2
  tmp="$CFG.tmp.$$"
  : > "$tmp"
  [ -f "$CFG" ] && grep -v "^$k=" "$CFG" >> "$tmp" 2>/dev/null
  printf '%s=%s\n' "$k" "$v" >> "$tmp"
  mv -f "$tmp" "$CFG"
  chmod 0644 "$CFG" 2>/dev/null
}
need_reboot() {
  echo "reboot" > "$DATA/reboot_needed"
  log_msg "WARN" "Reboot required"
}
ensure_systemui_contacts_permission() {
  command -v pm >/dev/null 2>&1 || return 0
  pm grant com.android.systemui android.permission.READ_CONTACTS >/dev/null 2>&1
}
restart_systemui() {
  ensure_systemui_contacts_permission
  if command -v killall >/dev/null 2>&1; then
    killall com.android.systemui 2>/dev/null
  else
    pkill -f com.android.systemui 2>/dev/null
  fi
}
restart_audioserver() {
  if command -v setprop >/dev/null 2>&1; then
    setprop ctl.restart audioserver 2>/dev/null
  else
    killall audioserver 2>/dev/null
  fi
  restart_systemui
}
sound_bind_live() {
  for _s in $SOUND_SLOTS; do
    _rel=$(sound_file_for "$_s")
    [ -n "$_rel" ] || continue
    _name=$(basename "$_rel")
    _src="$MODDIR/$_rel"
    [ -f "$_src" ] || continue
    for _dst in /product/media/audio/ui /my_stock/media/audio/ui /system/media/audio/ui /system/product/media/audio/ui; do
      [ -f "$_dst/$_name" ] || continue
      umount "$_dst/$_name" 2>/dev/null
      mount --bind "$_src" "$_dst/$_name" 2>/dev/null
    done
  done
}
sound_unbind_live() {
  for _s in $SOUND_SLOTS; do
    _rel=$(sound_file_for "$_s")
    [ -n "$_rel" ] || continue
    _name=$(basename "$_rel")
    for _dst in /product/media/audio/ui /my_stock/media/audio/ui /system/media/audio/ui /system/product/media/audio/ui; do
      [ -f "$_dst/$_name" ] || continue
      umount "$_dst/$_name" 2>/dev/null
    done
  done
}

mountify_active() {
  [ -d /data/adb/modules/mountify ] || return 1
  [ -e /data/adb/modules/mountify/disable ] && return 1
  return 0
}

zygote_pid() {
  pidof zygote 2>/dev/null | awk '{print $1}'
  [ -n "$(pidof zygote 2>/dev/null)" ] || pidof zygote64 2>/dev/null | awk '{print $1}'
}

verify_overlays() {
  VLOG="$DATA/overlay_check.log"
  mkdir -p "$DATA"
  {
    echo "=== Overlay verification $(date) ==="
    OVLIST=$(cmd overlay list --user current 2>/dev/null || cmd overlay list 2>/dev/null)
    if printf '%s\n' "$OVLIST" | grep -q 'com.starlight'; then
      echo "Starlight RROs live"
    else
      echo "Starlight RROs NOT detected"
      if ! mountify_active; then
        echo "Mountify is disabled: ksud module enable mountify"
      fi
    fi
    if printf '%s\n' "$OVLIST" | grep -q 'PuiTheme'; then
      echo "PUI overlays live"
    else
      echo "PUI overlays NOT detected"
    fi
    echo "--- theme overlay APK paths (verify active theme) ---"
    for ov in com.android.settings.overlay com.android.systemui.overlay com.android.launcher.overlay; do
      cp_line=$(cmd overlay dump "$ov" 2>/dev/null | grep -m1 -iE 'mBaseCodePath|overlay path')
      echo "$ov -> ${cp_line:-not found}"
    done
  } >> "$VLOG"
}

resolve_file() {
  p=$1
  [ -n "$p" ] || return 1
  if [ -f "$p" ]; then
    printf '%s\n' "$p"
    return 0
  fi
  n=$(basename "$p")
  for base in /data/local/tmp "$IMPORTS" "$DATA" /sdcard/Download /sdcard/Starlight/import; do
    if [ -f "$base/$n" ]; then
      printf '%s\n' "$base/$n"
      return 0
    fi
  done
  return 1
}

hold_pkg() {
  case "$1" in
    stock|default) echo com.starlight.hold.stock ;;
    base) echo com.starlight.hold.base ;;
    big) echo com.starlight.hold.big ;;
    pui_v3) echo com.starlight.hold.pui_v3 ;;
    pui_material) echo com.starlight.hold.pui_material ;;
    starlight) echo com.starlight.hold.starlight ;;
    galaxy) echo com.starlight.hold.galaxy ;;
    *) echo "" ;;
  esac
}

apply_about_clear() {
  w=$(get wallpaper)
  debug "apply_about_clear wallpaper=$w"
  for p in com.starlight.about.clear $ABOUT_CLEAR_VARIANTS; do
    cmd overlay disable "$p" >/dev/null 2>&1
  done
  [ "$w" = "off" ] && return 0
  case "$w" in
    default|base|big|galaxy|pui_v3|pui_material) v="$w" ;;
    *) v=default ;;
  esac
  cmd overlay enable "com.starlight.about.clear.$v" >/dev/null 2>&1
}

apply_theme() {
  t="${1:-$(get theme)}"
  debug "apply_theme enter target=$t (current=$(get theme))"
  case "$t" in
    material|normal) ;;
    *) t=material; setv theme material ;;
  esac
  rm -f "$MODDIR"/system/product/overlay/{Launcher,SystemUI,Setting,Battery,BatteryColors,Notificationmanager,PhoneManager,BannerSet}.apk
  for f in "$MODDIR"/assets/theme/"$t"/*.apk; do
    [ -f "$f" ] && cp -af "$f" "$MODDIR/system/product/overlay/"
  done
}

bootanim_bind_active() {
  d="$MODDIR/my_product/media/bootanimation"
  for z in bootanimation.zip rbootanimation.zip bootanimation-dark.zip; do
    [ -f "$d/$z" ] || continue
    for t in $(boot_detect_targets); do
      [ "$(basename "$t")" = "$z" ] || continue
      [ -f "$t" ] || return 1
      cmp -s "$d/$z" "$t" || return 1
    done
  done
  return 0
}

restart_bootanim_after_bind() {
  # Restarting bootanim mid-boot truncates the animation; only restart when
  # bootanim is currently running, once per content update.

  [ "$(getprop starlight.bootanim.restarted 2>/dev/null)" = "1" ] && return 0
  [ "${BOOTANIM_RESTARTED:-0}" = "1" ] && return 0
  [ "${BOOT_BIND_OK:-0}" = "1" ] || return 0
  [ "$(getprop init.svc.bootanim 2>/dev/null)" = "running" ] || return 0
  BOOTANIM_RESTARTED=1
  setprop starlight.bootanim.restarted 1
  setprop ctl.restart bootanim
  log_msg "INFO" "Boot animation restarted after content change"
}

boot_zip_path() {
  _id=${1:-custom}
  if [ -f "$MODDIR/assets/bootanimation/$_id/bootanimation.zip" ]; then
    echo "$MODDIR/assets/bootanimation/$_id/bootanimation.zip"
    return 0
  fi
  if [ -f "$DATA/bootanimation/$_id/bootanimation.zip" ]; then
    echo "$DATA/bootanimation/$_id/bootanimation.zip"
    return 0
  fi
  return 1
}

boot_zip_list() {
  unzip -l "$1" 2>/dev/null | awk 'NF>=4 {print $4}' | grep -Ei '\.(jpg|jpeg|png|webp)$' | grep -v '/$' | sort
}

boot_desc_info() {
  _z=$1
  B_W=1080; B_H=2400; B_FPS=30; B_MODE=hold; B_PARTS=""; B_FRAMES=0
  _desc=$(unzip -p "$_z" desc.txt 2>/dev/null | tr -d '\015')
  [ -n "$_desc" ] || return 1
  _hdr=$(printf '%s\n' "$_desc" | sed -e 's/#.*//' -e '/^[[:space:]]*$/d' | head -n 1)
  set -- $_hdr
  if [ "$1" = "g" ]; then shift; fi
  B_W=${1:-1080}; B_H=${2:-2400}; B_FPS=${3:-30}
  if [ "$#" -ge 5 ]; then B_FPS=${5:-30}; fi
  case "$B_W" in ''|*[!0-9]*) B_W=1080 ;; esac
  case "$B_H" in ''|*[!0-9]*) B_H=2400 ;; esac
  case "$B_FPS" in ''|*[!0-9]*) B_FPS=30 ;; esac
  B_PARTS=$(printf '%s\n' "$_desc" | sed -e 's/#.*//' | awk 'NR>1 && ($1=="p"||$1=="c") {print $4}')
  if printf '%s\n' "$_desc" | awk 'NR>1 && $1=="p" {found=1} END {exit !found}'; then
    B_MODE=loop
  fi
  B_FRAMES=0
  for _p in $B_PARTS; do
    _c=$(boot_zip_list "$_z" | grep -c "^${_p}/")
    B_FRAMES=$((B_FRAMES + _c))
  done
  [ "$B_FRAMES" -ge 1 ] || B_FRAMES=$(boot_zip_list "$_z" | grep -c .)
  return 0
}

boot_zip_verify() {
  _z=$1
  [ -f "$_z" ] || return 1
  unzip -t "$_z" >/dev/null 2>&1 || return 1
  _names=$(unzip -lv "$_z" 2>/dev/null | awk 'NF>=4 {print $NF}')
  printf '%s\n' "$_names" | grep -q '^desc.txt$' || return 1
  _desc_raw=$(unzip -p "$_z" desc.txt 2>/dev/null)
  case "$_desc_raw" in *"$(printf '\015')"*) return 1 ;; esac
  _desc=$(printf '%s' "$_desc_raw" | tr -d '\015')
  printf '%s\n' "$_desc" | grep -q '^g ' || return 1
  _parts=$(printf '%s\n' "$_desc" | sed -e 's/#.*//' | awk 'NR>1 && ($1=="p"||$1=="c") {print $4}')
  [ -n "$_parts" ] || return 1
  for _p in $_parts; do
    case "$_p" in ''|*[!A-Za-z0-9_-]*) return 1 ;; esac
    printf '%s\n' "$_names" | grep -Eq "^${_p}/[^/]+\.(jpg|jpeg|png|webp)$" || return 1
  done
  if unzip -lv "$_z" 2>/dev/null | awk '{print $2}' | grep -q '^Defl'; then return 1; fi
  return 0
}

boot_custom_preview() {
  _target=$1
  _src=$(boot_zip_path "$_target") || return 0
  boot_desc_info "$_src" 2>/dev/null
  _list=$(for _p in $B_PARTS; do boot_zip_list "$_src" | grep "^${_p}/"; done)
  [ -n "$_list" ] || _list=$(boot_zip_list "$_src")
  _tot=$(printf '%s\n' "$_list" | grep -c .)
  [ "$_tot" -ge 1 ] || return 0
  _idx=$((_tot / 2))
  _first=$(printf '%s\n' "$_list" | sed -n "$((_idx + 1))p")
  [ -n "$_first" ] || return 0
  case "$_first" in
    *.png) _ext=png ;;
    *.webp) _ext=webp ;;
    *) _ext=jpg ;;
  esac
  _out="$MODDIR/webroot/assets/boot/custom.$_ext"
  mkdir -p "$MODDIR/webroot/assets/boot" 2>/dev/null
  rm -f "$MODDIR/webroot/assets/boot/custom.jpg" "$MODDIR/webroot/assets/boot/custom.png" "$MODDIR/webroot/assets/boot/custom.webp" 2>/dev/null
  if unzip -p "$_src" "$_first" > "$_out.tmp" 2>/dev/null; then
    mv -f "$_out.tmp" "$_out"
    chmod 0644 "$_out" 2>/dev/null
    [ "$(get bootanim)" = "custom" ] && setv bootanim_preview "assets/boot/custom.$_ext"
  else
    rm -f "$_out.tmp"
  fi
  return 0
}

set_bootanim_meta() {
  _id=${1:-custom}
  _z=$(boot_zip_path "$_id") || return 1
  boot_desc_info "$_z" || return 1
  setv bootanim_fps "$B_FPS"
  setv bootanim_frames "$B_FRAMES"
  setv bootanim_mode "$B_MODE"
  if [ "$_id" = "custom" ]; then
    boot_custom_preview "$_id"
  else
    setv bootanim_preview "assets/boot/$_id.jpg"
  fi
  return 0
}

bootanim_strip() {
  _id=${1:-custom}
  _n=${2:-8}
  _z=$(boot_zip_path "$_id") || { echo '{"ok":false,"error":"no_zip"}'; return 1; }
  boot_desc_info "$_z" || { echo '{"ok":false,"error":"bad_desc"}'; return 1; }
  case "$_n" in ''|*[!0-9]*) _n=8 ;; esac
  [ "$_n" -ge 2 ] && [ "$_n" -le 10 ] || _n=8
  _list=$(for _p in $B_PARTS; do boot_zip_list "$_z" | grep "^${_p}/"; done)
  [ -n "$_list" ] || _list=$(boot_zip_list "$_z")
  _tot=$(printf '%s\n' "$_list" | grep -c .)
  [ "$_tot" -ge 1 ] || { echo '{"ok":false,"error":"no_frames"}'; return 1; }
  [ "$_n" -le "$_tot" ] || _n=$_tot
  _fd="$MODDIR/webroot/assets/boot/frames/$_id"
  rm -rf "$_fd"; mkdir -p "$_fd"
  printf '{"ok":true,"name":"%s","frames":[' "$_id"
  _first=1; _i=0
  while [ "$_i" -lt "$_n" ] && [ "$_i" -lt "$_tot" ]; do
    _idx=$(((_i + 1) * _tot / _n))
    [ "$_idx" -lt "$_tot" ] || _idx=$((_tot - 1))
    _f=$(printf '%s\n' "$_list" | sed -n "$((_idx + 1))p")
    case "$_f" in
      *.png|*.PNG) _ext=png ;;
      *.webp|*.WEBP) _ext=webp ;;
      *.jpeg|*.JPEG) _ext=jpg ;;
      *) _ext=jpg ;;
    esac
    _out="$_fd/$_i.$_ext"
    if unzip -p "$_z" "$_f" 2>/dev/null > "$_out" && [ -s "$_out" ]; then
      chmod 0644 "$_out" 2>/dev/null
      _v=$(stat -c '%Y' "$_out" 2>/dev/null || date +%s)
      [ "$_first" = "1" ] || printf ','
      printf '"assets/boot/frames/%s/%s.%s?v=%s"' "$_id" "$_i" "$_ext" "$_v"
      _first=0
    fi
    _i=$((_i + 1))
  done
  printf '],"fps":%s,"width":%s,"height":%s,"frameCount":%s,"mode":"%s"}\n' \
    "$B_FPS" "$B_W" "$B_H" "$B_FRAMES" "$B_MODE"
}

bootanim_info() {
  _id=${1:-custom}
  _z=$(boot_zip_path "$_id") || { echo '{"ok":false,"error":"no_zip"}'; return 1; }
  boot_desc_info "$_z" || { echo '{"ok":false,"error":"bad_desc"}'; return 1; }
  _parts_line=$(printf '%s\n' "$B_PARTS" | tr '\n' ' ')
  _parts_line=${_parts_line% }
  printf '{"ok":true,"name":"%s","fps":%s,"width":%s,"height":%s,"frameCount":%s,"mode":"%s","parts":"%s"}\n' \
    "$_id" "$B_FPS" "$B_W" "$B_H" "$B_FRAMES" "$B_MODE" "$_parts_line"
}

promote_custom_boot() {
  _name=$1
  _src="$MODDIR/assets/bootanimation/$_name"
  [ -f "$_src/bootanimation.zip" ] || return 1
  mkdir -p "$MODDIR/assets/bootanimation/custom" "$DATA/bootanimation/custom"
  if [ "$_name" != "custom" ]; then
    rm -f "$MODDIR"/assets/bootanimation/custom/*.zip "$DATA"/bootanimation/custom/*.zip 2>/dev/null
    cp -af "$_src/bootanimation.zip" "$MODDIR/assets/bootanimation/custom/bootanimation.zip"
    cp -af "$_src/rbootanimation.zip" "$MODDIR/assets/bootanimation/custom/rbootanimation.zip" 2>/dev/null
    cp -af "$_src/bootanimation.zip" "$DATA/bootanimation/custom/bootanimation.zip"
    cp -af "$_src/rbootanimation.zip" "$DATA/bootanimation/custom/rbootanimation.zip" 2>/dev/null
  fi
  chmod 0644 "$MODDIR"/assets/bootanimation/custom/*.zip "$DATA"/bootanimation/custom/*.zip 2>/dev/null
  chcon u:object_r:system_file:s0 "$MODDIR"/assets/bootanimation/custom/*.zip 2>/dev/null
  install_bootanim custom
  setv bootanim custom
  setv bootanim_custom "$_name"
  set_bootanim_meta custom
  return 0
}
apply_bootanim() {
  debug "apply_bootanim enter boot_logo=$(get boot_logo) bootanim=$(get bootanim)"
  [ "$(get boot_logo)" = "0" ] && { debug "apply_bootanim: boot_logo=0 -> off"; apply_boot_logo_off; return 0; }
  b=$(get bootanim)
  [ -n "$b" ] || b=oneplus
  src="$MODDIR/assets/bootanimation/$b"
  if [ ! -d "$src" ] && [ "$b" = "custom" ]; then src="$DATA/bootanimation/custom"; fi
  [ -d "$src" ] || { b=oneplus; src="$MODDIR/assets/bootanimation/oneplus"; }
  if [ "$b" = "custom" ]; then
    boot_custom_preview custom
  fi
  dest="$MODDIR/my_product/media/bootanimation"
  mkdir -p "$dest"
  BOOT_BIND_OK=0
  BIND_CHANGED=0
  targets=$(boot_detect_targets)
  [ -n "$targets" ] || targets=/data/local/bootanimation.zip
  debug "apply_bootanim targets: $(printf '%s ' $targets)"
  for t in $targets; do
    z=$(basename "$t")
    s=$(boot_source_for "$t" "$src")
    [ -f "$s" ] || continue
    # Create the standard writable fallback when the ROM ships no zip at all.
    if [ ! -e "$t" ]; then
      mkdir -p "$(dirname "$t")" 2>/dev/null
      : > "$t" 2>/dev/null || { debug "boot target not creatable: $t"; continue; }
      case "$t" in /data/local/*) : > "$DATA/boot_local_created" ;; esac
    fi
    cp -af "$s" "$dest/$z" 2>/dev/null
    chmod 0644 "$dest/$z" 2>/dev/null
    chcon u:object_r:system_file:s0 "$dest/$z" 2>/dev/null
    if cmp -s "$s" "$t" 2>/dev/null; then
      BOOT_BIND_OK=1
      debug "boot target current: $t"
    else
      BIND_CHANGED=1
      umount "$t" 2>/dev/null
      if mount --bind "$s" "$t" 2>/dev/null; then
        BOOT_BIND_OK=1
        debug "boot bind: $s -> $t"
      else
        debug "boot bind FAILED: $s -> $t"
      fi
    fi
    chmod 0644 "$t" 2>/dev/null
    chcon u:object_r:system_file:s0 "$t" 2>/dev/null
    # Mountify mirror at the real relative path (skip /data/local).
    case "$t" in
      /data/local/*) ;;
      *)
        sys=$(boot_target_modpath "$t") || continue
        mkdir -p "$(dirname "$sys")" 2>/dev/null
        cp -af "$s" "$sys" 2>/dev/null
        chmod 0644 "$sys" 2>/dev/null
        chcon u:object_r:system_file:s0 "$sys" 2>/dev/null
        ;;
    esac
  done
  # Legacy my_product mirrors kept for older module installs.
  SYS_BDIR="$MODDIR/system/my_product/media/bootanimation"
  mkdir -p "$SYS_BDIR"
  for z in bootanimation.zip rbootanimation.zip; do
    if [ -f "$src/$z" ]; then
      cp -af "$src/$z" "$SYS_BDIR/$z" 2>/dev/null
      chmod 0644 "$SYS_BDIR/$z" 2>/dev/null
      chcon u:object_r:system_file:s0 "$SYS_BDIR/$z" 2>/dev/null
    fi
  done
  setprop starlight.bootanim.bind_changed "$BIND_CHANGED" 2>/dev/null
  restart_bootanim_after_bind
}

bootanim_queue_apply() {
  _lock="$DATA/bootanim.apply.lock"
  if ! mkdir "$_lock" 2>/dev/null; then
    debug "bootanim apply already queued"
    return 0
  fi
  (
    trap 'rmdir "$_lock" 2>/dev/null' EXIT
    while :; do
      _cur=$(get bootanim)
      [ -n "$_cur" ] || _cur=oneplus
      install_bootanim "$_cur" >/dev/null 2>&1
      apply_bootanim >/dev/null 2>&1
      [ "$(get bootanim)" = "$_cur" ] && break
      sleep 1
    done
    restart_bootanim_after_bind
    debug "bootanim background apply done: $_cur"
  ) >>"$LOGS/bootanim-select.log" 2>&1 &
  debug "bootanim apply queued"
}

# Boot logo OFF -> fall back to the ROM's stock boot animation.
# We never ship a stock copy; we simply STOP overriding, so the ROM's own
# boot animation (wherever this ROM keeps it) is used.
apply_boot_logo_off() {
  debug "apply_boot_logo_off removing overrides"
  # Remove our override copies (all Mountify source paths we may have written).
  rm -f "$MODDIR"/my_product/media/bootanimation/*.zip 2>/dev/null
  rm -f "$MODDIR"/system/my_product/media/bootanimation/*.zip 2>/dev/null
  for t in $(boot_detect_targets); do
    [ -e "$t" ] || continue
    umount "$t" 2>/dev/null || umount -l "$t" 2>/dev/null || true
    case "$t" in
      /data/local/*)
        if [ -f "$DATA/boot_local_created" ]; then
          rm -f "$t" "$DATA/boot_local_created" 2>/dev/null
        fi
        ;;
      *)
        sys=$(boot_target_modpath "$t") || continue
        rm -f "$sys" 2>/dev/null
        ;;
    esac
  done
  log_msg "INFO" "Boot logo disabled (stock animation restored)"
}

apply_hold() {
  h=$(get hold)
  debug "apply_hold enter hold=$h"
  for p in $HOLD_PKGS; do cmd overlay disable "$p" >/dev/null 2>&1; done
  target=$(hold_pkg "$h")
  [ -n "$target" ] && cmd overlay enable "$target" >/dev/null 2>&1
  # Dynamic file for the LSPosed hook (hold.mp4).
  src=""
  case "$h" in
    stock|starlight)
      src="$MODDIR/assets/hold/$h.mp4"
      [ -f "$src" ] || src="$MODDIR/assets/hold_full/$h.mp4"
      [ -f "$src" ] || src="$MODDIR/assets/live/default.mp4"
      ;;
    base|big|galaxy|pui_v3|pui_material) src="$MODDIR/assets/hold_full/$h.mp4" ;;
    custom:*) src="${h#custom:}" ;;
    *) rm -f "$DATA/hold.mp4"; return 0 ;;
  esac
  if [ -f "$src" ]; then
    cp -af "$src" "$DATA/hold.mp4"
    chcon u:object_r:system_file:s0 "$DATA/hold.mp4" 2>/dev/null
    chmod 0644 "$DATA/hold.mp4" 2>/dev/null
  fi
  return 0
}

# ---- Playlist / cycling (KSU-only, file-level) ----
# Hold cycles through ALL default live walls. Banner is single (no auto-advance).
BANNER_POOL="default base big galaxy pui_v3 pui_material"

playlist_next_hold() {
  cur="$1"
  pool="$BANNER_POOL"
  # custom hold = single-item playlist
  case "$cur" in
    custom:*) echo "$cur"; return 0 ;;
  esac
  nxt=""
  found=0
  for v in $pool; do
    if [ "$found" = "1" ]; then nxt="$v"; break; fi
    [ "$v" = "$cur" ] && found=1
  done
  [ -n "$nxt" ] || nxt=$(echo "$pool" | awk '{print $1}')
  echo "$nxt"
}

playlist_apply_next_hold() {
  cur="$1"
  debug "playlist_apply_next_hold cur=$cur"
  nxt=$(playlist_next_hold "$cur")
  [ -n "$nxt" ] || return 1
  if [ "$nxt" != "$cur" ]; then
    setv hold "$nxt"
  fi
  apply_hold
  echo "$nxt"
}

apply_wallpaper() {
  wp="${1:-$(get wallpaper)}"
  debug "apply_wallpaper enter wp=$wp mute=$(get mute) src?=$LIVE_DIR/$wp.mp4"
  case "$wp" in
    off) unbind_live; apply_about_clear ;;
    *)
      base="$LIVE_DIR"
      [ "$(get mute)" = "1" ] && base="$LIVE_DIR_MUTED"
      src="$base/$wp.mp4"
      [ -f "$src" ] || src="$DATA/wallpaper.mp4"
      [ -f "$src" ] || { apply_about_clear; return 1; }
      if [ "$src" != "$DATA/wallpaper.mp4" ]; then cp -af "$src" "$DATA/wallpaper.mp4"; fi
      chcon u:object_r:system_file:s0 "$DATA/wallpaper.mp4" 2>/dev/null
      chmod 0644 "$DATA/wallpaper.mp4" 2>/dev/null
      if [ "$src" != "$DATA/banner.mp4" ]; then cp -af "$src" "$DATA/banner.mp4"; fi
      chcon u:object_r:system_file:s0 "$DATA/banner.mp4" 2>/dev/null
      chmod 0644 "$DATA/banner.mp4" 2>/dev/null
      mkdir -p "$MOD_MP_BASE"
      cp -af "$src" "$MOD_MP_BASE/ColorOS1506.mp4" 2>/dev/null
      cp -af "$src" "$MOD_MP_BASE/ColorOS1506_land.mp4" 2>/dev/null
      chcon u:object_r:system_file:s0 "$MOD_MP_BASE/ColorOS1506.mp4" "$MOD_MP_BASE/ColorOS1506_land.mp4" 2>/dev/null
      bind_live "$DATA/wallpaper.mp4"
      apply_about_clear
      ;;
  esac
}

unbind_live() {
  debug "unbind_live target=$TARGET land=$TARGET_LAND"
  for t in "$TARGET" "$TARGET_LAND"; do
    umount "$t" 2>/dev/null || umount -l "$t" 2>/dev/null || true
    Z=$(zygote_pid)
    if [ -n "$Z" ] && [ -e "/proc/$Z/ns/mnt" ]; then
      i=0
      while [ "$i" -lt 4 ]; do
        if nsenter -t "$Z" -m -- umount "$t" 2>/dev/null; then
          :
        elif nsenter -t "$Z" -m -- umount -l "$t" 2>/dev/null; then
          :
        else
          break
        fi
        i=$((i + 1))
      done
    fi
  done
}

bind_live() {
  src="${1:-$DATA/wallpaper.mp4}"
  debug "bind_live src=$src target=$TARGET"
  [ -f "$src" ] || { debug "bind_live: source missing $src"; return 0; }
  for t in "$TARGET" "$TARGET_LAND"; do
    [ -e "$t" ] || continue
    umount "$t" 2>/dev/null || umount -l "$t" 2>/dev/null || true
    mount --bind "$src" "$t" 2>/dev/null
    Z=$(zygote_pid)
    if [ -n "$Z" ] && [ -e "/proc/$Z/ns/mnt" ]; then
      i=0
      while [ "$i" -lt 4 ]; do
        if nsenter -t "$Z" -m -- umount "$t" 2>/dev/null; then
          :
        elif nsenter -t "$Z" -m -- umount -l "$t" 2>/dev/null; then
          :
        else
          break
        fi
        i=$((i + 1))
      done
      if ! nsenter -t "$Z" -m -- mount --bind "$src" "$t" 2>/dev/null; then
        log_msg "WARN" "Wallpaper bind failed for $t"
      fi
    fi
  done
}

refresh() {
  debug "refresh enter"
  apply_wallpaper
  am force-stop com.android.settings >/dev/null 2>&1
  for comp in 'com.android.settings/.Settings$MyDeviceInfoActivity' 'com.android.settings/.Settings'; do
    if am start -n "$comp" >/dev/null 2>&1; then
      echo "Settings About page refreshed ($comp)"
      return 0
    fi
  done
  if am start -a android.settings.DEVICE_INFO_SETTINGS >/dev/null 2>&1; then
    echo "Settings About page refreshed (intent)"
    return 0
  fi
  echo "Settings refresh requested; no matching About activity found"
  return 0
}

apply_features() {
  for key in sounds pui gestural boot_logo clock; do
    val=$(get "$key")
    debug "apply_features key=$key value=$val"
    case "$key" in
      clock)
        # C17 iOS-style status bar clock presets (dev.puitheme.iosstatusbar).
        # Ship the settings JSON and, when the status bar module is installed on
        # this device, drop it into its shared_prefs as well.
        if [ "$val" = "1" ]; then
          mkdir -p "$DATA/enhance"
          cp -af "$MODDIR/assets/enhance/iosstatusbar.settings.json" "$DATA/enhance/iosstatusbar.settings.json" 2>/dev/null
          if [ -d /data/user/0/dev.puitheme.iosstatusbar/shared_prefs ]; then
            mkdir -p /data/user/0/dev.puitheme.iosstatusbar/shared_prefs 2>/dev/null
            cp -af "$DATA/enhance/iosstatusbar.settings.json" \
              /data/user/0/dev.puitheme.iosstatusbar/shared_prefs/iosstatusbar.settings.json 2>/dev/null
          fi
        else
          rm -f "$DATA/enhance/iosstatusbar.settings.json" 2>/dev/null
          rm -f /data/user/0/dev.puitheme.iosstatusbar/shared_prefs/iosstatusbar.settings.json 2>/dev/null
        fi
        if [ ! -d /data/user/0/dev.puitheme.iosstatusbar ]; then
          log_msg "WARN" "Clock feature on but dev.puitheme.iosstatusbar is NOT installed on this device; presets saved but cannot apply until that status-bar module is installed"
        fi
        ;;
      boot_logo)
        if [ "$val" = "0" ]; then
          apply_boot_logo_off
        fi
        ;;
      sounds)
        if [ "$val" = "0" ]; then
          mkdir -p "$DATA/disabled/sounds"
          for f in "$MODDIR"/system/my_stock/media/audio/ui/* "$MODDIR"/system/product/media/audio/ui/* "$MODDIR"/system/media/audio/ui/*; do
            [ -f "$f" ] && mv -f "$f" "$DATA/disabled/sounds/" 2>/dev/null
          done
          sound_unbind_live
        else
          for f in "$DATA"/disabled/sounds/*; do
            [ -f "$f" ] || continue
            case "$(basename "$f")" in
              *)
                mkdir -p "$MODDIR/system/product/media/audio/ui"
                mv -f "$f" "$MODDIR/system/product/media/audio/ui/" 2>/dev/null ;;
            esac
          done
          for s in $SOUND_SLOTS; do sound_install "$s"; done
          sound_bind_live
          settings put system sound_effects_enabled 1 2>/dev/null
          settings put system lockscreen_sounds_enabled 1 2>/dev/null
        fi
        restart_audioserver
        ;;
      pui)
        if [ "$val" = "0" ]; then
          mkdir -p "$DATA/disabled/pui"
          for f in "$MODDIR"/system/product/overlay/PuiTheme*.apk "$MODDIR"/system/product/overlay/PUI*.apk; do
            [ -f "$f" ] && mv -f "$f" "$DATA/disabled/pui/" 2>/dev/null
          done
        else
          mkdir -p "$MODDIR/system/product/overlay"
          for f in "$DATA"/disabled/pui/*; do
            [ -f "$f" ] && mv -f "$f" "$MODDIR/system/product/overlay/" 2>/dev/null
          done
        fi
        ;;
      gestural)
        # Drive the framework navigation bar mode directly so the toggle works
        # even when the module's overlay dir isn't surfaced by Mountify.
        if [ "$val" = "0" ]; then
          settings put secure navigation_mode 0 2>/dev/null
          mkdir -p "$DATA/disabled/gestural"
          [ -d "$MODDIR/system/product/overlay/NavigationBarModeGestural" ] &&
            mv -f "$MODDIR/system/product/overlay/NavigationBarModeGestural" "$DATA/disabled/gestural/" 2>/dev/null
        else
          settings put secure navigation_mode 2 2>/dev/null
          mkdir -p "$MODDIR/system/product/overlay"
          [ -d "$DATA/disabled/gestural/NavigationBarModeGestural" ] &&
            mv -f "$DATA/disabled/gestural/NavigationBarModeGestural" "$MODDIR/system/product/overlay/" 2>/dev/null
        fi
        ;;
    esac
  done
}

install_bootanim() {
  target="$1"
  debug "install_bootanim target=$target dir=$MODDIR/assets/bootanimation/$target"
  # Keep only the presets + this single target, so imports never accumulate
  # (a new GIF/custom zip replaces the old one).
  for d in "$MODDIR"/assets/bootanimation/*/; do
    [ -d "$d" ] || continue
    n=$(basename "$d")
    case "$n" in "$target"|oneplus|oppofx|huiyeji|gemini|custom) ;; *) rm -rf "$d" ;; esac
  done
  if [ "$target" = "custom" ]; then
    mkdir -p "$MODDIR/assets/bootanimation/custom" "$DATA/bootanimation/custom"
    if [ -f "$MODDIR/assets/bootanimation/custom/bootanimation.zip" ]; then
      rm -f "$DATA"/bootanimation/custom/*.zip 2>/dev/null
      cp -af "$MODDIR"/assets/bootanimation/custom/*.zip "$DATA/bootanimation/custom/" 2>/dev/null
    elif [ -f "$DATA/bootanimation/custom/bootanimation.zip" ]; then
      cp -af "$DATA"/bootanimation/custom/*.zip "$MODDIR/assets/bootanimation/custom/" 2>/dev/null
    else
      debug "install_bootanim custom: no custom zip available"
      return 1
    fi
    chmod 0644 "$DATA"/bootanimation/custom/*.zip 2>/dev/null
  fi
  mkdir -p "$MODDIR/my_product/media/bootanimation"
  rm -f "$MODDIR"/my_product/media/bootanimation/*.zip
  cp -af "$MODDIR"/assets/bootanimation/"$target"/*.zip "$MODDIR/my_product/media/bootanimation/"
  chmod 0644 "$MODDIR"/my_product/media/bootanimation/*.zip 2>/dev/null
  chcon u:object_r:system_file:s0 "$MODDIR"/my_product/media/bootanimation/*.zip 2>/dev/null
  mkdir -p "$MODDIR/system/my_product/media/bootanimation"
  cp -af "$MODDIR"/assets/bootanimation/"$target"/*.zip "$MODDIR/system/my_product/media/bootanimation/"
  chmod 0644 "$MODDIR"/system/my_product/media/bootanimation/*.zip 2>/dev/null
  chcon u:object_r:system_file:s0 "$MODDIR"/system/my_product/media/bootanimation/*.zip 2>/dev/null
  [ "$target" = "custom" ] && boot_custom_preview "$target" 2>/dev/null
  # Mirror to every boot path this ROM actually uses (ColorOS/OPPO/realme/AOSP).
  for t in $(boot_detect_targets); do
    case "$t" in /data/local/*) continue ;; esac
    s=$(boot_source_for "$t" "$MODDIR/assets/bootanimation/$target")
    [ -f "$s" ] || continue
    sys=$(boot_target_modpath "$t") || continue
    mkdir -p "$(dirname "$sys")" 2>/dev/null
    cp -af "$s" "$sys" 2>/dev/null
    chmod 0644 "$sys" 2>/dev/null
    chcon u:object_r:system_file:s0 "$sys" 2>/dev/null
    debug "install_bootanim mirror: $s -> $sys"
  done
}

status_lines() {
  echo "id=starlight_colorui_unified"
  echo "version=$(grep '^version=' "$MODDIR/module.prop" | cut -d= -f2-)"
  if mountify_active; then echo "mountify=1"; else echo "mountify=0"; fi
  echo "theme=$(get theme)"
  echo "wallpaper=$(get wallpaper)"
  echo "hold=$(get hold)"
  echo "bootanim=$(get bootanim)"
  echo "bootanim_style=$(get bootanim_style)"
  echo "bootanim_custom=$(get bootanim_custom)"
  echo "bootanim_fps=$(get bootanim_fps)"
  echo "bootanim_frames=$(get bootanim_frames)"
  echo "bootanim_mode=$(get bootanim_mode)"
  _bp=$(get bootanim)
  _prev=$(get bootanim_preview)
  if [ -z "$_prev" ]; then
    if [ "$_bp" = "custom" ]; then
      for _ext in png jpg webp; do
        [ -f "$MODDIR/webroot/assets/boot/custom.$_ext" ] && { _prev="assets/boot/custom.$_ext"; break; }
      done
    elif [ -n "$_bp" ] && [ -f "$MODDIR/webroot/assets/boot/$_bp.jpg" ]; then
      _prev="assets/boot/$_bp.jpg"
    fi
  fi
  echo "bootanim_preview=$_prev"
  _cp=""
  for _ext in png jpg webp; do
    [ -f "$MODDIR/webroot/assets/boot/custom.$_ext" ] && { _cp="assets/boot/custom.$_ext"; break; }
  done
  echo "bootanim_custom_preview=$_cp"
  if [ -f "$MODDIR/assets/bootanimation/custom/bootanimation.zip" ] || [ -f "$DATA/bootanimation/custom/bootanimation.zip" ]; then
    echo "bootanim_has_custom=1"
  else
    echo "bootanim_has_custom=0"
  fi
  if cmd overlay list --user current 2>/dev/null | grep -q '\[x\].*com.starlight.about.clear'; then
    echo "about_clear=1"
  else
    echo "about_clear=0"
  fi
  echo "sounds=$(get sounds)"
  echo "pui=$(get pui)"
  echo "gestural=$(get gestural)"
  echo "boot_logo=$(get boot_logo)"
  echo "clock=$(get clock)"
  if [ -d /data/user/0/dev.puitheme.iosstatusbar ]; then
    echo "clock_host=installed"
  else
    echo "clock_host=missing"
  fi
  if [ -n "${SOUND_SLOTS:-}" ]; then
    for s in $SOUND_SLOTS; do
      st=default
      [ -f "$DATA/sounds/custom/$s" ] && st=custom
      echo "sound_$s=$st"
    done
  fi
  echo "banner=fixed"
  echo "mute=$(get mute)"
  echo "moddir=$MODDIR"
  echo "data=$DATA"
  [ -f "$DATA/reboot_needed" ] && echo "reboot_needed=1" || echo "reboot_needed=0"
  echo "wallpaper_size=$(stat -c%s "$DATA/wallpaper.mp4" 2>/dev/null || echo 0)"
  [ -f "$MODDIR/webroot/index.html" ] && echo "webui=1" || echo "webui=0"
  [ -f "$MODDIR/banner.png" ] && echo "banner_file=$(stat -c%s "$MODDIR/banner.png" 2>/dev/null || echo 0)" || echo "banner_file=0"
  Z=$(zygote_pid)
  if [ -n "$Z" ] && [ -r "/proc/$Z/mountinfo" ]; then
    bind=$(grep -F -c "$TARGET" "/proc/$Z/mountinfo" 2>/dev/null)
  else
    bind=$(grep -F -c "$TARGET" /proc/mounts 2>/dev/null)
  fi
  [ -z "$bind" ] && bind=0
  echo "bind=$bind"
}

case "${1:-}" in
  status)
    s=$(status_lines)
    printf '%s\n' "$s"
    printf '%s\n' "$s" | base64 | tr -d '\n' | sed 's/^/flat=/'
    echo
    ;;
  theme)
    case "${2:-}" in
      material|normal)
        apply_theme "$2"
        setv theme "$2"; need_reboot
        log_msg "INFO" "Theme set to $2"
        echo "Theme set to $2; reboot required"
        ;;
      *) echo "usage: ctl.sh theme material|normal" ;;
    esac
    ;;
  wallpaper)
    case "${2:-}" in
      base|big|galaxy|default|pui_v3|pui_material)
        src="$MODDIR/assets/live/$2.mp4"
        [ -f "$src" ] || src="$MODDIR/assets/wallpapers/$2.mp4"
        if [ -f "$src" ]; then
          cp -af "$src" "$DATA/wallpaper.mp4"
          setv wallpaper "$2"; apply_wallpaper; refresh
          log_msg "INFO" "Wallpaper set to $2"
          echo "Wallpaper video set to $2"
        else
          echo "Missing wallpaper asset: $src"
        fi
        ;;
      custom|import)
        f=$(resolve_file "${3:-}")
        if [ -n "$f" ]; then
          cp -af "$f" "$DATA/wallpaper.mp4"
          setv wallpaper "custom:$(basename "$f")"; setv mute 0; apply_wallpaper; refresh
          log_msg "INFO" "Wallpaper set to custom: $(basename "$f")"
          echo "Wallpaper video set to custom: $f"
        else
          echo "usage: ctl.sh wallpaper custom /path/video.mp4"
          echo "looked in /data/local/tmp and $IMPORTS"
        fi
        ;;
      off)
        setv wallpaper off; apply_wallpaper off; refresh
        log_msg "INFO" "Wallpaper overlay disabled"
        echo "Wallpaper overlay disabled"
        ;;
      *) echo "usage: ctl.sh wallpaper base|big|galaxy|default|pui_v3|pui_material|custom PATH|off" ;;
    esac
    ;;
  mute)
    case "${2:-}" in
      1|on)
        case "$(get wallpaper)" in
          custom:*)
            echo "Mute applies to built-in banner videos; custom video keeps its audio"
            log_msg "WARN" "Mute refused for custom wallpaper"
            ;;
          *)
            setv mute 1; apply_wallpaper; refresh; log_msg "INFO" "Banner audio muted"; echo "Banner audio muted" ;;
        esac
        ;;
      0|off) setv mute 0; apply_wallpaper; refresh; log_msg "INFO" "Banner audio on"; echo "Banner audio on" ;;
      *) echo "usage: ctl.sh mute 0|1" ;;
    esac
    ;;
  hold)
    case "${2:-}" in
      stock|default)
        setv hold stock; apply_hold; refresh
        log_msg "INFO" "Hold video set to ColorOS default"
        echo "Hold video set to ColorOS default"
        ;;
      base|big|pui_v3|pui_material|starlight|galaxy|theme)
        setv hold "$2"; apply_hold; refresh
        log_msg "INFO" "Hold video set to $2"
        echo "Hold video set to $2"
        ;;
      custom|import)
        f=$(resolve_file "${3:-}")
        if [ -n "$f" ]; then
          mkdir -p "$DATA/imports"
          name=$(basename "$f")
          cp -af "$f" "$DATA/imports/hold_$name"
          setv hold "custom:$DATA/imports/hold_$name"; apply_hold; refresh
          log_msg "INFO" "Hold video imported: $name"
          echo "Hold video set to custom: $name"
        else
          echo "usage: ctl.sh hold custom /path/video.mp4"
          echo "looked in /data/local/tmp and $IMPORTS"
        fi
        ;;
      *) echo "usage: ctl.sh hold stock|theme|starlight|galaxy|base|big|pui_v3|pui_material|custom PATH|default" ;;
    esac
    ;;
  bootanim)
    n="${2:-}"
    if [ "$n" = "rebind" ]; then
      BOOT_BIND_OK=0
      if bootanim_bind_active; then
        echo "Bootanimation bind already active"
        BOOT_BIND_OK=1
      else
        echo "Bootanimation bind not active; rebinding"
        apply_bootanim
      fi
      restart_bootanim_after_bind
    elif [ "$n" = "detect" ]; then
      echo "Bootanimation targets for this ROM:"
      for t in $(boot_detect_targets); do
        echo "  $t size=$(stat -c%s "$t" 2>/dev/null || echo missing)"
        unzip -p "$t" desc.txt 2>/dev/null | head -n 8 | sed 's/^/    /'
      done
      echo "Module copies:"
      ls -l "$MODDIR"/my_product/media/bootanimation/*.zip 2>/dev/null
    elif [ "$n" = "strip" ]; then
      bootanim_strip "${3:-custom}" "${4:-8}"
    elif [ "$n" = "info" ]; then
      bootanim_info "${3:-custom}"
    elif [ "$n" = "frames" ]; then
      z=$(resolve_file "${3:-}")
      if [ -n "$z" ]; then
        mkdir -p "$MODDIR/assets/bootanimation/custom" "$DATA/bootanimation/custom"
        rm -f "$MODDIR"/assets/bootanimation/custom/*.zip "$DATA"/bootanimation/custom/*.zip
        cp -af "$z" "$MODDIR/assets/bootanimation/custom/bootanimation.zip"
        cp -af "$z" "$MODDIR/assets/bootanimation/custom/rbootanimation.zip"
        cp -af "$z" "$DATA/bootanimation/custom/bootanimation.zip"
        cp -af "$z" "$DATA/bootanimation/custom/rbootanimation.zip"
        chmod 0644 "$MODDIR"/assets/bootanimation/custom/*.zip "$DATA"/bootanimation/custom/*.zip 2>/dev/null
        chcon u:object_r:system_file:s0 "$MODDIR"/assets/bootanimation/custom/*.zip 2>/dev/null
        if ! boot_zip_verify "$MODDIR/assets/bootanimation/custom/bootanimation.zip"; then echo "bootanim frames: invalid STORED bootanimation.zip"; return 1; fi
        setv bootanim custom
        setv bootanim_custom "gpu-generated"
        set_bootanim_meta custom
        bootanim_queue_apply
        need_reboot
        log_msg "INFO" "GPU boot logo installed from $(basename "$z")"
        echo "GPU boot logo installed; reboot required"
      else
        echo "usage: ctl.sh bootanim frames /path/animation.zip"
      fi
    elif [ "$n" = "custom" ]; then
      f=$(resolve_file "${3:-}")
      if [ -n "$f" ]; then
        supported=1
        case "$f" in
          *.gif|*.GIF|*.mp4|*.MP4|*.webm|*.WEBM|*.mkv|*.MKV) ;;
          *) supported=0 ;;
        esac
        if [ "$supported" = "0" ]; then
          echo "Unsupported custom boot logo: use GIF, MP4, WebM or MKV"
        else
          style=$(get bootanim_style)
          case "$style" in oneplus|oppofx) ;; *) style=full ;; esac
          if sh "$MODDIR/tools/bake-bootanimation.sh" "$f" custom "$style" 2.0 3.0 30 64 jpeg >/dev/null 2>&1; then
            setv bootanim custom
            setv bootanim_custom "$(basename "$f")"
            set_bootanim_meta custom
            bootanim_queue_apply
            need_reboot
            echo "Custom boot logo baked from $(basename "$f"); reboot required"
          else
            echo "Failed to bake custom boot logo from $f"
          fi
        fi
      else
        # No file supplied: if a custom import already exists, just apply it
        # (this makes tapping an imported "Custom" card work).
        _cz=$(boot_zip_path custom 2>/dev/null)
        if [ -n "$_cz" ] && [ -f "$_cz" ]; then
          setv bootanim custom
          [ -n "$(get bootanim_custom)" ] || setv bootanim_custom "imported"
          _cp=""
          for _ext in png jpg webp; do
            [ -f "$MODDIR/webroot/assets/boot/custom.$_ext" ] && { _cp="assets/boot/custom.$_ext"; break; }
          done
          if [ -n "$_cp" ]; then
            setv bootanim_preview "$_cp"
          else
            set_bootanim_meta custom
          fi
          bootanim_queue_apply
          need_reboot
          echo "Applied imported custom boot animation; reboot required"
        else
          echo "usage: ctl.sh bootanim custom /path/to/file.gif|mp4|webm|mkv"
        fi
      fi
    else
      valid=1
      case "$n" in
        ''|*[!A-Za-z0-9_-]*) valid=0 ;;
      esac
      if [ "$valid" = "1" ] && [ -d "$MODDIR/assets/bootanimation/$n" ] &&
         [ -f "$MODDIR/assets/bootanimation/$n/bootanimation.zip" ] &&
         [ -f "$MODDIR/assets/bootanimation/$n/rbootanimation.zip" ]; then
        setv bootanim "$n"; setv bootanim_style "$n"; setv bootanim_custom ""
        setv bootanim_preview "assets/boot/$n.jpg"
        bootanim_queue_apply
        need_reboot
        echo "Bootanimation set to $n; reboot required"
      else
        echo "usage: ctl.sh bootanim oneplus|oppofx|custom PATH|NAME"
      fi
    fi
    ;;
  feature)
    case "${2:-}" in
      sounds|pui|gestural|boot_logo|clock)
        case "${3:-}" in
          0|1)
            setv "$2" "$3"
            apply_features
            need_reboot
            echo "Feature $2 set to $3; reboot required"
            ;;
          *) echo "usage: ctl.sh feature KEY 0|1" ;;
        esac
        ;;
      *) echo "usage: ctl.sh feature sounds|pui|gestural|boot_logo|clock 0|1" ;;
    esac
    ;;
  import)
    f=$(resolve_file "${2:-}")
    if [ -n "$f" ]; then
      n=$(basename "$f")
      case "$n" in
        *.mp4|*.MP4) sh "$0" wallpaper custom "$f" ;;
        *) echo "Imported $n to $IMPORTS"; cp -af "$f" "$IMPORTS/" ;;
      esac
    else
      echo "usage: ctl.sh import /path/file"
      echo "looked in /data/local/tmp and $IMPORTS"
    fi
    ;;
  refresh)
    refresh
    log_msg "INFO" "Settings refreshed"
    ;;
  verify)
    verify_overlays
    ;;
  debug-dump)
    echo "===== Starlight DEBUG DUMP $(date) ====="
    echo "--- config.conf ---"; cat "$CFG" 2>/dev/null
    echo "--- status ---"; status_lines
    echo "--- boot variants ---"; ls "$MODDIR/assets/bootanimation/" 2>/dev/null | tr '\n' ' '; echo
    echo "--- boot targets ---"; for t in $(boot_detect_targets); do echo "$t size=$(stat -c%s "$t" 2>/dev/null || echo missing)"; unzip -p "$t" desc.txt 2>/dev/null | head -n 8 | sed 's/^/    /'; done
    echo "--- bootanim service ---"; echo "init.svc.bootanim=$(getprop init.svc.bootanim 2>/dev/null) restarted=$(getprop starlight.bootanim.restarted 2>/dev/null) bind_changed=$(getprop starlight.bootanim.bind_changed 2>/dev/null)"
    echo "--- active boot bind ---"; grep -E "bootanimation" /proc/mounts 2>/dev/null | head -10
    echo "--- theme apk zip integrity ---"; for f in "$MODDIR"/assets/theme/*/*.apk; do echo "$(basename "$(dirname "$f")")/$(basename "$f"): $(unzip -t "$f" >/dev/null 2>&1 && echo ok || echo BAD)"; done
    echo "--- UI sounds ---"; if [ -n "${SOUND_SLOTS:-}" ]; then for s in $SOUND_SLOTS; do rel=$(sound_file_for "$s"); printf '%-16s %s\n' "$s" "$([ -f "$DATA/sounds/custom/$s" ] && echo custom || echo default)"; done; else echo "(no slots)"; fi
    echo "--- idmap warnings ---"; for ov in com.android.settings.overlay com.android.systemui.overlay com.android.launcher.overlay; do echo "$ov: $(cmd overlay dump "$ov" 2>/dev/null | grep -ciE 'failed|warning')"; done
    echo "--- active wallpaper bind ---"; grep "$TARGET" /proc/mounts 2>/dev/null | head -3
    echo "--- starlight overlays ---"; cmd overlay list --user current 2>/dev/null | grep -iE "starlight|pui|about.clear|hold"
    echo "--- theme overlay base paths ---"; for ov in com.android.settings.overlay com.android.systemui.overlay com.android.launcher.overlay; do echo "$ov: $(cmd overlay dump "$ov" 2>/dev/null | grep -m1 -iE 'overlay path')"; done
    echo "--- logs tail ---"; for lf in starlight.log debug.log service.log post-fs-data.log overlay_check.log; do echo "[$lf]"; [ -f "$LOGS/$lf" ] && tail -n 30 "$LOGS/$lf" || echo "  (missing)"; done
    echo "--- build info ---"; echo "version=$(grep '^version=' "$MODDIR/module.prop" | cut -d= -f2-)"
    echo "--- end dump ---"
    ;;
  apply)
    apply_theme; apply_wallpaper; apply_hold; apply_bootanim; apply_features
    restart_bootanim_after_bind
    log_msg "INFO" "Saved configuration applied"
    echo "All features applied"
    ;;
  bootstudio)
    # bootstudio zipimport ZIP NAME | bootstudio build JOB FPS MODE NAME FRAMES SOURCE
    sd="$MODDIR/tools/bootstudio.sh"
    # Installed module files are 0644, so test for existence, not +x; the
    # script is always invoked through busybox sh below.
    if [ -f "$sd" ]; then
      case "${2:-}" in
        zipimport)
          f=$(resolve_file "${3:-}")
          if [ -n "$f" ]; then
            out=$(/data/adb/ksu/bin/busybox sh "$sd" zipimport "$f" "${4:-}")
            if echo "$out" | grep -q '"ok":true'; then
              name=$(echo "$out" | sed -n 's/.*"name":"\([^"]*\)".*/\1/p')
              promote_custom_boot "$name"
              apply_bootanim
              restart_bootanim_after_bind
              need_reboot
              log_msg "INFO" "Boot animation zip imported: $name"
              echo "Boot animation imported: $name (reboot to apply)"
            else
              echo "Import failed: $out"
            fi
          else
            echo "usage: ctl.sh bootstudio zipimport PATH [NAME]"
          fi
          ;;
        build)
          # bootstudio build JOB FPS MODE NAME FRAMES SOURCE
          out=$(/data/adb/ksu/bin/busybox sh "$sd" build "${3:-}" "${4:-}" "${5:-}" "${6:-}" "${7:-}" "${8:-}")
          if echo "$out" | grep -q '"ok":true'; then
            name=$(echo "$out" | sed -n 's/.*"name":"\([^"]*\)".*/\1/p')
            promote_custom_boot "$name"
            apply_bootanim
            restart_bootanim_after_bind
            need_reboot
            log_msg "INFO" "GIF boot animation built: $name"
            echo "GIF boot animation built: $name (reboot to apply)"
          else
            echo "Build failed: $out"
          fi
          ;;
        *) echo "usage: ctl.sh bootstudio zipimport PATH [NAME] | build JOB FPS MODE NAME FRAMES SOURCE" ;;
      esac
    else
      echo "bootstudio tool missing"
    fi
    ;;
  sound)
    # sound list | sound import SLOT FILE | sound reset SLOT | sound reset-all | sound reinstall
    sub="${2:-list}"
    case "$sub" in
      rebind)
        sound_bind_live
        echo "sounds rebound"
        ;;
      list)
        if [ -z "${SOUND_SLOTS:-}" ] && [ -f "$MODDIR/tools/soundpaths.sh" ]; then
          . "$MODDIR/tools/soundpaths.sh"
        fi
        if [ -n "${SOUND_SLOTS:-}" ]; then
          for s in $SOUND_SLOTS; do
            rel=$(sound_file_for "$s")
            [ -n "$rel" ] || continue
            target="$MODDIR/$rel"
            state=default
            [ -f "$DATA/sounds/custom/$s" ] && state=custom
            printf '%-16s %-22s %s (exists=%s)\n' "$s" "$(basename "$rel")" "$state" "$([ -f "$target" ] && echo yes || echo no)"
          done
        else
          echo "sound: no slots available"
        fi
        ;;
      import)
        s="${3:-}"
        f=$(resolve_file "${4:-}")
        rel=$(sound_file_for "$s")
        if [ -z "$rel" ]; then echo "usage: ctl.sh sound import lock|unlock|tick|lowbattery|charging|dock|undock|camera PATH"; return 1; fi
        if [ -z "$f" ] || [ ! -f "$f" ]; then echo "sound: file not found"; return 1; fi
        case "$f" in
          *.ogg|*.wav|*.mp3|*.m4a|*.flac|*.opus) ;;
          *) echo "sound: unsupported audio format (ogg/wav/mp3/m4a/flac/opus)"; return 1 ;;
        esac
        mkdir -p "$DATA/sounds/custom"
        cp -af "$f" "$DATA/sounds/custom/$s" 2>/dev/null
        sound_install "$s"
        sound_bind_live
        settings put system sound_effects_enabled 1 2>/dev/null
        settings put system lockscreen_sounds_enabled 1 2>/dev/null
        restart_audioserver
        need_reboot
        log_msg "INFO" "Custom sound $s <- $(basename "$f")"
        echo "Sound '$s' updated (custom): $(basename "$f")"
        ;;
      reset)
        s="${3:-}"
        rel=$(sound_file_for "$s")
        [ -n "$rel" ] || { echo "usage: ctl.sh sound reset SLOT"; return 1; }
        rm -f "$DATA/sounds/custom/$s" 2>/dev/null
        sound_install "$s"
        sound_bind_live
        settings put system sound_effects_enabled 1 2>/dev/null
        settings put system lockscreen_sounds_enabled 1 2>/dev/null
        restart_audioserver
        need_reboot
        log_msg "INFO" "Sound $s restored to default"
        echo "Sound '$s' restored to default"
        ;;
      reset-all)
        for s in $SOUND_SLOTS; do
          rm -f "$DATA/sounds/custom/$s" 2>/dev/null
          sound_install "$s"
        done
        sound_bind_live
        settings put system sound_effects_enabled 1 2>/dev/null
        settings put system lockscreen_sounds_enabled 1 2>/dev/null
        restart_audioserver
        need_reboot
        echo "All sounds restored to defaults"
        ;;
      reinstall)
        if [ "$(get sounds)" = "0" ]; then echo "sounds disabled"; return 0; fi
        for s in $SOUND_SLOTS; do sound_install "$s"; done
        sound_bind_live
        settings put system sound_effects_enabled 1 2>/dev/null
        settings put system lockscreen_sounds_enabled 1 2>/dev/null
        restart_audioserver
        log_msg "INFO" "Sounds reinstall pass done"
        echo "sounds reinstalled"
        ;;
      verify)
        echo "SOUND_SLOTS=${SOUND_SLOTS:-<unset>}"
        for s in $SOUND_SLOTS; do
          rel=$(sound_file_for "$s")
          target="$MODDIR/$rel"
          cst=custom
          [ -f "$DATA/sounds/custom/$s" ] || cst=default
          printf '%-16s %-22s %s size=%s\n' "$s" "$(basename "$rel")" "$cst" "$(stat -c%s "$target" 2>/dev/null || echo 0)"
        done
        ;;
      listen)
        # export the current effective sound to webroot so the WebUI can preview it
        s="${3:-}"
        rel=$(sound_file_for "$s")
        [ -n "$rel" ] || { echo "usage: ctl.sh sound listen SLOT"; return 1; }
        src="$MODDIR/$rel"
        [ -f "$src" ] || { echo "sound: file missing for $s"; return 1; }
        adest="$MODDIR/webroot/assets/sounds/current"
        mkdir -p "$adest"
        cp -af "$src" "$adest/$s.ogg" 2>/dev/null
        chmod 0644 "$adest/$s.ogg" 2>/dev/null
        echo "preview-ready $s"
        ;;
      *) echo "usage: ctl.sh sound list|import SLOT FILE|reset SLOT|reset-all|reinstall|listen SLOT|verify" ;;
    esac
    ;;
  playlist)
    kind="${2:-}"
    action="${3:-next}"
    case "$kind" in
      banner)
        echo "banner: single video loop (no cycling)"
        ;;
      hold)
        case "$action" in
          next)
            nxt=$(playlist_apply_next_hold "$(get hold)")
            [ -n "$nxt" ] || { echo "playlist: invalid hold state"; exit 1; }
            log_msg "INFO" "Playlist hold -> $nxt"
            echo "playlist hold -> $nxt"
            ;;
          *) echo "usage: ctl.sh playlist hold next" ;;
        esac
        ;;
      *) echo "usage: ctl.sh playlist banner|hold next" ;;
    esac
    ;;
  reboot)
    log_msg "WARN" "Device reboot requested"
    setprop sys.powerctl reboot
    ;;
  log|ui-log)
    level="${2:-UI}"
    msg="${3:-}"
    if [ "$#" -gt 3 ]; then
      shift 3
      msg="$msg $*"
    fi
    [ -n "$msg" ] || msg="(empty UI message)"
    case "$level" in
      INFO|info) level=INFO ;;
      WARN|warn) level=WARN ;;
      ERROR|error) level=ERROR ;;
      *) level=UI ;;
    esac
    log_msg "$level" "$msg"
    echo "logged $level: $msg"
    ;;
  logs)
    TMP="$LOGS/ui.log.$$"
    read_logs > "$TMP"
    cat "$TMP"
    printf 'flat='
    base64 < "$TMP" | tr -d '\n'
    echo
    rm -f "$TMP"
    ;;
  help|*)
    echo "Starlight ColorUI 17 control"
    echo "ctl.sh status|theme NAME|wallpaper NAME|hold NAME|verify"
    echo "ctl.sh bootanim NAME|bootanim custom PATH|bootanim frames ZIP|bootanim rebind|detect|feature KEY 0|1|import PATH"
    echo "ctl.sh sound list|import SLOT FILE|reset SLOT|reset-all|reinstall|rebind|verify"
    echo "ctl.sh refresh|apply|reboot|logs|log LEVEL MESSAGE"
    ;;
esac
