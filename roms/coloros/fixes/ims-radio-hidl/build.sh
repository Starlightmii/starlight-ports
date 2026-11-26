#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"

VERSION="$(sed -n 's/^version=//p' module/module.prop)"
MODID="$(sed -n 's/^id=//p' module/module.prop)"
OUT="Sweetin-ColorOS17-IMS-Radio-HIDL-${VERSION}.zip"
KSU_OUT="Sweetin-ColorOS17-IMS-Radio-HIDL-KSU-${VERSION}.zip"
RECOVERY_OUT="Sweetin-ColorOS17-IMS-Radio-HIDL-recovery-${VERSION}.zip"
OUT_ABS="$(pwd)/$OUT"
KSU_ABS="$(pwd)/$KSU_OUT"
RECOVERY_ABS="$(pwd)/$RECOVERY_OUT"
EXPECTED_APK_MD5=1297a69a578e522ff0b915b1b7a51152
EXPECTED_LIB_MD5=39408902ca9571802101438dda251bb7
EXPECTED_QCRIL_MD5=7cd2da83b8a24b4426079ce2eca728ad
BANNER=module/banner.png

if [ -d module/system ]; then
  echo "ERROR: module/system must not exist; pre-boot APK replacement bootloops" >&2
  exit 1
fi
[ -f module/files/ims.apk ] || { echo "ERROR: module/files/ims.apk missing" >&2; exit 1; }
[ -f module/files/libimsmedia_jni.so ] || { echo "ERROR: module/files/libimsmedia_jni.so missing" >&2; exit 1; }
[ -f module/files/libril-qc-hal-qmi.so ] || { echo "ERROR: module/files/libril-qc-hal-qmi.so missing" >&2; exit 1; }
[ -f "$BANNER" ] || { echo "ERROR: $BANNER missing; run python3 banner/make-banner.py" >&2; exit 1; }
grep -q '^banner=banner.png$' module/module.prop || { echo "ERROR: module.prop banner field missing" >&2; exit 1; }

if [ "$(md5sum module/files/ims.apk | cut -d' ' -f1)" != "$EXPECTED_APK_MD5" ]; then
  echo "ERROR: module/files/ims.apk md5 mismatch" >&2
  exit 1
fi
if [ "$(md5sum module/files/libimsmedia_jni.so | cut -d' ' -f1)" != "$EXPECTED_LIB_MD5" ]; then
  echo "ERROR: module/files/libimsmedia_jni.so md5 mismatch" >&2
  exit 1
fi
if [ "$(md5sum module/files/libril-qc-hal-qmi.so | cut -d' ' -f1)" != "$EXPECTED_QCRIL_MD5" ]; then
  echo "ERROR: module/files/libril-qc-hal-qmi.so md5 mismatch" >&2
  exit 1
fi
if ! unzip -l module/files/ims.apk | grep -q ' classes5.dex'; then
  echo "ERROR: hybrid APK is missing classes5.dex (TelephonyBaseUtilsStub)" >&2
  exit 1
fi

python3 - "$BANNER" <<'PY'
import struct
import sys

path = sys.argv[1]
with open(path, "rb") as f:
    header = f.read(24)
if header[:8] != b"\x89PNG\r\n\x1a\n":
    raise SystemExit("ERROR: banner is not a PNG")
width, height = struct.unpack(">II", header[16:24])
if (width, height) != (864, 576):
    raise SystemExit(f"ERROR: banner must be 864x576, got {width}x{height}")
PY

chmod 755 module/post-fs-data.sh module/service.sh
chmod 755 recovery/META-INF/com/google/android/update-binary

rm -f "$OUT"
( cd module && zip -r -9 "$OUT_ABS" . -x '.*' -x '*/.*' >/dev/null )
if unzip -l "$OUT" | grep -q ' system/'; then
  echo "ERROR: built module zip contains a system/ overlay" >&2
  exit 1
fi
unzip -l "$OUT" | grep -q ' banner.png' || { echo "ERROR: module zip lacks banner.png" >&2; exit 1; }
unzip -p "$OUT" module.prop | grep -q '^banner=banner.png$' || { echo "ERROR: module zip lacks banner field" >&2; exit 1; }

# KSU/Magisk module zip: same payload as OUT, named explicitly for KernelSU install.
rm -f "$KSU_OUT"
cp -f "$OUT" "$KSU_OUT"
unzip -l "$KSU_OUT" | grep -q ' module.prop$' || { echo "ERROR: KSU zip lacks root module.prop" >&2; exit 1; }
if unzip -l "$KSU_OUT" | grep -q ' system/'; then
  echo "ERROR: KSU zip contains a system/ overlay" >&2
  exit 1
fi
cmp -s "$OUT" "$KSU_OUT" || { echo "ERROR: KSU zip differs from module zip" >&2; exit 1; }

RECOVERY_STAGE="$(mktemp -d)"
TEST_ROOT="$(mktemp -d)"
trap 'rm -rf "$RECOVERY_STAGE" "$TEST_ROOT"' EXIT
cp -a module/. "$RECOVERY_STAGE/"
mkdir -p "$RECOVERY_STAGE/META-INF/com/google/android"
cp recovery/META-INF/com/google/android/update-binary "$RECOVERY_STAGE/META-INF/com/google/android/update-binary"
cp recovery/META-INF/com/google/android/updater-script "$RECOVERY_STAGE/META-INF/com/google/android/updater-script"
chmod 755 "$RECOVERY_STAGE/META-INF/com/google/android/update-binary"

rm -f "$RECOVERY_OUT"
( cd "$RECOVERY_STAGE" && zip -r -9 "$RECOVERY_ABS" . -x '.*' -x '*/.*' >/dev/null )
if unzip -l "$RECOVERY_OUT" | grep -q ' system/'; then
  echo "ERROR: recovery zip contains a system/ overlay" >&2
  exit 1
fi
for required in module.prop banner.png post-fs-data.sh service.sh files/ims.apk files/libimsmedia_jni.so META-INF/com/google/android/update-binary META-INF/com/google/android/updater-script; do
  unzip -l "$RECOVERY_OUT" | grep -q " $required$" || { echo "ERROR: recovery zip lacks $required" >&2; exit 1; }
done

mkdir -p "$TEST_ROOT/adb"
DATA_ROOT="$TEST_ROOT" SKIP_MOUNT=1 sh recovery/META-INF/com/google/android/update-binary 3 "" "$RECOVERY_ABS" >/dev/null
[ -f "$TEST_ROOT/adb/modules_update/$MODID/module.prop" ] || { echo "ERROR: recovery smoke test did not stage module.prop" >&2; exit 1; }
[ -f "$TEST_ROOT/adb/modules_update/$MODID/banner.png" ] || { echo "ERROR: recovery smoke test did not stage banner.png" >&2; exit 1; }
[ -f "$TEST_ROOT/adb/modules_update/$MODID/service.sh" ] || { echo "ERROR: recovery smoke test did not stage service.sh" >&2; exit 1; }
[ -f "$TEST_ROOT/adb/modules_update/$MODID/files/ims.apk" ] || { echo "ERROR: recovery smoke test did not stage ims.apk" >&2; exit 1; }
[ -f "$TEST_ROOT/adb/modules/$MODID/update" ] || { echo "ERROR: recovery smoke test did not create update marker" >&2; exit 1; }
[ "$(stat -c '%a' "$TEST_ROOT/adb/modules_update/$MODID/service.sh")" = "755" ] || { echo "ERROR: recovery smoke test staged wrong service.sh mode" >&2; exit 1; }
[ "$(stat -c '%a' "$TEST_ROOT/adb/modules_update/$MODID/files/ims.apk")" = "644" ] || { echo "ERROR: recovery smoke test staged wrong APK mode" >&2; exit 1; }

sha256sum "$OUT" "$KSU_OUT" "$RECOVERY_OUT"
echo "built $OUT"
echo "built $KSU_OUT"
echo "built $RECOVERY_OUT"
