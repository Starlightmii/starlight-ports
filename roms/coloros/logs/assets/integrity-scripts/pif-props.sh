#!/system/bin/sh
R=/data/adb/ksu/bin/resetprop
[ -x "$R" ] || R=resetprop
"$R" ro.product.manufacturer Google
"$R" ro.product.brand google
"$R" ro.product.model "Pixel 6a"
"$R" ro.product.name bluejay_beta
"$R" ro.product.device bluejay
"$R" ro.build.fingerprint "google/bluejay_beta/bluejay:CANARY/ZP11.260918.007/16484274:user/release-keys"
"$R" ro.build.version.security_patch 2026-10-05
"$R" ro.product.first_api_level 32
exit 0