# V10 × X9U AI/account restore — STATE

## State
task: v10-oppo-x9u-ai-account-restore (live dd89fda1) + Phone Manager recovery
status: done
last_verified:
- payload ZIP read directly by payload-dumper-go (no payload.bin extraction); partitions
  system/system_ext/product/my_product/my_stock dumped one at a time, erofsfuse mounted,
  only target APK dirs copied to /tmp/opencode/x9u-donor/apk (1.3 GB)
- installed 4: com.oplus.account CN_10.00.114_74460cb, com.heytap.cloud 11.0.24,
  com.heytap.tas 5.50.9, com.heytap.speechassist 13.2.0 (all `adb install` -> Success)
- com.heytap.speechassist non-functional: UnsatisfiedLinkError libspeech-cipher.so
  (libs ship as sibling lib/ dir, not in APK) -> `pm disable-user`, 9 crashes stopped
- enabled 1: `pm enable --user 0 com.coloros.phonemanager/com.oplus.phonemanager.FakeActivity`
  -> launcher query returns it, `monkey -p com.coloros.phonemanager 1` -> window focused
- Phone Manager already at donor version 17.6.8 (1700006008), /my_stock/priv-app/PhoneManager
- AI set already present/equal-or-newer (36 pkgs); donor CN build has no AICore/ASI/Gemini/Lens
- `pm list packages` 475, `-u` 475, `-d` 9; crash buffer clean apart from pre-existing weather2
- disk: my_stock.img deleted after use; dnaapks moved (not deleted) to
  /run/media/starlight/Windows-SSD/v10/tmp-dnaapks to satisfy /tmp tmpfs user quota
next_step: manual owner test of OPPO account sign-in (Settings > Account & sync); if login
needs priv-app signature, bake com.oplus.account + libspeech-cipher.so into my_stock at build time

## Log
- 16:14-16:26 payload partitions extracted (system_ext/product/my_product, then system)
- 16:27 4 installs -> Success
- 16:48 speechassist crash (missing lib) -> disabled
- 16:55 Phone Manager alias enabled + monkey launch OK
- 17:0x report written: roms/coloros/logs/2026-11-24-v10-oppo-x9u-ai-account-restore.md
