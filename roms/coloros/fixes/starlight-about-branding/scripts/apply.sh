#!/system/bin/sh
# Apply the Starlight About branding to a ColorOS Settings build.
# Run as root on the device. This is intentionally not a KSU module; re-run
# after a reboot or bake the same steps into the port's boot integration.
set -u

SCRIPT_DIR=$(cd "$(dirname "$0")" && pwd)
ASSETS=${ASSETS_DIR:-$SCRIPT_DIR/../assets}
TARGET=${TARGET_PACKAGE:-com.android.settings}
NAME=${OVERLAY_NAME:-StarlightAbout}
VIDEO=${VIDEO_PATH:-/my_product/decouping_wallpaper/common/wallpaper_group/00_ColorOS15/ColorOS1506.mp4}
SKIP_VIDEO=${SKIP_VIDEO:-0}
HELPER_APK=${HELPER_APK:-$ASSETS/StarlightAboutLink.apk}
HELPER_PKG=com.starlight.aboutlink
HELPER_SVC=$HELPER_PKG/$HELPER_PKG.AboutLinkService
STAGE=/data/local/tmp/sweetin_starlight_about
LOG=/data/adb/sweetin_starlight_about.log

usage() {
  cat <<'EOF'
Usage: su -c 'sh apply.sh' [--help]

Environment overrides:
  TARGET_PACKAGE=com.android.settings
  OVERLAY_NAME=StarlightAbout
  VIDEO_PATH=/my_product/.../ColorOS1506.mp4
  SKIP_VIDEO=1
  ASSETS_DIR=/path/to/assets
  HELPER_APK=/path/to/StarlightAboutLink.apk
  SKIP_HELPER=1
EOF
}

case "${1:-}" in
  -h|--help) usage; exit 0 ;;
esac

log() { echo "$(date '+%Y-%m-%d %H:%M:%S') $*" >> "$LOG" 2>/dev/null; }
die() { echo "ERROR: $*" >&2; log "ERROR: $*"; exit 1; }

install_helper() {
  [ "${SKIP_HELPER:-0}" = "1" ] && { log "helper skipped by SKIP_HELPER"; return; }
  [ -f "$HELPER_APK" ] || { log "WARN: helper APK missing: $HELPER_APK"; return; }
  cp -f "$HELPER_APK" "$STAGE/StarlightAboutLink.apk" || { log "WARN: cannot stage helper APK"; return; }
  chmod 644 "$STAGE/StarlightAboutLink.apk" 2>/dev/null || true
  if ! pm install -r "$STAGE/StarlightAboutLink.apk" >/dev/null 2>&1; then
    pm uninstall "$HELPER_PKG" >/dev/null 2>&1 || true
    pm install "$STAGE/StarlightAboutLink.apk" >/dev/null 2>&1 \
      || { log "WARN: helper install failed"; return; }
  fi
  cmd package unstop "$HELPER_PKG" >/dev/null 2>&1 || true
  sleep 1
  current=$(settings get secure enabled_accessibility_services 2>/dev/null || true)
  [ "$current" = "null" ] && current=""
  case ":$current:" in
    *":$HELPER_SVC:"*)
      reduced=$(printf '%s' "$current" | sed "s|$HELPER_SVC||; s|::|:|g; s|^:||; s|:$||")
      if [ -n "$reduced" ]; then
        settings put secure enabled_accessibility_services "$reduced" >/dev/null 2>&1 || true
      else
        settings delete secure enabled_accessibility_services >/dev/null 2>&1 || true
      fi
      settings put secure accessibility_enabled 0 >/dev/null 2>&1 || true
      sleep 1
      current="$reduced"
      ;;
  esac
  if [ -n "$current" ]; then current="$current:$HELPER_SVC"; else current="$HELPER_SVC"; fi
  i=0
  while [ "$i" -lt 5 ]; do
    settings put secure enabled_accessibility_services "$current" >/dev/null 2>&1 || true
    settings put secure accessibility_enabled 1 >/dev/null 2>&1 || true
    sleep 1
    [ "$(settings get secure enabled_accessibility_services 2>/dev/null)" = "$current" ] \
      && [ "$(settings get secure accessibility_enabled 2>/dev/null)" = "1" ] && break
    i=$((i+1))
  done
  log "installed and enabled $HELPER_SVC"
}

[ "$(id -u)" = "0" ] || die "root is required"
[ -f "$ASSETS/background.png" ] || die "missing $ASSETS/background.png"
[ -f "$ASSETS/logo.png" ] || die "missing $ASSETS/logo.png"
[ -f "$ASSETS/placeholder.png" ] || die "missing $ASSETS/placeholder.png"
[ -f "$ASSETS/overlay.xml.in" ] || die "missing $ASSETS/overlay.xml.in"
command -v cmd >/dev/null 2>&1 || die "cmd is unavailable"
pm path "$TARGET" >/dev/null 2>&1 || die "$TARGET is not installed"

mkdir -p "$STAGE" || die "cannot create $STAGE"
cp -f "$ASSETS/background.png" "$STAGE/background.png" || die "cannot stage background"
cp -f "$ASSETS/logo.png" "$STAGE/logo.png" || die "cannot stage logo"
cp -f "$ASSETS/placeholder.png" "$STAGE/placeholder.png" || die "cannot stage placeholder"
cp -f "$ASSETS/overlay.xml.in" "$STAGE/overlay.xml.in" || die "cannot stage overlay template"
sed "s|@ASSETS@|$STAGE|g" "$STAGE/overlay.xml.in" > "$STAGE/overlay.xml" || die "cannot render overlay.xml"
chmod 644 "$STAGE"/*.png "$STAGE"/*.xml || die "cannot set staged file modes"

cmd overlay fabricate --target "$TARGET" --name "$NAME" --file "$STAGE/overlay.xml" \
  || die "cmd overlay fabricate failed"
cmd overlay enable --user 0 "com.android.shell:$NAME" \
  || die "cmd overlay enable failed"

value=$(cmd overlay lookup "$TARGET" "$TARGET:string/about_phone_already_last_version" 2>/dev/null || true)
[ "$value" = "Developer: starlight" ] || die "overlay string lookup failed: $value"
log "fabricated and enabled com.android.shell:$NAME for $TARGET"
install_helper

if [ "$SKIP_VIDEO" != "1" ] && [ -f "$ASSETS/ColorOS1506.mp4" ] && [ -f "$VIDEO" ]; then
  cp -f "$ASSETS/ColorOS1506.mp4" "$STAGE/ColorOS1506.mp4" 2>/dev/null || true
  chmod 644 "$STAGE/ColorOS1506.mp4" 2>/dev/null || true
  Z=$(pidof zygote64 2>/dev/null || true)
  if [ -n "$Z" ] && [ -f "$STAGE/ColorOS1506.mp4" ] && command -v nsenter >/dev/null 2>&1; then
    umount "$VIDEO" 2>/dev/null || true
    i=0
    while [ "$i" -lt 4 ] && nsenter -t "$Z" -m -- umount "$VIDEO" 2>/dev/null; do i=$((i+1)); done
    if nsenter -t "$Z" -m -- mount --bind "$STAGE/ColorOS1506.mp4" "$VIDEO"; then
      log "bound Starlight video in zygote64 namespace: $VIDEO"
    else
      log "WARN: video bind failed; last-frame background remains"
    fi
  else
    log "WARN: no zygote64/nsenter or no staged video; skipped video bind"
  fi
elif [ "$SKIP_VIDEO" != "1" ]; then
  log "WARN: $VIDEO or ColorOS1506.mp4 missing; skipped video bind"
fi

am force-stop "$TARGET" >/dev/null 2>&1 || true
echo "Applied Starlight About branding. Open Settings -> About device."
echo "Log: $LOG"
