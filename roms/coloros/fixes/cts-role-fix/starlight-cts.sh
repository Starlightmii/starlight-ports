#!/system/bin/sh
# Starlight - Circle to Search: ASSISTANT role + assist flags (V4 fix #3)
# 2026-11-03: enable Settings.Secure.assist_screenshot_enabled /
#             assist_structure_enabled once, after boot completes.
# 2026-11-04: also grant android.app.role.ASSISTANT to Velvet. Without a role
#             holder, Settings.Secure.assistant stays null and CTS Gateway has
#             no target (live V4 `dumpsys role` showed no holder).
#
# CTS GatewayActivity (com.google.android.googlequicksearchbox) gates its
# screenshot/context hand-off on these Settings.Secure keys. The ColorOS port
# ships no static default (both read 0), so enable them once after boot
# completes. Root may write secure settings; the marker stops us from
# overwriting a later user change on every boot.
#
# The role grant is idempotent and runs before the marker check, so an existing
# V4 data image (marker already present) still gets its role repaired.
export PATH=/system/bin:/vendor/bin
TAG=starlight-cts
MARKER=/data/system/starlight-cts.flags
ROLE=android.app.role.ASSISTANT
VELVET=com.google.android.googlequicksearchbox

log() { /system/bin/log -t "$TAG" -p i "$*" 2>/dev/null; }

grant_role() {
    holders=$(/system/bin/cmd role get-role-holders --user 0 "$ROLE" 2>/dev/null)
    case "$holders" in
        *"$VELVET"*)
            log "$ROLE already held by $VELVET"
            return 0
            ;;
    esac
    if /system/bin/cmd role add-role-holder --user 0 "$ROLE" "$VELVET"; then
        log "$ROLE granted to $VELVET (was: ${holders:-none})"
        # Let VoiceInteractionManagerService bind the new assistant and settle
        # the secure setting before the assist flags are written.
        sleep 2
        return 0
    fi
    log "WARN failed to grant $ROLE to $VELVET"
    return 1
}

grant_role
assistant=$(/system/bin/settings get secure assistant 2>/dev/null)
log "secure assistant=${assistant:-null}"

if [ -e "$MARKER" ]; then
    log "already applied ($MARKER); assist flags skipped"
    exit 0
fi

failed=0
for key in assist_screenshot_enabled assist_structure_enabled; do
    cur=$(/system/bin/settings get secure "$key" 2>/dev/null)
    if [ "$cur" = "1" ]; then
        log "$key already 1"
        continue
    fi
    if /system/bin/settings put secure "$key" 1; then
        log "$key set to 1 (was ${cur:-unset})"
    else
        log "WARN failed to set $key (was ${cur:-unset})"
        failed=1
    fi
done

if [ "$failed" = "0" ]; then
    : > "$MARKER" 2>/dev/null && log "marker written $MARKER"
else
    log "will retry next boot (failures above)"
fi
exit 0
