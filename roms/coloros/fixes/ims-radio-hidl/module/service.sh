#!/system/bin/sh
MODDIR=${0%/*}
LOG=/data/adb/sweetin_coloros17_ims_hidl.log
STAGE=/data/local/tmp/sweetin_ims_hidl
SRC_APK="$MODDIR/files/ims.apk"
SRC_LIB="$MODDIR/files/libimsmedia_jni.so"
SRC_QCRIL="$MODDIR/files/libril-qc-hal-qmi.so"
DST_APK=/system_ext/priv-app/ims/ims.apk
DST_LIB=/system_ext/lib64/libimsmedia_jni.so
DST_QCRIL=/vendor/lib64/libril-qc-hal-qmi.so
APK_MD5=1297a69a578e522ff0b915b1b7a51152
LIB_MD5=39408902ca9571802101438dda251bb7
QCRIL_MD5=7cd2da83b8a24b4426079ce2eca728ad
# Stock files this module was built against. If a device carries anything
# else (different ROM build), refuse to bind: a mismatched APK/lib would
# break IMS instead of fixing it.
STOCK_APK_MD5=6a104aa936179b1b965594e0414ead0d
STOCK_LIB_MD5=737fe392191710493a0a237ee23b67b1
STOCK_QCRIL_MD5=6d36cd466597247e4f700985c3db57b4
WATCH_INTERVAL=15

log() { echo "$(date '+%Y-%m-%d %H:%M:%S') service: $*" >> "$LOG"; }
md5_of() { md5sum "$1" 2>/dev/null | cut -d' ' -f1; }
ns_md5() { nsenter -t "$Z" -m -- md5sum "$1" 2>/dev/null | cut -d' ' -f1; }

find_zygote() {
  # Prefer the zygote that actually parented com.qti.phone; fall back to
  # the first zygote64/zygote PID. /proc/<pid>/comm is the thread name (the
  # zygotes rename it to "main"), so match on cmdline instead. Exactly one
  # PID must be printed or nsenter gets an unusable "-t <pid1> <pid2>".
  for p in $(pidof com.qti.phone); do
    ppid=
    while read -r key val rest; do
      if [ "$key" = "PPid:" ]; then ppid=$val; break; fi
    done < "/proc/$p/status" 2>/dev/null
    [ -n "$ppid" ] || continue
    case "$(tr -d '\0' < "/proc/$ppid/cmdline" 2>/dev/null)" in
      zygote64|zygote) echo "$ppid"; return 0 ;;
    esac
  done
  z=$(pidof zygote64 | cut -d' ' -f1)
  if [ -n "$z" ]; then echo "$z"; return 0; fi
  pidof zygote | cut -d' ' -f1
}

stage_files() {
  mkdir -p "$STAGE" || { log "cannot create $STAGE"; return 1; }
  if [ ! -f "$STAGE/ims.apk" ] || [ "$(md5_of "$STAGE/ims.apk")" != "$APK_MD5" ]; then
    cp -f "$SRC_APK" "$STAGE/ims.apk" || { log "cannot stage APK"; return 1; }
  fi
  if [ ! -f "$STAGE/libimsmedia_jni.so" ] || [ "$(md5_of "$STAGE/libimsmedia_jni.so")" != "$LIB_MD5" ]; then
    cp -f "$SRC_LIB" "$STAGE/libimsmedia_jni.so" || { log "cannot stage lib"; return 1; }
  fi
  if [ ! -f "$STAGE/libril-qc-hal-qmi.so" ] || [ "$(md5_of "$STAGE/libril-qc-hal-qmi.so")" != "$QCRIL_MD5" ]; then
    cp -f "$SRC_QCRIL" "$STAGE/libril-qc-hal-qmi.so" || { log "cannot stage qcril lib"; return 1; }
  fi
  chmod 755 "$STAGE"
  chmod 644 "$STAGE/ims.apk" "$STAGE/libimsmedia_jni.so" "$STAGE/libril-qc-hal-qmi.so"
  [ "$(md5_of "$STAGE/ims.apk")" = "$APK_MD5" ] || { log "staged APK md5 mismatch"; return 1; }
  [ "$(md5_of "$STAGE/libimsmedia_jni.so")" = "$LIB_MD5" ] || { log "staged lib md5 mismatch"; return 1; }
  [ "$(md5_of "$STAGE/libril-qc-hal-qmi.so")" = "$QCRIL_MD5" ] || { log "staged qcril lib md5 mismatch"; return 1; }
}

bind_ok() {
  [ -n "$Z" ] || return 1
  [ "$(ns_md5 "$DST_APK")" = "$APK_MD5" ] || return 1
  [ "$(ns_md5 "$DST_LIB")" = "$LIB_MD5" ] || return 1
}

qcril_bind_ok() {
  [ "$(nsenter -t 1 -m -- md5sum "$DST_QCRIL" 2>/dev/null | cut -d' ' -f1)" = "$QCRIL_MD5" ]
}

do_qcril_bind() {
  [ -e "$DST_QCRIL" ] || { log "missing $DST_QCRIL"; return 1; }
  cur=$(nsenter -t 1 -m -- md5sum "$DST_QCRIL" 2>/dev/null | cut -d' ' -f1)
  if [ "$cur" != "$QCRIL_MD5" ] && [ "$cur" != "$STOCK_QCRIL_MD5" ]; then
    log "unexpected $DST_QCRIL md5=$cur (expected stock $STOCK_QCRIL_MD5); refusing to bind"
    return 1
  fi
  stage_files || return 1
  nsenter -t 1 -m -- umount "$DST_QCRIL" 2>/dev/null || true
  if ! nsenter -t 1 -m -- mount --bind "$STAGE/libril-qc-hal-qmi.so" "$DST_QCRIL"; then
    log "qcril lib bind failed; MT SMS patch not active"
    return 1
  fi
  if [ -n "$(getprop "$ACK_PROP")" ]; then
    log "clearing $ACK_PROP again (was '$(getprop "$ACK_PROP")')"
    setprop "$ACK_PROP" ""
    restart_qcril
  fi
  if ! qcril_bind_ok; then
    log "qcril bind verification failed; rolling back"
    nsenter -t 1 -m -- umount "$DST_QCRIL" 2>/dev/null || true
    return 1
  fi
  return 0
}

restart_qcril() {
  stop vendor.qcrild 2>/dev/null || true
  stop vendor.qcrild2 2>/dev/null || true
  sleep 2
  start vendor.qcrild 2>/dev/null || true
  start vendor.qcrild2 2>/dev/null || true
  log "vendor.qcrild restarted to load patched libril-qc-hal-qmi.so"
}

do_bind() {
  case "$Z" in
    ''|*[!0-9]*) log "invalid zygote pid '$Z'; bind skipped"; return 1 ;;
  esac
  [ -e "$DST_APK" ] || { log "missing $DST_APK"; return 1; }
  [ -e "$DST_LIB" ] || { log "missing $DST_LIB"; return 1; }
  cur_apk=$(ns_md5 "$DST_APK")
  cur_lib=$(ns_md5 "$DST_LIB")
  if [ "$cur_apk" != "$APK_MD5" ] && [ "$cur_apk" != "$STOCK_APK_MD5" ]; then
    log "unexpected $DST_APK md5=$cur_apk (expected stock $STOCK_APK_MD5); refusing to bind"
    return 1
  fi
  if [ "$cur_lib" != "$LIB_MD5" ] && [ "$cur_lib" != "$STOCK_LIB_MD5" ]; then
    log "unexpected $DST_LIB md5=$cur_lib (expected stock $STOCK_LIB_MD5); refusing to bind"
    return 1
  fi
  stage_files || return 1

  nsenter -t "$Z" -m -- umount "$DST_APK" 2>/dev/null || true
  nsenter -t "$Z" -m -- umount "$DST_LIB" 2>/dev/null || true

  if ! err=$(nsenter -t "$Z" -m -- mount --bind "$STAGE/ims.apk" "$DST_APK" 2>&1); then
    log "APK bind failed (zygote=$Z): $err ; retrying once"
    sleep 1
    if ! err=$(nsenter -t "$Z" -m -- mount --bind "$STAGE/ims.apk" "$DST_APK" 2>&1); then
      log "APK bind failed again: $err; original package left in place"
      return 1
    fi
  fi
  if ! nsenter -t "$Z" -m -- mount --bind "$STAGE/libimsmedia_jni.so" "$DST_LIB"; then
    log "lib bind failed; rolling back APK bind"
    nsenter -t "$Z" -m -- umount "$DST_APK" 2>/dev/null || true
    return 1
  fi
  if ! bind_ok; then
    log "bind verification failed; rolling back"
    nsenter -t "$Z" -m -- umount "$DST_APK" 2>/dev/null || true
    nsenter -t "$Z" -m -- umount "$DST_LIB" 2>/dev/null || true
    return 1
  fi
  return 0
}

restart_ims() {
  kill -9 $(pidof com.qti.phone) 2>/dev/null || true
  sleep 2
  log "restart requested; com.qti.phone pid=$(pidof com.qti.phone)"
}

i=0
while [ "$(getprop sys.boot_completed)" != "1" ] && [ "$i" -lt 180 ]; do
  i=$((i + 1))
  sleep 1
done
if [ "$(getprop sys.boot_completed)" != "1" ]; then
  log "sys.boot_completed not set after 180s; skipped"
  exit 0
fi

[ -f "$SRC_APK" ] || { log "missing $SRC_APK"; exit 0; }
[ -f "$SRC_LIB" ] || { log "missing $SRC_LIB"; exit 0; }
[ -f "$SRC_QCRIL" ] || { log "missing $SRC_QCRIL"; exit 0; }

ACK_PROP=persist.vendor.radio.mt_sms_ack
ack_bad=0
if [ -n "$(getprop "$ACK_PROP")" ]; then
  ack_bad=1
  log "clearing $ACK_PROP (was '$(getprop "$ACK_PROP")'): non-empty value arms a 0 ms MT-SMS ack timer and inbound SMS arrives late"
  setprop "$ACK_PROP" ""
fi

if qcril_bind_ok; then
  log "qcril lib already bound; no restart needed"
  [ "$ack_bad" = "0" ] || restart_qcril
elif do_qcril_bind; then
  log "bound patched libril-qc-hal-qmi.so in init namespace (MT SMS gate removed)"
  restart_qcril
else
  log "initial qcril bind failed; watchdog will retry"
fi

Z=$(find_zygote)
if [ -z "$Z" ]; then
  log "zygote not found; skipped"
  exit 0
fi
log "selected zygote=$Z app=$(pidof com.qti.phone)"

if do_bind; then
  log "bound hybrid APK + patched lib in zygote namespace (Z=$Z)"
  restart_ims
else
  log "initial bind failed; watchdog will retry"
fi

# Watchdog: a zygote/framework restart creates a new mount namespace and
# silently reverts to the stock APK/lib. Re-bind whenever that happens.
state=ok
qstate=ok
while true; do
  sleep "$WATCH_INTERVAL"
  if [ -n "$(getprop "$ACK_PROP")" ]; then
    log "clearing $ACK_PROP again (was '$(getprop "$ACK_PROP")')"
    setprop "$ACK_PROP" ""
    restart_qcril
  fi
  if ! qcril_bind_ok; then
    if [ "$qstate" != "bad" ]; then
      log "qcril bind lost; rebinding"
      qstate=bad
    fi
    if do_qcril_bind; then
      log "rebound patched libril-qc-hal-qmi.so; restarting qcrild"
      restart_qcril
      qstate=ok
    fi
  else
    qstate=ok
  fi
  newZ=$(find_zygote)
  if [ -n "$newZ" ] && [ "$newZ" != "$Z" ]; then
    log "zygote changed $Z -> $newZ; rebinding"
    Z=$newZ
    state=bad
  fi
  if bind_ok; then
    [ "$state" = "ok" ] || { log "bind verified in zygote=$Z"; state=ok; }
    continue
  fi
  if [ "$state" != "bad" ]; then
    log "bind lost in zygote=$Z; rebinding"
    state=bad
  fi
  if do_bind; then
    log "rebound hybrid APK + patched lib in zygote namespace (Z=$Z)"
    restart_ims
    state=ok
  else
    log "rebind failed; retrying in ${WATCH_INTERVAL}s"
  fi
done
