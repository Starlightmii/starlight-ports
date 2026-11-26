#!/system/bin/sh
# OPTIONAL, UNSAFE ON THIS ROM. See module README.
#
# Overlays the patched SystemUI.apk via the KernelSU metamodule (overlayfs).
# The APK is signed with the Starlight key, but the live V8 SystemUI is signed
# with the OPPO release platform key. SystemUI holds ~100 pure "signature"
# permissions granted by the android package; after a re-sign they are lost and
# SystemUI will crash-loop. Only use this if the ROM has platform signature
# verification disabled (core patch / DSV) or was rebuilt with matching keys.
MODDIR=${0%/*}
DEST="$MODDIR/system/system_ext/priv-app/SystemUI"

if [ "$1" != "--i-have-signature-bypass" ]; then
    echo "REFUSING: replacing SystemUI.apk needs a platform signature bypass."
    echo "The supported path is the LSPosed module (StarlightNativeTorch-v1.0.apk)."
    echo "Re-run with --i-have-signature-bypass only on a ROM that patches signature checks."
    exit 1
fi

if [ ! -f "$MODDIR/apk/SystemUI.apk" ]; then
    echo "ERROR: $MODDIR/apk/SystemUI.apk is missing."
    exit 1
fi
if [ ! -d "$MODDIR/system" ]; then
    echo "ERROR: KernelSU metamodule (meta-overlayfs) not present - system/ overlay is inactive."
    exit 1
fi
mkdir -p "$DEST"
cp -f "$MODDIR/apk/SystemUI.apk" "$DEST/SystemUI.apk"
chown 0:0 "$DEST/SystemUI.apk"
chmod 0644 "$DEST/SystemUI.apk"
chcon u:object_r:system_file:s0 "$DEST/SystemUI.apk" 2>/dev/null
echo "SystemUI overlay staged. Reboot to apply. Revert with disable-apk-overlay.sh."
