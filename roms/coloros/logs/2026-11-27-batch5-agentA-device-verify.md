# Batch 5 / Agent A — post-install device verification (read-only) (2026-11-27)

Device `dd89fda1` (CPH2573IN / OP595DL1 / ColorOS 17, SDK 37), root adb, after the final install + reboot.
Module: `roms/coloros/fixes/starlight-colorui-unified/`.
Constraints honored: only `adb shell` read commands (`cmd overlay list/dump`, `dumpsys`, `settings get`, `getprop`, `ls`, `stat`, `cat`, `md5sum`, `ctl.sh status`), host `md5sum`/`unzip -l`, and local file reads. No edit, push, install, reboot, rebuild, `setprop`, `setv`, or file change on device/repo. Only this report was written.

All 12 prior batch logs (batch1 A1/A2/A3, batch2 A/B/C, batch3 A/B/C, batch4 A/B/C) were read first.

Post-install baseline confirmed: `config.conf` = `pui=1, gestural=1, hold=base, sounds=1, wallpaper=galaxy, mute=0, bootanim=rog, bootanim_style=rog, theme=v1_systemui`; `/my_product/media/bootanimation/bootanimation.zip` = 1,573,463 B (the centered ROG); `ctl.sh status` → `reboot_needed=0`, `mountify=1`, `about_clear=1`, `bind=1`.

---

## 1. Starlight overlay registration — PASS

`cmd overlay list --user current | grep -i starlight` → exactly **18** registered packages (9 `com.starlight.about.clear*` + 9 `com.starlight.hold*`). Exactly 2 enabled:

- `[x] com.starlight.about.clear.galaxy` (about.clear variant) ✔
- `[x] com.starlight.hold.base` (hold variant) ✔

All other 16 are `[ ]` disabled. This matches `wallpaper=galaxy` and `hold=base`. No PUI/fingerprint package is missing from registration.

## 2. PUI + theme overlays — PUI PASS, THEME MISMATCH

### PUI overlays
`cmd overlay list --user current`: **20 enabled** `PuiTheme*`/`PUI*` overlays (SystemUI battery/flag/QS/status/handle-bar, Settings OTA/no-line, Launcher task icon, smartsidebar, wallpapers, battery-save QS, plugin colors, etc.); 1 `--- com.google.android.apps.recorder.PUIThemeRecorderIcon` (target package absent). Sample `cmd overlay dump` base paths confirm they are the module APKs served from `/product/overlay`:

- `com.android.systemui.PuiThemeBatteryHorizontal` → `STATE_ENABLED`, `/product/overlay/PuiThemeBatteryHorizontal.apk`
- `com.android.systemui.PUIThemedHandleBarDimen` → `STATE_ENABLED`, `/product/overlay/PUIThemedHandleBarDimen.apk`
- `com.android.settings.PuiThemeOTACard` → `STATE_ENABLED`, `/product/overlay/PuiThemeOTACard.apk`

### Theme overlays (`cmd overlay dump`) vs `assets/theme/v1_systemui/*.apk`

| Package | State | mBaseCodePath | live md5 | expected for `v1_systemui` | verdict |
|---|---|---|---|---|---|
| `com.android.settings.overlay` | STATE_ENABLED | `/product/overlay/Setting.apk` | `09bee7500a9ff6c12d85c114e4f8dc73` | `BannerSet.apk` = `bda762e71059d7dc82aed77d2b72cd69` | **MISMATCH** (material APK live) |
| `com.android.systemui.overlay` | STATE_ENABLED | `/product/overlay/SystemUI.apk` | `85027046d36132728ec2c77958050196` | same | PASS |
| `com.android.launcher.overlay` | STATE_ENABLED | `/product/overlay/Launcher.apk` | `9bb102ae716a246b2907f0d0c0d8d727` | `3c3e82f0d78d20cb5f510dd43a87c302` | **MISMATCH** (material APK live) |
| `com.oplus.battery.overlay` | STATE_ENABLED | `/product/overlay/Battery.apk` | `106dca011ca1624a3248c9b0ac22e3db` | same | PASS |
| `com.oplus.notificationmanager.overlay` | STATE_ENABLED | `/product/overlay/Notificationmanager.apk` | `420477cbcf5b869598c6daf5a85a4a97` | same | PASS |
| `com.coloros.phonemanager.overlay` | STATE_MISSING_TARGET | `/product/overlay/PhoneManager.apk` | `1b6cdd1a0d6bca1181684365c67ad59c` | same hash | hash PASS, target `com.coloros.phonemanager` not installed → inert |

`/product/overlay/BannerSet.apk` **does not exist** on device; `dumpsys package com.android.settings.overlay` → `codePath=/product/overlay/Setting.apk`. Live `Setting.apk` (40,416,485 B) and `Launcher.apk` (107,107 B) are byte-identical to `assets/theme/material/`, not `v1_systemui`. So the configured theme is **not actually applied** on the Settings/Launcher resources despite `theme=v1_systemui`.

Root cause (read-only trace): module `system/product/overlay/` currently contains **both** `BannerSet.apk` (25,068,287 B, mtime 20:10, `bda762…` = v1_systemui) **and** `Setting.apk` (40,416,485 B, mtime 20:11, `09bee…` = material). Both declare the same overlay package `com.android.settings.overlay`, so package resolution picks `Setting.apk`. The 18:11 release zip bakes the material set (`unzip -l` shows `Setting.apk` 40,416,485 and `Launcher.apk` 107,107, **no `BannerSet.apk`**); `apply_theme()` (`ctl.sh:173-183`) does `rm -f` of all 8 theme APKs then copies the saved set, so a post-`apply_theme` reintroduction of `Setting.apk` (install/extract at 20:11) recreates the collision. `ctl.sh apply` calls `apply_theme` first (`ctl.sh:675`), but the stale duplicate survives on the installed module.

## 3. Custom UI sounds — PASS (present + enabled)

- `sounds=1`, `pui=1`, `gestural=1`; `/data/adb/starlight_colorui/disabled/sounds/` exists but is **empty** → nothing disabled.
- `/my_product/media/audio/ui` does not exist; module sounds land in `/product/media/audio/ui` (4 files) and `/my_stock/media/audio/ui` (5 files), all timestamped 20:11.
- All 9 device files are **md5-identical** to the module sources:

| Device path | md5 |
|---|---|
| `/product/media/audio/ui/Effect_Tick.ogg` | `c4dbe8c6b47162fe8f5b0adde8431b19` |
| `/product/media/audio/ui/Lock.ogg` | `5fdf1a4e1be9a1368666c2cc3df369e4` |
| `/product/media/audio/ui/LowBattery.ogg` | `6704e90546a4dbf225633e5a31ef1d46` |
| `/product/media/audio/ui/Unlock.ogg` | `55a313ab1282341b2fd0c35e36fe6d9c` |
| `/my_stock/media/audio/ui/Usb.ogg` | `f948ca14f13484306a48e6e1b6c98ee7` |
| `/my_stock/media/audio/ui/VolumePanelSound.ogg` | `14f17553348ecf74d8fdc438263e961c` |
| `/my_stock/media/audio/ui/critical_lowbattery.ogg` | `6704e90546a4dbf225633e5a31ef1d46` |
| `/my_stock/media/audio/ui/normal_lowbattery.ogg` | `3216f648a56e83720b1759fb030a8f2b` |
| `/my_stock/media/audio/ui/slight_feedback.ogg` | `473a824f634dccbade78593588fd076f` |

Sounds are actually present and enabled; no sound file is in `disabled/sounds`.

## 4. Gestural navigation — PASS (applied)

- `gestural=1`; no `disabled/gestural/` directory → the module's `NavigationBarModeGestural/` is active.
- APK present in module `system/product/overlay/` and merged at `/product/overlay/NavigationBarModeGestural/NavigationBarModeGesturalOverlay.apk`; both md5 `e3622923e34603b1d84046bfd52daa92` (12,644 B).
- `cmd overlay dump com.android.internal.systemui.navbar.gestural` → `STATE_ENABLED`, `mBaseCodePath=/product/overlay/NavigationBarModeGestural/NavigationBarModeGesturalOverlay.apk`, target `android` / `framework-res.apk`. `com.android.internal.systemui.navbar.threebutton` → `STATE_DISABLED`. (It does not appear in `cmd overlay list --user current` because it is a framework-target system overlay; `dump` is the authoritative state check.)
- `settings get secure navigation_mode` = **2** (gestural); `settings get system navigation_mode` = `null`. Verdict: gestural navigation is applied.

## 5. Reboot badge code-path trace — PASS

Real backend (`ctl.sh`): `need_reboot()` at `ctl.sh:86-88` writes `$DATA/reboot_needed`. Call sites are **only**:

- `theme` (`ctl.sh:474`)
- `bootanim frames` (`586`), `bootanim custom` (`611`), `bootanim NAME` (`632`)
- `feature` (`639-646`) — i.e. theme/bootanim/feature only

No `need_reboot` in `wallpaper` (`481`), `mute` (`515`), `hold` (`531`), `bootanim rebind` (`560`), `apply` (`675`), `refresh`, `verify`, `status`. `post-fs-data.sh:22` removes the flag every boot. WebUI on-device badge reads real `status` (`ctl.sh:449`). Mock/preview `app.js:185-188` now uses an exact verb matcher (`/ctl\.sh\s+([A-Za-z_-]+)/`), so `hold theme` no longer sets it. Live state: `/data/adb/starlight_colorui/reboot_needed` absent, `ctl.sh status` → `reboot_needed=0`. A wallpaper/hold/mute change will **not** create the badge; theme/bootanim/feature will.

## 6. Additional positive check

Installed hold/About RROs are the current silent rebuilds: device `StarlightHoldBase.apk` md5 `7651ffd74c1149b15fef1b717a6ab3ec` and `StarlightAboutgalaxy.apk` md5 `67d2e548381eec82e9a43fb0285e1ccc` are identical to the working-tree silent/bright-frame builds — the stale-zip RRO issue from batches 1–3 is resolved on this install.

---

## Exact remaining issues

1. **BLOCKING — `v1_systemui` theme not live.** Live `/product/overlay` serves material `Setting.apk` + `Launcher.apk` while config says `v1_systemui`; `BannerSet.apk` is absent live. Module overlay dir holds both `Setting.apk` (material) and `BannerSet.apk` (v1_systemui) with the same package name. Fix: normalize `system/product/overlay/` to exactly one theme set (remove `Setting.apk` for v1_systemui, restage all 6 `assets/theme/v1_systemui/*.apk`), repackage with that clean baseline, reinstall, reboot, then re-verify `cmd overlay dump com.android.settings.overlay | grep mBaseCodePath` shows `/product/overlay/BannerSet.apk` and both hashes match `assets/theme/v1_systemui/`.
2. **MINOR — `com.coloros.phonemanager.overlay` is `STATE_MISSING_TARGET`** (`com.coloros.phonemanager` not installed on this ROM), so the PhoneManager resource in every theme pack is inert. Not a defect of the module; no action needed unless the package is restored.
3. **MINOR — recursion trap:** because `apply_theme()` cleans then copies on every boot, any install/repackage that still ships a baked theme in `system/product/overlay/` will reintroduce a duplicate of a different set. `package.sh` must ship a single known set (or no staged theme at all) to prevent this recurring.

Checks 1, 3, 4, 5 and the RRO freshness check PASS. No edits, installs, reboots or rebuilds were performed.
