#!/system/bin/sh
# Restore the original Starlight identity.
export PATH=/data/adb/ksu/bin:/system/bin:$PATH
resetprop -n ro.build.fingerprint "Redmi/sweetin/sweetin:17/CP2A.260605.016/Starlight-test:user/release-keys" 2>/dev/null
resetprop -n ro.build.id "CP2A.260605.016" 2>/dev/null
resetprop -n ro.build.version.incremental "Starlight-test" 2>/dev/null
resetprop -n ro.build.version.security_patch "2026-09-01" 2>/dev/null
resetprop -n ro.product.brand "Redmi" 2>/dev/null
resetprop -n ro.product.device "sweetin" 2>/dev/null
resetprop -n ro.product.manufacturer "Xiaomi" 2>/dev/null
resetprop -n ro.product.model "M2101K6I" 2>/dev/null
resetprop -n ro.product.name "sweetin" 2>/dev/null
exit 0
