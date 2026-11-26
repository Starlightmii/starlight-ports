# V10 live display map — 2026-11-24

Owner request: verify the display is fully filled, edges are clean, no black/blank strips are left by SystemUI, and screen size is perfect.

## Verdict

**PASS for full-screen geometry.** No black bars, no letterboxing, no broken edges. Screen is exactly 1080x2400 and app bounds are full screen.

## Live values

| Item | Value |
|---|---|
| Device | sweetin / M2101K6I |
| Physical size | 1080x2400 |
| Physical density | 440 |
| Density override | none |
| Smallest width | 392/393 dp (expected for 440 dpi) |
| App bounds | `Rect(0, 0 - 1080, 2400)` |
| Task bounds | `[0,0][1080,2400]` |
| Letterbox insets | `mLetterboxInsets=[0,0][0,0]` |
| Status bar inset | 110 px |
| Navigation/gesture bar inset | 44 px |
| Cutout property | `507,7:573,90` |
| Punch-hole emulation overlay | enabled |
| Fabricated RRO overlays | disabled |
| Region | `ROW_all` |
| SELinux | Permissive |

## Cutout / capsule note

Current Developer Options punch-hole cutout emulation is enabled. At framework level it reports:
- `cutoutSpec = M 128,83 ... @left`
- `DisplayCutout insets = Rect(0, 136 - 0, 0)`
- `boundingRect = Rect(0,0-136,136)` left-side emulation

This is the Android cutout emulation resource. The visible ColorOS media capsule/island at the top center is a separate SystemUI-rendered element and still follows the V8/Oplus cutout behavior. The current setup is the owner-confirmed working combination: punch-hole cutout selected, saved screenhole values `507,7:573,90`, DPI 440.

## Screenshot edge analysis

Screenshot: `v10-display-map.png`, exact size `1080x2400`.

| Edge | Result |
|---|---|
| Top 8 px | 97.60% white; ~1.82% black only from status bar icons/capsule, not a black bar |
| Bottom 8 px | no black; mean RGB `[240,244,249]`, normal light gesture/nav area |
| Left 8 px | 98.17% white, no black strip |
| Right 8 px | 98.17% white, no black strip |
| Corners | TL/TR white; BL/BR light nav-bar color; no letterbox bars |

## Saved evidence

- Raw map dump: `roms/coloros/logs/2026-11-24-v10-display-map.txt`
- Screenshot: `roms/coloros/logs/v10-display-map.png`

No flash, reboot, fastboot, wipe, or KSU module was used for this check.
