#!/system/bin/sh
# Starlight Double-Tap Lock — late service stage.
#
# Root cause of the ColorOS 17 bug:
#   LauncherSettingsUtils.k() returns the Launcher preference only when the
#   OPLUS global flag gesture_newdoubletap_support is 0. With the port default
#   (1) the framework path is used, the Settings switch writes a preference
#   that is never read, and the observer rewrites the preference back.
# Pinning the global flag to 0 makes the Launcher preference authoritative, so
# the switch (and double-tap-to-sleep) behaves and sticks.
#
# The secure gates below are the working values measured on sweetin:
#   oplus_customize_gesture_double_touch_off=1   (lockscreen double-click-sleep)
#   oplus_customize_gesture_double_touch_off_launcher=1

MODDIR=${0%/*}
PREF=${STARLIGHT_PREF:-/data/user_de/0/com.android.launcher/shared_prefs/com.android.launcher_unique_shared_prefs.xml}
MARKER=${STARLIGHT_MARKER:-/data/adb/starlight_doubletap_lock.initialized}

# Wait for the framework and the settings provider.
i=0
while [ "$(getprop sys.boot_completed)" != "1" ] && [ "$i" -lt 90 ]; do
    sleep 2
    i=$((i + 1))
done
[ "$(getprop sys.boot_completed)" = "1" ] || exit 0
sleep 3

settings put global gesture_newdoubletap_support 0
settings put secure oplus_customize_gesture_double_touch 1
settings put secure oplus_customize_gesture_double_touch_on 1
settings put secure oplus_customize_gesture_double_touch_off 1
settings put secure oplus_customize_gesture_double_touch_off_launcher 1

# First install only: turn the Launcher switch on. After that the user owns the
# preference (turning it off must stay off across reboots).
if [ ! -f "$MARKER" ]; then
    sh "$MODDIR/post-fs-data.sh" 2>/dev/null
fi

# Keep the flags pinned. Some OPLUS components rewrite them on config changes;
# re-asserting every 10 s is cheap and makes the fix survive them.
while true; do
    settings put global gesture_newdoubletap_support 0
    settings put secure oplus_customize_gesture_double_touch 1
    settings put secure oplus_customize_gesture_double_touch_on 1
    settings put secure oplus_customize_gesture_double_touch_off 1
    settings put secure oplus_customize_gesture_double_touch_off_launcher 1
    sleep 10
done
