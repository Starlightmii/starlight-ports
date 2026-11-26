#!/system/bin/sh
RP=/data/adb/ksu/bin/resetprop
FP="qti/qssi_64/qssi_64:17/CP2A.260605.016/1793246579074:user/release-keys"
$RP -n ro.build.fingerprint "$FP"
$RP -n ro.system.build.fingerprint "$FP"
$RP -n ro.vendor.build.fingerprint "$FP"
$RP -n ro.product.build.fingerprint "$FP"
$RP -n ro.system_ext.build.fingerprint "$FP"
$RP -n ro.odm.build.fingerprint "$FP"
$RP -n ro.bootimage.build.fingerprint "$FP"
$RP -n ro.build.id CP2A.260605.016
$RP -n ro.build.version.incremental 1793246579074
$RP -n ro.build.version.security_patch 2026-11-01
$RP -n ro.system.build.version.security_patch 2026-11-01
$RP -n ro.vendor.build.version.security_patch 2026-11-01
$RP -n ro.build.description "qssi_64-user 17 CP2A.260605.016 1793246579074 release-keys"
$RP -n ro.build.flavor qssi_64-user
$RP -n ro.build.uuid 6gG-oe3IFeP2Cl7IGZRUKY4RgjmFHATJtmuUNYc7QAI
$RP -n ro.build.display.id "CP2A.260605.016 release-keys"
$RP -n ro.build.host kvm-slave-build-s-system-14720257
$RP -n ro.build.date "Thu Oct 29 12:02:59 CST 2026"
$RP -n ro.build.type user
$RP -n ro.build.tags release-keys
getprop ro.build.fingerprint
getprop ro.build.version.security_patch
getprop ro.build.description
