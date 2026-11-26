#!/usr/bin/env bash
# Build the standalone Starlight Double-Tap Lock KSU/Magisk module.
set -euo pipefail
cd "$(dirname "$0")"

ZIP="starlight-doubletap-lock-v1.0.zip"
rm -f "$ZIP"
zip -q -9 "$ZIP" module.prop post-fs-data.sh service.sh README.md

echo "built: $PWD/$ZIP"
unzip -l "$ZIP"
