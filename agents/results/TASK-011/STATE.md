## State
task: TASK-011 (FixVideos)
status: done
last_verified: `adb shell 'cd /data/DNA/DNA_V2_FINAL/vendor/etc && sha256sum <8 files>'` -> matches `FixVideos_X_Tg_Ig.zip`; `xmllint --noout` on pulled-back files -> OK; 0 active OMX.qcom avc/secure declarations
next_step: after the next image build/boot, play a video in Telegram and Instagram (acceptance check)

## Log
- 2026-11-02 18:45 found zip at `My Collected data/FixVideos_X_Tg_Ig.zip` (164081 B, sha256 0cd7529d…)
- 2026-11-02 18:46 unzip -l: 35 entries; vendor/etc media_codecs*.xml + vendor/build.prop + updater-script; title "DRM & HotSpot Patch Fix HOS 4 Beta 1" by MaxMaxim59
- 2026-11-02 18:47 diff zip XMLs vs tree /data/DNA/DNA_V2_FINAL/vendor/etc: 8 files differ, other 11 media XMLs byte-identical
- 2026-11-02 18:48 changes = comment out OMX.qcom.video.decoder.avc, avc.secure, mpeg2.secure, vp9.secure, hevc.secure (only avc in performance XMLs); 64 changed lines, no other content
- 2026-11-02 18:49 backups: /data/DNA/v2_work/fixvideos-backup-2026-11-02/vendor/etc + repo fix/backup/SHA256SUMS
- 2026-11-02 18:50 xmllint on all 8 fix XMLs -> OK
- 2026-11-02 18:51 config coverage: all 8 paths already 1x vendor_fs_config (0644 0 0) + 1x vendor_file_contexts (vendor_configs_file) -> no config edits
- 2026-11-02 18:52 pushed 8 files to /data/local/tmp/fixvideos; hashes matched
- 2026-11-02 18:53 applied cp/chown 0:0/chmod 0644/chcon vendor_configs_file to tree; device sha256 == source
- 2026-11-02 18:54 pulled back and xmllint OK; active avc decoder count 0 in all 8; primary codec count 22 -> 17
- 2026-11-02 18:55 `du -sk /data/DNA/DNA_V2_FINAL` = 10370778 (unchanged); uptime 147437 s (no reboot)
- 2026-11-02 18:56 fix record written (manifest.yaml, README.md, revert.sh, SHA256SUMS, backup/); roms/coloros/manifest.yaml updated; YAML parse OK
