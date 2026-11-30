# State — deep-collect AI / Google / account apps

## State
task: coloros17-sweet-17.0.0.181-live — app deep-collect phase 2
status: done
last_verified: `ls apps/oplus/*.apk | wc -l` -> 51 ; `ls apps/google/*.apk | wc -l` -> 30 ;
  `find apps -size +99M` -> only pre-existing OplusCamera.apk (191 MB) and Settings.apk (279 MB) ;
  `ruby -ryaml` -> manifest.yaml parses + loads (apps_oplus.count=51, apps_google.count=30) ;
  `find . -type f | wc -l` -> 26124 ; `du -sh apps` -> 2.1G
next_step: none for collection. Open items: decide whether to re-pull OplusCamera/Settings under a
  raised cap or keep as-is; optionally collect `/product/overlay/Setting.apk` provenance note.

## Log
- 2026-11-29 confirmed AICore.apk = com.google.android.aicore via privapp XML + UTF-16 manifest strings
- 2026-11-29 confirmed AIUnit.apk = com.oplus.aiunit, aiassistant.apk = com.oplus.aiassistant
- 2026-11-29 pulled 20 AI/account APKs -> apps/oplus, 30 Google APKs -> apps/google (all ok)
- 2026-11-29 wrote apps/_skipped_large.txt (9 over-cap + 20 /data/app + absent packages)
- 2026-11-29 wrote apps/APPS-MANIFEST-2026-11-29.tsv (50 rows + header)
- 2026-11-29 flattened duplicate nesting in permissions/, vintf/, init/product-core/, overlays/,
  config/sysconfig/ (188 moves, 0 conflicts); vendor keeps legit `sku_sweet/` subdir
- 2026-11-29 README sections 1/1b + table row updated; manifest.yaml special_collection updated
- 2026-11-29 appended Phase 2 section to logs/2026-11-29-deep-collect.md
- no device writes, no commits
