# Starlight ColorUI Unified + About-banner custom video — 2026-11-26

Nothing was flashed or installed on the device. All work is source/archive only.

## 1. Unified ColorUI module (all four themes in one)

- Source tree: `roms/coloros/fixes/starlight-colorui-unified/`
- Flashable zip: `release/Starlight-ColorUI-Unified-v1.0.zip`
- Size: **491,036,809 B**; SHA-256 `7b6e5eecd68224137e636e29974ec862a0024fd1f009fd33ab179122b58c32ef`
- Module id: `starlight_colorui_unified` (unique — does not collide with upstream `ColorUI`)
- Banner: Starlight banner from `starlight-about-branding/assets/banner.png`

### Why one module can hold all four
The upstream variants share the same RRO package names (`com.android.launcher.overlay`,
`com.android.systemui.overlay`, `com.android.settings.overlay`, etc.), so only one set
can be active at a time. The module stores every variant under `assets/theme/` and
copies one set into `system/product/overlay/` when selected.

### Contents
- 28 active overlay APKs (all distinct RRO package names, no collisions)
- All four wallpapers under `assets/wallpapers/`: `base.mp4` 47.7 MB, `material.mp4` 29.8 MB, `big.mp4` 123.5 MB, `galaxy.mp4` 27.4 MB (default active)
- All nine v3 `.ogg` UI sounds
- Both bootanimation sets (OPPO Find X / OnePlus ColorOS)
- All eight blur/OEM props from upstream
- Date-based gacha/season in `module.prop` description (uses `date +%d`, no `$RANDOM`, because KSU uses ash)
- `post-fs-data.sh` bind-mounts the selected wallpaper; it umounts the old mount first

### Switcher
```
sh /data/adb/modules/starlight_colorui_unified/switch.sh theme material|normal|v1|v1_setting|v1_systemui|v2|base
sh /data/adb/modules/starlight_colorui_unified/switch.sh wallpaper base|material|big|galaxy
sh /data/adb/modules/starlight_colorui_unified/switch.sh bootanim oneplus|oppofx
```
`v1_setting` and `v1_systemui` restore the two v1 choices that would otherwise collide
(Setting vs BannerSet, BatteryColors vs SystemUI). Requires Mountify (documented dependency).
No keybox/keystore/boot-state/appcompat changes.

### Verification (3 general subagents, read-only)
1. Zip CRC PASS, 126 entries, size/hash match manifest, all required root files present, no duplicate names, no empty regular files, `PUIThemeRecorderIcon.apk` and both new v1 theme dirs present.
2. `sh -n` passes on all scripts; 28 active overlay packages distinct; no duplicate RRO packages in any theme dir; switch options all have assets; no integrity-related references.
3. Coverage audit: every upstream overlay variant, all four wallpapers, all nine sounds, both bootanimations and gacha behavior are present; `v1 Setting.apk` was added after the first audit.

## 2. About-banner custom video (accessibility helper v1.2)

- Source: `roms/coloros/fixes/starlight-about-branding/helper/`
- Built APK: `assets/StarlightAboutLink.apk` (also `helper/build/StarlightAboutLink.apk`)
- Size 16,887 B; SHA-256 `2de4635c2f1d132dbf3b6a7af2fd0cb5c5a8f7c0b867865063da559576c5929b`
- Signed with the existing Starlight debug keystore; apksigner v2/v3 verified
- Built with fetched `aapt2` 8.13.2, `r8` 8.13.25 and Robolectric `android-all` 14 jar (no full SDK needed)

### Feature
- Triple tap (3 clicks within 900 ms) on the About banner node opens a gallery video picker (`ACTION_GET_CONTENT`, `video/*`).
- The chosen URI gets a persistable read grant and is stored in `about_prefs` / `custom_video_uri`.
- The service adds a looping `VideoView` using `TYPE_ACCESSIBILITY_OVERLAY` positioned at the banner's screen bounds — no root or `SYSTEM_ALERT_WINDOW` needed.
- Overlay is removed when Settings loses foreground (helper now listens to window-state changes from all packages; the old `packageNames` restriction was removed).
- The existing `Developer: starlight` pill still opens the GitHub profile, debounced as before.
- `apply.sh` installs/upgrades the helper with `pm install -r`; no reboot needed.

### Verification (3rd subagent)
- Source manifest versionCode 3 / versionName 1.2, `VideoPickActivity` declared.
- APK hash matches manifest and README; signing verified.
- Code review confirmed triple-tap, picker, persistable URI, SharedPreferences, overlay VideoView, GitHub behavior and overlay removal.
- Caveat: background activity-start restrictions may affect launching the picker on some OEM builds; needs one live test after `apply.sh`.

## Live install & verification (2026-11-26)
- Unified module installed via `ksud module install` (Mountify present), old `ColorUI` 17.0.3 (17003) uninstalled, rebooted.
- After reboot: modules = `mountify`, `rezygisk`, `starlight_colorui_unified`, `zygisk_lsposed`. Old `ColorUI` gone.
- Overlays: static RRO overlays applied (policy=product, STATE_ENABLED, valid idmaps; `cmd overlay` listing marks them `[x]` but they are enabled static overlays).
- Wallpaper: `post-fs-data.sh` bind-mounts `active_wallpaper.mp4` (galaxy, 27,458,098 B) over the About video path — verified in mountinfo.
- Banner: cropped user image (864×576, 804 KB) active as `banner.png`.
- The About-banner helper v1.2 APK is built but not yet installed (applies via `scripts/apply.sh`).
- Not flashed, no data wipe.

### Module settings upgrade (action page)
- Added an aesthetic ANSI "settings" action page with a **Wallpaper Video Banner** section, defaults shown, and immediate-apply commands:
  - `action.sh wallpaper base|material|big|galaxy` (default video presets)
  - `action.sh wallpaper custom /sdcard/video.mp4` (custom video)
  - `action.sh banner /sdcard/banner.png` (custom module banner image)
  - `action.sh theme …`, `action.sh bootanim …`, `action.sh status`
- Fixed install perms (`chmod` instead of the `set_perm` that errored `chown: 0`); scripts install as 0755.
- Verified on device: perms 0755, action menu renders, `switch.sh wallpaper big` swaps to the 123.5 MB video and back to galaxy (default). Reinstalled, rebooted, active module confirmed with the settings page live.
- Added an interactive volume-key wallpaper menu (`action.sh wallpaper`): picks base/material/big/galaxy, idle-exits after 15 s (toybox sed rejected `\|`, so key detection now uses `case` matching). Arg-based commands remain for theme/bootanim/custom banner and custom wallpaper path.

### WebUI / gallery-import limitation (superseded)
This earlier claim was wrong. SukiSU Nova's WebUI exposes a `ksu` JavaScript bridge (`exec`, `moduleInfo`, `toast`, file chooser). v2.0 ships a full glass WebUI that runs `ctl.sh` through `ksu.exec` and imports gallery files via chunked base64. The About-helper triple-tap is deferred by user request; the WebUI owns banner/video changes. See `2026-11-26-starlight-colorui-v2-webui-and-rro.md`.
