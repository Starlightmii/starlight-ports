#!/system/bin/sh
MODPATH="${0%/*}"
D=/data/misc/oplus_hal
mkdir -p "$D"
cp -af "$MODPATH/files/keybox.xml" "$D/keybox.xml"
cp -af "$MODPATH/files/pif.json" "$D/pif.json"
cp -af "$MODPATH/files/targets.txt" "$D/targets.txt"
cp -af "$MODPATH/files/patch.txt" "$D/patch.txt"
touch "$D/.cos_sweet_pkgcache_v16"
chown -R root:root "$D"
chmod 600 "$D/keybox.xml"
chmod 644 "$D/pif.json" "$D/targets.txt" "$D/patch.txt" "$D/.cos_sweet_pkgcache_v16"
exit 0
