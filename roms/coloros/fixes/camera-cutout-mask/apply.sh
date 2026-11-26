#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"

NEW="patched/oplus_framework_res_overlay.display.product.25022.apk"
BEFORE="9fe0d573e7d68d152e067fdfa677443086ae9d66753f30f90b22118b0af0f495"
NAME="oplus_framework_res_overlay.display.product.25022.apk"
STAMP="2026-11-04"

APPLY=0
TREES=()
for arg in "$@"; do
  case "$arg" in
    --apply) APPLY=1 ;;
    -h|--help)
      cat <<EOF
usage: $0 <tree-root> [<tree-root> ...] [--apply]

Patches the donor static RRO that draws the fake black circle over sweet's
camera hole. Searches each tree for:
  system/my_product/overlay/$NAME   (V3_MERGED / system.img tree)
  my_product/overlay/$NAME          (V2_FINAL / separate-partition tree)
  system/product/overlay/$NAME
  product/overlay/$NAME

Dry run by default; pass --apply to replace. Backs up each original next to
itself as <file>.bak-$STAMP (never overwrites an existing backup).
EOF
      exit 0
      ;;
    *) TREES+=("$arg") ;;
  esac
done

[ "${#TREES[@]}" -gt 0 ] || { echo "usage: $0 <tree-root> [<tree-root> ...] [--apply]" >&2; exit 1; }
[ -f "$NEW" ] || { echo "ERROR: missing $NEW; run ./build.sh" >&2; exit 1; }

found=0
for tree in "${TREES[@]}"; do
  [ -d "$tree" ] || { echo "ERROR: not a directory: $tree" >&2; exit 1; }
  for dst in \
    "$tree/system/my_product/overlay/$NAME" \
    "$tree/my_product/overlay/$NAME" \
    "$tree/system/product/overlay/$NAME" \
    "$tree/product/overlay/$NAME"; do
    [ -f "$dst" ] || continue
    found=$((found + 1))
    if cmp -s "$NEW" "$dst"; then
      echo "already patched: $dst"
      continue
    fi
    sum="$(sha256sum "$dst" | cut -d' ' -f1)"
    if [ "$sum" != "$BEFORE" ]; then
      echo "ERROR: unexpected sha256 for $dst" >&2
      echo "  got      $sum" >&2
      echo "  expected $BEFORE" >&2
      exit 1
    fi
    if [ "$APPLY" = 0 ]; then
      echo "would replace: $dst"
      continue
    fi
    bak="$dst.bak-$STAMP"
    [ -e "$bak" ] || cp -a "$dst" "$bak"
    install -m 0644 "$NEW" "$dst"
    if [ "$(id -u)" = 0 ]; then chown root:root "$dst"; fi
    echo "replaced: $dst"
    echo "  backup: $bak"
  done
done

if [ "$found" = 0 ]; then
  echo "ERROR: no $NAME found under: ${TREES[*]}" >&2
  exit 1
fi

echo "Set/keep SELinux label u:object_r:vendor_overlay_file:s0 when packing."
[ "$APPLY" = 1 ] || echo "dry run only; pass --apply to write"
