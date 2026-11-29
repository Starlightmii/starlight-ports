# SukiSU Nova v3.0.0 — module banner + WebUI research (2026-11-26)

Scope: **research only**. No module source files were edited; this report is the only file written.
No adb / device connection was used. Evidence = decompiled `/tmp/opencode/nova.apk` (verified
`versionCode=35000`, `versionName=v3.0.0`, package `com.sukisu.nova`) + upstream SukiSU-Nova
v3.0.0 sources + local module tree and earlier device logs.

## 1. Executive verdict

The module ZIP is correct. The installed `release/Starlight-ColorUI-Unified-v2.0.zip` contains
`module.prop` (`banner=banner.png`), `banner.png` (864×576 PNG, 236,066 B), and the whole
`webroot/` (`index.html`, `style.css`, `app.js`, assets). `action.sh` is **not** the reason the
WebUI is hidden: Nova shows **both** an Action button and a WebUI button when both features are
detected, and tapping the card body opens the WebUI.

Both symptoms (no banner + "old action UI") therefore point to the **live module directory**
`/data/adb/modules/starlight_colorui_unified` being stale relative to `/data/adb/modules_update/`
(or a manager-side banner cache), **not** to a missing `webui=true` key — Nova has no such key.

Exact detection rules (verified in both decompiled dex and upstream source):

| Thing | Requirement in Nova v3.0.0 | Source |
|---|---|---|
| WebUI flag | `web=true` in daemon JSON, set iff directory `<moddir>/webroot` **exists**. No `module.prop` key (`webui`, `webinterface`, …) is read. | `userspace/ksud/src/module.rs` (`let web = path.join(defs::MODULE_WEB_DIR).exists()`), `defs.rs` (`MODULE_WEB_DIR = "webroot"`); decompiled `o43.java:179`, `ta3.java` (`hasWebUi=k`) |
| WebUI page | `webroot/index.html` must exist; loaded at `https://mui.kernelsu.org/index.html` from the webroot asset root; `allowFileAccess=false`; JS bridge injected as `ksu` / `ksu_download`. | `dr.java:527-584`, `qp6.java:21`, `vj6.java:46`, `o82.java:21`, `cq6.java` (`exec`, `moduleInfo`, `toast`, `spawn`, …) |
| Action flag | `action=true` iff `<moddir>/action.sh` exists; runs `ksud module action <id>`. Independent of `web`. | `module.rs` (`MODULE_ACTION_SH`), `cq6`/`yq4`, local `action.sh` |
| Banner | `module.prop`: `banner=<relative path>`. ksud resolves it to an absolute path **only if the file exists**; rejects absolute paths and `..`. Manager then reads it (live dir first, then `modules_update`), max **4 MiB**, decodes with `BitmapFactory`, center-crops with a scrim. | `module.rs::resolve_module_icon_path`, `ModuleBanner.kt`, decompiled `wa3.java:59-108`, `ae0.java:89-107`, `o43.java:191`, `ta3.java:r` |
| Banner refresh | Cached in `LruCache(32)` keyed `<id>:<banner>` + revision counter. Invalidated **only** by Nova's own banner import/remove UI. External file replacement keeps the cached bitmap until manager restart or path change. | `ModuleBanner.kt` (`invalidateModuleBanner`), `ModuleInfoBannerState.kt`, decompiled `wa3.java:14-23`, `tq2.java:335` |
| Which module dir | ksud lists **only** `/data/adb/modules`. Files staged in `/data/adb/modules_update` become visible only after `handle_updated_modules()` at boot. Banner reader does check both dirs for relative paths. | `module.rs::list_module` / `handle_updated_modules`, `ModuleBanner.kt::readBanner` |

There is **no** `webui=true`, `webinterface=true`, or `action=` module.prop field in this
codebase. Adding them is harmless but has no effect.

## 2. Why the banner is not shown — ranked causes

1. **Stale live module directory** (most likely, explains both symptoms). A normal `ksud module
   install` writes only `module.prop` into `/data/adb/modules/<id>` and touches `update`; all
   other files (including `webroot/` and a new `banner.png`) stay in
   `/data/adb/modules_update/<id>` until reboot. If the last install was not followed by a
   reboot, the manager sees the old v1 `action.sh` and no `webroot`.
2. **Manager banner cache**. If the manager process was already running when `banner.png` was
   added/replaced via `ctl.sh banner ...` (which overwrites the same filename), the cached
   bitmap/null persists. `app.js:213` itself says "Reopen the manager to refresh" and
   `ctl.sh:268` says the same.
3. **Daemon did not emit `banner`**: the bundled `liblaapkjdiji.so` (ksud inside the APK,
   `rr2.java:1079-1081`) resolves `banner` only when the file exists at listing time. If
   `module.prop` in the live dir has no `banner=` line, `bannerPath=null` and
   `rememberModuleBanner()` returns null immediately (`ModuleBanner.kt`).
4. **Home-card style** (low): `c05.F()` defaults `home_card_image_style` to `"banner"`; only a
   user preference could change it.

Hard limits (file is fine on this module): file ≤ 4,194,304 B; must decode via
`BitmapFactory` (PNG/JPEG/WebP); any practical aspect ratio; center-crop. 864×576 / 236 KB is
valid. Suggested author size in community templates is 640×320, but Nova does not enforce it.

## 3. Why the old action UI is shown — ranked causes

1. `web=false` in daemon JSON → no WebUI button, card tap only expands description; the
   Action button is still there. Cause: live dir has no `webroot` (staged install / old dir).
2. User tapped the **Action** button rather than the WebUI button/card body. With
   `web=true` **and** `action=true` Nova renders two separate buttons; `action.sh` does not
   suppress WebUI (`ModuleMaterial.kt`: `if (module.hasActionScript) …; if (module.hasWebUi) …`;
   decompiled `lb3.java:58` shows the combined-feature icon case).
3. A stale home-screen **Action shortcut** (`module_action_starlight_colorui_unified`,
   `ShortcutType.Action`) can open the old action screen even when the WebUI is fine
   (`fh3.java:80-90`, `c23.D`, `o8.java:498-511`).

## 4. On-device diagnostics (no adb; run from the WebUI `ksu.exec`, Termux `su`, or a root terminal)

```sh
M=/data/adb/modules/starlight_colorui_unified
echo '--- live prop ---'; cat "$M/module.prop"
echo '--- live files ---'; ls -ld "$M/webroot" "$M/webroot/index.html" "$M/banner.png" "$M/action.sh" 2>&1
echo '--- flags ---'; for f in update disable remove; do [ -e "$M/$f" ] && echo "$f PRESENT"; done
echo '--- staged ---'; ls -ld /data/adb/modules_update/starlight_colorui_unified 2>&1
echo '--- daemon JSON (bundled ksud) ---'
LIB=$(pm path com.sukisu.nova | cut -d: -f2 | xargs dirname)/lib/arm64
"$LIB/liblaapkjdiji.so" module list 2>/dev/null | tr ',' '\n' | grep -E 'starlight_colorui_unified|"web"|"action"|"banner"|"update"'
```

Expected healthy daemon JSON fragment:
`"web":true,"action":true,"banner":"/data/adb/modules/starlight_colorui_unified/banner.png"`.

Alternative inside the WebUI JS console: `JSON.stringify(ksu.moduleInfo())` — `cq6.moduleInfo()`
returns all daemon fields for the current module plus `moduleDir`.

## 5. Concrete fixes

### A. Restore WebUI + banner (fix the live module dir)
1. If `update` marker or a populated `modules_update/starlight_colorui_unified` exists, **reboot**
   (or soft reboot) — ksud promotes the staged directory on boot. This is the cleanest fix.
2. If a reboot is not acceptable, copy only the missing files from the staged (or ZIP) copy into
   the live dir and remove the `update` marker only after a successful reboot:
   ```sh
   M=/data/adb/modules/starlight_colorui_unified
   S=/data/adb/modules_update/starlight_colorui_unified
   mkdir -p "$M/webroot"
   cp -a "$S/webroot/." "$M/webroot/" 2>/dev/null || true
   cp -a "$S/banner.png" "$M/banner.png" 2>/dev/null || true
   chmod 0755 "$M/webroot"; find "$M/webroot" -type d -exec chmod 0755 {} \; -o -type f -exec chmod 0644 {} \;
   ```
   Normally let the installer set webroot permissions/SELinux; do it manually only as recovery.
3. Ensure the live `module.prop` contains exactly `banner=banner.png` (LF endings, no spaces
   around `=`). No `webui=true` is needed.
4. Force-stop and relaunch Nova so the module list and banner cache are rebuilt:
   ```sh
   am force-stop com.sukisu.nova
   # relaunch from launcher; optionally: pm clear com.sukisu.nova (resets prefs/shortcuts)
   ```
   Pull-to-refresh alone re-reads the module list (`ModuleScreen.kt::onRefresh`) but does
   **not** invalidate the banner bitmap cache.
5. Alternatively, use Nova's own UI: long-press the module card → Module info → banner
   import/remove. `ModuleBannerEditor` writes `banner_custom.<ext>`, rewrites `module.prop` in
   **both** module dirs, and calls `invalidateModuleBanner()` — the only supported live refresh.
6. To open the glass UI once detection is fixed: tap the **card body** or the separate **WebUI**
   button, not the Action/Play button. Remove any stale `module_action_starlight_colorui_unified`
   home shortcut (long-press → edit shortcuts) if it keeps opening the old action screen.

### B. Force Settings → About banner/video to refresh LIVE

The About page activity on this ROM is `com.android.settings/.Settings$MyDeviceInfoActivity`
(confirmed in `roms/coloros/logs/2026-10-28-starlight-about-branding.md:15`).

Two independent problems must both be handled:

1. **Namespace**: `post-fs-data.sh` currently does a plain `mount --bind` (root namespace).
   Prior branding work proved the About video is read through the **zygote64** mount namespace;
   a root-namespace bind alone can leave Settings seeing the old file. For a live switch, rebind
   inside zygote64 (pattern from `starlight-about-branding/scripts/apply.sh:107-122`):
   ```sh
   VIDEO=/my_product/decouping_wallpaper/common/wallpaper_group/00_ColorOS15/ColorOS1506.mp4
   NEW=/data/adb/starlight_colorui/wallpaper.mp4
   Z=$(pidof zygote64)
   umount "$VIDEO" 2>/dev/null
   i=0; while [ "$i" -lt 4 ] && nsenter -t "$Z" -m -- umount "$VIDEO" 2>/dev/null; do i=$((i+1)); done
   nsenter -t "$Z" -m -- mount --bind "$NEW" "$VIDEO"
   ```
   Verify with `nsenter -t "$Z" -m -- stat -c%s "$VIDEO"` and `grep "$VIDEO" /proc/$Z/mountinfo`.
2. **Process/fragment cache**: replace the file (new inode) and kill the owning process so all
   old fds, decoded last-frame bitmaps and MediaPlayer state are dropped:
   ```sh
   am force-stop com.android.settings
   sleep 2
   am start -n 'com.android.settings/.Settings$MyDeviceInfoActivity'   # quote the $
   # fallbacks:
   am start -S -a android.settings.DEVICE_INFO_SETTINGS
   am start -n com.android.settings/.Settings
   ```
   `am start -S` combines force-stop + start. Force-stop also sends
   `ACTION_PACKAGE_RESTARTED`. Optional redraw hints:
   `am broadcast -a android.intent.action.CONFIGURATION_CHANGED` /
   `-a android.intent.action.LOCALE_CHANGED`; they are not a substitute for the process kill.
   Avoid `pm clear com.android.settings` (resets Settings app data); `rm -rf
   /data/user/0/com.android.settings/cache/*` is optional and lower risk.

For RRO hold-video/banner switches, also run `cmd overlay enable|disable <pkg>` first; the
system sends `ACTION_OVERLAY_CHANGED`, but the About fragment usually still needs the
force-stop + relaunch above.

The current module already has this logic: `ctl.sh:96-110` defines `refresh()` (force-stop +
component/intent relaunch) and calls it from wallpaper/hold/about/banner paths; `webroot/app.js:273`
exposes it. **Gap:** `ctl.sh apply_wallpaper()` only runs `post-fs-data.sh` (root-namespace bind),
so it should be extended with the `nsenter -t $(pidof zygote64) -m` rebind above for a guaranteed
live video swap. (Research only — not changed here.)

## 6. Sources

Upstream (SukiSU-Nova v3.0.0):
- `https://raw.githubusercontent.com/SukiSU-Nova/SukiSU-Nova/v3.0.0/userspace/ksud/src/module.rs` — `web`/`action` flags, `resolve_module_icon_path`, `list_module`, `handle_updated_modules`
- `https://raw.githubusercontent.com/SukiSU-Nova/SukiSU-Nova/v3.0.0/userspace/ksud/src/defs.rs` — `MODULE_WEB_DIR="webroot"`, `MODULE_ACTION_SH="action.sh"`, `MODULE_DIR`, `MODULE_UPDATE_DIR`
- `https://raw.githubusercontent.com/SukiSU-Nova/SukiSU-Nova/v3.0.0/manager/app/src/main/java/com/sukisu/nova/data/repository/ModuleRepositoryImpl.kt` — `bannerPath = obj.optString("banner")`, `hasWebUi = obj.optBoolean("web")`
- `https://raw.githubusercontent.com/SukiSU-Nova/SukiSU-Nova/v3.0.0/manager/app/src/main/java/com/sukisu/nova/ui/screen/module/ModuleBanner.kt` — 4 MiB limit, path rules, cache, 720 px decode, scrim
- `https://raw.githubusercontent.com/SukiSU-Nova/SukiSU-Nova/v3.0.0/manager/app/src/main/java/com/sukisu/nova/ui/screen/module/ModuleInfoBannerState.kt` — cache invalidation on import/remove
- `https://raw.githubusercontent.com/SukiSU-Nova/SukiSU-Nova/v3.0.0/manager/app/src/main/java/com/sukisu/nova/ui/screen/module/ModuleMaterial.kt` — card tap opens WebUI, separate Action/WebUI buttons
- `https://raw.githubusercontent.com/SukiSU-Nova/SukiSU-Nova/v3.0.0/manager/app/src/main/java/com/sukisu/nova/ui/screen/module/ModuleScreen.kt` — refresh / WebUI launch / reload-on-banner-change
- `https://kernelsu.org/guide/module-webui.html` — `webroot/index.html` convention
- `https://github.com/barsikus007/ksu-webui-module-template` — community banner guidance (PNG/WebP, 640×320)

Local:
- `/tmp/opencode/inspect/nova/sources/defpackage/{o43.java,ta3.java,dr.java,cq6.java,wa3.java,ae0.java,tq2.java,rr2.java,m35.java,pw0.java,lb3.java,ob3.java,fh3.java,n35.java,xb3.java}` (decompiled v3.0.0)
- `roms/coloros/fixes/starlight-colorui-unified/{module.prop,action.sh,ctl.sh,post-fs-data.sh,webroot/,manifest.yaml,package.sh}`
- `roms/coloros/logs/2026-11-26-starlight-colorui-v2-webui-and-rro.md`, `2026-11-26-starlight-colorui-unified-and-about-video.md`, `2026-10-28-starlight-about-branding.md`, `2026-11-04-about-screen-fixes.md`
- `roms/coloros/fixes/starlight-about-branding/scripts/apply.sh` — zygote64 `nsenter` bind pattern
