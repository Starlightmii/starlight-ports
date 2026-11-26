#!/usr/bin/env bash
# =============================================================================
# Build the Starlight Kaorios Remover recovery-flashable zip.
#
#   bash roms/coloros/fixes/kaorios-remover/build.sh
#
# Output: roms/coloros/fixes/kaorios-remover/Starlight-Kaorios-Remover-v1.0.zip
# =============================================================================
set -euo pipefail

HERE="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
OUT="$HERE/Starlight-Kaorios-Remover-v1.0.zip"
STAGE="$(mktemp -d)"
trap 'rm -rf "$STAGE"' EXIT

if ! command -v zip >/dev/null 2>&1; then
    echo "ERROR: zip not installed" >&2
    exit 1
fi

mkdir -p "$STAGE/META-INF/com/google/android"

# --- embed the cleanup logic into the installer (no unzip needed on device) ---
awk '
  /^@PAYLOAD@$/ {
    while ((getline line < PAYLOADFILE) > 0) print line
    close(PAYLOADFILE)
    next
  }
  { print }
' PAYLOADFILE="$HERE/cleanup.sh" "$HERE/update-binary.in" > "$STAGE/META-INF/com/google/android/update-binary"

chmod 0755 "$STAGE/META-INF/com/google/android/update-binary"
cp "$HERE/updater-script" "$STAGE/META-INF/com/google/android/updater-script"
chmod 0644 "$STAGE/META-INF/com/google/android/updater-script"
cp "$HERE/cleanup.sh" "$STAGE/cleanup.sh"
chmod 0755 "$STAGE/cleanup.sh"
cp "$HERE/README.md" "$STAGE/README.md"

# empty file_contexts: recovery packages that carry one are treated as
# well-formed; this package installs nothing into a partition, so it is empty.
: > "$STAGE/file_contexts"

if grep -q '@PAYLOAD@' "$STAGE/META-INF/com/google/android/update-binary"; then
    echo "ERROR: payload placeholder was not substituted" >&2
    exit 1
fi

rm -f "$OUT"
(cd "$STAGE" && zip -r9 -q "$OUT" META-INF cleanup.sh README.md file_contexts)

echo "built: $OUT"
ls -lh "$OUT" | awk '{print "size:  " $5}'
echo "sha256: $(sha256sum "$OUT" | cut -d' ' -f1)"
