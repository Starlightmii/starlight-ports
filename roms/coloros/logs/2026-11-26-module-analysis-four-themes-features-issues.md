# Starlight ColorUI 17 — module analysis: four upstream theme modules, how it works, features and issues

- Date: 2026-11-26
- Device: `dd89fda1`, CPH2573 / CPH2573IN, ColorOS 17 / Android 17 / SDK 37
- Method: three parallel subagents (local source discovery, live read-only device inspection, source/log issue catalog). No files were changed by the research; this document is the only new artifact.

## 1. Scope and bottom line

The user asked: explore our module issues, find how it works, and document what features we got from "those 4 ColorOS UI theme modules".

**Answer:** the "four" are four separate upstream Magisk/KernelSU theme zips by **KayokoProject / FifthSnow** (`id=ColorUI`, `name=ColorUI 17.0...`), downloaded to `/home/starlight/Downloads/` and unpacked to `/tmp/opencode/colorui_merge/{base,v1,v2,v3}/`. They are **not** four installed modules today. They were merged into the single unified module `starlight_colorui_unified` v2.0 and became **seven switchable theme sets**.

Evidence: `/tmp/opencode/colorui_merge/build_unified.py:361`:

> "Merge the four ColorUI 17 KayokoProject/FifthSnow theme zips into one Starlight module with a Starlight banner."

Do not confuse these with the four Starlight-built RROs (`com.starlight.overlay.about`, `com.starlight.hold.stock|starlight|galaxy`). Those are branding/hold-video overlays, not the ColorOS theme modules.

## 2. The four upstream ColorOS UI theme modules

| # | Source zip | Extracted folder | Version / versionCode | Maps to unified theme set(s) |
|---|---|---|---|---|
| 1 | `/home/starlight/Downloads/ColorUI 17.0 @KayokoProject - @FifthSnow.zip` (49,926,825 B, sha256 prefix `f32fd7e047a0973535d673fe…`) | `/tmp/opencode/colorui_merge/base/` | `17.0.0.1` / `17001` | `base` |
| 2 | `/home/starlight/Downloads/ColorUI 17.0 @KayokoProject - @FifthSnow(1).zip` (82,211,695 B, prefix `1a35a8fd5140f2e85e6c505a…`) | `/tmp/opencode/colorui_merge/v1/` | `17.0.0.3` / `17003` | `v1`, `v1_setting`, `v1_systemui` |
| 3 | `/home/starlight/Downloads/ColorUI 17.0 @KayokoProject - @FifthSnow(2).zip` (152,761,842 B, prefix `eaa5e7d6db74957f212bb6c0…`) | `/tmp/opencode/colorui_merge/v2/` | `17.0.0.2` / `17002` | `v2` |
| 4 | `/home/starlight/Downloads/ColorUI 17.0 @KayokoProject - @FifthSnow(3).zip` (116,984,134 B, prefix `14bf1383d22ffa6a94dc60b7…`) | `/tmp/opencode/colorui_merge/v3/` | rewrite `17.0.0.4 | $season $season_icon` / `17004` | `material`, `normal`, plus default active overlays, wallpapers, bootanimations, sounds |

All four zips contain a full flashable module layout (`META-INF/com/google/android/update-binary`, `module.prop`, `customize.sh`, `post-fs-data.sh`, `system.prop`, `banner.jpg`). Their `module.prop` text is byte-for-byte identical to the extracted folder copies.

Final unified module:

- Source: `/home/starlight/Projects/Starlight Ports/roms/coloros/fixes/starlight-colorui-unified/`
- Current release: `release/Starlight-ColorUI-Unified-v2.0.zip` (564,502,566 B, sha256 `a988cb71eea30766ae188ce7528bba3d616a8e5c08f61b88a645f741f9ec207b`)
- Earlier release: `/home/starlight/Projects/Starlight Ports/release/Starlight-ColorUI-Unified-v1.0.zip`

No other ColorUI/theme module zips exist in the searched locations. `/home/starlight/Downloads/starlight_ui_kit.zip` is only SVG design assets, and `/tmp/opencode/starlight-under50/` is just a copy of the unified module for AI handoff.

## 3. How the unified module works

### 3.1 Merge/build

`/tmp/opencode/colorui_merge/build_unified.py` produced the unified source tree:

- Copied all four variants' overlay APKs, wallpapers, bootanimations and sounds.
- Because all four use the same RRO package names (`com.android.launcher.overlay`, `com.android.systemui.overlay`, `com.android.settings.overlay`, etc.), only one set can be active at a time. The inactive sets live in `assets/theme/`.
- Split v1 into three non-colliding sets (`v1`, `v1_setting`, `v1_systemui`) and v3 into two (`material`, `normal`).
- Added a fixed Starlight module banner and later the glass WebUI.

Verification: every APK in `assets/theme/` and `system/product/overlay/` matches an upstream APK byte-for-byte, except the four Starlight-built RROs. Wallpapers and bootanimation zips also match source zips exactly.

### 3.2 Theme switching

`ctl.sh:200-212` implements `theme NAME`:

1. Removes the currently active theme APKs from `system/product/overlay/`: `Launcher.apk`, `SystemUI.apk`, `Setting.apk`, `Battery.apk`, `BatteryColors.apk`, `Notificationmanager.apk`, `PhoneManager.apk`, `BannerSet.apk`.
2. Copies `assets/theme/<NAME>/*.apk` into `system/product/overlay/`.
3. Writes `theme=<NAME>` to `/data/adb/starlight_colorui/config.conf`.
4. Sets `reboot_needed`.

The seven choices are `material | normal | v1 | v1_setting | v1_systemui | v2 | base` (`ctl.sh:202`, `webroot/app.js:22-30`).

### 3.3 Runtime RRO mechanism

Starlight-added overlays are **non-static** (`android:isStatic="false"` in `rro/build.sh:50`), so `cmd overlay enable/disable` works at runtime. Static RROs are immutable (`mIsMutable=false`) and cannot be toggled.

| Package | File | Live state | Priority | Target |
|---|---|---|---|---|
| `com.starlight.overlay.about` | `StarlightHold*` sibling `StarlightAbout.apk` | enabled | MAX | `com.android.settings`: About background/video frame/placeholder, `brand_logo`, `about_phone_already_last_version` |
| `com.starlight.hold.galaxy` | `StarlightHoldGalaxy.apk` | enabled | MAX | `raw/about_device_easter_egg_video` |
| `com.starlight.hold.stock` | `StarlightHoldStock.apk` | disabled | MAX | same raw video |
| `com.starlight.hold.starlight` | `StarlightHoldStarlight.apk` | disabled | MAX | same raw video |

`apply_hold()` disables all three hold RROs then enables the selected one (`ctl.sh:70-76`). `apply_about()` toggles branding (`ctl.sh:78-85`). `service.sh` re-applies saved states on boot.

Live device confirmation: all four show `mIsMutable=true` and priority MAX; the static `PuiTheme*` and base theme overlays show `isStatic=true`, `mIsMutable=false`.

### 3.4 Wallpaper bind

- Bind target: `/my_product/decouping_wallpaper/common/wallpaper_group/00_ColorOS15/ColorOS1506.mp4` (`ctl.sh:7`).
- Source of truth: `/data/adb/starlight_colorui/wallpaper.mp4`.
- Boot: `post-fs-data.sh` bind-mounts it.
- Live refresh: `bind_live()` uses `nsenter -t $(pidof zygote64) -m` to umount/remount inside zygote's mount namespace (`ctl.sh:91-98`), because a root-namespace bind alone is not visible to Settings.
- `refresh()` then force-stops Settings and relaunches `.Settings$MyDeviceInfoActivity` / `.Settings` / `DEVICE_INFO_SETTINGS` (`ctl.sh:100-115`).

### 3.5 WebUI ↔ backend bridge

Nova/KernelSU `ksu.exec(cmd)` returns only the **last non-empty output line** (`cq6.exec → s03.B`). Therefore `ctl.sh status` prints readable lines plus a final `flat=<base64>` line (`ctl.sh:193-199`); `webroot/app.js:98-116` decodes it with `atob`.

`webui=true` in `module.prop` is informational only; Nova enables WebUI from the existence of `webroot/index.html`. Banner is `banner=banner.png` and is independently cached by the manager (`module.prop:7`, `manifest.yaml:31-33`).

### 3.6 Boot-time application

- `post-fs-data.sh`: wallpaper bind, SELinux context fix (`system_file:s0`), reboot flag clear.
- `service.sh`: re-applies RRO states.
- `customize.sh`: install-time persistence setup.
- `action.sh` / `switch.sh`: wrappers to `ctl.sh`.

## 4. Features inherited from the four upstream modules

### 4.1 Seven switchable theme sets

| Set | Source | Distinctive APKs |
|---|---|---|
| `base` | base (`17001`) | `Launcher.apk` 8,339 B, `SystemUI.apk` 12,789 B |
| `material` | v3 (`17004`) Material You | `Launcher.apk` 107,107 B, `Setting.apk` 40,416,485 B, `SystemUI.apk` 17,463 B |
| `normal` | v3 (`17004`) Normal | `Setting.apk` 40,395,521 B, `SystemUI.apk` 12,789 B, `Launcher.apk` 110,739 B |
| `v1` | v1 (`17003`) | `BannerSet.apk` 25,068,287 B, `BatteryColors.apk`, `Launcher.apk`, `PhoneManager.apk`, `Notificationmanager.apk`, `Battery.apk` |
| `v1_setting` | v1 (`17003`) | `Setting.apk` 25,085,153 B instead of `BannerSet.apk` |
| `v1_systemui` | v1 (`17003`) | `SystemUI.apk` 17,463 B instead of `Setting.apk` |
| `v2` | v2 (`17002`) | `BannerSet.apk` 27,218,691 B, `Launcher.apk` 110,739 B, `SystemUI.apk` 12,789 B |

The WebUI labels are: Material You (`V3 cyan/lavender`), Normal (`V3 stock look`), V1 (`Legacy banner`), V1 Settings (`Legacy settings`), V1 SystemUI (`Legacy system UI`), V2 (`Alternate banner`), Base (`Minimal overlays`) — `webroot/app.js:22-30`.

### 4.2 Common PUI overlay set (present in all four variants)

These are always active and are not switched by `theme NAME`:

`PuiThemeBatteryHorizontal.apk`, `PuiThemeBatterySaveQSIcon.apk`, `PuiThemeBatteryVerticalIcon.apk`, `PuiThemeBluetoothBatteryIcon.apk`, `PuiThemeFlag.apk`, `PuiThemeLauncherAllAPPSContainerBackgroundColor.apk`, `PuiThemeOTACard.apk`, `PuiThemePluginColor.apk`, `PuiThemePuiNoLogIcon.apk`, `PuiThemeQSIconDimen.apk`, `PuiThemeQStitleRadius.apk`, `PuiThemeQuickPanelIcon.apk`, `PUIThemeRecorderIcon.apk`, `PuiThemeSettingsNoLine.apk`, `PuiThemeSmartSideBarDarkIcon.apk`, `PuiThemeStatusIcon.apk`, `PuiThemeSystemUIPluginColor.apk`, `PuiThemeSystemUISignalBool.apk`, `PuiThemeTaskIcon.apk`, `PuiThemeWallpapersPickIcon.apk`.

Live targets include `com.android.systemui`, `com.android.launcher`, `com.android.settings`, `com.coloros.smartsidebar`, `com.oplus.battery`, `com.oplus.systemui.plugins`, `com.oplus.wallpapers`. `PUIThemeRecorderIcon` is `STATE_MISSING_TARGET` because `com.google.android.apps.recorder` is not installed.

### 4.3 Wallpapers

| Unified name | Source zip | Original size | Live status |
|---|---|---|---|
| `base` | base | 47,695,583 B | available |
| `material` | v1 | 29,846,918 B | available |
| `big` | v2 | 123,478,176 B | available |
| `galaxy` | v3 | 27,458,098 B | available, default |
| `starlight` | v3 (`galaxy` copy) | ~27 MB | **removed by user request** — see §8 |

### 4.4 Boot animations

From v3: `oneplus` (`bootanimation.zip` 2,130,482 B + `rbootanimation.zip` 595,373 B) and `oppofx` (3,636,209 B + 381,929 B). `ctl.sh:259-270` copies them into `system/my_product/media/bootanimation/` and flags reboot.

### 4.5 UI sounds

Nine `.ogg` files from v3: `Usb.ogg`, `VolumePanelSound.ogg`, `critical_lowbattery.ogg`, `normal_lowbattery.ogg`, `slight_feedback.ogg` and four others. Toggle `sounds 0|1` moves them between `system/my_stock/media/audio/ui` / `system/product/media/audio/ui` and `$DATA/disabled/sounds` (`ctl.sh:117-140`).

### 4.6 Gestural navigation

`NavigationBarModeGestural/NavigationBarModeGesturalOverlay.apk` from v3 (12,644 B) targets `android`, category `com.android.internal.navigation_bar_mode`. Toggle `gestural 0|1` moves it in/out of `$DATA/disabled/gestural` (`ctl.sh:154-164`).

### 4.7 PUI toggle

`pui 0|1` moves all `PuiTheme*.apk` / `PUI*.apk` between `system/product/overlay/` and `$DATA/disabled/pui` (`ctl.sh:141-153`).

## 5. Features added by Starlight (not from the four zips)

1. Fixed module banner: `banner.png` (2,239,715 B, 1672×941), no banner-change command (`module.prop:7`, `manifest.yaml:33`).
2. Starlight About branding RRO: `com.starlight.overlay.about` with `"Developer: starlight"` string mapping.
3. Three runtime hold-video RROs: `stock`, `starlight`, `galaxy`.
4. Glass WebUI with 7 tabs: Dashboard / Theme / Wallpaper / About / Boot / Features / Advanced (`webroot/app.js:18-21`).
5. Chunked-base64 custom wallpaper import into `/data/local/tmp/Starlight/import` (`webroot/app.js:299-334`), no `/sdcard` dependency.
6. `flat=` base64 status bridge for Nova's last-line-only stdout.
7. `refresh` command that rebinds inside zygote64 and relaunches Settings About.
8. `apply`, `reboot`, `logs`, `status`, `feature`, `import`, `help` commands (`ctl.sh:287-318`).
9. Persistent config in `/data/adb/starlight_colorui/config.conf`.
10. Anti-bootloop safety: RROs kept inside the main module, not a separate module.

## 6. Current live device state

`getprop`: OnePlus `CPH2573` / `OP595DL1`, build `CPH2573_17.0.0.177(EX01)`, id `CP2A.260605.016`, Android 17 / SDK 37. `ro.appcompat_override.*` spoofs Pixel 6a / `bluejay` (API 36).

`/data/adb/starlight_colorui/config.conf`:

```text
bootanim=oneplus   pui=1          gestural=1     banner=custom:82.png
theme=material     about=1        wallpaper=starlight
sounds=1           hold=galaxy
```

Notes:

- `banner=custom:82.png` is a **stale leftover key** from before the banner-change feature was removed. It has no effect; the banner is fixed.
- `wallpaper=starlight` is also stale in the sense that its asset was just deleted, so `ctl.sh wallpaper starlight` now reports `Missing wallpaper asset`.
- Active theme set is `material` (v3 Material You APKs). Active hold is `galaxy`. About branding is on.

Live overlay states: all `PuiTheme*`, base theme overlays and `NavigationBarModeGestural` are enabled; Starlight About + HoldGalaxy enabled, HoldStock/HoldStarlight disabled.

## 7. Known issues / limitations / complaints

1. **Logo crop** — `webroot/index.html:257-270` uses `object-fit: cover` on a 48×48 `.brand-logo` with no padding; the 663×183 wide `logo.png` crops to "RLI". A square `logo_icon.png` candidate exists but is not integrated.
2. **Tab switcher conflict** — inline 4 demo tabs at `index.html:912-940` and the 7 real tabs at `app.js:18-21,240-254` both target `#tabs` (`index.html:808`). `app.js` wins at load, leaving dead demo tabs. CSS grid is fixed at 4 columns in inline HTML but app.js sets 7; glider width math is hard-coded.
3. **Box styling mismatch** — `index.html` never links `webroot/style.css`; it only uses inline `<style>`. `app.js` emits `liquid-card` / `control-item` / `liquid-switch` / `liquid-btn` classes defined only in that inline block. The old `style.css` focus ring/reduced-motion rules are orphaned.
4. **Nova last-line stdout** — fixed with `flat=` base64; without it cards showed `—` / Off / Disabled (`logs/2026-11-26-backend-flat-status-and-banner.md:3-7`).
5. **RRO static vs non-static** — static overlays are immutable and cannot be toggled; `cmd overlay fabricate` with file resources is broken (`SecurityException: commit failed`, `DeadObjectException`). Starlight RROs must stay non-static.
6. **SELinux context** — adb-pushed files into mounted paths get `adb_data_file:s0` and are silently skipped by PackageManager; zip install gives `system_file:s0`.
7. **Mountify anti-bootloop** — a separate RRO-only module triggered anti-bootloop; RROs must stay in the main module. Recovery: `ksud module enable mountify`.
8. **Screenshot / visual verification** — device keeps returning to launcher/other apps; framebuffer can be black due to lockscreen/NotificationShade. Headless Firefox preview used instead.
9. **About string not visually confirmed** — `cmd overlay lookup` still returns base `"ColorUI 17.0"`, though idmap mapping exists. Hold-video playback not visually confirmed.
10. **Boot logo ambiguity** — "boot logo" vs bootanimation unresolved; only bootanimation control exists.
11. **Custom hold video unsupported** — only built-in `theme|stock|starlight|galaxy`; arbitrary video requires rebuilding an RRO.
12. **Manager cache** — WebUI/banner can appear stale until Nova is force-stopped or device rebooted; `webui=true` prop has no effect.
13. **Action vs WebUI button confusion** — Nova distinguishes Action button from WebUI entry; both are present.
14. **Removed assets break rebuild paths** — see §8.

## 8. Removed assets (user request, 2026-11-26) and impact

The user explicitly asked to delete these from the module source and the AI handoff folder, and to remember it:

```text
assets/hold/stock.mp4
assets/hold/starlight.mp4
assets/about/placeholder.png
assets/about/logo.png
assets/about/background.png
assets/wallpapers/starlight.mp4
```

Current state: `assets/hold/` contains only `galaxy.mp4`; `assets/about/` is empty; `assets/wallpapers/` lacks `starlight.mp4`.

Impact:

- `rro/build.sh:2` uses `set -euo pipefail`; lines 79-82 copy `assets/about/{background,placeholder,logo}.png`, so `StarlightAbout.apk` cannot be rebuilt.
- `rro/build.sh:96,104-105` require `stock.mp4` and `starlight.mp4`; only the `galaxy` hold RRO is rebuildable.
- `ctl.sh:215-223` `wallpaper starlight` now hits `Missing wallpaper asset`, but `webroot/app.js:36` still offers it. `webroot/assets/thumbs/starlight.jpg` remains.
- The already-built RRO APKs and installed module still work; only source rebuilds and the Starlight wallpaper preset are affected.
- This removal is recorded in persistent memory at `/projects/starlight-ports/coloros17-starlight-module-asset-removals.md` — do not re-add without asking.

AI handoff folder after deletion: `/tmp/opencode/starlight-under50/starlight-under50.zip` (394 MB).

## 9. Evidence file index

- Upstream merge script: `/tmp/opencode/colorui_merge/build_unified.py`
- Upstream extracted modules: `/tmp/opencode/colorui_merge/{base,v1,v2,v3}/`
- Unified source: `/home/starlight/Projects/Starlight Ports/roms/coloros/fixes/starlight-colorui-unified/`
- Manifest: `manifest.yaml`
- Backend: `ctl.sh`, `post-fs-data.sh`, `service.sh`, `customize.sh`, `action.sh`, `switch.sh`
- RRO builder: `rro/build.sh`
- WebUI: `webroot/index.html`, `webroot/app.js`, `webroot/glass.js`, `webroot/style.css`
- Logs: `roms/coloros/logs/2026-11-26-*.md`
- Persistent memory of removal: `/projects/starlight-ports/coloros17-starlight-module-asset-removals.md`
