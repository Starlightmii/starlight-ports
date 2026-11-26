#!/system/bin/sh
# Starlight Integrity (Kaorios Toolbox 2.0.6.2) — self-test
PASS=0; FAIL=0
chk(){ if [ "$2" = "$3" ]; then PASS=$((PASS+1)); echo "  [PASS] $1 = $2"; else FAIL=$((FAIL+1)); echo "  [FAIL] $1 = $2 (want $3)"; fi; }
chkN(){ if [ -n "$2" ]; then PASS=$((PASS+1)); echo "  [PASS] $1 present: $2"; else FAIL=$((FAIL+1)); echo "  [FAIL] $1 MISSING"; fi; }
echo "== Starlight Integrity (Kaorios 2.0.6.2) self-test =="
echo "-- overlay mount --"
chkN "overlay over /system" "$(grep ' /system ' /proc/mounts 2>/dev/null | grep -o 'upperdir=[^,]*')"
chkN "KaoriosToolbox in /system/priv-app" "$(ls /system/priv-app/KaoriosToolbox/KaoriosToolbox.apk 2>/dev/null)"
chkN "Kaorios privapp perms xml" "$(ls /system/etc/permissions/com.kousei.kaorios.xml 2>/dev/null)"
chkN "libkaoripif.so (64)" "$(ls /system/lib64/libkaoripif.so 2>/dev/null)"
chkN "libkaoripif.so (32)" "$(ls /system/lib/libkaoripif.so 2>/dev/null)"
DIAG64=$(sha256sum /system/lib64/libkaoripif_diagnostic.so 2>/dev/null | cut -d' ' -f1)
if [ "$DIAG64" = "ea2d37a97838752f04b77af4ff53fca19cd39d934a268ff4ae9ae6b8f9bc85ba" ]; then
  PASS=$((PASS+1)); echo "  [PASS] libkaoripif_diagnostic.so (64) matches backup build"
else
  FAIL=$((FAIL+1)); echo "  [FAIL] libkaoripif_diagnostic.so (64) hash = $DIAG64"
fi
DIAG32=$(sha256sum /system/lib/libkaoripif_diagnostic.so 2>/dev/null | cut -d' ' -f1)
if [ "$DIAG32" = "559eae650fbecc87db4c434a463dbb88dd67bb2ee5bf0b0674a9aa6a97b85136" ]; then
  PASS=$((PASS+1)); echo "  [PASS] libkaoripif_diagnostic.so (32) matches backup build"
else
  FAIL=$((FAIL+1)); echo "  [FAIL] libkaoripif_diagnostic.so (32) hash = $DIAG32"
fi
chkN "kaorios-toolbox CLI" "$(ls /system/bin/kaorios-toolbox 2>/dev/null)"
CLI=$(sha256sum /system/bin/kaorios-toolbox 2>/dev/null | cut -d' ' -f1)
if [ "$CLI" = "605d095f4f115860acde5122b147fb8eff87c6514db268ed31b3e537705df008" ]; then
  PASS=$((PASS+1)); echo "  [PASS] kaorios-toolbox is the Android/Bionic build"
else
  FAIL=$((FAIL+1)); echo "  [FAIL] kaorios-toolbox hash = $CLI"
fi
chkN "kaorihelper resetprop" "$(ls /system/bin/kaorihelper 2>/dev/null)"
echo "-- patched framework --"
FW=$(sha256sum /system/framework/framework.jar 2>/dev/null | cut -d' ' -f1)
if [ "$FW" = "bf5003e81989e2ab4f965a36b9b1ad8156cae02faaeb0ee799afc896a171d65a" ]; then
  PASS=$((PASS+1)); echo "  [PASS] framework.jar is the patched build (hooks + Build spoof)"
else
  FAIL=$((FAIL+1)); echo "  [FAIL] framework.jar hash = $FW"
fi
SV=$(sha256sum /system/framework/services.jar 2>/dev/null | cut -d' ' -f1)
if [ "$SV" = "8d72e21ba1b04df241e682dfe2659b36706ccd24b417f3ceac2ff46576462cbb" ]; then
  PASS=$((PASS+1)); echo "  [PASS] services.jar is the patched build"
else
  FAIL=$((FAIL+1)); echo "  [FAIL] services.jar hash = $SV"
fi
echo "-- app installed --"
chkN "KaoriosToolbox package" "$(pm path com.kousei.kaorios 2>/dev/null)"
echo "-- boot properties --"
chk "persist.sys.kaorios" "$(getprop persist.sys.kaorios)" "kousei"
chk "ro.crypto.state" "$(getprop ro.crypto.state)" "encrypted"
chk "ro.boot.verifiedbootstate" "$(getprop ro.boot.verifiedbootstate)" "green"
chk "ro.boot.flash.locked" "$(getprop ro.boot.flash.locked)" "1"
chk "ro.debuggable" "$(getprop ro.debuggable)" "0"
echo "== RESULT: PASS=$PASS FAIL=$FAIL =="
[ "$FAIL" = "0" ] || echo "SOME CHECKS FAILED"
