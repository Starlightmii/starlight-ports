#!/system/bin/sh
MODDIR=$(cd "$(dirname "$0")" && pwd)
DATA=/data/adb/starlight_colorui
mkdir -p "$DATA/logs"
pm grant com.android.systemui android.permission.READ_CONTACTS 2>/dev/null
{
  echo "--- $(date) service.sh ---"
  i=0
  while [ "$i" -lt 30 ]; do
    cmd overlay list >/dev/null 2>&1 && break
    i=$((i + 1))
    sleep 1
  done
  sh "$MODDIR/ctl.sh" apply
  sleep 2
  sh "$MODDIR/ctl.sh" apply
  # reapply custom UI sounds (they persist in $DATA across module updates)
  sh "$MODDIR/ctl.sh" sound reinstall 2>/dev/null
  echo "--- bootanim late bind guard (Mountify race) ---"
  sh "$MODDIR/ctl.sh" bootanim rebind
  sh "$MODDIR/ctl.sh" verify
  echo "--- overlay state ---"
  o=0
  while [ "$o" -lt 5 ]; do
    if cmd overlay list com.android.settings >/dev/null 2>&1; then break; fi
    o=$((o + 1)); sleep 1
  done
  cmd overlay list com.android.settings 2>/dev/null | grep -i "starlight" || echo "(overlay service not ready)"
  echo "--- config ---"
  cat "$DATA/config.conf" 2>/dev/null
} >> "$DATA/logs/service.log" 2>&1

# Start hold-playlist daemon only when explicitly enabled (hold_cycle=1).
# Off by default — otherwise it auto-cycles and overrides the chosen hold.
if [ -f "$MODDIR/tools/playlistd.sh" ] && grep -q '^hold_cycle=1$' "$DATA/config.conf" 2>/dev/null; then
  ( MODDIR="$MODDIR" nohup sh "$MODDIR/tools/playlistd.sh" >/dev/null 2>&1 & ) 2>/dev/null || true
fi
