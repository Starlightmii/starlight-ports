#!/system/bin/sh
# =============================================================================
# Starlight Integrity Baseline
#
# Keeps the OEM lock-state properties that Google Play Integrity reads in the
# state a certified device reports. On the Starlight ColorOS 17 sweetin port
# these properties are NOT set by the ROM, so Play Integrity sees an unlocked,
# unverified bootloader even though the props can be made to say otherwise.
#
# Properties applied (with resetprop -n, so the init property service is not
# triggered):
#   ro.boot.selinux = enforcing            (property only - real mode unchanged)
#   ro.boot.flash.locked = 1
#   ro.boot.verifiedbootstate = green
#   vendor.boot.verifiedbootstate = green
#   ro.boot.vbmeta.device_state = locked
#   vendor.boot.vbmeta.device_state = locked
#   ro.boot.veritymode = enforcing
#   ro.secureboot.lockstate = locked
#   sys.oem_unlock_allowed = 0
#   ro.debuggable = 0 / ro.force.debuggable = 0
#   ro.secure = 1 / ro.adb.secure = 1
#   ro.build.type = user / ro.build.tags = release-keys
#
# It deliberately does NOT touch the build identity (fingerprint / model):
# spoofing those breaks the Play Store's device registration and makes every
# Play Integrity verdict read UNEVALUATED.
#
# NOTE: ro.boot.selinux is a property only. The real SELinux mode on this ROM is
# permissive (kernel cmdline androidboot.selinux=permissive). Making the ROM
# really enforcing needs the missing vendor allow rules.
# =============================================================================

MODDIR=${0%/*}
TAG=starlight_pi_baseline
LOG=/data/adb/modules/starlight_pi_baseline/apply.log

export PATH=/data/adb/ksu/bin:/data/adb/ap/bin:/data/adb/magisk:/system/bin:$PATH

say() { echo "$1" >> "$LOG"; }

setprop_safe() {
    [ -n "$2" ] || return 0
    current="$(resetprop "$1" 2>/dev/null)"
    [ "$current" = "$2" ] && return 0
    resetprop -n "$1" "$2" 2>/dev/null && say "  $1 = $2"
}

apply_props() {
    say "--- $(date) pass=$1 ---"
    setprop_safe ro.boot.selinux enforcing
    setprop_safe ro.boot.flash.locked 1
    setprop_safe ro.boot.verifiedbootstate green
    setprop_safe vendor.boot.verifiedbootstate green
    setprop_safe ro.boot.vbmeta.device_state locked
    setprop_safe vendor.boot.vbmeta.device_state locked
    setprop_safe ro.boot.veritymode enforcing
    setprop_safe ro.secureboot.lockstate locked
    setprop_safe sys.oem_unlock_allowed 0
    setprop_safe ro.debuggable 0
    setprop_safe ro.force.debuggable 0
    setprop_safe ro.secure 1
    setprop_safe ro.adb.secure 1
    setprop_safe ro.build.type user
    setprop_safe ro.build.tags release-keys
}

apply_props early

# late re-assert: a few vendor/oplus services rewrite these at boot
i=0
while [ "$i" -lt 8 ]; do
    sleep 15
    apply_props late
    [ "$(resetprop ro.boot.flash.locked)" = "1" ] && \
    [ "$(resetprop ro.boot.verifiedbootstate)" = "green" ] && break
    i=$((i + 1))
done

log -t "$TAG" -p i "baseline lock-state props applied" 2>/dev/null
exit 0
