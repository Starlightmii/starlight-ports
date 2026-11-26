#!/system/bin/sh
# Revert the google-play-store fix on /data/DNA/DNA_V2_FINAL.
# Run as root on the device (adb shell su -c 'sh .../revert.sh'). No reboot/flash.
set -e

T=/data/DNA/DNA_V2_FINAL
B=/data/DNA/v2_work/task014-backup-2026-11-02

[ -d "$B" ] || { echo "backup missing: $B"; exit 1; }

rm -rf "$T/my_product/priv-app/PlayStore"

cp -a "$B/my_product_fs_config" "$T/config/my_product_fs_config"
cp -a "$B/my_product_file_contexts" "$T/config/my_product_file_contexts"
cp -a "$B/privapp-permissions-google-product.xml" \
      "$T/my_product/etc/permissions/privapp-permissions-google-product.xml"

chown 0:0 "$T/my_product/etc/permissions/privapp-permissions-google-product.xml"
chmod 0644 "$T/my_product/etc/permissions/privapp-permissions-google-product.xml"
chcon u:object_r:system_file:s0 "$T/my_product/etc/permissions/privapp-permissions-google-product.xml"

echo "config entries: $(grep -c PlayStore "$T/config/my_product_fs_config") fs / $(grep -c PlayStore "$T/config/my_product_file_contexts") fc (want 0)"
echo "xml sha256: $(sha256sum "$T/my_product/etc/permissions/privapp-permissions-google-product.xml" | cut -d' ' -f1) (want b013eade15fa82c13dec76dc6e89b21e8521bf299df32f0b817d9573f85bbde5)"
echo "PlayStore dir present: $([ -e "$T/my_product/priv-app/PlayStore" ] && echo yes || echo no) (want no)"
