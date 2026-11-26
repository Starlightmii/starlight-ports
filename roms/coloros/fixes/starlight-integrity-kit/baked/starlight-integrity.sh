#!/system/bin/sh
# Baked Starlight integrity props (no KSU module).
# Uses the baked kaorihelper resetprop clone from Kaorios 2.0.6.2.
# ro.boot.selinux is deliberately not set.

LOG=/data/local/tmp/starlight-integrity.log
HELPER=/system/bin/kaorihelper

PROPS="
persist.sys.kaorios=kousei
ro.boot.verifiedbootstate=green
ro.boot.veritymode=enforcing
vendor.boot.vbmeta.device_state=locked
ro.crypto.state=encrypted
ro.secureboot.lockstate=locked
ro.boot.flash.locked=1
ro.boot.vbmeta.device_state=locked
sys.oem_unlock_allowed=0
ro.boot.veritymode.managed=yes
ro.debuggable=0
ro.force.debuggable=0
ro.secure=1
ro.boot.realmebootstate=green
ro.boot.warranty_bit=0
ro.vendor.boot.warranty_bit=0
ro.vendor.warranty_bit=0
ro.warranty_bit=0
ro.boot.realme.lockstate=1
vendor.boot.verifiedbootstate=green
"

log() { echo "$(date '+%Y-%m-%d %H:%M:%S') $*" >> "$LOG"; }

apply() {
  for item in $PROPS; do
    key=${item%%=*}
    val=${item#*=}
    if [ -x "$HELPER" ]; then
      "$HELPER" --init "$key" "$val" 2>>"$LOG"
    else
      setprop "$key" "$val" 2>>"$LOG"
    fi
  done
}

mode=${1:-early}
mkdir -p /data/local/tmp 2>/dev/null

if [ "$mode" = early ]; then
  apply
  log "early integrity props applied"
  exit 0
fi

i=0
while [ "$(getprop sys.boot_completed)" != "1" ] && [ "$i" -lt 180 ]; do
  i=$((i + 1))
  sleep 1
done
[ "$(getprop sys.boot_completed)" = "1" ] || { log "boot timeout"; exit 0; }
apply
log "late integrity props applied"
