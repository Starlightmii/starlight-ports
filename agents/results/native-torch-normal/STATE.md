# native-torch-normal — integrate native variable torch (dev zip method)

## State
task: native-torch-normal
status: in_progress
last_verified: 2026-11-12 — GitHub release `starlight-native-torch-v2.3` created on release-showcase (tag 2ba613f = branch head), 3 assets uploaded (module 9222 B, hook APK 16849 B, SystemUI-patched.apk 98637041 B); body 8906 chars with @maxmaxim59 + Starlight Ports credits; user confirmed v2.3 variable torch + blink slider work on device; module v2.3 staged at /data/adb/modules_update/native_torch (active module still v1.0)
next_step: reboot (only with user approval) to activate modules_update/native_torch; then check `ps -A | grep torchd` (service.sh supervisor) and `logcat -s starlight-torch-native`

## Log (v2.3)
- 2026-11-12 root cause confirmed in leds-qpnp-flash-v2.c: node_set only updates software state; switch_set early-returns when enabled -> switch re-arm required
- 2026-11-12 daemon v2.3: single inotifyd (level+blink), 20-entry mA table, generation-guarded blink loop (no kill), supervisor in service.sh
- 2026-11-12 table 12 15 19 24 30 37 45 55 67 82 100 122 148 178 213 253 300 355 420 500; write 600 clamps to 500; <12 clamps to 12
- 2026-11-12 hook v2.3: 20-step mapToLevel/getMaxFlashLightLevel/mapFromLevel, blink SeekBar, setFlashlight(ZZ) on-delayed re-apply + off cleanup
- 2026-11-12 module zip v2.3 (8756 B, no 98 MB SystemUI.apk) sha256 62b1ea5a...; hook apk sha256 d5ca065c... (versionCode 6)
- 2026-11-12 device: levels 1/2/3/10/20 -> 12/15/19/82/500 mA; blink 1/50/100 -> ~1090/570/40 ms; UI label "28% (804 ms)"
- 2026-11-12 ksud module install -> modules_update/native_torch (staged); hook pm install -r + SystemUI restart (pid 25541)
- 2026-11-12 tile on re-applied memory level 13 -> 148 mA; tile off stopped blink (blink 0, level 0, sw 0)

## Earlier (v1.0 / v2.0 / v2.1 / v2.2)
- v1.0: init property triggers, 4 levels 100..400 + 500; 13-26 ms switch cut per tick -> flicker
- v2.0: direct sysfs writes, no switch cut -> no brightness change (driver latches current on switch edge)
- v2.1: hook -> level file -> daemon, no-cut writes -> still no brightness change
- v2.2: switch re-arm in the daemon -> brightness changes; 20 levels 25..500; blink 100..1090 ms; user confirmed both features work

## Blockers passed to human
- Module v2.3 boot scripts (post-fs-data/service supervisor) need one reboot; the current boot uses /data/local/tmp/torchd-v23.sh + the supervisor.
- SystemUI.apk bake-in still needs the OPPO platform key / DSV.
- 2026-11-12 GitHub release: `gh release create starlight-native-torch-v2.3 --target release-showcase` -> https://github.com/Starlightmii/starlight-ports/releases/tag/starlight-native-torch-v2.3 ; assets native-torch-ksu-v2.3.zip (9222 B), StarlightNativeTorch-v2.3.apk (16849 B), SystemUI-patched.apk (98637041 B); release marked Latest; credits @maxmaxim59 (Telegram) + Starlight Ports
