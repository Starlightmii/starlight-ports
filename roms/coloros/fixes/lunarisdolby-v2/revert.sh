#!/system/bin/sh
# Revert the LunarisDolby v2.0 bake-in on the v2 work tree (device-side, no reboot).
# Run as root in adb shell:  sh revert.sh
set -e
T=/data/DNA/DNA_V2_FINAL
B=/data/DNA/v2_work/lunarisdolby-backup-2026-11-02

echo "== 1. remove LunarisDolby files"
rm -rf "$T/product/priv-app/LunarisDolby"
rm -f  "$T/product/etc/permissions/privapp-permissions-dolby.xml"
rm -f  "$T/product/etc/sysconfig/hiddenapi-whitelist-dolby.xml"

echo "== 2. restore the previous dax-default.xml (format 3.3)"
[ -f "$B/vendor/etc/dolby/dax-default.xml" ] || { echo "backup missing: $B/vendor/etc/dolby/dax-default.xml"; exit 1; }
cp -a "$B/vendor/etc/dolby/dax-default.xml" "$T/vendor/etc/dolby/dax-default.xml"
chown 0:0 "$T/vendor/etc/dolby/dax-default.xml"
chmod 0644 "$T/vendor/etc/dolby/dax-default.xml"
chcon u:object_r:vendor_configs_file:s0 "$T/vendor/etc/dolby/dax-default.xml" 2>/dev/null || true

echo "== 3. restore configs"
for f in product_fs_config product_file_contexts vendor_fs_config vendor_file_contexts; do
    [ -f "$B/config/$f" ] || { echo "backup missing: $B/config/$f"; exit 1; }
    cp -a "$B/config/$f" "$T/config/$f"
done

echo "== 4. verify"
grep -c "Lunaris" "$T/config/product_fs_config" "$T/config/product_file_contexts" 2>/dev/null || true
grep -c "dolby" "$T/config/vendor_fs_config" "$T/config/vendor_file_contexts" 2>/dev/null || true
ls -la "$T/vendor/etc/dolby/dax-default.xml"
echo "reverted. Rebuild images before flashing."
