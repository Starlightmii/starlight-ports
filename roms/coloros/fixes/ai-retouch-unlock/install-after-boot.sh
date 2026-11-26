#!/usr/bin/env bash
# TASK-018 — install AiRetouchUnlock after the ROM has booted.
#
# This APK is an LSPosed/Xposed module, not a system app. It does nothing
# until LSPosed loads it into com.coloros.gallery3d. No image file is touched.
#
# Usage: ./install-after-boot.sh [serial] [apk-path]

set -euo pipefail

HERE="$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")" && pwd)"
ROOT="$(cd -- "$HERE/../../../.." && pwd)"

SERIAL="${1:-dd89fda1}"
APK="${2:-$ROOT/My Collected data/AiRetouchUnlock_1.0.apk}"

PKG="com.panl.hook.airetouchunlock"
GALLERY="com.coloros.gallery3d"
EXPECTED_SHA="5f4d3ff76814407ef593ce4c40ae346ef566d3baf3567003b7024c804c573eb1"

die() { printf 'ERROR: %s\n' "$*" >&2; exit 1; }

[[ -f "$APK" ]] || die "APK not found: $APK"
command -v adb >/dev/null || die "adb not found in PATH"

actual_sha="$(sha256sum -- "$APK" | awk '{print $1}')"
[[ "$actual_sha" == "$EXPECTED_SHA" ]] || \
  die "sha256 mismatch for $APK (got $actual_sha, expected $EXPECTED_SHA)"

state="$(adb -s "$SERIAL" get-state 2>/dev/null || true)"
[[ "$state" == "device" ]] || die "adb device $SERIAL is not ready (state: ${state:-none})"

if ! adb -s "$SERIAL" shell pm path "$GALLERY" >/dev/null 2>&1; then
  printf 'WARN: %s is not installed on %s; is the port booted?\n' "$GALLERY" "$SERIAL" >&2
fi

if ! adb -s "$SERIAL" shell pm list packages 2>/dev/null | \
     grep -qi 'lsposed'; then
  printf 'WARN: no LSPosed manager package found. Install/enable LSPosed first;\n' >&2
  printf '      the module will stay inert until it is activated.\n' >&2
fi

printf 'APK:    %s\n' "$APK"
printf 'sha256: %s (OK)\n' "$actual_sha"
printf 'device: %s\n' "$SERIAL"

adb -s "$SERIAL" install -r "$APK"

printf '\nInstalled. Activate it now:\n'
printf '  1. Open the LSPosed manager -> Modules -> AiRetouchUnlock -> enable.\n'
printf '  2. Scope: %s only.\n' "$GALLERY"
printf '  3. Force-stop Gallery (no reboot required):\n'
printf '       adb -s %s shell am force-stop %s\n' "$SERIAL" "$GALLERY"
printf '  4. Open Gallery -> photo -> Edit and check for the AI retouch entry.\n'
printf '\nVerify the hook loaded:\n'
printf '  adb -s %s logcat -d | grep -E "AiRetouchUnlock|isSupportAiRetouch"\n' "$SERIAL"
printf '\nUninstall: adb -s %s uninstall %s\n' "$SERIAL" "$PKG"
