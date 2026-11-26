#!/system/bin/sh
mount --bind /data/local/tmp/da993_keybox.xml /system/etc/security/cos_attest.xml
echo bind_rc=$?
sha256sum /system/etc/security/cos_attest.xml
head -c 120 /system/etc/security/cos_attest.xml
echo
