# V10 cutout — pointer-location tap alignment (2026-11-24)

Owner enabled Developer Options → Pointer location and tapped the exact camera punch-hole area.

## Measured tap coordinates
- Samples: 27 red tap markers extracted from 30 screenshots.
- Median center: **X 540.5, Y 53.5**.
- Mean: X 540.45, Y 53.98.
- X std 6.23, Y std 6.75 (tap spread around the hole).

## Applied value
Using the V8 hole rectangle width/height (66 × 83 px) centered on the measured point:
- New `ro.oplus.display.screenhole.positon`: **507,12:573,95**
- Previous value before tap alignment: `507,73:573,156`
- V8 original: `507,40:573,123`

Pointer location was turned off after capture (`settings put system pointer_location 0`), SystemUI restarted, PID 22176, boot stable, DPI 440, Permissive.

Screenshot: `roms/coloros/logs/v10-cutout-tap-centered.png`.

No flash, reboot, fastboot, wipe, or KSU module was used.
