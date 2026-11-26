#!/usr/bin/env bash
# Verify the CTS release profile on a booted device.
# Usage: verify-live.sh [serial]
set -uo pipefail

SERIAL=${1:-${ANDROID_SERIAL:-}}
ADB=(adb)
[ -n "$SERIAL" ] && ADB=(adb -s "$SERIAL")

get() { "${ADB[@]}" shell "getprop $1" 2>/dev/null | tr -d '\r'; }
fail=0
check() { # name expected actual
  if [ "$2" = "$3" ]; then
    printf 'PASS  %-28s %s\n' "$1" "$3"
  else
    printf 'FAIL  %-28s expected=%s actual=%s\n' "$1" "$2" "${3:-<empty>}"
    fail=1
  fi
}

check ro.build.type        user "$(get ro.build.type)"
check ro.debuggable        0    "$(get ro.debuggable)"
check ro.secure            1    "$(get ro.secure)"
check ro.adb.secure        1    "$(get ro.adb.secure)"
check ro.boot.hardware.sku pro  "$(get ro.boot.hardware.sku)"
check ro.board.api_level   30   "$(get ro.board.api_level)"

enf=$("${ADB[@]}" shell 'cat /sys/fs/selinux/enforce' 2>/dev/null | tr -d '\r')
check selinux.enforce 1 "$enf"
printf 'INFO  %-28s %s\n' ro.boot.selinux "$(get ro.boot.selinux)"
printf 'INFO  %-28s %s\n' ro.crypto.state "$(get ro.crypto.state)"
printf 'INFO  %-28s %s\n' ro.crypto.metadata.enabled "$(get ro.crypto.metadata.enabled)"

nfp=$("${ADB[@]}" shell 'settings get secure nearby_sharing_component' 2>/dev/null | tr -d '\r')
printf 'INFO  %-28s %s\n' nearby_sharing_component "${nfp:-<unset>}"

if [ "$fail" = 0 ]; then echo "all release-profile checks passed"; else echo "checks failed"; fi
exit "$fail"
