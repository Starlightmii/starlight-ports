# Starlight Integrity (Kaorios) — boot property spoofing
# Shared by post-fs-data.sh (before zygote) and service.sh (late start).
#
# IMPORTANT — ro.boot.selinux is deliberately NOT set.
# Starlight ColorOS 17 on sweetin cannot boot with SELinux enforcing: the
# vendor sepolicy is missing allow rules for vendor.qti.hardware.perf::IPerf
# and hal_audio_hwservice, so system_server dies and the phone lands in
# recovery (see roms/coloros/fixes/selinux-enforcing). The ROM ships
# permissive and the starlight_selinux_permissive module keeps it that way.
# Forcing ro.boot.selinux=enforcing here would bootloop the device.
STARLIGHT_INTEGRITY_PROPS="
persist.sys.kaorios=kousei
ro.boot.verifiedbootstate=green
ro.boot.veritymode=enforcing
vendor.boot.vbmeta.device_state=locked
ro.crypto.state=encrypted
ro.secureboot.lockstate=locked
ro.boot.flash.locked=1
ro.boot.vbmeta.device_state=locked
sys.oem_unlock_allowed=0
ro.boot.veritymode.managed=yes
ro.debuggable=0
ro.force.debuggable=0
ro.secure=1
ro.boot.realmebootstate=green
ro.boot.warranty_bit=0
ro.vendor.boot.warranty_bit=0
ro.vendor.warranty_bit=0
ro.warranty_bit=0
ro.boot.realme.lockstate=1
vendor.boot.verifiedbootstate=green
"
