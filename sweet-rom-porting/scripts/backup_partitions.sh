#!/system/bin/sh
# backup_partitions.sh - read-only backup of the partitions that cannot be re-downloaded (IMEI, calibration, bootloader state)
# and of the boot chain you are about to replace.   RUN AS ROOT in OrangeFox terminal, Termux+su, or adb shell (root).
#
#   sh backup_partitions.sh /sdcard/sweet-backup            # critical set (small, ~ a few hundred MB)
#   sh backup_partitions.sh /sdcard/sweet-backup --super    # + super (9.1 GB!)  needs ~10 GB free
#
# It only READS block devices (dd if=<partition>) and refuses to overwrite existing files. Nothing is written to the phone's partitions.
OUT="${1:-/sdcard/sweet-backup}"
WITH_SUPER=0
[ "${2:-}" = "--super" ] && WITH_SUPER=1
BY=""
for c in /dev/block/bootdevice/by-name /dev/block/by-name; do [ -d "$c" ] && BY="$c" && break; done
[ -z "$BY" ] && { echo "no by-name directory found (are you root? in recovery/Android?)"; exit 1; }
mkdir -p "$OUT" || exit 1
echo "[*] by-name dir: $BY   output: $OUT"
# IMEI/calibration/bootloader-state first, then the boot chain, then optional super
LIST="persist modemst1 modemst2 fsg fsc devinfo misc vbmeta vbmeta_system dtbo boot recovery cust"
[ "$WITH_SUPER" = "1" ] && LIST="$LIST super"
for p in $LIST; do
  if [ ! -e "$BY/$p" ]; then echo "  skip $p (not present)"; continue; fi
  f="$OUT/$p.img"
  if [ -e "$f" ]; then echo "  keep $p (already backed up: $f)"; continue; fi
  echo "  dump $p -> $f"
  dd if="$BY/$p" of="$f" bs=4M 2>/dev/null || { echo "  FAILED $p"; rm -f "$f"; }
done
if command -v sha256sum >/dev/null 2>&1; then
  ( cd "$OUT" && sha256sum *.img > SHA256SUMS.txt && echo "[*] wrote $OUT/SHA256SUMS.txt" )
fi
echo "[*] done. COPY $OUT OFF THE PHONE (PC / cloud). A backup that lives only on the phone dies with the phone."
echo "    persist/modemst*/fsg hold IMEI + sensor/camera calibration: never share them publicly (they contain device identifiers)."
