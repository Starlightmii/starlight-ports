#!/system/bin/sh
# Starlight Native Torch - early boot setup (v2.3).
#
# The LSPosed hook hands the requested level and blink speed to the root
# daemon through 0666 files in /data/local/tmp. SystemUI (normal app uid)
# cannot create files there, so create them here; the daemon then owns the
# privileged LED sysfs writes. No sysfs permission changes are needed.

for f in level blink gen; do
    p=/data/local/tmp/native_torch.$f
    [ -e "$p" ] || : > "$p" 2>/dev/null
    chmod 0666 "$p" 2>/dev/null
done
