#!/bin/sh
# Rebuild the one-module kit zip. Run from anywhere.
set -eu
cd "$(dirname "$0")"
OUT=../../../../release/starlight-integrity-kit-v1.0
mkdir -p "$OUT"
rm -f "$OUT/Starlight-Integrity-Kit-v1.0.zip"
zip -r -X "$OUT/Starlight-Integrity-Kit-v1.0.zip" \
    module.prop customize.sh common.sh post-fs-data.sh service.sh \
    action.sh uninstall.sh README.md docs >/dev/null
sha256sum "$OUT/Starlight-Integrity-Kit-v1.0.zip"
