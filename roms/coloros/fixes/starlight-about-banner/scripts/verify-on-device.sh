#!/usr/bin/env bash
# Read-only post-boot verification. Run on the host with adb connected to the
# booted target. Does not modify the device.
set -uo pipefail

ADB=${ADB:-adb}
SERIAL=${SERIAL:-dd89fda1}
A=("$ADB" -s "$SERIAL" shell)

echo "== packages =="
"${A[@]}" 'pm path com.starlight.aboutlink; pm path com.starlight.overlay.settingsabout'

echo "== overlay state =="
"${A[@]}" 'cmd overlay dump com.starlight.overlay.settingsabout | grep -E "mState|mIsEnabled|mBaseCodePath|mPriority"; cmd overlay lookup com.android.settings com.android.settings:string/about_phone_already_last_version'

echo "== accessibility =="
"${A[@]}" 'settings get secure accessibility_enabled; settings get secure enabled_accessibility_services; dumpsys accessibility | grep -E "com.starlight.aboutlink|enabledServices" | head -12'

echo "== About banner preference presence (device_info xml) =="
"${A[@]}" 'dumpsys package com.android.settings >/dev/null 2>&1; echo "(visual check: Settings > About device must show the banner first; pill text: developer: starlight)"'

echo "== status bar hole / corner padding =="
"${A[@]}" 'dumpsys activity service com.android.systemui/.SystemUIService 2>/dev/null | grep -E "isHoleCenter|isHoleRight|statusBarPaddingLeft|statusBarPaddingRight" | head -6'

echo "== density =="
"${A[@]}" 'wm density; getprop ro.sf.lcd_density; getprop vendor.display.lcd_density; getprop ro.oplus.display.screenhole.positon'

echo "== rounded corners (HWC) =="
"${A[@]}" 'dumpsys display 2>/dev/null | grep -o "roundedCorners RoundedCorners{[^}]*}[^}]*}" | head -1'
