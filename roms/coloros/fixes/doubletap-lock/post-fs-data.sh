#!/system/bin/sh
# Starlight Double-Tap Lock — post-fs-data stage.
#
# Runs from KernelSU/Magisk before zygote starts. The Launcher preference
# (is_double_click_lock) is authoritative only when the OPLUS global feature
# flag gesture_newdoubletap_support is 0; we pin that flag in service.sh.
# Here we make sure the preference starts the boot as "on".
#
# The pref file lives in device-encrypted storage, is owned by u0_a144 and has
# u:object_r:app_data_file:s0:c512,c768. The modified copy is written back into
# the original inode so owner, mode and SELinux context are preserved.

PREF=${STARLIGHT_PREF:-/data/user_de/0/com.android.launcher/shared_prefs/com.android.launcher_unique_shared_prefs.xml}
MARKER=${STARLIGHT_MARKER:-/data/adb/starlight_doubletap_lock.initialized}
[ -f "$MARKER" ] && exit 0
[ -f "$PREF" ] || exit 0

tmp="${PREF}.starlight.tmp"
if grep -q 'name="is_double_click_lock"' "$PREF"; then
    sed 's#\(name="is_double_click_lock" value="\)[^"]*"#\1true"#' "$PREF" > "$tmp" || exit 0
else
    sed 's#</map>#    <boolean name="is_double_click_lock" value="true" />\n</map>#' "$PREF" > "$tmp" || exit 0
fi

# Rewrite the ORIGINAL inode in place. Do not mv: the preferences file must
# keep uid 10144, gid 10144, mode 0660 and
# u:object_r:app_data_file:s0:c512,c768, which a temp+rename would lose.
cat "$tmp" > "$PREF" || { rm -f "$tmp"; exit 0; }
rm -f "$tmp"
touch "$MARKER"
chmod 600 "$MARKER" 2>/dev/null
