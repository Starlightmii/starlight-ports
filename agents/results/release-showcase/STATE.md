# State

task: release-showcase
status: done
last_verified: 2026-11-05 — branch `release-showcase` at fbc5e4e856fc914123922e3e2b4e7226465f05ac; `git diff --name-only main..HEAD` = exactly 17 files, all under `release/`; `main` still 0be9844; working tree status identical to pre-branch except `?? release/` is gone.
next_step: none

## Result
- Branch: release-showcase (created from main @ 0be9844)
- Commit: fbc5e4e856fc914123922e3e2b4e7226465f05ac
- Commit message: `[release] add: Starlight ColorOS 17 showcase README, screenshots and SVG art`
- Not pushed (no remote configured).
- The 5.74 GB ZIP was NOT committed; referenced only.
- release/ total size: 4.7 MB.

## Log
- 2026-11-05 git status: main had many uncommitted changes (preserved, not committed)
- 2026-11-05 adb devices -> dd89fda1 device sweetin M2101K6I
- 2026-11-05 adb getprop ro.build.display.id -> CP2A.260605.016 Starlight build
- 2026-11-05 captured 6 screenshots via adb exec-out screencap -> release/assets/screenshots/
- 2026-11-05 screenrecord 20 s 720x1600 -> ffmpeg crf30 -> release/assets/screen-recording/starlight-demo.mp4 (993 KB)
- 2026-11-05 created 3 SVGs; xml parse OK; rsvg-convert render OK
- 2026-11-05 unzip -l final ZIP -> META-INF + images/{super,cust}.img.zst + boot/dtbo/vbmeta/vbmeta_system + SHA256SUMS
- 2026-11-05 sha256sum final ZIP -> e7529ced36b59bea25ef0ba80a295d5c4c9c20a328ce8e4a44358b1e0b67392a
- 2026-11-05 git checkout -b release-showcase; git add release/; commit fbc5e4e (amended once to fix README anchors)
- 2026-11-05 verified: git ls-tree HEAD release/ = 17 files; git status diff before/after = only removal of `?? release/`

## Notes
- Device temp recording left at /sdcard/starlight-demo.mp4 (9.4 MB, created by this task); no user files deleted.
- `release/README.md` uses local SVG refs and screenshots; external shields.io badges are the only remote images.
