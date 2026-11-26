#!/system/bin/sh
KSU=/data/adb/ksu/bin/ksud
$KSU sepolicy patch "type cos_keybox_file"
$KSU sepolicy patch "typeattribute cos_keybox_file file_type"
$KSU sepolicy patch "allow gmscore_app cos_keybox_file file { read open getattr }"
$KSU sepolicy patch "allow priv_app_all cos_keybox_file file { read open getattr }"
$KSU sepolicy patch "type oplus_hal_data_file"
$KSU sepolicy patch "typeattribute oplus_hal_data_file file_type"
$KSU sepolicy patch "typeattribute oplus_hal_data_file data_file_type"
$KSU sepolicy patch "allow gmscore_app oplus_hal_data_file dir { search getattr }"
$KSU sepolicy patch "allow init oplus_hal_data_file dir { create getattr setattr read write open search add_name remove_name relabelfrom relabelto }"
$KSU sepolicy patch "allow init oplus_hal_data_file file { getattr setattr relabelfrom relabelto }"
cp -af /data/adb/modules/v10-oplus-hal-integrity/files/keybox.xml /data/misc/oplus_hal/keybox.xml
chmod 600 /data/misc/oplus_hal/keybox.xml
chown root:root /data/misc/oplus_hal/keybox.xml
chcon u:object_r:oplus_hal_data_file:s0 /data/misc/oplus_hal
chcon u:object_r:cos_keybox_file:s0 /data/misc/oplus_hal/keybox.xml
chcon u:object_r:cos_keybox_file:s0 /system/etc/security/cos_attest.xml
echo ===labels===
ls -Z /system/etc/security/cos_attest.xml /data/misc/oplus_hal/keybox.xml /data/misc/oplus_hal
