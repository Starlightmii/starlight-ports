#!/system/bin/sh
# Sweetin IMS fix - late_boot service stage (re-check in case a namespace
# reset undid the post-fs-data bind between stages).
MODDIR=${0%/*}
TARGET=/system_ext/lib64/libimsmedia_jni.so
WANT=39408902ca9571802101438dda251bb7
LOG=/data/adb/sweetin_ims_fix.log
GOT=$(md5sum "$TARGET" 2>/dev/null | cut -d' ' -f1)
if [ "$GOT" = "$WANT" ]; then
  exit 0
fi
mount --bind "$MODDIR/system/system_ext/lib64/libimsmedia_jni.so" "$TARGET" && echo "$(date) service: re-bind applied" >> "$LOG" || echo "$(date) service: re-bind FAILED" >> "$LOG"
