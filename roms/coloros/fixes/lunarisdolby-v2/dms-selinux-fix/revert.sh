#!/usr/bin/env bash
# Revert apply.sh changes from the .bak-2026-11-04 backups.
# Usage: revert.sh <vendor_tree> [config_dir]
set -euo pipefail
TREE="${1:-}"
[ -n "$TREE" ] || { echo "usage: $0 <vendor_tree> [config_dir]" >&2; exit 2; }
TREE="${TREE%/}"
CONFIG="${2:-$(dirname "$TREE")/config}"
STAMP="2026-11-04"
for f in \
    "$TREE/etc/init/dms-hal-2-0.rc" \
    "$TREE/etc/selinux/vendor_file_contexts" \
    "$TREE/etc/selinux/vendor_hwservice_contexts" \
    "$CONFIG/vendor_file_contexts" \
    "$CONFIG/vendor_fs_config"
do
    if [ -e "$f.bak-$STAMP" ]; then
        cp -a "$f.bak-$STAMP" "$f"
        echo "restored $f"
    fi
done
