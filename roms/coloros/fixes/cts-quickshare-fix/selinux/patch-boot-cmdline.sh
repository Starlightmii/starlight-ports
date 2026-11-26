#!/usr/bin/env bash
# Switch the boot image cmdline from SELinux permissive to enforcing.
#
# The device cmdline contains: androidboot.selinux=permissive
# CTS SELinuxHostTest#testGlobalEnforcing requires /sys/fs/selinux/enforce=1.
# "permissive" (10 bytes) is replaced with "enforcing " (9 + pad space), so the
# boot header cmdline field keeps its length and the following parameters are
# preserved.
#
# WARNING: editing boot.img invalidates its AVB hash/footer. Re-sign with the
# ROM key and update vbmeta, or keep the bootloader unlocked with verification
# disabled. This project never flashes; the patched image is only staged.
#
# Usage: patch-boot-cmdline.sh --boot <boot.img> [--out DIR] --yes
set -euo pipefail

BOOT=""; OUT=""; YES=0
usage() { sed -n '2,18p' "$0"; exit 2; }
while [ $# -gt 0 ]; do
  case "$1" in
    --boot) BOOT=${2:-}; shift 2 ;;
    --out) OUT=${2:-}; shift 2 ;;
    --yes) YES=1; shift ;;
    -h|--help) usage ;;
    *) echo "unknown arg: $1" >&2; usage ;;
  esac
done
[ -f "$BOOT" ] || { echo "missing --boot image" >&2; usage; }
[ "$YES" = 1 ] || { echo "refusing without --yes (read the AVB warning)" >&2; exit 1; }
OUT=${OUT:-./boot-patched}; mkdir -p "$OUT"

NEW="$OUT/$(basename "$BOOT" .img)-enforcing.img"
python3 - "$BOOT" "$NEW" <<'PY'
import sys
src, dst = sys.argv[1], sys.argv[2]
data = open(src, "rb").read()
old = b"androidboot.selinux=permissive"
new = b"androidboot.selinux=enforcing "   # same 30 bytes, space padded
n = data.count(old)
if n != 1:
    sys.exit(f"refusing: token found {n} times (expected exactly 1)")
open(dst, "wb").write(data.replace(old, new))
print(f"patched {src} -> {dst}")
PY

echo "[verify]"
grep -a -o 'androidboot\.selinux=[a-z]*' "$NEW" | head -3
echo "[avb] boot image changed: re-sign and update vbmeta, or verification will fail"
sha256sum "$BOOT" "$NEW"
