#!/system/bin/sh
# Starlight - Quick Share entry for OPPO IntentResolver (OPT-IN, OFF by default).
#
# OPPO IntentResolver asks OplusNearbyUtil for the nearby-sharing component:
#   Settings.Secure "nearby_sharing_component", else framework-res
#   config_defaultNearbySharingComponent (empty on this ROM).
#
# GMS 26.11.36 ships nearby.sharing.* but disables MainActivity and the
# supporting components at runtime. Re-enabling them makes "Quick Share"
# appear in the chooser, but tapping it crashes with:
#   Nearby.SHARING_API is not available on this device (statusCode=CANCELED)
# GMS gates the API on device certification/flags, not on these components.
# Enable this service only for a Play-certified build; otherwise leave it off.
#
# Gate: /data/system/starlight-quickshare.enable must exist.
export PATH=/system/bin:/vendor/bin
TAG=starlight-quickshare
GMS=com.google.android.gms
GATE=/data/system/starlight-quickshare.enable
COMPONENT=$GMS/$GMS.nearby.sharing.main.MainActivity
COMPONENTS="
main.MainActivity
ReceiveSurfaceService
SendSurfaceService
DirectShareService
SharingSyncService
SharingSliceProvider
NotificationActionActivity
TransparentTrampolineActivity
UnifiedActivity
RemoteCopyShareSheetActivity
"

log() { /system/bin/log -t "$TAG" -p i "$*" 2>/dev/null; }

[ -e "$GATE" ] || { log "disabled ($GATE missing); no change"; exit 0; }

for c in $COMPONENTS; do
    /system/bin/pm enable "$GMS/$GMS.nearby.sharing.$c" >/dev/null 2>&1
done
log "GMS nearby.sharing components enabled"

cur=$(/system/bin/settings get secure nearby_sharing_component 2>/dev/null)
if [ "$cur" != "$COMPONENT" ]; then
    /system/bin/settings put secure nearby_sharing_component "$COMPONENT" \
        && log "nearby_sharing_component set ($cur -> $COMPONENT)"
else
    log "nearby_sharing_component already $COMPONENT"
fi
exit 0
