#!/system/bin/sh
# Re-run the boot-property stage from the KernelSU manager action button.
SERVICE="/data/adb/modules/starlight_kaorios_integrity/service.sh"
[ -f "$SERVICE" ] && . "$SERVICE"
echo "[Starlight] Kaorios Toolbox 2.0.6.2 properties re-applied"
