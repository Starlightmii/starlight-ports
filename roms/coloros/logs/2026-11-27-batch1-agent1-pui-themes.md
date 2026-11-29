# Batch 1 / Agent 1 — PUI theme visual + fingerprint overlay research (2026-11-27)

READ-ONLY investigation. No module files, device state, packages, zips or ROM files were modified.
Device `dd89fda1` (OP595DL1 / ColorOS 17 / SDK 37), KernelSU 3.0.0, Mountify installed and enabled,
root adb. No reboot was issued (another agent owns the device).

Module: `roms/coloros/fixes/starlight-colorui-unified/`

---

## 1. What a theme switch actually does

### Code path
- WebUI `THEMES` array: `webroot/app.js:92-100` (7 themes: material, normal, v1, v1_setting,
  v1_systemui, v2, base). Click handler: `webroot/app.js:453-459`. Gacha/random:
  `webroot/app.js:533-540`. Material-you toggle: `webroot/app.js:541-548`.
- Backend: `ctl.sh:424-436` (case `theme`). It:
  1. deletes `system/product/overlay/{Launcher,SystemUI,Setting,Battery,BatteryColors,Notificationmanager,PhoneManager,BannerSet}.apk` (`ctl.sh:427`);
  2. copies every `assets/theme/<name>/*.apk` into `$MODDIR/system/product/overlay/` (`ctl.sh:428-430`);
  3. writes `theme=<name>` to `/data/adb/starlight_colorui/config.conf` and sets `reboot_needed` (`ctl.sh:431`).
- `service.sh:13-16` runs `ctl.sh apply` twice + `verify` on every boot. **`ctl.sh apply` (`ctl.sh:616-620`)
  does NOT apply the theme** — it only runs wallpaper / hold / about / bootanim / feature logic.
  So a WebUI "Apply" press does not restore/re-copy theme APKs; only a theme click does.
- `post-fs-data.sh:39-41` only relabels overlay APKs; no overlay enable/disable logic there.

Per-theme files copied (from `assets/theme/<theme>/`):

| Theme | APKs copied into `system/product/overlay/` |
|---|---|
| base | Launcher, SystemUI |
| material | Battery, Launcher, Notificationmanager, PhoneManager, Setting, SystemUI |
| normal | Battery, Launcher, Notificationmanager, PhoneManager, Setting, SystemUI |
| v1 | BannerSet, Battery, BatteryColors, Launcher, Notificationmanager, PhoneManager |
| v1_setting | Battery, BatteryColors, Launcher, Notificationmanager, PhoneManager, Setting |
| v1_systemui | BannerSet, Battery, Launcher, Notificationmanager, PhoneManager, SystemUI |
| v2 | BannerSet, Launcher, SystemUI |

All of these are **static RROs** (`aapt2 dump badging` shows `isStatic='true'`, versionCode=1),
compiled against SDK 31/12, with fixed package names:

- `Launcher.apk` → `com.android.launcher.overlay` → target `com.android.launcher`
- `SystemUI.apk` **and `BatteryColors.apk`** → `com.android.systemui.overlay` → target `com.android.systemui`
- `Setting.apk` **and `BannerSet.apk`** → `com.android.settings.overlay` → target `com.android.settings`
- `Battery.apk` → `com.oplus.battery.overlay` → target `com.oplus.battery`
- `Notificationmanager.apk` → `com.oplus.notificationmanager.overlay`
- `PhoneManager.apk` → `com.coloros.phonemanager.overlay`

Because the overlay **package names are identical across themes**, `cmd overlay list --user current`
always shows the same `[x] com.android.settings.overlay`, `[x] com.android.systemui.overlay`,
`[x] com.android.launcher.overlay` regardless of the selected theme. `overlay list` is therefore
**not a valid check** for whether a theme changed. The only reliable checks are:
`cmd overlay dump com.android.settings.overlay | grep mBaseCodePath` (filename differs: `Setting.apk`
vs `BannerSet.apk`) and `md5sum` of the APK in `/product/overlay`.

### Live device evidence
- `/data/adb/starlight_colorui/config.conf`: `theme=v1_systemui`, `bootanim=rog`, `pui=1`.
- `starlight.log` shows the whole batch: `19:06 material`, `19:24 normal`, `19:26 v1`,
  `19:29 v1_setting`, `19:30:53 v1_systemui`; earlier full pass `18:31 material → 18:43 base`.
- On device, `cmd overlay dump` reports:
  - `com.android.settings.overlay`: `STATE_ENABLED`, `mIsMutable=false`, `mPriority=53`,
    `mBaseCodePath=/product/overlay/BannerSet.apk` → the last (v1_systemui) theme did copy through.
  - `com.android.systemui.overlay`: enabled, immutable, pri=61, path `/product/overlay/SystemUI.apk`.
  - `com.android.launcher.overlay`: enabled, immutable, pri=38, path `/product/overlay/Launcher.apk`.
- The copy mechanic works; Mountify is enabled and the module's `system/product/overlay` is merged into
  `/product/overlay` (stock fingerprint and common overlays are still visible there).

### rro/build.sh and package.sh
- `rro/build.sh` only builds **About-clear** RROs (`build_about_clear`, lines 77-83), per-video About
  variants (88-99) and **Hold-video** RROs (101-122). Its `manifest()` (39-53) sets
  `android:isStatic="false"`, `PRIORITY=600` (line 13), target `com.android.settings`.
  It does **not** build theme overlays and does **not** reference fingerprint anywhere.
- `package.sh:12-14` zips everything except `rro/*`, `release/*`, `*.idsig`, `config.*`,
  `assets/wallpapers/*`. It does not reset `system/product/overlay/` to a baseline, so whatever theme
  was last selected in the working tree is baked into the shipped zip.

---

## 2. Why the visual changes are invisible (or look invisible)

1. **The active overlay contains almost nothing to show.** The current theme is `v1_systemui`, whose
   `BannerSet.apk` has only **6 resources** (all About-page drawables/strings:
   `about_device_easter_egg_logo`, `about_device_top_video_last_frame_17`,
   `about_device_top_video_placeholder_17`, `brand_logo`, `raw/about_device_easter_egg_video`,
   `string/about_phone_already_last_version`). Its IDMAP maps exactly 6 resources. It changes no
   status-bar, QS, Settings-colour or launcher resource at all. Selecting `base` is even thinner
   (only Launcher + SystemUI).
2. **SDK/resource mismatch with ColorOS 17.** The theme APKs were built for CO15/SDK 31-35; on the
   CO17/SDK 37 target, `com.android.systemui.overlay`'s IDMAP has **25 successful mappings and
   18 `W failed to find resource` entries**, including every Material You colour the WebUI advertises:
   `color/colorPrimary`, `color/colorOnPrimary`, `color/colorSurface`, `color/colorSecondary`,
   `color/colorSurfaceVariant`, `color/colorOutline`, `color/colorPrimaryContainer`, etc., plus
   `dimen/battery_percent_in_text_margin_top`, `anim/spring_fast_spatial`, `anim/spring_fast_effects`.
   `material/Setting.apk` contains 92 resources (61 colors) but only a small subset can resolve on
   this ROM. So the "V3 cyan/lavender" description in `webroot/app.js:93` is not achievable here.
3. **PUI overlays win on the few overlapping resources.** All PUI overlays are static and enabled, with
   higher effective priorities than the theme overlays. Confirmed IDMAP conflicts:
   - `com.android.systemui.PuiThemeBatteryHorizontal` (pri 71) overrides theme's
     `dimen/battery_percent_in_text_offset_x` and `dimen/battery_percent_in_text_size` (theme pri 61);
   - `com.android.systemui.PuiThemeFlag` (pri 65) overrides `bool/flag_charging_ripple`;
   - `com.android.systemui.PUIThemedHandleBarDimen` (pri 59) overlaps `dimen/navigation_handle_bottom`.
   So even the few theme changes that do map are partly masked.
4. **Batch application is sequential, one reboot per theme.** `starlight.log` shows all 7 themes set
   within ~12 minutes; each `ctl.sh theme` writes files for the *next* theme and only the last one
   survives the following reboot. The final state is `v1_systemui` — the thinnest Settings overlay
   of the batch. That is exactly the state the user is looking at.
5. **The WebUI labels are aspirational.** `webroot/app.js:92-100` describes `material` as "V3
   cyan/lavender", `normal` as "V3 stock look", etc., but the actual APKs only carry a handful of
   About-page/system-ui resources. `webroot/app.js:293` says switching "copies the selected RRO APKs
   (Launcher, SystemUI, Settings)" — true, but it does not say most of their resources are inert on CO17.
6. Side note: `apksigner verify` reports `APK Signature Scheme v3 ... CHUNKED_SHA256 digest mismatch`
   on the theme APKs (they appear to have been modified post-signing). Android still loads them on this
   device (`dumpsys package com.android.settings.overlay` shows a valid signer), so this is not the
   cause of the invisibility, but it is worth flagging for any future theme rebuild.

---

## 3. Screenshot comparison (`roms/coloros/logs/themes/`)

Present: `material.png` (19:23), `normal.png` (19:26), `v1.png` (19:29), `v1_setting.png` (19:30).
Missing: `v1_systemui.png`, `v2.png`, `base.png` (loop aborted). All are 1080x2400.

PIL `ImageChops.difference` results:

| Pair | changed px | % changed | mean RGB diff |
|---|---|---|---|
| material vs normal | 81,427 | 3.14% | ~1.2 |
| material vs v1_setting | 451,340 | 17.41% | ~12.0 |
| normal vs v1_setting | 464,216 | 17.91% | ~12.4 |
| material vs v1 | 2,486,798 | 95.94% | ~16.0 |
| normal vs v1 | 2,486,633 | 95.93% | ~16.5 |
| v1_setting vs v1 | 2,486,728 | 95.94% | ~15.2 |

Visual inspection:
- `material.png`: Settings home with "Quick glance" card, grey "Settings" title.
- `normal.png`: no Quick-glance card, black bold "Settings" title, otherwise nearly identical.
- `v1_setting.png`: no Quick-glance card, tighter spacing, different font weight/summary text.
- `v1.png`: **invalid capture** — a mostly white/blank frame with a sliver of the previous screen
  down the left edge (mean 246 greyscale, stddev 22). This is a capture/transition timing artifact,
  not a theme result. It must not be used as evidence.

Conclusion: the UI *does* differ between some themes (Settings card presence and typography), but the
differences are small and do not match the advertised colour themes. The user's "no visual changes"
is substantially correct in practice: the last-applied theme (`v1_systemui`) has only 6 About-page
mappings, and the colour resources promised by `material` cannot resolve on ColorOS 17.

---

## 4. Fingerprint overlays — exact identity and source

`cmd overlay list --user current` shows **22** `com.android.systemui.overlay.fingerprint.anim.*`
packages. **Only 2 are enabled** (`[x]`):

| Package | APK path (`cmd overlay dump`) | State |
|---|---|---|
| `com.android.systemui.overlay.fingerprint.anim.jijian.icon` | `/product/overlay/SystemUIFingerprintRes_17_0_New_JJ_Icon.apk` | ENABLED |
| `com.android.systemui.overlay.fingerprint.anim.huanying.press` | `/product/overlay/SystemUIFingerprintRes_17_0_New_HY_Press.apk` | ENABLED |

The other 20 are `[ ]` disabled: `fy.press`, `fireworks.icon`, `qy.icon`, `stripe.press`,
`ripple.press`, `none.press`, `huanying.icon`, `ripple.icon`, `cosmos.press`, `fireworks.press`,
`qy.press`, `sw.icon`, `stripe.icon`, `cosmos.icon`, `melodicstream.icon`, `halo.press`, `halo.icon`,
`fy.icon`, `sw.press`, `melodicstream.press`.

Properties from `cmd overlay dump`:
- all 22 are `mIsMutable=true` → **dynamic overlays**, unlike the static theme/PUI overlays.
- `mPriority=2147483647`, categories `category.systemui.fingerprint.anim.icon` / `.press`.
- IDMAP target is `/system_ext/priv-app/SystemUI/SystemUI.apk`; they overlay
  `drawable/kgd_osfingerprint_fadein_*`, `fadeout_*`, `kgd_osfingerprint_icon`, and fps/frame integers.

Source check:
- `find /data/adb/modules/starlight_colorui_unified/system/product/overlay -iname '*fingerprint*'`
  → **empty**.
- Local `grep -r fingerprint` over the module (excluding binaries) → **empty**.
- All 22 APKs live in **stock `/product/overlay/SystemUIFingerprintRes_17_0_New_*.apk`**.
- None of the `PuiTheme*.apk` / `PUI*.apk` manifests in the module mention fingerprint; they are
  static RROs targeting status bar, QS, battery, launcher, icons, OTA card, smart sidebar, recorder.

Device hardware: `persist.vendor.fingerprint.sensor_type=side`,
`persist.vendor.fingerprint.type=side` (with a sensor-location prop) — **side sensor, no UDFPS**.
So the animation overlays are indeed useless here, but they are ROM-owned.

---

## 5. Safest recommendation for fingerprint overlays

**Correct option: (c) leave them alone / do nothing in the module.** Removing them "from the PUI
theme" is a no-op because they are not in the theme packs and not shipped by the module. Deleting or
shadowing `/product/overlay/SystemUIFingerprintRes_*.apk` would be destructive, would break stock
SystemUI resource expectations on devices that *do* have UDFPS, and would add 22 permanent module
files purely to hide stock files.

Why the alternatives are wrong:
- **(b) removing from theme packs**: impossible — there is nothing to remove; would add dead code.
- **(a) unconditional `cmd overlay disable <pkg>` in `apply_features()`**: wrong. It is device-
  specific and would disable fingerprint animations on UDFPS devices that need them. It also needs
  different handling from the existing PUI toggles: theme/PUI overlays are static
  (`mIsMutable=false`) and cannot be disabled this way, whereas these 22 are mutable/dynamic, so
  `cmd overlay disable` is technically valid for them — but global use is still unsafe.
- **Optional, explicitly opt-in, device-conditional mitigation**: if the user still wants these off
  on side-sensor devices, add a new `fingerprint=0` config key in `ctl.sh` (default `1`, i.e. no
  behaviour change), and in `apply_features()` (`ctl.sh:316-366`) only when
  `getprop persist.vendor.fingerprint.sensor_type` is **not** `udfps` (and `get fingerprint = 0`),
  run `cmd overlay disable` for the two enabled packages above. Only disable — never move/delete APKs.
  This is reversible and keeps UDFPS devices untouched. Persistence across reboot comes from OMS
  (`/data/system/overlays.xml`), but because ColorOS may re-enable at boot, this must be verified with
  one reboot before adopting it. Do not ship it as the default.

---

## 6. Recommended fixes (not applied — research only)

1. **Do not treat `cmd overlay list` as a theme check.** In `ctl.sh:101-121` (`verify_overlays`) add a
   `cmd overlay dump com.android.settings.overlay | grep mBaseCodePath` line so the report shows the
   actual APK filename, and have the WebUI surface it.
2. **Set honest expectations / rebuild theme RROs for SDK 37.** `webroot/app.js:92-100` descriptions
   and `webroot/app.js:293` should reflect what the APKs actually change; the theme APKs under
   `assets/theme/*/` need to be rebuilt against ColorOS 17 resource names (the 18 missing SystemUI
   resources) before "Material You" can be visible.
3. **Make `ctl.sh apply` (`ctl.sh:616-620`) re-copy the selected theme** (factor the body of the
   `theme` case at `ctl.sh:424-436` into an `apply_theme` helper called by both), so the WebUI Apply
   button restores theme files after a package/OTA change.
4. **Stop packaging a leftover theme.** In `package.sh:12-14`, normalize `system/product/overlay/`
   to a known theme (e.g. material) before zipping, or ship the theme APKs only under `assets/theme/`
   and let `post-fs-data.sh` install the configured one.
5. **No fingerprint change** in `ctl.sh`, `apply_features()`, `rro/build.sh` or the theme packs.
   If requested later, use the opt-in conditional described in section 5, never file deletion.

---

## 7. Files inspected

`ctl.sh`, `service.sh`, `post-fs-data.sh`, `customize.sh`, `action.sh`, `switch.sh`, `module.prop`,
`package.sh`, `rro/build.sh`, `webroot/app.js`, all `assets/theme/*/*.apk` (badging + md5 + resource
counts), `system/product/overlay/` APK manifests, `roms/coloros/logs/themes/*.png`, device overlay
list/dump, device config and logs, device fingerprint props. No files were edited by this agent
other than this report.
