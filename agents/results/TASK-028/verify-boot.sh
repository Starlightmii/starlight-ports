#!/bin/bash
# TASK-028 boot rebuild verification. Usage: verify-boot.sh <orig_boot> <new_boot> <workdir>
# Deterministic output (no timestamps) so two passes can be diffed byte-for-byte.
set -u
ORIG="$1"; NEW="$2"; W="$3"
rm -rf "$W"; mkdir -p "$W"
fail=0
chk() { if [ "$1" = 0 ]; then echo "PASS: $2"; else echo "FAIL: $2"; fail=1; fi; }

echo "== boot images =="
sha256sum "$ORIG" "$NEW"
unpack_bootimg --boot_img "$ORIG" --out "$W/orig" --format mkbootimg > "$W/tags_orig.txt" 2>/dev/null
unpack_bootimg --boot_img "$NEW"  --out "$W/new"  --format mkbootimg > "$W/tags_new.txt"  2>/dev/null

echo "== kernel =="
( cd "$W" && sha256sum orig/kernel new/kernel )
cmp -s "$W/orig/kernel" "$W/new/kernel"; chk $? "kernel byte-identical"

echo "== dtb =="
( cd "$W" && sha256sum orig/dtb new/dtb )
cmp -s "$W/orig/dtb" "$W/new/dtb"; chk $? "dtb byte-identical"
[ "$(xxd -p -l 4 "$W/new/dtb")" = "d00dfeed" ]; chk $? "dtb FDT magic 0xd00dfeed"

echo "== header args =="
sed "s#$W/orig/#X/#g" "$W/tags_orig.txt" > "$W/a.txt"
sed "s#$W/new/#X/#g"  "$W/tags_new.txt"  > "$W/b.txt"
diff -u "$W/a.txt" "$W/b.txt"; chk $? "header args identical"

echo "== ramdisk metadata =="
mkdir -p "$W/rd_orig" "$W/rd_new"
( cd "$W/rd_orig" && cpio -idm --no-absolute-filenames < "$W/orig/ramdisk" 2>/dev/null )
( cd "$W/rd_new"  && cpio -idm --no-absolute-filenames < "$W/new/ramdisk"  2>/dev/null )
echo "orig entries: $(find "$W/rd_orig" -mindepth 1 | wc -l)  new entries: $(find "$W/rd_new" -mindepth 1 | wc -l)"
diff -r "$W/rd_orig" "$W/rd_new" | grep -v '^diff -r' | head -40

for f in fstab.default fstab.emmc; do
  echo "== $f =="
  echo "orig: $(wc -l < "$W/rd_orig/$f") lines, $(grep -vcE '^\s*(#|$)' "$W/rd_orig/$f") entries, $(grep -c '^my_' "$W/rd_orig/$f") my_*"
  echo "new : $(wc -l < "$W/rd_new/$f") lines, $(grep -vcE '^\s*(#|$)' "$W/rd_new/$f") entries, $(grep -c '^my_' "$W/rd_new/$f") my_*"
  echo "-- added lines (orig -> new):"
  diff "$W/rd_orig/$f" "$W/rd_new/$f" | grep '^>'
  # exactly 16 my_* lines, 2 per partition, 8 distinct names
  [ "$(grep -c '^my_' "$W/rd_new/$f")" = 16 ]; chk $? "$f has 16 my_* lines"
  [ "$(grep '^my_' "$W/rd_new/$f" | awk '{print $1}' | sort -u | wc -l)" = 8 ]; chk $? "$f has 8 distinct my_* partitions"
  [ "$(grep '^my_' "$W/rd_new/$f" | awk '{print $3}' | sort -u | tr '\n' ' ')" = "erofs ext4 " ]; chk $? "$f my_* fs types = ext4+erofs"
  # no duplicate (source,mountpoint,fstype) triples (same-mnt ext4+erofs pairs are intentional)
  d=$(grep -vE '^\s*(#|$)' "$W/rd_new/$f" | awk '{print $1, $2, $3}' | sort | uniq -d)
  [ -z "$d" ]; chk $? "$f no duplicate (source,mountpoint,type) triples"
  # original entries all still present
  missing=$(comm -23 <(grep -vE '^\s*(#|$)' "$W/rd_orig/$f" | sort) <(grep -vE '^\s*(#|$)' "$W/rd_new/$f" | sort))
  [ -z "$missing" ]; chk $? "$f retains all original entries"
done

echo "== result =="
[ $fail = 0 ] && echo "ALL CHECKS PASSED" || echo "SOME CHECKS FAILED"
exit $fail
