#!/usr/bin/env bash
# Apply the built About banner/helper and the vendor density consistency fix
# to the extracted V3/V2 trees. Run on the host (or main OS) with the trees
# mounted. Backs up every replaced file; never touches the live running system.
#
# Usage:
#   scripts/apply-to-trees.sh --v3-tree /data/DNA/DNA_V3_MERGED \
#                             --v2-tree /data/DNA/DNA_V2_FINAL
set -euo pipefail

HERE=$(cd "$(dirname "$0")/.." && pwd)
V3_TREE=""
V2_TREE=""
BACKUP_DIR=""

usage() {
  sed -n '2,12p' "$0"
  exit 2
}

while [ $# -gt 0 ]; do
  case "$1" in
    --v3-tree) V3_TREE=$2; shift 2 ;;
    --v2-tree) V2_TREE=$2; shift 2 ;;
    --backup-dir) BACKUP_DIR=$2; shift 2 ;;
    -h|--help) usage ;;
    *) echo "unknown arg: $1" >&2; usage ;;
  esac
done

[ -n "$V3_TREE" ] && [ -n "$V2_TREE" ] || usage
[ -d "$V3_TREE" ] || { echo "missing V3 tree: $V3_TREE" >&2; exit 1; }
[ -d "$V2_TREE" ] || { echo "missing V2 tree: $V2_TREE" >&2; exit 1; }

SYSTEM_EXT="$V3_TREE/system/system_ext"
[ -d "$SYSTEM_EXT" ] || SYSTEM_EXT="$V3_TREE/system_ext"
MY_PRODUCT="$V3_TREE/system/my_product"
[ -d "$MY_PRODUCT" ] || MY_PRODUCT="$V3_TREE/my_product"
[ -d "$SYSTEM_EXT" ] || { echo "cannot find system_ext under $V3_TREE" >&2; exit 1; }
[ -d "$MY_PRODUCT" ] || { echo "cannot find my_product under $V3_TREE" >&2; exit 1; }

OVERLAY_SRC="$HERE/staged/StarlightAboutOverlay.apk"
HELPER_SRC="$HERE/staged/StarlightAboutLink.apk"
PRIVAPP_SRC="$HERE/staged/system_ext/etc/permissions/privapp-permissions-com.starlight.aboutlink.xml"
for f in "$OVERLAY_SRC" "$HELPER_SRC" "$PRIVAPP_SRC"; do
  [ -f "$f" ] || { echo "missing built file: $f (run build.sh)" >&2; exit 1; }
done

TS=$(date +%Y%m%d-%H%M%S)
BACKUP_DIR=${BACKUP_DIR:-/data/DNA/v2_work/backup-about-banner-$TS}
mkdir -p "$BACKUP_DIR"

backup() {
  local src=$1 rel=$2
  if [ -e "$src" ]; then
    mkdir -p "$BACKUP_DIR/$(dirname "$rel")"
    cp -a "$src" "$BACKUP_DIR/$rel"
    echo "backup: $rel"
  fi
}

OVERLAY_DST="$SYSTEM_EXT/overlay/StarlightAboutOverlay.apk"
HELPER_DST="$SYSTEM_EXT/priv-app/StarlightAboutLink/StarlightAboutLink.apk"
PRIVAPP_DST="$SYSTEM_EXT/etc/permissions/privapp-permissions-com.starlight.aboutlink.xml"
BUILD_PROP="$MY_PRODUCT/build.prop"
EARLY_BOOT="$V2_TREE/vendor/bin/init.qcom.early_boot.sh"

backup "$OVERLAY_DST" "system/system_ext/overlay/StarlightAboutOverlay.apk"
backup "$HELPER_DST" "system/system_ext/priv-app/StarlightAboutLink/StarlightAboutLink.apk"
backup "$PRIVAPP_DST" "system/system_ext/etc/permissions/privapp-permissions-com.starlight.aboutlink.xml"
backup "$BUILD_PROP" "system/my_product/build.prop"
backup "$EARLY_BOOT" "vendor/bin/init.qcom.early_boot.sh"

python3 - "$BUILD_PROP" <<'PY'
import sys
path = sys.argv[1]
want = "ro.oplus.display.screenhole.positon=507,40:573,123"
lines = open(path, encoding="utf-8").read().splitlines()
found = False
for i, line in enumerate(lines):
    if line.startswith("ro.oplus.display.screenhole.positon="):
        if line != want:
            print(f"screenhole: {line} -> {want}")
            lines[i] = want
        else:
            print(f"screenhole: already {want}")
        found = True
if not found:
    raise SystemExit("screenhole prop not found; refusing to guess")
open(path, "w", encoding="utf-8").write("\n".join(lines) + "\n")
PY

python3 - "$EARLY_BOOT" <<'PY'
import re, sys
path = sys.argv[1]
lines = open(path, encoding="utf-8").read().splitlines()
branch = None
for i, line in enumerate(lines):
    if re.search(r"fb_width\s+-ge\s+1080", line):
        branch = i
        break
if branch is None:
    raise SystemExit("early_boot: fb_width >= 1080 branch not found; refusing to guess")
j = branch + 1
while j < len(lines) and not lines[j].strip():
    j += 1
m = re.match(r"(\s*setprop\s+vendor\.display\.lcd_density\s+)(480|440)(\s*)$", lines[j])
if not m:
    raise SystemExit(f"early_boot: unexpected line after 1080 branch: {lines[j]!r}")
if m.group(2) == "440":
    print(f"early_boot: 1080 branch already 440 (line {j+1})")
else:
    lines[j] = m.group(1) + "440" + m.group(3)
    open(path, "w", encoding="utf-8").write("\n".join(lines) + "\n")
    print(f"early_boot: 1080 branch 480 -> 440 (line {j+1}); other 480 lines untouched")
PY

# patched in place: keep the original mode/owner (early_boot.sh is 0755)

install -D -m 0644 "$OVERLAY_SRC" "$OVERLAY_DST"
install -D -m 0644 "$HELPER_SRC" "$HELPER_DST"
install -D -m 0644 "$PRIVAPP_SRC" "$PRIVAPP_DST"
if [ "$(id -u)" -eq 0 ]; then chown 0:0 "$OVERLAY_DST" "$HELPER_DST" "$PRIVAPP_DST"; fi

echo
echo "installed:"
sha256sum "$OVERLAY_DST" "$HELPER_DST" "$PRIVAPP_DST"
echo
echo "checks:"
grep -n "ro.oplus.display.screenhole.positon" "$BUILD_PROP"
grep -n "setprop vendor.display.lcd_density" "$EARLY_BOOT" | head -8
echo
echo "backup: $BACKUP_DIR"
echo "next: repack system.img (+ vendor if changed), sideload, boot, then run scripts/verify-on-device.sh"
