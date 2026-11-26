#!/usr/bin/env bash
# Apply the CTS release-profile properties to an extracted ColorOS tree.
# Idempotent, backs up every file, never touches the running system.
#
# Usage:
#   apply-to-trees.sh --tree /data/DNA/DNA_V3_MERGED [--profile release|dev]
#                     [--backup-dir DIR] [--dry-run]
set -euo pipefail

HERE=$(cd "$(dirname "$0")/.." && pwd)
PROFILE=release
TREE=""
BACKUP_DIR=""
DRY=0

usage() { sed -n '2,8p' "$0"; exit 2; }

while [ $# -gt 0 ]; do
  case "$1" in
    --tree) TREE=${2:-}; shift 2 ;;
    --profile) PROFILE=${2:-}; shift 2 ;;
    --backup-dir) BACKUP_DIR=${2:-}; shift 2 ;;
    --dry-run) DRY=1; shift ;;
    -h|--help) usage ;;
    *) echo "unknown arg: $1" >&2; usage ;;
  esac
done

[ -n "$TREE" ] && [ -d "$TREE" ] || { echo "missing/invalid --tree" >&2; usage; }
case "$PROFILE" in release|dev) ;; *) echo "--profile must be release|dev" >&2; exit 2 ;; esac

if [ "$PROFILE" = release ]; then
  declare -A WANT=(
    [ro.build.type]=user
    [ro.debuggable]=0
    [ro.secure]=1
    [ro.adb.secure]=1
    [ro.boot.hardware.sku]=pro
    [ro.board.api_level]=30
  )
else
  declare -A WANT=(
    [ro.build.type]=user
    [ro.debuggable]=1
    [ro.secure]=0
    [ro.adb.secure]=0
    [ro.boot.hardware.sku]=pro
    [ro.board.api_level]=30
  )
fi

find_prop() { # $1 = partition dir name
  local p
  for p in "$TREE/$1/build.prop" "$TREE/system/$1/build.prop"; do
    [ -f "$p" ] && { echo "$p"; return 0; }
  done
  return 1
}

SYS_PROP=$(find_prop system || true)
VEN_PROP=$(find_prop vendor || true)
[ -n "$SYS_PROP" ] || { echo "cannot locate system/build.prop under $TREE" >&2; exit 1; }

TS=$(date +%Y%m%d-%H%M%S)
BACKUP_DIR=${BACKUP_DIR:-$(dirname "$TREE")/backup-cts-$TS}
[ "$DRY" = 1 ] || mkdir -p "$BACKUP_DIR"

patch_prop() { # $1 = file, rest = keys
  local file=$1; shift
  python3 - "$file" "$DRY" "$@" <<'PY'
import sys
path, dry = sys.argv[1], sys.argv[2] == "1"
pairs = [a.split("=", 1) for a in sys.argv[3:]]
lines = open(path, encoding="utf-8").read().splitlines()
out, seen = [], set()
for line in lines:
    s = line.strip()
    key = s.split("=", 1)[0] if "=" in s and not s.startswith("#") else None
    if key in dict(pairs):
        want = dict(pairs)[key]
        seen.add(key)
        if s == f"{key}={want}":
            out.append(line)
            continue
        print(f"  ~ {key}: {s.split('=',1)[1] if '=' in s else ''} -> {want}")
        out.append(f"{key}={want}")
    else:
        out.append(line)
for key, want in pairs:
    if key not in seen:
        print(f"  + {key}={want}")
        out.append(f"{key}={want}")
if not dry:
    open(path, "w", encoding="utf-8").write("\n".join(out) + "\n")
PY
}

apply_file() {
  local f=$1
  echo "[$f]"
  if [ "$DRY" = 0 ]; then
    mkdir -p "$BACKUP_DIR/$(dirname "${f#$TREE/}")"
    cp -a "$f" "$BACKUP_DIR/${f#$TREE/}"
  fi
  local args=()
  for k in "${!WANT[@]}"; do args+=("$k=${WANT[$k]}"); done
  patch_prop "$f" "${args[@]}"
}

apply_file "$SYS_PROP"
if [ -n "$VEN_PROP" ] && [ "$VEN_PROP" != "$SYS_PROP" ]; then
  apply_file "$VEN_PROP"
else
  echo "[vendor/build.prop not found; system values win for ro.*]"
fi

echo
if [ "$DRY" = 1 ]; then
  echo "dry-run only; nothing written"
else
  echo "backup: $BACKUP_DIR"
  grep -nE "^(ro\.build\.type|ro\.debuggable|ro\.secure|ro\.adb\.secure|ro\.boot\.hardware\.sku|ro\.board\.api_level)=" "$SYS_PROP"
fi
