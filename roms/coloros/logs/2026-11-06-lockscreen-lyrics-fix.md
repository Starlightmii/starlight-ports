# 2026-11-06 — Lockscreen live-lyrics host diagnosis and safe fix

## State
task: lockscreen-lyrics-fix (ColorOS 17 sweetin, Live Lyrics Bridge 4.5.3 + Provider-Metrolist 1.2.1)
status: done
last_verified: `settings get system la_lyric_mode` -> `2`; dumpsys SystemUI -> `isLyricSupported=true`, `LyricModel(lines=[...])`, `topRightIconImmersive` present; user confirmed lyrics render on the lock screen
next_step: none — no further system changes; see `2026-11-06-live-lyrics-setup-guide.md`

## Result
The Starlight ColorOS 17 port already ships the native lyric host
(`SystemUIPlugin.apk` -> `com.oplus.systemui.plugins`, `LyricsRecyclerView`,
`MPImmersiveSectionViewModel`). It is not missing — it is feature-gated off by
the System setting `la_lyric_mode` (default `1` = off).

Working fix (one persistent setting, fully reversible):

```bash
adb shell su -c 'settings put system la_lyric_mode 2'
```

Then, with a song playing and the media card on the lock screen, tap the lyric
entrance icon at the top-right of the card. The native lyric page opens and
renders the timeline supplied by Metrolist. No reboot, no ROM edits, no
overlays, no image repack.

Revert: `adb shell su -c 'settings put system la_lyric_mode 1'`
(or `settings delete system la_lyric_mode`).

## Log
- 2026-11-06T02:20 adb devices -> dd89fda1 device (uid=0, Android 17, `CP2A.260605.016 Starlight build`)
- 2026-11-06T02:21 `pm path com.android.systemui` -> /system_ext/priv-app/SystemUI/SystemUI.apk
- 2026-11-06T02:21 pulled SystemUI.apk + SystemUIPlugin.apk to /tmp/opencode/lyrics, jadx-extracted classes
- 2026-11-06T02:23 `strings` scan -> SystemUI has only media-control lyric plumbing (`OplusMediaLyricData`, `LyricParser`), no keyguard lyric renderer
- 2026-11-06T02:24 SystemUIPlugin.apk -> `...shared.template.component.media.view.LyricsRecyclerView`, `MPImmersiveSectionViewModel`, `MPSectionViewModel` (host IS present)
- 2026-11-06T02:25 `cmd overlay list | grep -i lyric` -> no overlay
- 2026-11-06T02:26 read SystemUI prefs: `oplus_media_controller_config_sp.xml` -> `rus_lyric_enable_key` has only kugou-lite/gaana; `rus_lyric_entrance_key` has 6 CN players; no com.metrolist.music
- 2026-11-06T02:26 `dumpsys activity service com.android.systemui` -> `isLyricSupported=true` + `LyricModel(lines=[...])`; lyrics ARE delivered to SystemUI
- 2026-11-06T02:27 backup -> /data/DNA/v2_work/lockscreen-lyrics-fix-backup-2026-11-06/ (prefs + snapshot.txt; la_lyric_mode=null)
- 2026-11-06T02:29 decompiled gate: `MPSectionViewModel$lyricUiMode$1` = `!isLargeScreen && la_lyric_mode==2 && hasLyric && isLyricSupported`
- 2026-11-06T02:30 `settings put system la_lyric_mode 2` -> rc=0; `settings get system la_lyric_mode` -> 2
- 2026-11-06T02:33 lock screen media card shows lyric entrance icon (top-right); user tapped it
- 2026-11-06T02:36 user confirmed live lyrics are rendering on the lock screen
- 2026-11-06T02:40 final read-only check: la_lyric_mode=2, isLyricSupported=true, lyric timeline delivered
