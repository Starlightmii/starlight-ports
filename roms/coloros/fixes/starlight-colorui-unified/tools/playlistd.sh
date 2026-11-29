#!/system/bin/sh
# Playlist daemon (KSU-only): cycles the HOLD video through all default live
# walls at a fixed interval, as long as the active hold is a built-in preset.
# The live banner is single-video and is never advanced by this daemon.
MODDIR=${MODDIR:-/data/adb/modules/starlight_colorui_unified}
DATA=/data/adb/starlight_colorui
CFG=$DATA/config.conf
INTERVAL=${PLAYLIST_INTERVAL:-6}
LOG=$DATA/logs/playlistd.log

mkdir -p "$DATA/logs"
[ -f "$CFG" ] || exit 0

log() { echo "[$(date '+%F %T')] $*" >> "$LOG"; }

log "playlistd start (interval=${INTERVAL}s)"
# Opt-in only: without hold_cycle=1 this daemon must not override the hold.
if [ "$(grep -m1 '^hold_cycle=1$' "$CFG" 2>/dev/null)" != "hold_cycle=1" ]; then
  log "playlistd disabled (hold_cycle != 1); exiting"
  exit 0
fi

while :; do
  h=$(grep -m1 '^hold=' "$CFG" 2>/dev/null | cut -d= -f2-)
  # Only cycle built-in presets (not custom, not theme/stock/starlight).
  case "$h" in
    base|big|galaxy|pui_v3|pui_material)
      sh "$MODDIR/ctl.sh" playlist hold next >> "$LOG" 2>&1
      ;;
    *)
      log "hold=$h: not auto-cycled"
      ;;
  esac
  sleep "$INTERVAL"
done
