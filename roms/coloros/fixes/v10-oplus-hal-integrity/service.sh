#!/system/bin/sh
RP=/data/adb/ksu/bin/resetprop
$RP -p ro.build.version.security_patch 2026-11-05
$RP -p ro.system.build.version.security_patch 2026-11-05
$RP -p ro.vendor.build.version.security_patch 2026-11-05
exit 0
