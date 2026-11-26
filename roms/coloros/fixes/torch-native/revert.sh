#!/usr/bin/env bash
# Starlight Native Torch - revert everything.
set -uo pipefail
SERIAL="${1:-dd89fda1}"
echo "== uninstalling LSPosed module"
adb -s "$SERIAL" uninstall com.starlight.torchnative || true
cat <<'MSG'

Manual steps:
  1. KernelSU manager -> Modules -> Starlight Native Torch -> remove
     (its uninstall.sh kills the fallback daemon).
  2. If you ran enable-apk-overlay.sh, run disable-apk-overlay.sh first.
  3. Reboot.
Nothing in /system, /vendor or /system_ext was modified.
MSG
