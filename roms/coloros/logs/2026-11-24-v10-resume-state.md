# V10 resume state — 2026-11-24 14:12 IST

Owner decision: continue working on the **live V10 ROM**. Do not build V11. When stable, repack this live-modified ROM for sharing.

## Current live device state

- Device: `sweetin` / M2101K6I.
- Boot: complete.
- SELinux: **Permissive**.
- Resolution/density: `1080x2400`, physical density `440`, no density override; smallest width ~`392/393 dp`.
- Region: `ROW_all`.
- SystemUI PID at save time: `16415`; launcher PID `6366`.
- Focus at save time: Kaorios alias.
- Display map: full-screen, no black bars; app bounds `Rect(0, 0 - 1080, 2400)`; status bar 110 px; gesture/nav area 44 px.

Important: the cutout property changes made with `resetprop` are runtime-only. On reboot they return to whatever is baked in the installed V10 ZIP. Any final cutout value must be baked into the next repack.

## Cutout / Island state at save time

- Runtime `ro.oplus.display.screenhole.positon`: `507,7:573,90`.
- V8 original baked reference: `507,40:573,123`.
- Current measured overlay state at save time: all cutout emulation overlays disabled, including `com.android.internal.display.cutout.emulation.hole`.
- Current framework cutout lookup at save time: V8 path `M -24.5 51.75 ...`.
- Earlier saved preference said “always use Punch Hole cutout”; this conflicts with the last measured state. On resume, confirm which mode is wanted before changing it.
- To re-enable punch-hole emulation: `cmd overlay enable com.android.internal.display.cutout.emulation.hole`.
- Owner shorthand for live cutout tuning: `up N` = add `N` to both Y values; `down N` = subtract `N` from both Y values; `right N` = add `N` to both X values; `left N` = subtract `N` from both X values.
- Integers only; `.5` caused `ScreenHoleHolder: NumberFormatException`.

Media Island/capsule:
- The Island is controlled by SystemUI `capsule_layout_max_height = 30dip`; physical hole is ~24dp/66 px.
- No safe native live fix exists. Proper fix requires baked platform-signed SystemUI change to `24dp`.
- Reports: `2026-11-24-v10-power-island.md`, `2026-11-24-v10-island-not-moving.md`, `work/fix-gaps/island-native/`.

## Installed / modified app state

Verified installed:
- Play Store `com.android.vending` user app v`53.3.21-24`.
- GMS `com.google.android.gms`.
- Game Assistant `com.oplus.games`.
- Photos `com.coloros.gallery3d`.
- Agent Framework `com.oplus.matrix`.
- Mind Pilot `com.oplus.aiassistant`.
- Kaorios Toolbox `com.kousei.kaorios`.
- KernelSU manager `me.weishu.kernelsu`.
- Dolby `org.lunaris.dolby`.

Disabled for debloat:
- `com.coloros.systemclone`
- `com.coloros.operationManual`
- `com.oplus.consumerIRApp`
- `com.oplus.remotecontrol`
- `net.oneplus.forums` was already disabled earlier.

Restore with `pm enable --user 0 <package>`.

Open app issues:
- AppBooster missing; cannot install live due platform shared UID signature. Needs baked priv-app.
- ColorOS/OPlus accounts login blocked: `com.oplus.account` absent; no donor APK found.
- Starlight Camera crash was fixed live by reinstalling the same APK to extract native libs; not baked. Factory reset or reflash reintroduces it.
- Dolby game-audio issue still open.
- Quick Share native path still needs live/UPI-level verification.
- UPI/banking apps not fully validated.

## SELinux / security state

- Live runtime is Permissive.
- A 90 s enforcing test previously kept `system_server` alive with 0 AVCs, but UI crashed with SystemUI `EGL_NOT_INITIALIZED` and Dolby `AudioEffect` errors; reverted.
- Native fix artifacts are staged but not baked/flashed:
  - `/dev/ion` label → `ion_device`.
  - `/data/vendor/dolby` label → `vendor_audio_data_file`.
  - narrow CIL for `atlasservice → audioserver` and related denials.
  - see `roms/coloros/logs/2026-11-24-v10-enforcing-decision.md` and `work/fix-gaps/enforcing-native/`.
- Do not force enforcing until SystemUI and Dolby crashes are fixed and a longer boot test passes.

## V10 package / build state

- Current installed V10 package ZIP (flashed earlier from OrangeFox) used the chunked super installer.
- Packaged ZIP path: `/run/media/starlight/Windows-SSD/v10/work/pack/ColorOS-17-Starlight-V10.zip`.
- Packaged ZIP SHA-256: `d685c64652c570fd8afd854b427d8ab59cada08e0db26aa7d67625a36f932c9a`.
- Device copy path: `/data/media/0/ColorOS-17-Starlight-V10.zip`.
- No flash, fastboot, wipe, or repack was done during the final live cutout/app tuning.
- Any final repack must bake the chosen cutout default, native app installs, camera fix, debloat state, and native enforcing fixes.

## Key reports

- `roms/coloros/logs/2026-11-24-v10-live-modification-vision.md`
- `roms/coloros/logs/2026-11-24-v10-deepseek-master-fix-report.md`
- `roms/coloros/logs/2026-11-24-v10-display-map.md`
- `roms/coloros/logs/2026-11-24-v10-cutout-final-defaults.md`
- `roms/coloros/logs/2026-11-24-v10-installer-fix.md`
- `roms/coloros/logs/2026-11-24-v10-enforcing-decision.md`
- `roms/coloros/logs/2026-11-24-v10-direct-play-global-debloat.md`

## Rules for next session

1. Live V10 is the source of truth; no V11.
2. No fastboot, no wipe, no flashing without owner GO.
3. KSU/root is only for live debugging; shipped fixes must be native/baked.
4. Change one thing at a time and log it.
5. Enforcing remains a goal for banking/UPI, but only after the live crashes are fixed.
