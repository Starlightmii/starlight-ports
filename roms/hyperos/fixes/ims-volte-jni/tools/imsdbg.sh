#!/system/bin/sh
# run via: adb shell sh /data/local/tmp/imsdbg.sh
P=$(ps -A | grep codeaurora | awk '{print $2}')
echo "PID=$P UPTIME=$(cat /proc/uptime | cut -d' ' -f1)"
echo "=== maps of imsmedia lib:"
grep imsmedia /proc/$P/maps
echo "=== first 30 mountinfo lines with system_ext:"
grep system_ext /proc/$P/mountinfo | head -5
echo "=== md5 of loaded lib:"
L=$(grep imsmedia /proc/$P/maps | head -1 | cut -d' ' -f6 2>/dev/null)
md5sum "$L" 2>/dev/null
echo "=== my view:"
md5sum /system_ext/lib64/libimsmedia_jni.so
md5sum /system_ext/priv-app/ims/lib/arm64/libimsmedia_jni.so
