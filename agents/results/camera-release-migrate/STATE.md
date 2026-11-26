# TASK camera-release-migrate — local copy + GitHub release

## State
task: camera-release-migrate
status: done
last_verified: 2026-11-13 16:25 — release `starlight-camera-vMax` published (not draft), target `release-showcase`, 7 assets, CHECKSUMS hashes match local files; local mirror at `/home/starlight/Projects/Starlight Camera/` (55+ files, hardlinked APKs to save disk).
next_step: none

## Log
- 16:10 created `/home/starlight/Projects/Starlight Camera/` with apk/, config/, libs/, src/, reports/, suggestions/, screenshots/, patches/, smali/, artifacts/, fix/, release/.
- 16:11 copied .51 APK, XML, both libs, src (16 files incl. StarlightTiff.java), reports (4), suggestions (11), patches (3), smali (3), artifacts (17), fix (manifest, README, 4 payload files).
- Disk was full; hardlinked duplicate APKs from the repo fix/artifacts folders (`ln`) so no extra space used.
- 16:15 README credits updated (LMC/Hasli, Tensei/@maxmaxim59, Google, Prashant, Starlightmii, DeepSeek/Gemini/Claude).
- 16:20 `gh release create` had left a draft; uploaded APK + both libs + source zip + CHECKSUMS + README, then published via `gh release edit --draft=false --tag starlight-camera-vMax --target release-showcase`.
- 16:25 verified: tag `starlight-camera-vMax` -> 2ba613fb6fb90d3fa6355dbaffe9b2656162956e; 7 assets; downloaded CHECKSUMS matches local SHA-256.
- No git commit, no report pushed.

## 2026-11-13 16:40 — cleanup pass
- PC: removed old camera APKs (.24/.26/.30/.34/.37/.38/.43/.48/.49 + generic .apk + .idsig) from repo artifacts and the migrated `artifacts/` copy; removed .48/.49 from both fix/files dirs; removed `/home/starlight/Downloads/Starlight-Camera-vMax.49.apk`; deleted `/tmp/recover37` (7.0G tmpfs), `/tmp/tiffsrc`, scratch files.
- PC kept: `.51` (3 hardlinks, one inode), XML, both libs, sources, reports, `lmc_archive/` (1.7G backup, untouched).
- Disk: 0 -> 1.9G free on /; /tmp 7.5G -> 97M used.
- Phone (adb, no root): removed `/sdcard/Download/Starlight-Camera-vMax.49/`, `Starlight-Camera-v2.0.apk`, `TenSei-Upscale.apk`; kept latest `.51` (renamed `Starlight-Camera-vMax.51.apk`, hash `cda6344a...`).
- Phone: deleted 84 `Upscaled_*` files in DCIM (939M), 5 `*.RESTORED.mp4` temp files (79M), `Upscaled_*` in `Pictures/Raw` (39M). DCIM 169 -> 84 files; MediaStore rescan confirms 0 Upscaled images/videos.
- Phone kept: installed app, both `Starlight_Master.xml`, `Starlight_EOS_R10_DSLR.so` in `LMC8.4/` and `StarlightCamera/`, AWB/Noise CSS, `Pictures/TenSei` (96M, not requested).
- No reboot, no git commit.
