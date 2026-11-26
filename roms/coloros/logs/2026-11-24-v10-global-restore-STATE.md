# V10 global restore — STATE

## State
task: v10-global-restore (live device dd89fda1)
status: done
last_verified:
- archive 5,278,812,125 B; TOC 19,716 members / 392 `.apk`
- 392/392 manifests parsed in one streaming pass; 390 unique packages
- live `pm list packages` 471 -> 472; `-u` identical (no uninstalled records)
- 13 donor-missing; installed 1 (`com.google.android.gms.policy_sidecar_aps`, v251330806,
  `/data/app/~~x9lD4C-.../base.apk`)
- blocked 1 (`com.oplus.appbooster`, `INSTALL_PARSE_FAILED_BAD_SHARED_USER_ID`, sharedUserId
  `android.uid.system`)
- skipped 11 (Sogou, 4 CN aiunit plugins, promoniter, regservice, 2 fsverity, 2 RRO)
- gearhead already `enabled=1`; 8 disabled packages unchanged
- GMS 26.11.36 running; no new crash after install (only pre-existing weather2 lib error)
next_step: none

## Log
- 16:0x TOC + single-pass manifest read (31 s), no whole-archive extract
- 16:06 `adb install -r` AppBooster -> BAD_SHARED_USER_ID (recorded)
- 16:06 `adb install -r` AndroidPlatformServices.apk -> Success, pm path + versionName verified
- 16:1x report written: roms/coloros/logs/2026-11-24-v10-global-restore-all.md
