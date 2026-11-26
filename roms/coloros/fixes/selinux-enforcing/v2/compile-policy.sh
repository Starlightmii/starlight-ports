#!/bin/bash
set -euo pipefail

usage() {
  cat <<'EOF'
Usage: compile-policy.sh [V9_TREE] [OUTPUT_POLICY]

Compile the V9 split SELinux policy with the Starlight candidate rules.
Defaults: V9_TREE=/mnt/v9build/v9  OUTPUT_POLICY=/tmp/opencode/precompiled_sepolicy

The input CILs must come from an extracted V9 tree:
  system/system/etc/selinux/plat_sepolicy.cil
  system_ext/etc/selinux/system_ext_sepolicy.cil
  product/etc/selinux/product_sepolicy.cil
  vendor/etc/selinux/vendor_sepolicy.cil
  vendor/etc/selinux/plat_pub_versioned.cil

This uses -N (skip neverallow checks) because the port adds vendor rules that
the strict AOSP build would reject. The output is a candidate policy; it is not
boot-tested. Neverallow is build-time only; the kernel does not enforce it.
EOF
}

if [ "${1:-}" = "-h" ] || [ "${1:-}" = "--help" ]; then
  usage
  exit 0
fi

TREE=${1:-/mnt/v9build/v9}
OUT=${2:-/tmp/opencode/precompiled_sepolicy}
FIXDIR=$(cd "$(dirname "$0")" && pwd)

command -v secilc >/dev/null || { echo "secilc not found" >&2; exit 1; }

PLAT="$TREE/system/system/etc/selinux/plat_sepolicy.cil"
SYSEXT="$TREE/system_ext/etc/selinux/system_ext_sepolicy.cil"
PRODUCT="$TREE/product/etc/selinux/product_sepolicy.cil"
VENDOR="$TREE/vendor/etc/selinux/vendor_sepolicy.cil"
VERSIONED="$TREE/vendor/etc/selinux/plat_pub_versioned.cil"

for f in "$PLAT" "$SYSEXT" "$PRODUCT" "$VENDOR" "$VERSIONED" \
         "$FIXDIR/earlyboot_rules.cil" "$FIXDIR/avc_denials.cil" \
         "$FIXDIR/port_runtime_rules.cil"; do
  [ -f "$f" ] || { echo "missing input: $f" >&2; exit 1; }
done

mkdir -p "$(dirname "$OUT")"
secilc -m -M true -G -N -c 35 -f /dev/null -o "$OUT" \
  "$PLAT" "$SYSEXT" "$PRODUCT" "$VENDOR" "$VERSIONED" \
  "$FIXDIR/earlyboot_rules.cil" "$FIXDIR/avc_denials.cil" \
  "$FIXDIR/port_runtime_rules.cil"

echo "wrote $OUT"
ls -lh "$OUT"
sha256sum "$OUT"
