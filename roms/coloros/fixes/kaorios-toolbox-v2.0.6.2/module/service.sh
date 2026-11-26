#!/system/bin/sh
# =============================================================================
# Starlight Integrity (Kaorios Toolbox 2.0.6.2) — service.sh (late_start)
#
# Re-applies the boot properties after Android finishes booting (some props
# are overwritten later in boot by init/vendor scripts), then reports state.
# =============================================================================

MODDIR=${0%/*}
MODDIR=$(cd "$MODDIR" && pwd)

# shellcheck source=/dev/null
[ -f "$MODDIR/props.sh" ] && . "$MODDIR/props.sh"

# Wait for boot so we can report the final values.
until [ "$(getprop sys.boot_completed)" = "1" ]; do
  sleep 1
done

resetprop=$(find /data/adb -name "resetprop" 2>/dev/null | head -n 1)
[ -z "$resetprop" ] && resetprop=resetprop

# Re-apply (some props get overwritten later in boot by init/vendor scripts).
if [ -n "$resetprop" ]; then
  for item in $STARLIGHT_INTEGRITY_PROPS; do
    key="${item%%=*}"
    val="${item#*=}"
    $resetprop "$key" "$val" 2>/dev/null
  done
fi

echo "[StarlightIntegrity] boot properties applied:"
for item in $STARLIGHT_INTEGRITY_PROPS; do
  key="${item%%=*}"
  echo "  $key = $(getprop "$key")"
done
