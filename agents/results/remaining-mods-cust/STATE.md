# STATE — remaining-mods-cust

## State
task: remaining-mods-cust (V8/V9 re-run, 2026-11-05)
status: done (research only; no device/tree changes)
last_verified: 2026-11-05 — adb serial dd89fda1 read-only:
  `mount | grep cust` -> `/dev/block/sda33 on /oem type ext4 (rw,seclabel,relatime)`;
  `blockdev --getsize64 /dev/block/by-name/cust` -> 1073741824;
  `df -h /oem` -> 430M size, 425M used, 4.9M avail, 99%;
  `du -sh /oem/app` -> 425M; 8 dirs but only 7 resolve via PM
  (Colorx /oem 17.0.22 shadowed by /data/app 17.0.33);
  `pm list features` -> android.hardware.consumerir present;
  `dumpsys package com.oplus.aicall` -> 17.7.11, PRIVILEGED, CAPTURE_AUDIO_OUTPUT granted;
  `ls /system/bin/aisealhostservice` -> present; `pm path com.aiunit.aon` -> present;
  34 unique Nekogram packages decoded via streamed AndroidManifest.xml + aapt2;
  `pm path` split (live boot) -> 9 system copies, 13 /data-only, 12 missing;
  signers -> Battery/AICall/VoiceScribe E498, aiunit/IR B0A9, AISeal C930;
  Colorx 17.0.33 manifest -> 0 svc, 1 rcv, no boot, no sharedUid, INTERNET only;
  IR Remote -> 5 svc, 1 rcv, no boot, launcher; Documents -> 94 svc, 2 rcv,
  no boot, launcher; Metrolist/FrostKeys -> user apps, no sharedUid/persistent.
new_verified_this_pass:
  `dump.erofs --path=/ --ls /data/DNA/DNA_V8_MERGED/images/system.img`
  -> merged rootfs 4,493,127,680 B; includes system/system_ext/product/my_*/odm;
  `/oem` is empty in the merged image; `my_stock/del-app` absent.
  V8 counts: my_stock/app=58, priv-app=49, non_overlay/app=OBrain;
  my_product/app=7, priv-app=14.
  donor→V8: removed 7 my_stock/app + 8 my_stock/priv-app + 2 my_product/app;
  added Calculator2/Calendar/Clock/FileManager/NewSoundRecorder/OppoCompass2
  (promoted from del-app) + Via + PlayStore/Velvet.
  V8 still has: AISeal, AIWidgets, AIWriter, COSA, FloatAssistant,
  BaseOcrScanner, AssistantScreen, ColorAccessibilityAssistant,
  AICallAssistant, AONService, BeaconLink, OBrain, MediaTurbo, MCS.
  V8 lacks: AIUnit, HeyTapSpeechAssist, AIMemory, Shortcuts, dmp,
  OcrScanner, AIPaper.
  donor tree `/data/DNA/DNA_DNA_PORT_ROM/` is metadata-only (0-byte APKs,
  my_stock 4.0 MB), so per-app sizes for removed apps are from the earlier
  full-image read (marked *prev* in the report).
  live /my_stock is a different older tree (17 app / 28 priv-app / 9 del-app);
  live `pm path` is not V8 truth.
  `/product/overlay/partition_order.xml` sets overlay precedence only
  (system < system_ext < product < vendor < oem < odm); package scan order
  between /my_stock and /oem remains unverified.
next_step: owner decisions on (a) lean cust ≈708 M (GCamera+Gboard+Metrolist+
  FrostKeys+IR+Documents+Weather+Translate+LiveAlert) vs fallback ≈841 M with
  the 6 /my_stock duplicates, (b) confirm GCamera/Gboard reuse, (c) approve the
  four missing AI packages as one KSU module, (d) Battery/MiuiCamera/AOD/dt2w
  stay KSU/recovery.

## Log
- 2026-11-05 read goal.md §1–§4, manifest.yaml, all 20 fix manifests, debloat.yaml.
- 2026-11-05 read V3 bug-data diagnosis (issues 12–14: debloat, LogTrial, Dolby loop).
- 2026-11-05 re-verified cust partition, mount, labels, /oem layout, scan order facts.
- 2026-11-05 found `/sdcard/Download/Nekogram/` on device: 36 APK files
  (2 duplicates) + 8 images = 34 unique CN COS17 packages.
- 2026-11-05 found repo `My Collected data/Cos 17 apps cn/` empty; its 5 APKs
  are in `~/.local/share/Trash/files/` (moved 12:51–12:53 today) and on device.
- 2026-11-05 signature checks: Battery/AICall/VoiceScribe = platform cert E498;
  aiunit/IR Remote = B0A9; AISeal = C930.
- 2026-11-05 manifest scans: 5 AI packages are service/priv-app tier
  (aicall svc=4, aiunit svc=208, voicescribe svc=13, aiseal svc=0 but
  MANAGE_VIRTUAL_MACHINE); only IR Remote and Documents are leaf launcher apps.
- 2026-11-05 cross-check: aicall, colorfulengine, uiengine, livepicker, obrain,
  personality clocks, telephony, blur, cast, screenrecorder, sharescreen,
  screenshot, dmp, mcs, translate, wallpapers, uxdesign, weather2, owork,
  keyguard widgets are already installed; colorx is already in /oem/app.
- 2026-11-05 web research: AOSP priv-app allowlist/partition rules, ColorOS 17
  AI stack (AI Service Engine/Breeno), LSPosed ColorOS 17 modules, MiuiCamera.
- 2026-11-05 AVB check: verifiedbootstate=orange, flash.locked=0, no vbmeta_cust, /oem plain ext4 (no dm-verity) -> cust rebuild is not verified.
- 2026-11-05 host dry-run proved cust recipe: `e2fsdroid -a /cust` (NOT /oem) + NUL-stripped ctx; image path /app, 0644 root:root, system_file label. On-device ctx is 4954 B/79 lines/79 NULs.
- 2026-11-05 rewrote report `roms/coloros/logs/2026-11-05-remaining-mods-for-cust.md`
  with the full 34-package Nekogram table and revised cust recommendation.
- 2026-11-05 re-verification pass: corrected /oem PM count 8 -> 7 resolving
  (Colorx shadowed by /data 17.0.33); added clean-data persistence split
  (9 system / 13 data-only / 12 missing); found the Colorx 17.0.33 update is
  cust-safe (replaces existing /oem app; 0 services, no boot receiver);
  confirmed Documents has 94 services (no boot receiver); updated live-lyrics
  note to upstream v4.5.3 (C17) vs collected v3.7.3; added section 0 bottom
  line and 4.1 non-candidates. Report + STATE only; no device/tree change.
- 2026-11-05 V8-image pass (this pass):
  `dump.erofs --path=/ --ls .../DNA_V8_MERGED/images/system.img` -> merged
  rootfs; enumerated my_stock (58/49), my_product (7/14), non_overlay (OBrain);
  computed donor→V8 diff; 6 of the 8 /oem apps are duplicated in /my_stock.
  Corrected: TASK-003 DID remove ColorfulEngine; V8 lacks it. AssistantScreen is
  in V8 (TASK-003 removed it from the older tree). AISeal/ColorAccessibilityAssistant/
  BeaconLink/OBrain are in V8, not missing. V8 lacks AIUnit/speechassist/
  AIMemory/Shortcuts/dmp/OcrScanner/AIPaper. Added §2.5 inventory and §6
  correction; rewrote §7 to lean 708 M vs fallback 841 M; added web notes
  (Rove24 C17 restore, FCMFix/coogle, CN C17 app list, partition_order.xml).

## Result
**Lean cust (recommended, ≈708 M):** GCamera 225.8 + Gboard 67.8 (the only two
apps not in V8) + Metrolist 24.1 + FrostKeys 29.3 + IR Remote 36.1 +
Documents 125.7 + Weather 78.6 + Translate 108.1 + LiveAlert 12.7. The six
duplicates in the current /oem (Aod, ARCore, Colorx, DigitalWellBeing,
FileEncryption, OplusOperationManual, ≈133 M) are already in V8 `/my_stock`
and are dropped; keep them only for the ≈841 M fallback image.

**KSU:** only the four missing AI packages — AIUnit (`/my_stock/priv-app`),
HeyTapSpeechAssist (`/my_stock/priv-app`), AIMemory (`/my_stock/app`),
Shortcuts (`/my_stock/app`) — plus Battery, MiuiCamera, AOD, dt2w, live lyrics,
AiRetouchUnlock. Do **not** remove/disable any AI APK or feature XML already
in V8. **LSPosed:** ColorDuo, live-lyrics Bridge + Provider-Metrolist, Rove24
ColorOS-Assistant-Restore, Google search box, AiRetouchUnlock.

**Skip:** Notes (283 M), Music/Melody, Email (Gmail), Health, Browser/Pictorial,
stores/games, theme-space, wrong-SoC thermals, icon packs.
