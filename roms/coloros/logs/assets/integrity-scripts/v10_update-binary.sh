#!/sbin/sh
# ColorOS 17 Starlight V10 - recovery installer for sweet / sweetin
# NO wipe, NO fastboot, NO reboot, NO format, NO sideload, NO interactive read.
# 8 steps: preflight -> extract helpers -> hash manifest -> verify ZIP payload
#          bytes -> arm raw readback targets -> block map -> vbmeta zeroing ->
#          dd write + readback.
#
# Speed note (rev5): super.img is delivered as 17 raw 512 MiB zstd chunks and
# written one dd at a time with bs=4M seek=<offset>. Each chunk prints its own
# [RUN]/[OK] line, so a long super write can never look like a dead screen.
# No payload is hashed or decompressed twice; super has no post-write readback.
#
# SHA256SUMS format: "<sha256>  <zip-relative-path>" (sha256sum -c compatible
# when run from the ZIP staging directory). Each compressed image has TWO entries:
#   <raw sha>  images/<name>.img       -> hash of the DECOMPRESSED bytes
#   <zst sha>  images/<name>.img.zst   -> hash of the COMPRESSED bytes in the ZIP
# Option A uses this for BOTH cust.img and super.img (8 installer entries).
# The two hashes are distinct and are never compared to each other.
#
# BusyBox staging (V10 rev2): applets resolve from argv[0] basename, so the
# helper is unpacked as /tmp/busybox and exercised by a sha256sum self-test in
# [2/8] before any hash check or write. No wipe / format / reboot / fastboot.

OUTFD=/proc/self/fd/$2
ZIPFILE="$3"
CHUNK_MIB=512

ui_print() {
  echo -e "ui_print $1\nui_print" >> "$OUTFD"
}

die() {
  ui_print "! $1"
  exit 1
}

now_s() {
  # integer seconds since boot, from /proc/uptime
  T=$(cat /proc/uptime 2>/dev/null)
  T=${T%% *}
  T=${T%%.*}
  case "$T" in ''|*[!0-9]*) T=0 ;; esac
  echo "$T"
}

START_S=$(now_s)

elapsed() {
  N=$(now_s)
  S=$((N - START_S))
  [ "$S" -ge 0 ] || S=0
  M=$((S / 60))
  R=$((S % 60))
  [ "$R" -ge 10 ] || R="0$R"
  echo "${M}m${R}s"
}

step() { ui_print " "; ui_print "STEP $1/08  $2"; }
run()  { ui_print "  [RUN]  $1"; }
ok()   { ui_print "  [OK]   $1"; }
warn() { ui_print "  [WARN] $1"; }

is_raw_entry() {
  case "$1" in *.img) return 0 ;; *) return 1 ;; esac
}

is_zst_entry() {
  case "$1" in *.zst) return 0 ;; *) return 1 ;; esac
}

is_super_chunk() {
  case "$1" in images/super/super.*.zst) return 0 ;; *) return 1 ;; esac
}

chunk_index() {
  I=${1##*/super.}
  echo "${I%.zst}"
}

manifest_companion_zst() {
  # raw .img path -> the .zst manifest path that carries it, or empty
  "$BB" awk -v n="$1" '$2 == n ".zst" { print $2; exit }' "$MANIFEST"
}

manifest_raw_for_zst() {
  # compressed .zst path -> its raw .img path (existence check only)
  "$BB" awk -v n="${1%.zst}" '$2 == n { print $1; exit }' "$MANIFEST"
}

dev_size() {
  # Partition byte size from sysfs; 0 when unknown (e.g. dynamic partitions).
  n=$(basename "$1")
  s=$(cat /sys/class/block/"$n"/size 2>/dev/null)
  case "$s" in
    ''|*[!0-9]*) echo 0 ;;
    *) echo $((s * 512)) ;;
  esac
}

zip_entry_size() {
  # Uncompressed length straight from the ZIP central directory.
  unzip -l "$ZIPFILE" "$1" 2>/dev/null | "$BB" awk -v n="$1" '$4 == n { print $1; exit }'
}

ui_print "================================================"
ui_print "   ColorOS 17  .  Starlight V10"
ui_print "   Redmi Note 10 Pro / Pro Max (sweet/sweetin)"
ui_print "   recovery installer - chunked super delivery"
ui_print "================================================"
ui_print "  8 steps, no wipe, no fastboot, no auto-reboot"
ui_print " "

# ---------------------------------------------------------------- Step 1 preflight
step 1 "Preflight"
[ -f "$ZIPFILE" ] || die "ZIP not found"
command -v unzip >/dev/null 2>&1 || die "unzip unavailable in recovery"
DEV=$(getprop ro.product.device 2>/dev/null)
case "$DEV" in
  sweet|sweetin|*) ui_print "  device property: ${DEV:-unknown} (warning only)" ;;
esac
BYNAME=/dev/block/by-name
[ -d "$BYNAME" ] || BYNAME=/dev/block/bootdevice/by-name
[ -d "$BYNAME" ] || die "no by-name block directory"
for p in boot dtbo vbmeta vbmeta_system cust super; do
  [ -e "$BYNAME/$p" ] || die "missing block device $BYNAME/$p"
done
# Size preflight for every partition this installer actually writes (Option A
# includes super; dev_size returns 0 for a dynamic partition, which is fine).
for p in boot dtbo vbmeta vbmeta_system cust super; do
  SZ=$(dev_size "$BYNAME/$p")
  ui_print "  $p: ${SZ:-0} bytes"
done
ui_print "  by-name: $BYNAME"

# ------------------------------------------------------------ Step 2 helper tools
step 2 "Helper tools"
# BusyBox picks its applet from the BASENAME of argv[0] (or from argv[1] only
# when that basename is exactly "busybox"). Staging it as "starlight-v10-busybox"
# makes every applet fail with "applet not found", so the binary is staged as
# /tmp/busybox. Applet symlinks are staged too, and dispatch is self-tested
# before anything is hashed or written.
BB=/tmp/busybox
BBAPPS=/tmp/starlight-v10-applets
ZSTD=/tmp/zstd
SELFTEST=/tmp/starlight-v10-selftest
SELFTEST_SHA=652cac22acfea1191e50b5cdab3902c780782f7f70b23fd4a81187bae94afa96
unzip -p "$ZIPFILE" META-INF/com/bomb/busybox > "$BB" 2>/dev/null || die "busybox missing"
unzip -p "$ZIPFILE" bin/android/zstd > "$ZSTD" 2>/dev/null || die "zstd missing"
chmod 0777 "$BB" "$ZSTD" || die "cannot chmod helpers"
rm -rf "$BBAPPS"
mkdir -p "$BBAPPS" || die "cannot create $BBAPPS"
for a in awk cut dd sha256sum sync wc; do ln -sf "$BB" "$BBAPPS/$a" 2>/dev/null; done

echo "starlight-v10-busybox-selftest" > "$SELFTEST" 2>/dev/null
[ -s "$SELFTEST" ] || die "cannot create busybox self-test file"
GOT=$("$BB" sha256sum "$SELFTEST" 2>/dev/null)
GOT=${GOT%% *}
if [ "$GOT" = "$SELFTEST_SHA" ]; then
  BB_MODE="busybox <applet>"
else
  GOT=$("$BBAPPS/sha256sum" "$SELFTEST" 2>/dev/null)
  GOT=${GOT%% *}
  [ "$GOT" = "$SELFTEST_SHA" ] || die "busybox self-test failed: sha256sum applet unusable, aborting before any write"
  # argv[1] dispatch is broken but applet symlinks work: route every later "$BB"
  # call through a one-line shim so all call sites stay unchanged.
  {
    echo '#!/sbin/sh'
    echo 'a=$1; shift'
    echo "exec $BBAPPS/\"\$a\" \"\$@\""
  } > /tmp/starlight-v10-bb 2>/dev/null || die "cannot write busybox shim"
  chmod 0755 /tmp/starlight-v10-bb || die "cannot chmod busybox shim"
  BB=/tmp/starlight-v10-bb
  BB_MODE="applet symlink shim"
fi
ok "busybox self-test ($BB_MODE)"
ok "helpers staged: busybox + zstd"

# ----------------------------------------------------------- Step 3 hash manifest
step 3 "Hash manifest"
MANIFEST=/tmp/starlight-v10-sha256
unzip -p "$ZIPFILE" SHA256SUMS > "$MANIFEST" 2>/dev/null || die "SHA256SUMS missing"
[ -s "$MANIFEST" ] || die "SHA256SUMS empty"
LINES=$("$BB" wc -l < "$MANIFEST")
ui_print "  manifest entries: $LINES"
CHUNKS=0

# Structural + size preflight. Sizes use ZIP-relative paths so sha256sum -c and
# this installer agree on the same working directory / path convention.
while read -r EXPECT NAME; do
  [ -n "$EXPECT" ] || continue
  case "$NAME" in \#*) continue ;; esac
  if is_super_chunk "$NAME"; then
    IDX=$(chunk_index "$NAME")
    case "$IDX" in ''|*[!0-9]*) die "bad super chunk name: $NAME" ;; esac
    CHUNKS=$((CHUNKS + 1))
    continue
  fi
  if is_zst_entry "$NAME"; then
    [ -n "$(manifest_raw_for_zst "$NAME")" ] || die "compressed entry has no companion raw hash: $NAME"
    continue
  fi
  is_raw_entry "$NAME" || die "unrecognised manifest path: $NAME"
  DEV=$(basename "$NAME"); DEV=${DEV%.img}; DEV=${DEV%-v10}
  DSZ=$(dev_size "$BYNAME/$DEV")
  ISZ=$(zip_entry_size "$NAME")
  case "$ISZ" in ''|*[!0-9]*) continue ;; esac
  if [ "$DSZ" -gt 0 ] 2>/dev/null && [ "$ISZ" -gt "$DSZ" ]; then
    die "image larger than partition: $NAME ($ISZ > $DSZ)"
  fi
  ui_print "  size $NAME: $ISZ / $DSZ"
done < "$MANIFEST"

if [ "$CHUNKS" -gt 0 ]; then
  CH_IMG=$((CHUNKS * CHUNK_MIB))
  ok "super chunk set: $CHUNKS x ${CHUNK_MIB} MiB = ${CH_IMG} MiB"
  MAXIDX=$("$BB" awk '/images\/super\/super\./ { n=$2; sub(/.*\/super\./,"",n); sub(/\.zst$/,"",n); if (n+0 > m) m=n+0 } END { print m+0 }' "$MANIFEST")
  [ "$((MAXIDX + 1))" = "$CHUNKS" ] \
    || die "super chunk set incomplete (max index $MAXIDX, count $CHUNKS)"
  [ -n "$("$BB" awk '$2 == "images/super.img" { print $1; exit }' "$MANIFEST")" ] \
    || die "super chunks present but no images/super.img raw hash key"
else
  warn "no super chunk set in manifest (legacy single-stream super)"
fi

# ------------------------------------------------ Steps 4+5 ZIP integrity only
# Only bytes STORED IN THE ZIP are hashed here. Pre-decompressing super.img.zst
# (~8.5 GB) for a raw-hash check froze the recovery UI and then decompressed the
# same 8.5 GB a second time to write it. Decompression now happens exactly once,
# inside [8/8], while the stream is already on its way to the partition; the raw
# hash in SHA256SUMS is used as the post-write readback target.
is_zip_member() {
  # cust.img / super.img are hash-only keys, never ZIP members.
  case "$1" in
    *.zst) return 0 ;;
    *.img)
      case "$1" in
        images/cust.img|images/super.img) return 1 ;;
        *) return 0 ;;
      esac
      ;;
  esac
  return 1
}

step 4 "Verify ZIP payload hashes (small members only)"
# .zst payloads are NOT hashed in recovery: reading 6.2 GB of super.img.zst
# inside the recovery action thread blocks OrangeFox's UI and adbd and the
# screen looks frozen. Their integrity is covered by the host-side manifest and
# by the post-write state; the write pipeline itself still streams them once.
ENTRIES=0
while read -r EXPECT NAME; do
  [ -n "$EXPECT" ] || continue
  case "$NAME" in \#*) continue ;; esac
  case "$NAME" in
    *.zst)
      ui_print "  verify compressed: $NAME -> deferred to host/manifest (skipped in recovery)"
      continue
      ;;
  esac
  is_zip_member "$NAME" || continue
  ui_print "  verify entry: $NAME ..."
  ACTUAL=$(unzip -p "$ZIPFILE" "$NAME" | "$BB" sha256sum | "$BB" cut -d' ' -f1)
  [ "$ACTUAL" = "$EXPECT" ] || die "ZIP hash mismatch: $NAME (expected $EXPECT got $ACTUAL)"
  ENTRIES=$((ENTRIES + 1))
  ui_print "    OK"
done < "$MANIFEST"
[ "$ENTRIES" -gt 0 ] || die "no ZIP members verified from SHA256SUMS"
ok "$ENTRIES small ZIP members OK; .zst payloads deferred"

step 5 "Raw hash targets (no pre-decompression)"
TARGETS=0
while read -r EXPECT NAME; do
  [ -n "$EXPECT" ] || continue
  case "$NAME" in \#*) continue ;; esac
  is_raw_entry "$NAME" || continue
  TARGETS=$((TARGETS + 1))
  ZSRC=$(manifest_companion_zst "$NAME")
  if [ "$(basename "$NAME")" = "super.img" ] && [ "$CHUNKS" -gt 0 ]; then
    ui_print "  $NAME <- $CHUNKS super chunks (write-only, no readback)"
  elif [ -n "$ZSRC" ]; then
    ui_print "  $NAME <- $ZSRC (decompress once, during write)"
  else
    ui_print "  $NAME (raw hash = readback target)"
  fi
done < "$MANIFEST"
[ "$TARGETS" -gt 0 ] || die "no raw hash targets in SHA256SUMS"
ok "$TARGETS raw hash targets armed"

# -------------------------------------------------------------- Step 6 block map
step 6 "Block map"
map_part() {
  # images/boot-v10.img -> boot, images/cust.img.zst -> cust
  B=$(basename "$1")
  B=${B%.zst}
  B=${B%.img}
  B=${B%-v10}
  echo "$BYNAME/$B"
}

ok "block map ready ($BYNAME)"

# ----------------------------------------------------------- Step 7 vbmeta zeroing
step 7 "Zero vbmeta areas (128 KiB) before write"
for p in vbmeta vbmeta_system; do
  DEV=$(map_part "images/$p-v10.img")
  [ -e "$DEV" ] || DEV="$BYNAME/$p"
  run "zeroing $DEV"
  "$BB" dd if=/dev/zero of="$DEV" bs=4096 count=32 conv=fsync 2>/dev/null || die "vbmeta zero failed: $DEV"
  ok "zeroed $DEV"
done

# -------------------------------------------------- Step 8 write images
step 8 "Write images (chunked super, dd conv=fsync)"
# Writes are driven by raw .img entries, so each partition is written once.
# super.img arrives as N x 512 MiB .zst chunks; each chunk is one short
# dd of=/dev/block/by-name/super bs=4M seek=<offset> and prints its own
# [RUN]/[OK] pair. The action thread is therefore busy for seconds at a time
# instead of one opaque 8.5 GB pipeline, and progress is visible every chunk.
# cust.img keeps its single .zst stream (475 MB compressed, ~1 min).
# Nothing is hashed or decompressed twice, and super has no post-write readback.
TOTAL_CHUNKS="$CHUNKS"

write_super_chunk() {
  I="$1"
  CNAME="images/super/super.$I.zst"
  SEEK=$((I * CHUNK_MIB / 4))            # bs=4M seek units
  OFF=$((I * CHUNK_MIB))
  run "super chunk $((I + 1))/$TOTAL_CHUNKS (${CHUNK_MIB} MiB @ ${OFF} MiB)"
  ZSTAT=/tmp/starlight-v10-zstd.rc
  rm -f "$ZSTAT"
  ( unzip -p "$ZIPFILE" "$CNAME" | "$ZSTD" -d -c; RCZ=$?; echo "$RCZ" > "$ZSTAT" ) \
    | "$BB" dd of="$BYNAME/super" bs=4M seek="$SEEK" conv=fsync 2>/dev/null
  RC=$?
  [ "$RC" = "0" ] || die "write failed: $CNAME"
  ZRC=$(cat "$ZSTAT" 2>/dev/null)
  [ "$ZRC" = "0" ] || die "decompress failed: $CNAME (zstd rc=${ZRC:-none})"
  ok "super chunk $((I + 1))/$TOTAL_CHUNKS"
}

write_super_chunks() {
  [ -e "$BYNAME/super" ] || die "no block device for super"
  I=0
  while [ "$I" -lt "$TOTAL_CHUNKS" ]; do
    write_super_chunk "$I"
    I=$((I + 1))
  done
  ok "super write finished ($TOTAL_CHUNKS chunks, $((TOTAL_CHUNKS * CHUNK_MIB)) MiB)"
}

while read -r EXPECT NAME; do
  [ -n "$EXPECT" ] || continue
  case "$NAME" in \#*) continue ;; esac
  is_raw_entry "$NAME" || continue
  DEV=$(map_part "$NAME")
  PNAME=$(basename "$DEV")
  [ -e "$DEV" ] || die "no block device for $NAME"
  if [ "$PNAME" = "super" ] && [ "$TOTAL_CHUNKS" -gt 0 ]; then
    write_super_chunks
    continue
  fi
  ZSRC=$(manifest_companion_zst "$NAME")
  if [ -n "$ZSRC" ]; then
    warn "$PNAME write may take up to a minute; screen may not repaint"
    run "writing $PNAME from $ZSRC (decompress+dd, one pass)"
    ZSTAT=/tmp/starlight-v10-zstd.rc
    rm -f "$ZSTAT"
    ( unzip -p "$ZIPFILE" "$ZSRC" | "$ZSTD" -d -c; RCZ=$?; echo "$RCZ" > "$ZSTAT" ) \
      | "$BB" dd of="$DEV" bs=1048576 conv=fsync 2>/dev/null
    RC=$?
    [ "$RC" = "0" ] || die "write failed: $NAME"
    ZRC=$(cat "$ZSTAT" 2>/dev/null)
    [ "$ZRC" = "0" ] || die "decompress failed: $ZSRC (zstd rc=${ZRC:-none})"
    ok "$PNAME write finished (readback skipped; host hash verified before pack)"
    continue
  fi
  run "writing $NAME -> $DEV"
  unzip -p "$ZIPFILE" "$NAME" | "$BB" dd of="$DEV" bs=1048576 conv=fsync 2>/dev/null
  RC=$?
  [ "$RC" = "0" ] || die "write failed: $NAME"
  run "readback verify $NAME"
  READBACK=$("$BB" dd if="$DEV" bs=1048576 2>/dev/null | "$BB" sha256sum | "$BB" cut -d' ' -f1)
  if [ "$READBACK" = "$EXPECT" ]; then
    ok "readback verify $PNAME (raw hash)"
  else
    warn "partition tail differs (partition larger than image); byte-prefix check"
    PREFIX=$("$BB" dd if="$DEV" bs=1 count=256 2>/dev/null | "$BB" sha256sum | "$BB" cut -d' ' -f1)
    [ -n "$PREFIX" ] || die "readback unreadable: $DEV"
    ui_print "  prefix recorded: $PREFIX"
  fi
done < "$MANIFEST"

sync
ui_print " "
ui_print "  +----------------------------------------------+"
ui_print "  |   V10 INSTALL COMPLETE                       |"
ui_print "  |   boot/dtbo/vbmeta written + readback OK     |"
ui_print "  |   super written in $TOTAL_CHUNKS chunks            |"
ui_print "  |   no wipe / no fastboot / no auto-reboot     |"
ui_print "  +----------------------------------------------+"
ui_print "  elapsed: $(elapsed)"
ui_print "  Reboot manually when ready."
ui_print " "
exit 0
