#!/system/bin/sh
# Sweetin IMS fix — post-fs-data stage (runs BEFORE any app process forks).
# If KSU magic-mount already applied (md5 matches), do nothing.
MODDIR=${0%/*}
TARGET=/system_ext/lib64/libimsmedia_jni.so
WANT=39408902ca9571802101438dda251bb7
LOG=/data/adb/sweetin_ims_fix.log
GOT=$(md5sum "$TARGET" 2>/dev/null | cut -d' ' -f1)
if [ "$GOT" = "$WANT" ]; then
  echo "$(date) post-fs-data: magic mount already OK" >> "$LOG"
  exit 0
fi
if mount --bind "$MODDIR/system/system_ext/lib64/libimsmedia_jni.so" "$TARGET"; then
  echo "$(date) post-fs-data: fallback bind applied (pre-zygote, inherited by all apps)" >> "$LOG"
else
  echo "$(date) post-fs-data: fallback bind FAILED" >> "$LOG"
fi
