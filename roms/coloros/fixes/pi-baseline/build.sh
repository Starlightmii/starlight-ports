#!/usr/bin/env bash
set -euo pipefail
HERE="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
OUT="$HERE/Starlight-Integrity-Baseline-v1.0.zip"
rm -f "$OUT"
(cd "$HERE/files" && zip -r9 "$OUT" .)
echo "built: $OUT"
ls -lh "$OUT" | awk '{print "size:  " $5}'
echo "sha256: $(sha256sum "$OUT" | cut -d' ' -f1)"
