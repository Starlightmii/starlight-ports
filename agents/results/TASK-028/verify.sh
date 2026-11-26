#!/bin/sh
# TASK-028 verification — run twice, outputs must match (except nothing time-based).
set -u
REPO="/home/starlight/Projects/Starlight Ports"
DEV=dd89fda1
IMG=/tmp/opencode/task028/boot_current.img
OUT="${1:-/tmp/opencode/task028/passA.txt}"

: > "$OUT"

echo "== A. RAMDISK FSTAB (boot_current.img) ==" >> "$OUT"
python3 - "$IMG" >> "$OUT" <<'PY'
import sys
sys.path.insert(0, '/home/starlight/Projects/Starlight Ports/sweet-rom-porting/scripts')
from bootimg_info import parse, decompress, cpio_list
b = open(sys.argv[1], 'rb').read()
h = parse(b)
rd = b[h['ramdisk_off']:h['ramdisk_off'] + h['ramdisk_size']]
fs = cpio_list(decompress(rd))
lines = fs['fstab.default'][1].decode().splitlines()
rows = [l.split() for l in lines if l.strip() and not l.lstrip().startswith('#')]
print("fstab_default_entries=%d" % len(rows))
logical = [r for r in rows if 'logical' in r[4]]
print("logical_entries=%d" % len(logical))
for r in logical:
    print("  src=%-12s mnt=%-14s type=%-5s flags=%s" % (r[0], r[1], r[2], r[4]))
planned = ["system", "system_ext", "product", "vendor", "odm",
           "my_product", "my_stock", "my_region", "my_manifest",
           "my_engineering", "my_carrier", "my_bigball", "my_heytap"]
have = set(r[0] for r in logical)
print("planned=13 present=%d missing=%d" % (len(have & set(planned)), len(set(planned) - have)))
print("missing=" + ",".join(p for p in planned if p not in have))
PY

echo "== B. SAR LAYOUT ==" >> "$OUT"
adb -s "$DEV" shell '
t=/data/DNA/DNA_V2_FINAL/system
[ -d $t/system ] && echo "system_subdir=OK" || echo "system_subdir=FAIL"
[ -L $t/init ] && echo "init_symlink=OK -> $(readlink $t/init)" || echo "init_symlink=FAIL"
[ -f $t/system/bin/init ] && echo "system_bin_init=OK" || echo "system_bin_init=FAIL"
printf "system_bin_init_magic="; head -c 4 $t/system/bin/init | od -An -tx1 | tr -d " \n"; echo
for p in my_product my_stock my_region my_manifest my_engineering my_carrier my_bigball my_heytap; do
  [ -d $t/$p ] && echo "mountpoint_$p=OK" || echo "mountpoint_$p=FAIL"
done
' >> "$OUT"

echo "== C. EROFS PATH ==" >> "$OUT"
adb -s "$DEV" shell '
echo "mkfs=$(mkfs.erofs --version | head -1)"
echo "fsck=$(fsck.erofs --version | head -1)"
echo "dump=$(dump.erofs --version | head -1)"
grep -qw erofs /proc/filesystems && echo "kernel_erofs=OK" || echo "kernel_erofs=FAIL"
fsck.erofs /data/media/0/DNA/DNA_DNA_PORT_ROM/my_carrier.img >/dev/null 2>&1; echo "fsck_donor_my_carrier_rc=$?"
mkdir -p /data/local/tmp/t28
mkfs.erofs -zlz4 -T 1230768000 -U 00000000-0000-0000-0000-000000000000 \
  --mount-point=/my_manifest \
  --fs-config-file=/data/DNA/DNA_V2_FINAL/config/my_manifest_fs_config \
  --file-contexts=/data/DNA/DNA_V2_FINAL/config/my_manifest_file_contexts \
  /data/local/tmp/t28/dv.img /data/DNA/DNA_V2_FINAL/my_manifest >/dev/null 2>&1
echo "mkfs_pack_rc=$?"
fsck.erofs /data/local/tmp/t28/dv.img >/dev/null 2>&1; echo "fsck_pack_rc=$?"
sha256sum /data/local/tmp/t28/dv.img | cut -d" " -f1 | sed "s/^/pack_sha256=/"
dump.erofs -s /data/local/tmp/t28/dv.img | grep -E "Filesystem blocks:|Filesystem inode count:" | sed "s/^ *//"
' >> "$OUT"

echo "== D. PHYSICAL FSTAB SOURCES ==" >> "$OUT"
adb -s "$DEV" shell '
for p in cache metadata userdata modem dsp persist bluetooth misc; do
  if [ -e /dev/block/bootdevice/by-name/$p ]; then echo "by_name_$p=OK"; else echo "by_name_$p=MISSING"; fi
done
' >> "$OUT"

echo "DONE" >> "$OUT"
cat "$OUT"
