#!/usr/bin/env bash
# Secondary delivery path: pack this folder as a KernelSU module from the same
# verified Axion MiuiCamera inputs that bake-in.sh installs into the image.
set -euo pipefail
cd "$(dirname "$0")"

APK_SRC="${MIUICAMERA_APK:-$PWD/system/priv-app/MiuiCamera/MiuiCamera.apk}"
PERMS_SRC="$PWD/system/etc/permissions/privapp-permissions-MiuiCamera.xml"
ALLOW_SRC="$PWD/system/etc/sysconfig/miuicamera-hiddenapi-package-allowlist.xml"
OUT="${MIUICAMERA_MODULE_DIR:-/tmp/opencode/miuicamera_module}"

EXPECTED_APK_SHA256="21de5c4c6e57883a2c3f76c6743c6a9cf8841b3f0f79e1abf2576dee959cd04c"

for f in "$APK_SRC" "$PERMS_SRC" "$ALLOW_SRC"; do
  [ -s "$f" ] || { echo "ERROR: missing/empty source: $f" >&2; exit 1; }
done

APK_SHA="$(sha256sum "$APK_SRC" | cut -d' ' -f1)"
if [ "$APK_SHA" != "$EXPECTED_APK_SHA256" ]; then
  echo "WARNING: APK sha256 $APK_SHA != recorded $EXPECTED_APK_SHA256" >&2
fi

rm -rf "$OUT"
mkdir -p "$OUT/system/priv-app/MiuiCamera" "$OUT/system/etc/permissions" "$OUT/system/etc/sysconfig"

install -m 0644 module.prop "$OUT/module.prop"
install -m 0755 post-fs-data.sh "$OUT/post-fs-data.sh"
install -m 0644 "$PERMS_SRC" "$OUT/system/etc/permissions/privapp-permissions-MiuiCamera.xml"
install -m 0644 "$ALLOW_SRC" "$OUT/system/etc/sysconfig/miuicamera-hiddenapi-package-allowlist.xml"
install -m 0644 "$APK_SRC" "$OUT/system/priv-app/MiuiCamera/MiuiCamera.apk"

echo "built module at $OUT"
echo "apk sha256: $APK_SHA"
find "$OUT" -type f -printf '%P %s\n' | sort
