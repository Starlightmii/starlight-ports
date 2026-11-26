# 2026-11-06 — Live Lyrics release: app-only / flash-only path

## State
task: live-lyrics-app-only
status: done
last_verified: release re-checked 2026-11-06: 5 assets present and valid (`unzip -t` rc=0 for all 4 APK/ZIP; APK versions Bridge 4.5.3/148, Provider 1.2.1/4, Metrolist 13.6.3/152); module zip 2901 B sha256 c50c7e0a..., guide 7120 B sha256 0bc7d03c...; guide and body clarified that LSPosed is not bundled; no reboot performed
next_step: none — release published and re-verified; optional: commit the guide source (module zip is gitignored via `*.zip`)

## Result
Bridge 4.5.3 has no `la_lyric_mode` toggle in its Settings UI and no
`WRITE_SETTINGS` / boot receiver, so the adb step was not replaceable through
the Bridge app. Added a standalone KernelSU/Magisk module that sets the setting
at boot instead.

Module: `starlight_livelyrics_enable` / "Starlight LiveLyrics Enabler" v1.0
Asset: `Starlight-LiveLyrics-Enable-v1.0.zip`
Source/staging: `release/assets/live-lyrics-v1.0/`
Guide: `release/docs/live-lyrics-guide.md` (published as `LIVE-LYRICS-SETUP-GUIDE.md`)

## Log
- 2026-11-06T02:45 fetched release `live-lyrics-v1.0` via gh: 4 assets (Bridge 4.5.3, Provider-Metrolist asset v4.5.3 = app 1.2.1, Metrolist 13.6.3, guide)
- 2026-11-06T02:46 jadx Bridge 4.5.3 -> no `Settings.System` calls, no `la_lyric_mode`; manifest has no WRITE_SETTINGS and no boot receiver. Bridge Settings only styles the page.
- 2026-11-06T02:48 inspected SystemUIPlugin -> `C0894g.a(int)` writes `la_lyric_mode`; top-right icon path can write 2, but it is gated by immersive state and is not a dependable pre-enable path.
- 2026-11-06T02:52 built module files: module.prop, service.sh, action.sh, uninstall.sh, README.md
- 2026-11-06T02:53 `sh -n` all scripts; mock tests: sets 2, idempotent, fallback without `--user`, opt-out flag respected, action re-applies, uninstall sets 1
- 2026-11-06T02:54 rewrote `release/docs/live-lyrics-guide.md` with app-only/flash-only primary path and adb optional path
- 2026-11-06T02:55 built `Starlight-LiveLyrics-Enable-v1.0.zip` (2901 bytes)
- 2026-11-06T02:56 uploaded module + updated guide to release with gh (`--clobber`); edited release body with app-only instructions
- 2026-11-06T02:57 re-downloaded both assets and verified zip structure/hashes; release body and labels verified via `gh release view`
- 2026-11-06T02:58 pushed service.sh to `/data/local/tmp` and ran it on the connected device as root (no reboot): exit 0, setting stayed 2; removed temp file

- 2026-11-06T03:01 re-checked release: all 5 assets downloaded; sha256 Bridge 06a52a5c..., Provider 26a55e32..., Metrolist 774bb4ff..., module c50c7e0a..., guide b501b55e... (pre-edit)
- 2026-11-06T03:02 `unzip -t` rc=0 for Bridge APK, Provider APK, Metrolist APK and module zip; APK manifests -> Bridge 4.5.3 (148), Provider 1.2.1 (4), Metrolist 13.6.3 (152); module contains module.prop/service.sh/action.sh/uninstall.sh/README.md
- 2026-11-06T03:03 edited guide + release body to state LSPosed is a separate, unbundled prerequisite; republished guide (sha256 0bc7d03c...) and release notes
- 2026-11-06T03:04 re-downloaded guide -> hash matches local 0bc7d03c...; release body checks pass; module asset unchanged (c50c7e0a...)
