#!/usr/bin/env bash
# Apply the Dolby DMS SELinux start fix to a vendor tree.
#
# Root cause: the HAL binary carries u:object_r:hal_dms_default_exec:s0, a type
# that does not exist in the running vendor policy. init therefore cannot
# derive/create the service context and refuses to start dms-hal-2-0.
#
# This script pins the service to the existing audio HAL domain and relabels
# the binary to the matching existing exec type. No policy recompilation.
#
# Usage: apply.sh <vendor_tree> [config_dir]
#   vendor_tree : path to .../vendor (contains bin/, etc/, ...)
#   config_dir  : path to .../config (default: sibling of vendor_tree)
#
# Idempotent. Backups are <file>.bak-2026-11-04.
set -euo pipefail

TREE="${1:-}"
if [ -z "$TREE" ]; then
    echo "usage: $0 <vendor_tree> [config_dir]" >&2
    exit 2
fi
TREE="${TREE%/}"
CONFIG="${2:-$(dirname "$TREE")/config}"
STAMP="2026-11-04"
DOMAIN="u:r:hal_audio_default:s0"
EXECTYPE="u:object_r:hal_audio_default_exec:s0"
BINPATH="/vendor/bin/hw/vendor.dolby.hardware.dms@2.0-service"
IFACE="vendor.dolby.hardware.dms@2.0::IDms"

RC="$TREE/etc/init/dms-hal-2-0.rc"
FC_TREE="$TREE/etc/selinux/vendor_file_contexts"
FC_CONFIG="$CONFIG/vendor_file_contexts"
FS_CONFIG="$CONFIG/vendor_fs_config"
HWC="$TREE/etc/selinux/vendor_hwservice_contexts"

backup() {
    local f="$1"
    [ -e "$f" ] || return 0
    [ -e "$f.bak-$STAMP" ] || cp -a "$f" "$f.bak-$STAMP"
}

[ -f "$RC" ] || { echo "ERROR: missing $RC" >&2; exit 1; }

# --- 1. rc: add the seclabel inside the dms-hal-2-0 service block -----------
if grep -q "seclabel $DOMAIN" "$RC"; then
    echo "rc: seclabel already present"
else
    backup "$RC"
    tmp="$(mktemp)"
    awk -v line="    seclabel $DOMAIN" '
        { print }
        /^[[:space:]]*service[[:space:]]+dms-hal-2-0[[:space:]]/ { svc = 1 }
        svc && !done && /^[[:space:]]*group[[:space:]]/ { print line; done = 1 }
        svc && !done && /^[[:space:]]*interface[[:space:]]/ { print line; done = 1 }
        svc && !done && /^[[:space:]]*$/ { print line; done = 1 }
    ' "$RC" > "$tmp"
    if ! grep -q "seclabel $DOMAIN" "$tmp"; then
        echo "ERROR: could not insert seclabel into $RC" >&2
        rm -f "$tmp"
        exit 1
    fi
    cat "$tmp" > "$RC"
    rm -f "$tmp"
    echo "rc: inserted seclabel $DOMAIN"
fi

# --- 2. file_contexts (shipped + build config) ------------------------------
patch_fc() {
    local f="$1"
    [ -f "$f" ] || { echo "fc: skip missing $f"; return 0; }
    backup "$f"
    local tmp
    tmp="$(mktemp)"
    # Drop any previous dms mapping (e.g. the undefined hal_dms_default_exec).
    grep -v -F "$BINPATH " "$f" > "$tmp" || true
    printf '%s %s\n' "$BINPATH" "$EXECTYPE" >> "$tmp"
    cat "$tmp" > "$f"
    rm -f "$tmp"
    echo "fc: $f -> $EXECTYPE"
}
patch_fc "$FC_TREE"
patch_fc "$FC_CONFIG"

# --- 3. hwservice_contexts: map IDms to a type the audio HAL may register ---
if [ -f "$HWC" ]; then
    backup "$HWC"
    tmp="$(mktemp)"
    grep -v -F "$IFACE " "$HWC" > "$tmp" || true
    printf '%s %s\n' "$IFACE" "u:object_r:hal_audio_hwservice:s0" >> "$tmp"
    cat "$tmp" > "$HWC"
    rm -f "$tmp"
    echo "hwservice: $HWC -> hal_audio_hwservice"
else
    echo "hwservice: skip missing $HWC"
fi

# --- 4. fs_config: the rc must exist in the image with mode 0644 ------------
if [ -f "$FS_CONFIG" ]; then
    if grep -q -F "vendor/etc/init/dms-hal-2-0.rc " "$FS_CONFIG"; then
        echo "fs_config: entry already present"
    else
        backup "$FS_CONFIG"
        printf '%s\n' "vendor/etc/init/dms-hal-2-0.rc 0 0 0644" >> "$FS_CONFIG"
        echo "fs_config: appended rc entry"
    fi
else
    echo "fs_config: skip missing $FS_CONFIG"
fi

chmod 0644 "$RC" 2>/dev/null || true

echo
echo "Done. Verify:"
echo "  grep -n 'seclabel' '$RC'"
echo "  grep -n 'vendor.dolby.hardware.dms' '$FC_TREE' '$FC_CONFIG'"
echo "  grep -n 'vendor.dolby.hardware.dms@2.0::IDms' '$HWC'"
echo "Then repack vendor.img with config/vendor_fs_config + config/vendor_file_contexts."
