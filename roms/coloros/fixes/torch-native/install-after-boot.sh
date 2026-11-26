#!/usr/bin/env bash
# Starlight Native Torch - install the UI hook (safe) and stage the KSU module.
# Does NOT reboot, does NOT touch /system.
set -euo pipefail
HERE="$(cd "$(dirname "$0")" && pwd)"
SERIAL="${1:-dd89fda1}"
APK="$HERE/hook/StarlightNativeTorch-v1.0.apk"
ZIP="$HERE/build/native-torch-ksu-v1.0.zip"

[ -f "$APK" ] || { echo "missing $APK"; exit 1; }
[ -f "$ZIP" ] || { echo "missing $ZIP"; exit 1; }

echo "== installing LSPosed module (user app, inert until enabled)"
adb -s "$SERIAL" install -r "$APK"

echo "== pushing KernelSU module zip"
adb -s "$SERIAL" push "$ZIP" /sdcard/Download/

cat <<'MSG'

Manual steps (require one reboot):
  1. KernelSU manager -> Modules -> Install from storage
     -> /sdcard/Download/native-torch-ksu-v1.0.zip
  2. LSPosed manager -> Modules -> "Starlight Native Torch" -> enable
     scope: com.android.systemui
  3. Reboot.
MSG
