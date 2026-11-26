#!/system/bin/sh
# Revert the TASK-031 variable-torch bake-in on the v2 work tree (device-side).
# Run as root in adb shell:  sh revert.sh
set -e
T=/data/DNA/DNA_V2_FINAL
B=/data/DNA/v2_work/torch-product-dup-backup-20261102

echo "== 1. stop daemon"
pkill -f starlight-torchd 2>/dev/null || true
pkill -f starlight-final 2>/dev/null || true

echo "== 2. remove torch files"
rm -rf "$T/system/system/priv-app/StarlightTorch"
rm -f  "$T/system/system/etc/permissions/privapp-permissions-com.starlight.torch.xml"
rm -f  "$T/vendor/bin/starlight-torchd.sh"
rm -f  "$T/vendor/etc/init/starlight-torchd.rc"

echo "== 3. remove config entries"
for f in system_fs_config system_file_contexts vendor_fs_config vendor_file_contexts; do
    grep -av -e Starlight -e starlight "$T/config/$f" > "$T/config/$f.tmp"
    mv "$T/config/$f.tmp" "$T/config/$f"
    chown 0:0 "$T/config/$f"; chmod 0644 "$T/config/$f"
done

echo "== 4. restore product configs (pre-TASK-031 product duplicates removed)"
for f in product_fs_config product_file_contexts; do
    [ -f "$B/config/$f" ] || { echo "backup missing: $B/config/$f"; exit 1; }
    cp -a "$B/config/$f" "$T/config/$f"
done

echo "== 5. verify"
grep -ar -e Starlight -e starlight "$T/config" 2>/dev/null || true
ls -la "$T/system/system/priv-app" | grep -i starlight || echo "app removed"
ls "$T/vendor/bin" | grep -i starlight || echo "daemon removed"
echo "reverted. Rebuild images before flashing."
