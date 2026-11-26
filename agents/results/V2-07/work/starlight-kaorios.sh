#!/system/bin/sh
# Starlight Integrity (Kaorios Toolbox 2.0.6.2) — early boot property spoof.
# Runs at post-fs-data from starlight-kaorios.rc via init. Read-only props are
# written with kaorihelper --init (the same helper the V8 module used);
# writable props fall back to setprop if the helper is unavailable.
# Deliberately NOT set: ro.boot.selinux (this port must keep its boot policy),
# ro.control_privapp_permissions (would disable privapp enforcement).
BIN=/system/bin/kaorihelper
set_prop() {
    if [ -x "$BIN" ]; then "$BIN" --init "$1" "$2" 2>/dev/null; fi
    [ "$(getprop "$1")" = "$2" ] || setprop "$1" "$2" 2>/dev/null
}
set_prop persist.sys.kaorios kousei
set_prop ro.crypto.state encrypted
set_prop ro.boot.verifiedbootstate green
set_prop ro.boot.veritymode enforcing
set_prop vendor.boot.vbmeta.device_state locked
set_prop ro.secureboot.lockstate locked
set_prop ro.boot.flash.locked 1
set_prop ro.boot.vbmeta.device_state locked
set_prop sys.oem_unlock_allowed 0
set_prop ro.boot.veritymode.managed yes
set_prop ro.debuggable 0
set_prop ro.force.debuggable 0
set_prop ro.secure 1
set_prop ro.boot.realmebootstate green
set_prop ro.boot.warranty_bit 0
set_prop ro.vendor.boot.warranty_bit 0
set_prop ro.vendor.warranty_bit 0
set_prop ro.warranty_bit 0
set_prop ro.boot.realme.lockstate 1
set_prop vendor.boot.verifiedbootstate green
exit 0
