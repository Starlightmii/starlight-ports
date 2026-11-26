#!/usr/bin/env bash
# Build the standalone Starlight AOD KernelSU/Magisk module.
# Single source of truth: ../starlight-aod.sh (also baked into the image).
set -euo pipefail
cd "$(dirname "$0")"

install -m 0755 ../starlight-aod.sh ./starlight-aod.sh

ZIP="starlight-aod-cos17-v1.0.zip"
rm -f "$ZIP"
zip -q -9 "$ZIP" module.prop service.sh starlight-aod.sh README.md

echo "built: $PWD/$ZIP"
unzip -l "$ZIP"
