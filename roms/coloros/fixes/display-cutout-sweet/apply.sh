#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"

NEW="patched/android_framework_res_overlay.display.product.24851.apk"
BEFORE="ba6ac21ff79f5fc4a7b3d9b07e0096e77986d76ae99a186bf2d73e6db712bc40"
REL="overlay/android_framework_res_overlay.display.product.24851.apk"

APPLY=0
TREE=""
for arg in "$@"; do
  case "$arg" in
    --apply) APPLY=1 ;;
    -h|--help)
      echo "usage: $0 <extracted-tree-root> [--apply]"
      echo "replaces my_product/overlay and product/overlay copies of the display RRO"
      exit 0
      ;;
    *) TREE="$arg" ;;
  esac
done

if [ -z "$TREE" ] || [ ! -d "$TREE" ]; then
  echo "usage: $0 <extracted-tree-root> [--apply]" >&2
  exit 1
fi
[ -f "$NEW" ] || { echo "ERROR: missing $NEW; run ./build.sh" >&2; exit 1; }

found=0
for image in my_product product; do
  dst="$TREE/$image/$REL"
  [ -f "$dst" ] || continue
  found=1
  sum="$(sha256sum "$dst" | cut -d' ' -f1)"
  if cmp -s "$NEW" "$dst"; then
    echo "already patched: $dst"
    continue
  fi
  if [ "$sum" != "$BEFORE" ]; then
    echo "ERROR: unexpected sha256 for $dst" >&2
    echo "  got $sum" >&2
    exit 1
  fi
  if [ "$APPLY" = 0 ]; then
    echo "would replace: $dst"
    continue
  fi
  install -m 0644 "$NEW" "$dst"
  if [ "$(id -u)" = 0 ]; then chown root:root "$dst"; fi
  echo "replaced: $dst"
done

if [ "$found" = 0 ]; then
  echo "ERROR: neither my_product/$REL nor product/$REL exists under $TREE" >&2
  exit 1
fi

echo "Set/keep SELinux u:object_r:vendor_overlay_file:s0 via file_contexts when packing."
[ "$APPLY" = 1 ] || echo "dry run only; pass --apply to write"
