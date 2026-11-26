# V10 cutout user choice — punch-hole only (2026-11-24)

Owner correction: my fabricated cutout RRO experiment was wrong. The desired live setting is **Developer Options → Display cutout → Punch Hole cutout only**. The default/full cutout is too big on this port.

Actions taken:
- Disabled `com.android.shell:StarlightSweetCutoutFix`.
- Disabled `com.android.shell:StarlightSweetCutoutAligned`.
- Enabled `com.android.internal.display.cutout.emulation.hole`.
- Reapplied `wm density 440`.

Verified:
- DPI: 440 physical.
- Smallest width: 392 dp, which is exactly correct for 1080 px at 440 dpi.
- Active cutout overlay: `com.android.internal.display.cutout.emulation.hole` only.
- Screenshot: `roms/coloros/logs/v10-cutout-punchhole-restored.png`.

No flash, reboot, fastboot, wipe, or KSU module was used.
