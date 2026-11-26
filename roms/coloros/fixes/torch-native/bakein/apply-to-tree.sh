#!/usr/bin/env bash
# Bake Starlight Native Torch into a ColorOS 17 build tree (the dev-zip method).
# Usage: apply-to-tree.sh <tree-root> [--drop-precompiled]
#   <tree-root> must contain system_ext/ and vendor/.
set -euo pipefail
HERE="$(cd "$(dirname "$0")" && pwd)"
FIX="$(cd "$HERE/.." && pwd)"
TREE="${1:?usage: apply-to-tree.sh <tree-root> [--drop-precompiled]}"
DROP="${2:-}"

[ -d "$TREE/system_ext" ] || { echo "no system_ext in $TREE"; exit 1; }
[ -d "$TREE/vendor" ] || { echo "no vendor in $TREE"; exit 1; }

# 1) SystemUI.apk (must be signed with the ROM platform key - see README)
install -D -m 0644 "$FIX/files/SystemUI-patched.apk" \
  "$TREE/system_ext/priv-app/SystemUI/SystemUI.apk"

# 2) init property triggers
RC="$TREE/vendor/etc/init/hw/init.target.rc"
if ! grep -q "Starlight Native Torch" "$RC" 2>/dev/null; then
  { echo; echo "# ===== Starlight Native Torch ====="; cat "$FIX/files/init/torch.rc"; } >> "$RC"
fi

# 3) SELinux policy
CIL="$TREE/vendor/etc/selinux/vendor_sepolicy.cil"
if ! grep -q "sysfs_torch" "$CIL" 2>/dev/null; then
  cat "$FIX/files/sepolicy/torch.cil" >> "$CIL"
fi

# 4) property label
PC="$TREE/vendor/etc/selinux/vendor_property_contexts"
if ! grep -q "^vendor\.torch\.set" "$PC" 2>/dev/null; then
  cat "$FIX/files/vendor_property_contexts.add" >> "$PC"
fi

# 5) init only recompiles split policy when the precompiled binary is absent
if [ "$DROP" = "--drop-precompiled" ]; then
  rm -f "$TREE/vendor/etc/selinux/precompiled_sepolicy" \
        "$TREE/vendor/etc/selinux/precompiled_sepolicy."*.sha256
fi
echo "baked. sign/verify SystemUI.apk before packaging."
