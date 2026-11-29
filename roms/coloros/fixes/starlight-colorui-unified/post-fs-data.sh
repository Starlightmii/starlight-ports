#!/system/bin/sh
MODDIR=$(cd "$(dirname "$0")" && pwd)
DATA=/data/adb/starlight_colorui
CFG=$DATA/config.conf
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
WP=$DATA/wallpaper.mp4
LOG=$DATA/logs/post-fs-data.log
mkdir -p "$DATA" "$DATA/logs"
: > "$LOG" 2>/dev/null

rm -f "$DATA/reboot_needed"
rm -rf "$DATA/bootanim.apply.lock" 2>/dev/null
setprop starlight.bootanim.restarted 0 2>/dev/null

# Super-permissive boot-time debug
echo "===== post-fs-data $(date) up=$(getprop init.svc.bootanim 2>/dev/null) =====" >> "$LOG"
echo "--- config ---" >> "$LOG"
cat "$CFG" 2>/dev/null >> "$LOG"
echo "--- banner target: $TARGET (exists=$([ -e "$TARGET" ] && echo yes || echo no)) ---" >> "$LOG"

if [ ! -f "$CFG" ]; then
  cat > "$CFG" <<'EOF'
theme=material
wallpaper=galaxy
hold=theme
bootanim=oneplus
sounds=1
pui=1
gestural=1
boot_logo=1
clock=0
EOF
  chmod 0644 "$CFG" 2>/dev/null
fi

[ -f "$CFG" ] && sed -i '/^about=/d' "$CFG" 2>/dev/null
[ -f "$CFG" ] && sed -i -E 's/^theme=(v1|v1_setting|v1_systemui|v2|base)$/theme=material/' "$CFG" 2>/dev/null
[ -f "$CFG" ] && grep -q '^clock=' "$CFG" 2>/dev/null || printf 'clock=0\n' >> "$CFG"
[ -f "$CFG" ] && grep -q '^sounds=' "$CFG" 2>/dev/null || printf 'sounds=1\n' >> "$CFG"

SOUNDS_VAL=$(grep -m1 '^sounds=' "$CFG" 2>/dev/null | cut -d= -f2-)
if [ "$SOUNDS_VAL" != "0" ] && [ -f "$MODDIR/tools/soundpaths.sh" ]; then
  . "$MODDIR/tools/soundpaths.sh"
  for s in $SOUND_SLOTS; do sound_install "$s"; done
  sh "$MODDIR/ctl.sh" sound rebind >> "$LOG" 2>&1 || true
fi

T=$(grep -m1 '^theme=' "$CFG" 2>/dev/null | cut -d= -f2-)
case "$T" in material|normal) ;; *) T=material ;; esac
rm -f "$MODDIR"/system/product/overlay/{Launcher,SystemUI,Setting,BannerSet,Battery,BatteryColors,Notificationmanager,PhoneManager}.apk
for apk in "$MODDIR"/assets/theme/"$T"/*.apk; do
  [ -f "$apk" ] && cp -af "$apk" "$MODDIR/system/product/overlay/"
done
echo "staged theme=$T" >> "$LOG"

for apk in "$MODDIR"/system/product/overlay/*.apk; do
  [ -f "$apk" ] && chcon u:object_r:system_file:s0 "$apk" 2>/dev/null
done

# Boot animation override (runs before wallpaper-off early exit)
BLOGO=$(grep -m1 '^boot_logo=' "$CFG" 2>/dev/null | cut -d= -f2-)
if [ "$BLOGO" != "0" ]; then
. "$MODDIR/tools/bootpaths.sh" 2>/dev/null || true
if ! type boot_detect_targets >/dev/null 2>&1; then
  boot_detect_targets() {
    for d in \
      /my_product/media/bootanimation /my_product/media /my_product/etc/bootanimation /my_product/etc \
      /oppo_product/media/bootanimation /oppo_product/media /oppo_product/etc/bootanimation /oppo_product/etc \
      /my_heytap/media/bootanimation /my_heytap/media /my_heytap/etc/bootanimation /my_heytap/etc \
      /product/media/bootanimation /product/media /product/etc/bootanimation /product/etc \
      /system/product/media/bootanimation /system/product/media /system/product/etc/bootanimation \
      /system_ext/media/bootanimation /system_ext/media /system_ext/etc/bootanimation \
      /system/media/theme/default /system/media/theme /system/media/bootanimation /system/media \
      /system/etc/media /system/etc/bootanimation /system/etc \
      /vendor/media/bootanimation /vendor/media /vendor/etc/bootanimation /vendor/etc \
      /odm/media/bootanimation /odm/media /odm/etc/bootanimation /odm/etc \
      /oem/media/bootanimation /oem/media /oem/etc/bootanimation /oem/etc \
      /custom/media/bootanimation /custom/media /custom/etc/bootanimation /custom/etc \
      /apex/com.android.bootanimation/etc /data/local /data/system/theme \
      /data/system/theme/bootanimation /data/oplus/os/bootanimation /data/oplus/os; do
      [ -d "$d" ] || continue
      for z in bootanimation.zip bootanimation-dark.zip rbootanimation.zip; do
        [ -f "$d/$z" ] && echo "$d/$z"
      done
    done
  }
  boot_source_for() {
    case "$(basename "$1")" in
      rbootanimation.zip) [ -f "$2/rbootanimation.zip" ] && echo "$2/rbootanimation.zip" || echo "$2/bootanimation.zip" ;;
      *) echo "$2/bootanimation.zip" ;;
    esac
  }
  boot_target_rel() { echo "${1#/}"; }
  boot_target_modpath() {
    case "$1" in
      /data/local/*) return 1 ;;
      /system/*) echo "$MODDIR/system/${1#/system/}" ;;
      /*) echo "$MODDIR/${1#/}" ;;
      *) return 1 ;;
    esac
  }
fi
B=$(grep -m1 '^bootanim=' "$CFG" 2>/dev/null | cut -d= -f2-)
[ -n "$B" ] || B=oneplus
BDIR="$MODDIR/assets/bootanimation/$B"
if [ "$B" = "custom" ] && [ ! -d "$BDIR" ] && [ -d "$DATA/bootanimation/custom" ]; then
  BDIR="$DATA/bootanimation/custom"
fi
if [ -d "$BDIR" ]; then
  dest="$MODDIR/my_product/media/bootanimation"
  mkdir -p "$dest"
  cp -af "$BDIR"/*.zip "$dest/" 2>/dev/null
  chmod 0644 "$dest"/*.zip 2>/dev/null
  chcon u:object_r:system_file:s0 "$dest"/*.zip 2>/dev/null
  targets=$(boot_detect_targets 2>/dev/null)
  [ -n "$targets" ] || targets=/data/local/bootanimation.zip
  echo "boot targets: $(printf '%s ' $targets)" >> "$LOG"
  for t in $targets; do
    z=$(basename "$t")
    s=$(boot_source_for "$t" "$BDIR" 2>/dev/null)
    [ -f "$s" ] || s="$BDIR/bootanimation.zip"
    [ -f "$s" ] || continue
    if [ ! -e "$t" ]; then
      mkdir -p "$(dirname "$t")" 2>/dev/null
      : > "$t" 2>/dev/null || { echo "boot target not creatable: $t" >> "$LOG"; continue; }
      case "$t" in /data/local/*) : > "$DATA/boot_local_created" ;; esac
    fi
    i=0
    while [ "$i" -lt 4 ]; do
      umount "$t" 2>/dev/null
      if mount --bind "$s" "$t" 2>/dev/null; then break; fi
      i=$((i + 1)); sleep 1
    done
    chmod 0644 "$t" 2>/dev/null
    chcon u:object_r:system_file:s0 "$t" 2>/dev/null
    echo "boot:$z -> $t ($(stat -c%s "$t" 2>/dev/null)) (src $(stat -c%s "$s" 2>/dev/null))" >> "$LOG"
    case "$t" in
      /data/local/*) ;;
      *)
        sys=$(boot_target_modpath "$t" 2>/dev/null) || continue

        mkdir -p "$(dirname "$sys")" 2>/dev/null
        cp -af "$s" "$sys" 2>/dev/null
        chmod 0644 "$sys" 2>/dev/null
        chcon u:object_r:system_file:s0 "$sys" 2>/dev/null
        ;;
    esac
  done
  # Legacy my_product mirror kept for older module installs.
  SYS_BDIR="$MODDIR/system/my_product/media/bootanimation"
  mkdir -p "$SYS_BDIR"
  cp -af "$BDIR"/*.zip "$SYS_BDIR/" 2>/dev/null
  chmod 0644 "$SYS_BDIR"/*.zip 2>/dev/null
  chcon u:object_r:system_file:s0 "$SYS_BDIR"/*.zip 2>/dev/null
fi
fi

w=$(grep -m1 '^wallpaper=' "$CFG" 2>/dev/null | cut -d= -f2-)
[ -z "$w" ] && w=galaxy
if [ "$w" = "off" ]; then
  umount "$TARGET" 2>/dev/null
  echo "wallpaper=off, target unmounted" >> "$LOG"
  exit 0
fi

if [ ! -f "$WP" ]; then
  base="$MODDIR/assets/live"
  [ "$(grep -m1 '^mute=' "$CFG" 2>/dev/null | cut -d= -f2-)" = "1" ] && base="$MODDIR/assets/live_muted"
  src="$base/$w.mp4"
  [ -f "$src" ] || src="$base/default.mp4"
  cp -af "$src" "$WP" 2>/dev/null
fi
[ -f "$WP" ] || { echo "no wallpaper source available" >> "$LOG"; exit 0; }
chcon u:object_r:system_file:s0 "$WP" 2>/dev/null
chmod 0644 "$WP" 2>/dev/null
MP_BASE="$MODDIR/my_product/decouping_wallpaper/common/wallpaper_group/00_ColorOS15"
chcon u:object_r:system_file:s0 "$MP_BASE"/ColorOS1506*.mp4 2>/dev/null

i=0
while [ "$i" -lt 3 ]; do
  if [ ! -e "$TARGET" ]; then
    echo "target missing: $TARGET" >> "$LOG"
    break
  fi
  umount "$TARGET" 2>/dev/null
  if mount --bind "$WP" "$TARGET" 2>/dev/null; then
    echo "bound $WP -> $TARGET (wallpaper=$w)" >> "$LOG"
    break
  fi
  i=$((i + 1))
  sleep 1
done
if ! grep -F -q "$TARGET" /proc/mounts 2>/dev/null; then
  echo "bind not active; retry with ctl.sh wallpaper NAME" >> "$LOG"
fi

