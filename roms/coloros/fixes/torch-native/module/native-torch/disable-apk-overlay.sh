#!/system/bin/sh
MODDIR=${0%/*}
rm -rf "$MODDIR/system/system_ext/priv-app/SystemUI"
echo "SystemUI overlay removed. Reboot to return to the stock /system_ext APK."
