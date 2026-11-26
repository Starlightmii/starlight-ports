#!/system/bin/sh
# Late re-assert of the spoofed identity.
# Reads the SAME source of truth as post-fs-data.sh (Oh My Keymint's PIF
# profile) so it can never overwrite it with a stale hardcoded value.
MODDIR=${0%/*}
PROFILE=/data/misc/keystore/omk/data/pif_fingerprint.json
export PATH=/data/adb/ksu/bin:/data/adb/ap/bin:/data/adb/magisk:/system/bin:$PATH

pval() {
    [ -f "$PROFILE" ] || return 1
    tr ',' '\n' < "$PROFILE" | sed -n "s/.*\"$1\":\"\\([^\"]*\\)\".*/\\1/p" | head -1
}

i=0
while [ "$i" -lt 20 ]; do
    sleep 10
    FP="$(pval fingerprint)"
    [ -n "$FP" ] || { i=$((i+1)); continue; }
    [ "$(resetprop ro.build.fingerprint)" = "$FP" ] || resetprop -n ro.build.fingerprint "$FP" 2>/dev/null
    [ "$(resetprop ro.product.model)" = "$(pval model)" ] || resetprop -n ro.product.model "$(pval model)" 2>/dev/null
    [ "$(resetprop ro.build.id)" = "$(pval id)" ] || resetprop -n ro.build.id "$(pval id)" 2>/dev/null
    i=$((i+1))
done
exit 0
