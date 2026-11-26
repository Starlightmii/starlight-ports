#!/system/bin/sh
echo "=== boot ==="
getprop sys.boot_completed
echo "=== props ==="
getprop ro.build.version.sdk
getprop ro.product.device
getprop ro.board.api_level
echo "=== live files ==="
md5sum /system_ext/priv-app/ims/ims.apk
md5sum /system_ext/lib64/libimsmedia_jni.so
echo "=== mount log ==="
cat /data/adb/sweetin_coloros17_ims_hidl.log 2>/dev/null
echo "=== package ==="
dumpsys package org.codeaurora.ims 2>/dev/null | grep -E 'versionName|versionCode|codePath|primaryCpuAbi|flags=' | head -12
echo "=== IMS resolver / phone ==="
dumpsys phone 2>/dev/null | grep -i -A40 'ImsResolver' | head -80
echo "=== telephony registry ==="
dumpsys telephony.registry 2>/dev/null | grep -i -E 'ims|volte|registration' | head -60
echo "=== logcat ==="
/system/bin/logcat -d -b all -t 4000 2>/dev/null | grep -i -E 'ImsRadioHalFactory|ImsRadioHidl|imsradio|VOLTE ims registered|ImsRegistrationImplBase|imsRegistered=true|org.codeaurora.ims|com.qti.phone' | tail -160
