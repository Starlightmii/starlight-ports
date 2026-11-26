#!/usr/bin/env bash
# bake-in.sh — install the AxionOS 2.9 sweet MiuiCamera as a system priv-app
# into an already-extracted ColorOS 17 system image tree.
#
# Usage:
#   ./bake-in.sh [--dry-run] [--props-out FILE] [--allow-apk-mismatch] <image-tree>
#
#   <image-tree>  either an extracted *system partition* root (contains etc/,
#                 priv-app/, ...) or a parent tree that contains system/.
#   --dry-run     print the plan and verify sources; write nothing.
#   --props-out   also write the identity-prop snippet to FILE.
#   --allow-apk-mismatch
#                 permit a source APK whose sha256 differs from the recorded
#                 Axion build (not recommended).
#
# Safe to re-run: files whose sha256 already matches are left untouched.
# Never touches the base ROM images; only the extracted tree you pass in.
set -euo pipefail

FIX_DIR="$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")" && pwd)"

SRC_APK="$FIX_DIR/system/priv-app/MiuiCamera/MiuiCamera.apk"
SRC_PERMS="$FIX_DIR/system/etc/permissions/privapp-permissions-MiuiCamera.xml"
SRC_ALLOW="$FIX_DIR/system/etc/sysconfig/miuicamera-hiddenapi-package-allowlist.xml"

EXPECTED_APK_SHA256="21de5c4c6e57883a2c3f76c6743c6a9cf8841b3f0f79e1abf2576dee959cd04c"

REL_APK="priv-app/MiuiCamera/MiuiCamera.apk"
REL_PERMS="etc/permissions/privapp-permissions-MiuiCamera.xml"
REL_ALLOW="etc/sysconfig/miuicamera-hiddenapi-package-allowlist.xml"

DRY_RUN=0
PROPS_OUT=""
ROOT=""
ALLOW_MISMATCH=0

usage() {
  sed -n '3,20p' "$0" | sed 's/^# \{0,1\}//'
}

while [ $# -gt 0 ]; do
  case "$1" in
    -n|--dry-run)       DRY_RUN=1 ;;
    --props-out)        PROPS_OUT="${2:?--props-out needs a path}"; shift ;;
    --allow-apk-mismatch) ALLOW_MISMATCH=1 ;;
    -h|--help)          usage; exit 0 ;;
    --)                 shift; break ;;
    -*)                 echo "ERROR: unknown option: $1" >&2; usage >&2; exit 2 ;;
    *)
      if [ -n "$ROOT" ]; then
        echo "ERROR: exactly one image-tree root may be given" >&2; exit 2
      fi
      ROOT="$1"
      ;;
  esac
  shift
done

sha_of() { sha256sum "$1" | cut -d' ' -f1; }

# ---- source verification -------------------------------------------------
for f in "$SRC_APK" "$SRC_PERMS" "$SRC_ALLOW"; do
  [ -f "$f" ] || { echo "ERROR: missing bake-in source: $f" >&2; exit 1; }
  [ -s "$f" ] || { echo "ERROR: empty bake-in source: $f" >&2; exit 1; }
done

APK_SHA="$(sha_of "$SRC_APK")"
if [ "$APK_SHA" != "$EXPECTED_APK_SHA256" ] && [ "$ALLOW_MISMATCH" -ne 1 ]; then
  echo "ERROR: source APK sha256 mismatch" >&2
  echo "  expected $EXPECTED_APK_SHA256" >&2
  echo "  actual   $APK_SHA" >&2
  echo "  pass --allow-apk-mismatch only if you really mean to swap the build." >&2
  exit 1
fi

echo "source APK : $SRC_APK"
echo "  size     : $(stat -c %s "$SRC_APK") bytes"
echo "  sha256   : $APK_SHA"
echo "source perm: $SRC_PERMS ($(sha_of "$SRC_PERMS"))"
echo "source allw: $SRC_ALLOW ($(sha_of "$SRC_ALLOW"))"

# ---- resolve the extracted system root -----------------------------------
BASE=""
if [ -n "$ROOT" ]; then
  if [ ! -d "$ROOT" ]; then
    echo "ERROR: image tree not found: $ROOT" >&2; exit 1
  fi
  if [ -d "$ROOT/system/etc" ] || [ -d "$ROOT/system/priv-app" ]; then
    BASE="$ROOT/system"
  elif [ -d "$ROOT/etc" ] || [ -d "$ROOT/priv-app" ]; then
    BASE="$ROOT"
  else
    echo "ERROR: $ROOT does not look like a system tree (no etc/ or system/etc)" >&2
    exit 1
  fi
  echo "target     : $BASE"
else
  echo "target     : <image-tree> (dry run only — no tree supplied)"
fi

# ---- install helper ------------------------------------------------------
install_file() {
  local src="$1" dst="$2" label="$3" want have
  want="$(sha_of "$src")"
  if [ -f "$dst" ]; then
    have="$(sha_of "$dst")"
    if [ "$want" = "$have" ]; then
      echo "unchanged  [$label] $dst"
      return 0
    fi
  fi
  if [ "$DRY_RUN" -eq 1 ]; then
    echo "would install [$label] $dst (0644)"
    return 0
  fi
  install -D -m 0644 "$src" "$dst"
  if [ "$(id -u)" -eq 0 ]; then chown 0:0 "$dst"; fi
  echo "installed  [$label] $dst"
  echo "           verify sha256 $(sha_of "$dst")"
}

if [ -n "$BASE" ]; then
  install_file "$SRC_APK"   "$BASE/$REL_APK"   "MiuiCamera.apk"
  install_file "$SRC_PERMS" "$BASE/$REL_PERMS" "privapp-permissions"
  install_file "$SRC_ALLOW" "$BASE/$REL_ALLOW" "hiddenapi-allowlist"
else
  echo "would install [MiuiCamera.apk] <image-tree>/$REL_APK (0644)"
  echo "would install [privapp-permissions] <image-tree>/$REL_PERMS (0644)"
  echo "would install [hiddenapi-allowlist] <image-tree>/$REL_ALLOW (0644)"
fi

# ---- identity props ------------------------------------------------------
PROPS="$(cat <<'EOF'
# --- MiuiCamera device-model guard: the values the Axion sweet build needs ---
# Verified live 2026-11-01 (goal.md "MiuiCamera source & feasibility").
ro.product.device=sweet
ro.product.model=M2101K6G
ro.product.name=sweet_global
ro.product.marketname=Redmi Note 10 Pro
ro.product.brand=Xiaomi
ro.product.manufacturer=Xiaomi
ro.product.mod_device=sweet
ro.product.board=bengal
ro.hardware=qcom
ro.build.product=sweet

# --- Aux camera exposure (vendor side; must exist when the camera HAL starts) ---
vendor.camera.aux.packagelist=android,com.android.camera,com.oneplus.camera,com.oppo.camera,com.oplus.engineercamera,com.oplus.camera
persist.vendor.camera.privapp.list=com.android.camera,com.oneplus.camera,com.oppo.camera,com.oplus.engineercamera,com.oplus.camera
EOF
)"

echo
echo "identity props the v2 build.prop / vendor build.prop must contain:"
printf '%s\n' "$PROPS"

if [ -n "$PROPS_OUT" ]; then
  if [ "$DRY_RUN" -eq 1 ]; then
    echo "would write prop snippet to $PROPS_OUT"
  else
    install -D -m 0644 /dev/stdin "$PROPS_OUT" <<<"$PROPS"
    echo "wrote prop snippet to $PROPS_OUT"
  fi
fi

# ---- repack metadata reminder -------------------------------------------
cat <<'EOF'

repack metadata (do not skip):
  mode/uid/gid : 0644 0:0 for all three files (APK included)
  SELinux label: u:object_r:system_file:s0 for all three files
  fs_config    : add matching entries to the system fs_config/config list
                 before building the image; verify with `getfattr -d -m -`.
EOF

echo "done (dry-run=$DRY_RUN)"
