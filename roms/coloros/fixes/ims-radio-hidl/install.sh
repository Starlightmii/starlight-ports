#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"

VERSION="$(sed -n 's/^version=//p' module/module.prop)"
MODID="$(sed -n 's/^id=//p' module/module.prop)"
ZIP="Sweetin-ColorOS17-IMS-Radio-HIDL-${VERSION}.zip"
[ -f "$ZIP" ] || { echo "module zip not found: $ZIP; run ./build.sh" >&2; exit 1; }
REMOTE="/data/local/tmp/$ZIP"

SSH_TARGET="${SSH_TARGET:-termux}"
SSH_PORT="${SSH_PORT:-8022}"
SSH_KEY="${SSH_KEY:-$HOME/.ssh/id_ed25519_termux}"
SSH_OPTS=(-p "$SSH_PORT" -i "$SSH_KEY" -o StrictHostKeyChecking=accept-new)

SYNC_BANNER="cp -f /data/adb/modules_update/$MODID/banner.png /data/adb/modules/$MODID/banner.png 2>/dev/null || true"

if adb get-state >/dev/null 2>&1; then
  echo "using adb"
  adb push "$ZIP" "$REMOTE"
  adb shell su -c "/data/adb/ksud module install $REMOTE"
  adb shell su -c "$SYNC_BANNER"
elif ssh "${SSH_OPTS[@]}" -o ConnectTimeout=4 "$SSH_TARGET" true >/dev/null 2>&1; then
  echo "using ssh $SSH_TARGET"
  ssh "${SSH_OPTS[@]}" "$SSH_TARGET" "su -c 'cat > $REMOTE'" < "$ZIP"
  ssh "${SSH_OPTS[@]}" -tt "$SSH_TARGET" "su -c '/data/adb/ksud module install $REMOTE'"
  ssh "${SSH_OPTS[@]}" "$SSH_TARGET" "su -c '$SYNC_BANNER'"
else
  echo "no device: adb is not connected and ssh $SSH_TARGET failed" >&2
  echo "set SSH_TARGET (e.g. SSH_TARGET=u0_a280@10.96.59.124) and retry" >&2
  exit 1
fi

echo "installed $ZIP. The module applies on the next boot."
echo "KSU Next banner: banner.png (Starlight)."
echo "Do NOT reboot without explicit user approval."
echo "No-reboot activation:"
echo "  ssh ... su -c 'sh /data/adb/modules_update/sweetin_coloros17_ims_radio_hidl/service.sh'"
