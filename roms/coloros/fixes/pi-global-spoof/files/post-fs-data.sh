#!/system/bin/sh
# =============================================================================
# Starlight PI Global Spoof
#
# Purpose
# -------
# Google Play Integrity needs Play Services to report a certified device
# fingerprint. Neither of the in-process engines can deliver it on this port:
#   * Play Integrity Fix v4.9-inject-s spoofs properties IN-PROCESS via
#     PROP-VIRT, which reports "PROP-VIRT unavailable" on this ROM, and its
#     inject list does not include the main GMS process that actually performs
#     the attestation.
#   * Duck ToolBox's engine "full" mode needs to overlay a replacement GMS APK
#     into /system, but KernelSU-Next on this device has no metamodule
#     (`ksud module metamodule` -> Unsupported), so module system/ overlays are
#     never mounted.
#   * Oh My Keymint's own PIF payload is scoped to com.google.android.gms.unstable
#     and com.android.vending, not the main GMS process.
#
# So this module applies the certified identity GLOBALLY with `resetprop -n`
# before zygote starts.
#
# SINGLE SOURCE OF TRUTH
# ---------------------
# The identity is read from Oh My Keymint's PIF profile:
#     /data/misc/keystore/omk/data/pif_fingerprint.json
# so the global properties and the attestation identity can never diverge
# (a mismatch between them is what makes Google reject the device).
#
# Only system-level ro.product.* / ro.build.* are touched. The vendor keeps its
# own ro.vendor.product.* values, so camera / sensor / radio HALs that key off
# the vendor side are unaffected.
# =============================================================================

MODDIR=${0%/*}
TAG=starlight_pi_spoof
LOG=/data/adb/modules/starlight_pi_spoof/apply.log
PROFILE=/data/misc/keystore/omk/data/pif_fingerprint.json

export PATH=/data/adb/ksu/bin:/data/adb/ap/bin:/data/adb/magisk:/system/bin:$PATH

say() { echo "$1" >> "$LOG"; }

# minimal key=value reader for the canonical single-line OMK profile
pval() {
    [ -f "$PROFILE" ] || return 1
    tr ',' '\n' < "$PROFILE" | sed -n "s/.*\"$1\":\"\\([^\"]*\\)\".*/\\1/p" | head -1
}

setprop_safe() {
    [ -n "$2" ] || return 0
    current="$(resetprop "$1" 2>/dev/null)"
    [ "$current" = "$2" ] && return 0
    resetprop -n "$1" "$2" 2>/dev/null && say "  $1 = $2"
}

apply_spoof() {
    say "--- $(date) pass=$1 ---"
    FP="$(pval fingerprint)";      ID="$(pval id)"
    INC="$(pval incremental)";      PATCH="$(pval security_patch)"
    MODEL="$(pval model)";          MAN="$(pval manufacturer)"
    BRAND="$(pval brand)";          DEV="$(pval device)"
    PRODUCT="$(pval product)";      REL="$(pval release)"

    [ -n "$FP" ] || { say "  no OMK profile yet - nothing to spoof"; return 0; }

    setprop_safe ro.build.fingerprint            "$FP"
    setprop_safe ro.build.id                     "$ID"
    setprop_safe ro.build.version.incremental    "$INC"
    setprop_safe ro.build.version.security_patch "$PATCH"
    setprop_safe ro.product.brand                "$BRAND"
    setprop_safe ro.product.device               "$DEV"
    setprop_safe ro.product.manufacturer         "$MAN"
    setprop_safe ro.product.model                "$MODEL"
    setprop_safe ro.product.name                 "$PRODUCT"
    return 0
}

apply_spoof early

# late re-assert: some vendor/oplus services rewrite identity props at boot
i=0
while [ "$i" -lt 12 ]; do
    sleep 10
    apply_spoof late
    FP="$(pval fingerprint)"
    [ -n "$FP" ] && [ "$(resetprop ro.build.fingerprint)" = "$FP" ] && \
        [ "$(resetprop ro.product.model)" = "$(pval model)" ] && break
    i=$((i + 1))
done

log -t "$TAG" -p i "spoof applied fp=$(resetprop ro.build.fingerprint)" 2>/dev/null
exit 0
