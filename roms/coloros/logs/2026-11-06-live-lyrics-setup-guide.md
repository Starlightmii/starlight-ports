# ColorOS 17 Starlight — Lock-Screen Live Lyrics (working setup)

Status: **working** on Redmi Note 10 Pro Max (`sweetin`), ColorOS 17 Starlight.
Last updated: 2026-11-06.

This document has two parts:

1. [What actually made it work](#1-what-actually-made-it-work) — the exact change
   and evidence.
2. [Setup guide for a new user](#2-setup-guide-for-a-new-user) — copy-paste
   steps from a clean install.

---

## 1. What actually made it work

### Short answer

The ROM already contains the native ColorOS lyric host. It was gated off by a
single System setting. The only system change needed was:

```bash
adb shell su -c 'settings put system la_lyric_mode 2'
```

Then, with music playing, tap the **lyric entrance icon** at the top-right of
the lock-screen media card. The native lyric page opens and renders.

No reboot. No ROM tree edit. No overlay. No image repack. No modification of
`SystemUI.apk` or `SystemUIPlugin.apk`.

### Final working configuration

| Component | Value on the working device |
|---|---|
| Device | Redmi Note 10 Pro Max (`sweetin`) |
| ROM | ColorOS 17 Starlight, Android 17, `CP2A.260605.016 Starlight build` |
| SystemUI | `/system_ext/priv-app/SystemUI/SystemUI.apk` (unchanged) |
| Lyric host | `/system_ext/app/SystemUIPlugin/SystemUIPlugin.apk` — `com.oplus.systemui.plugins` 17.000.002 (unchanged) |
| Root | KernelSU-style root, `adb shell su -c id` → `uid=0` |
| LSPosed | Manager 1.9.2 (7058), `zygisk_lsposed` + `zygisksu` modules |
| Bridge | `io.github.andrealtb.lockscreenlyrics` 4.5.3 (148) |
| Provider-Metrolist | `io.github.andrealtb.coloroslyrics.provider.metrolist` 1.2.1 (4) |
| Metrolist | `com.metrolist.music` 13.6.3 (152) |
| Lyric setting | `la_lyric_mode = 2` |

### Why `la_lyric_mode` is the gate

The host lives in `SystemUIPlugin.apk`, not in SystemUI:

- `com.oplus.systemui.plugins.shared.template.component.media.view.LyricsRecyclerView`
- `...media.section.MPImmersiveSectionViewModel`
- `...media.section.MPSectionViewModel`
- `...media.section.MPSectionViewModel$lyricUiMode$1`

`MPSectionViewModel` computes:

```text
lyricUiMode = !isLargeScreen
           && userRequestLyricMode
           && hasLyric
           && mediaInfo.isLyricSupported
```

`userRequestLyricMode` is read from `Settings.System`:

```text
Settings.System.getIntForUser(resolver, "la_lyric_mode", 1, user) == 2
```

So the default (`1`) keeps the whole lyric page off even when lyrics are present. Writing `2` enables it; the value survives reboots.

The RUS allow-list (`/data/user_de/0/com.android.systemui/shared_prefs/oplus_media_controller_config_sp.xml`) does **not** list `com.metrolist.music` in `rus_lyric_enable_key` or `rus_lyric_entrance_key`. That is fine: `MediaActionPrioritySelectorImpl.resolveLyricSupport` returns support when a package is not explicitly set to `1`, and the working device reports `isLyricSupported=true`. **Do not edit that prefs file.**

### Evidence (read-only checks)

```bash
adb shell settings get system la_lyric_mode
# 2

adb shell dumpsys activity service com.android.systemui | grep -o 'isLyricSupported=[a-z]*'
# isLyricSupported=true

adb shell dumpsys activity service com.android.systemui | grep -o 'LyricModel(lines=\[.\{0,80\}'
# LyricModel(lines=[LyricLine(timeMillis=0, content=...
```

The dumpsys also shows `topRightIconImmersive={topRightImmersiveIconOffToOn=..., topRightImmersiveIconOnToOff=..., topRightImmersiveIconDisable=...}` on the media card — this is the lyric entrance that opens the page.

### Revert

```bash
adb shell su -c 'settings put system la_lyric_mode 1'
# or remove it entirely:
adb shell su -c 'settings delete system la_lyric_mode'
```

Nothing else was changed, so this fully restores the previous behaviour.

### What was ruled out (so nobody repeats it)

- The host is **not** missing from the port — it is in `SystemUIPlugin.apk`.
- No lyric-related RRO/overlay exists (`cmd overlay list | grep -i lyric` → empty).
- Lyrics are **not** failing to arrive — SystemUI receives the full timeline
  (`LyricModel(lines=[...])`).
- `oplus_media_controller_config_sp.xml` does not need a Metrolist entry.
- No reboot is needed for the setting to take effect; the media section picks it
  up on the next card build.

---

## 2. Setup guide for a new user

### Requirements

| Item | Requirement |
|---|---|
| Device | Redmi Note 10 Pro Max (`sweetin`) |
| ROM | ColorOS 17 Starlight (Android 17, `CP2A.260605.016` or newer) |
| Root | KernelSU / KernelSU Next (Starlight build includes root; verify `su -c id`) |
| LSPosed | LSPosed with **libxposed API 102** support; Zygisk enabled |
| Music app | Metrolist **13.6.3** (or the version matched to Provider-Metrolist 1.2.1) |
| Modules | Bridge **4.5.3** + Provider-Metrolist **1.2.1** (same release family) |

> The Bridge is not a floating overlay. It only works if the ROM has the native
> ColorOS lyric page. Starlight does.

### Files

- Metrolist APK — from the Metrolist project / your app source.
- `ColorOS-Live-Lyrics-Bridge-4.5.3.apk` (`io.github.andrealtb.lockscreenlyrics`)
- `Provider-Metrolist-1.2.1.apk` (`io.github.andrealtb.coloroslyrics.provider.metrolist`)

Release page: <https://github.com/Andrea-lyz/ColorOS-Live-Lyrics-Bridge/releases>

### Step-by-step

1. **Enable Zygisk and install LSPosed.**
   In the root manager, enable Zygisk (or the Zygisk implementation already in
   the ROM), install `zygisk_lsposed`, and reboot once.

2. **Install Metrolist.**
   ```bash
   adb install -r Metrolist-13.6.3.apk
   ```

3. **Install Provider-Metrolist and Bridge.**
   ```bash
   adb install -r Provider-Metrolist-1.2.1.apk
   adb install -r ColorOS-Live-Lyrics-Bridge-4.5.3.apk
   ```

4. **Enable the modules in LSPosed.**
   Open **LSPosed Manager → Modules** and enable:

   | Module | Scope |
   |---|---|
   | ColorOS Live Lyrics Bridge | **System UI** (`com.android.systemui`) and **System** (`android`) |
   | Provider-Metrolist | **Metrolist** (`com.metrolist.music`) |

   Do not add other scopes. Do not enable two providers for the same player.

5. **Reboot once** (required after the first module install or any scope change).

6. **Turn on the ROM's lyric mode.** This is the step that enables the native
   page on this port:
   ```bash
   adb shell su -c 'settings put system la_lyric_mode 2'
   adb shell settings get system la_lyric_mode   # must print 2
   ```

7. **Play a song with lyrics in Metrolist.**
   Use a track that has lyrics available (BetterLyrics / LrcLib / KuGou source).
   Start playback, then lock the phone.

8. **Open the lyric page.**
   On the lock screen, the media card appears at the bottom. Tap the **lyric
   entrance icon** at the top-right of the card (the small icon with lines).
   The native ColorOS lyric page opens and follows the song.

9. **(Optional) Style it.**
   LSPosed → ColorOS Live Lyrics Bridge → **Settings**: presets, brightness,
   glow, blur, size, spacing, translation defaults, AOD behaviour. Tap
   **Apply and save**.

10. **(Optional) AOD.**
    The page also works on the always-on display. Keep-screen-awake can be set
    in Bridge settings if you want lyrics to stay visible.

### Verify

```bash
adb shell settings get system la_lyric_mode
# 2

adb shell dumpsys activity service com.android.systemui | grep -o 'isLyricSupported=[a-z]*'
# isLyricSupported=true
```

Then lock the screen during playback and confirm the lyric page renders.

### Troubleshooting

| Symptom | Fix |
|---|---|
| No lyric icon on the media card | Re-check Bridge scope (`System UI` + `System`), reboot after scope change, confirm `la_lyric_mode=2` |
| Icon appears, tapping does nothing | Make sure the tap is on the top-right icon of the card, not the artwork; wake/lock once and retry |
| "No lyrics" for a track | The track has no lyrics from the selected source, or Metrolist/Provider versions do not match (keep both from the same release) |
| Lyrics lag one track behind | Force stop Metrolist, restart SystemUI; keep Bridge and Provider from the same release |
| Module stops after a ROM update | The lyric page is a private vendor feature; update Bridge/Provider to a build matching the new SystemUI |

### Notes

- Bridge does not modify music files and does not upload lyrics. Online lyric
  fetching is done by Metrolist / its Provider.
- `la_lyric_mode=2` is a user setting, not a ROM modification; it is safe and
  reversible at any time.
- No fastboot, no data wipe, no repack is involved in this feature.

---

## 3. App-only / flash-only update (2026-11-06)

The Bridge app's Settings screen does **not** have a `la_lyric_mode` toggle and
does not request `WRITE_SETTINGS`; do not send users looking for one there.

For users who cannot run adb or termux, flash the module instead:

- Asset: `Starlight-LiveLyrics-Enable-v1.0.zip`
- Module id: `starlight_livelyrics_enable`
- Source: `release/assets/live-lyrics-v1.0/` (zip is gitignored by `*.zip`)

Install path (no shell): install the three APKs with a file manager, set the
LSPosed scopes, reboot, then **KernelSU → Modules → Install from storage** and
select the module zip. Reboot. `service.sh` waits for `sys.boot_completed` and
runs `settings put system la_lyric_mode 2` (with a `--user 0` form and retry),
so the setting is re-applied every boot. `action.sh` re-applies and prints the
current value; `uninstall.sh` restores `la_lyric_mode=1`.

Verified on the connected device without a reboot: running the module's
`service.sh` as root returned 0 and `settings --user 0 get system la_lyric_mode`
returned `2`.

The adb command remains a valid optional alternative; the module is the
recommended path for app-only users.
