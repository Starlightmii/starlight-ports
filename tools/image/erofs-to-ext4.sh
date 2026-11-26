#!/usr/bin/env bash
# erofs-to-ext4.sh - convert an Android EROFS image into an ext4 image.
#
# Mounts the source read-only with erofsfuse (no root required) and lets
# mke2fs -d copy the tree, including uid/gid, mode and extended attributes
# (security.selinux, security.capability). This preserves labels that a plain
# filesystem extraction would lose.
#
# Requires: erofsfuse, fusermount3, mke2fs (e2fsprogs), dump.erofs, e2fsck
# Usage: tools/image/erofs-to-ext4.sh <in.erofs> <out.img> [size]
set -euo pipefail

usage() {
  echo "usage: $0 <in.erofs> <out.img> [size]" >&2
  echo "  size accepts mke2fs suffixes (e.g. 2G); default is source size + 15%." >&2
  exit "${1:-1}"
}

[[ "${1:-}" == "--help" || "${1:-}" == "-h" ]] && usage 0
[[ $# -ge 2 && $# -le 3 ]] || usage
IN="$1"
OUT="$2"
SIZE="${3:-}"

for tool in erofsfuse fusermount3 mke2fs e2fsck dump.erofs; do
  command -v "$tool" >/dev/null || { echo "missing tool: $tool" >&2; exit 1; }
done
[[ -f "$IN" ]] || { echo "not a file: $IN" >&2; exit 1; }
[[ -e "$OUT" ]] && { echo "refusing to overwrite: $OUT" >&2; exit 1; }

MNT="$(mktemp -d /tmp/erofs2ext4.XXXXXX)"
cleanup() {
  fusermount3 -u "$MNT" 2>/dev/null || fusermount -u "$MNT" 2>/dev/null || true
  rmdir "$MNT" 2>/dev/null || true
}
trap cleanup EXIT

erofsfuse "$IN" "$MNT" >/dev/null

if [[ -z "$SIZE" ]]; then
  BYTES="$(dump.erofs -S "$IN" 2>/dev/null \
    | awk -F: '/total original file size/ {gsub(/[^0-9]/, "", $2); print $2}')"
  [[ -n "$BYTES" && "$BYTES" -gt 0 ]] || {
    echo "cannot determine source size; pass size explicitly" >&2
    exit 1
  }
  # 15% headroom plus 32 MiB for ext4 metadata/lost+found.
  SIZE=$(( BYTES + BYTES / 100 * 15 + 32 * 1024 * 1024 ))
fi

LABEL="$(basename "$IN" .img)"
mke2fs -q -t ext4 -b 4096 -I 256 \
  -O ^has_journal,^metadata_csum_seed,^orphan_file \
  -L "$LABEL" -F -d "$MNT" "$OUT" "$SIZE"

e2fsck -fn "$OUT" >/dev/null
echo "built $OUT ($(stat -c %s "$OUT") bytes, ext4, label $LABEL)"
