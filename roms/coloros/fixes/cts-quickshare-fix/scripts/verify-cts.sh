#!/usr/bin/env bash
# verify-cts.sh — adb replica of the AOSP CTS checks relevant to this port.
#
# There is no CTS harness on the DSU boot (only ctsshim packages), so this
# script reproduces the exact host-side assertions from:
#   hostsidetests/os/src/android/os/cts/BuildHostTests.java
#   tests/tests/os/src/android/os/cts/BuildTest.java
#   tests/tests/os/src/android/os/cts/BuildVersionTest.java
#   hostsidetests/security/src/android/security/cts/SELinuxHostTest.java
#   hostsidetests/security/src/android/security/cts/MetadataEncryptionTest.java
#
# Usage: scripts/verify-cts.sh [-s SERIAL] [--json]
# Exit:  0 all PASS/SKIP, 1 any FAIL.

set -u

SERIAL="${ANDROID_SERIAL:-}"
JSON=0
while [ $# -gt 0 ]; do
  case "$1" in
    -s) SERIAL="$2"; shift 2 ;;
    --json) JSON=1; shift ;;
    *) echo "usage: $0 [-s SERIAL] [--json]" >&2; exit 2 ;;
  esac
done

ADB=(adb)
[ -n "$SERIAL" ] && ADB+=(-s "$SERIAL")

p() { "${ADB[@]}" shell getprop "$1" 2>/dev/null | tr -d '\r'; }
sh_() { "${ADB[@]}" shell "$@" 2>/dev/null | tr -d '\r'; }

PASS=0; FAIL=0; SKIP=0; FAILED=""
ok()   { PASS=$((PASS+1)); [ "$JSON" = 1 ] && echo "{\"test\":\"$1\",\"result\":\"PASS\",\"detail\":\"$2\"}" || printf '[PASS] %-52s %s\n' "$1" "$2"; }
bad()  { FAIL=$((FAIL+1)); FAILED="$FAILED $1"; [ "$JSON" = 1 ] && echo "{\"test\":\"$1\",\"result\":\"FAIL\",\"detail\":\"$2\"}" || printf '[FAIL] %-52s %s\n' "$1" "$2"; }
skip() { SKIP=$((SKIP+1)); [ "$JSON" = 1 ] && echo "{\"test\":\"$1\",\"result\":\"SKIP\",\"detail\":\"$2\"}" || printf '[SKIP] %-52s %s\n' "$1" "$2"; }

[ "$JSON" = 1 ] || echo "== verify-cts: serial ${SERIAL:-default} =="

# --- BuildHostTests#testIsSecureUserBuild -----------------------------------
BT=$(p ro.build.type); DBG=$(p ro.debuggable); SEC=$(p ro.secure)
if [ "$BT" = "user" ] && [ "$DBG" = "0" ] && [ "$SEC" = "1" ]; then
  ok "BuildHostTests#testIsSecureUserBuild" "type=$BT debuggable=$DBG secure=$SEC"
else
  bad "BuildHostTests#testIsSecureUserBuild" "type=$BT debuggable=$DBG secure=$SEC (need user/0/1)"
fi

# --- ro.adb.secure (release hardening, not a CTS assertion) ----------------
ADBS=$(p ro.adb.secure)
[ "$ADBS" = "1" ] && ok "release:ro.adb.secure" "1" || bad "release:ro.adb.secure" "$ADBS (need 1)"

# --- BuildTest#testBuildFields ---------------------------------------------
SKU=$(p ro.boot.hardware.sku); ODM=$(p ro.boot.product.hardware.sku)
SKU_RE='^[][0-9A-Za-z.,_-]+$'
for pair in "Build.SKU:$SKU" "Build.ODM_SKU:$ODM"; do
  name=${pair%%:*}; val=${pair#*:}
  if [ -n "$val" ] && [[ "$val" =~ $SKU_RE ]]; then
    ok "BuildTest#testBuildFields/$name" "$val"
  else
    bad "BuildTest#testBuildFields/$name" "'$val' (empty or bad charset)"
  fi
done

# --- BuildVersionTest -------------------------------------------------------
FP=$(p ro.build.fingerprint)
REL=$(p ro.build.version.release); ID=$(p ro.build.id)
INC=$(p ro.build.version.incremental); TYPE=$(p ro.build.type); TAGS=$(p ro.build.tags)
BRAND=$(p ro.product.brand); PRODUCT=$(p ro.product.name); DEVICE=$(p ro.product.device)
IFS='/' read -r f_brand f_product f_dp f_id f_inc f_keys <<< "$FP"
IFS=':' read -r f_dev f_rel <<< "$f_dp"
IFS=':' read -r f_inc2 f_type <<< "$f_inc"
if [ -n "$FP" ] && [ "${FP// /}" = "$FP" ] && [ -n "$f_keys" ] \
   && [ "$f_brand" = "$BRAND" ] && [ "$f_product" = "$PRODUCT" ] \
   && [ "$f_dev" = "$DEVICE" ] && [ "$f_rel" = "$REL" ] \
   && [ "$f_id" = "$ID" ] \
   && [ "$f_type" = "user" ] && [ "$f_keys" = "release-keys" ]; then
  ok "BuildVersionTest#testBuildFingerprint" "$FP"
else
  bad "BuildVersionTest#testBuildFingerprint" "$FP"
fi
[ "$TYPE" = "user" ] && [ "$TAGS" = "release-keys" ] && [ -n "$INC" ] \
  && ok "BuildVersionTest#testIncremental+type" "incremental=$INC type=$TYPE tags=$TAGS" \
  || bad "BuildVersionTest#testIncremental+type" "incremental=$INC type=$TYPE tags=$TAGS"

# --- SELinuxHostTest#testGlobalEnforcing -----------------------------------
ENF=$(sh_ getenforce); RAWF=$(sh_ cat /sys/fs/selinux/enforce)
if [ "$ENF" = "Enforcing" ] && [ "$RAWF" = "1" ]; then
  ok "SELinuxHostTest#testGlobalEnforcing" "getenforce=$ENF enforce=$RAWF"
else
  bad "SELinuxHostTest#testGlobalEnforcing" "getenforce=$ENF enforce=$RAWF (permissive is a deliberate opt-out)"
fi

# --- MetadataEncryptionTest ------------------------------------------------
FAPI=$(p ro.product.first_api_level); [ -n "$FAPI" ] || FAPI=$(p ro.board.api_level)
CRYPT_TYPE=$(p ro.crypto.type); META=$(p ro.crypto.metadata.enabled)
if [ -n "$FAPI" ] && [ "$FAPI" -le 29 ]; then
  skip "MetadataEncryptionTest" "first API $FAPI <= 29"
elif [ "$CRYPT_TYPE" = "managed" ]; then
  skip "MetadataEncryptionTest" "ro.crypto.type=managed (virtualized)"
elif [ "$META" = "true" ]; then
  ok "MetadataEncryptionTest" "ro.crypto.metadata.enabled=true (fstab.default: metadata_encryption=aes-256-xts)"
else
  bad "MetadataEncryptionTest" "ro.crypto.metadata.enabled='$META' (ro.crypto.state=$(p ro.crypto.state))"
fi

[ "$JSON" = 1 ] || printf '\n== %d pass, %d fail, %d skip ==\n' "$PASS" "$FAIL" "$SKIP"
[ "$FAIL" = 0 ]
