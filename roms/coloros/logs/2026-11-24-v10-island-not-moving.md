# V10 Island/capsule does not move with screenhole property — 2026-11-24

Owner observed that the media Island/capsule did not move while changing `ro.oplus.display.screenhole.positon`.

Conclusion: this is expected. `ro.oplus.display.screenhole.positon` moves the cutout/status-bar hole rectangle used by SystemUI, not the media capsule/Island art. The Island is rendered by SystemUI from `com.android.systemui:dimen/capsule_layout_max_height`, currently `30.0dip` (~82.5 px), while the physical sweetin hole is ~66 px / 24 dp.

Because `cmd overlay fabricate` cannot override DIMENSION resources safely and there is no platform key to repack SystemUI, a proper fix requires a baked, platform-signed SystemUI change (`capsule_layout_max_height = 24dp`). No safe live native fix exists.

Actions taken:
- Restored cutout property from trial value `507,-1:573,82` back to saved default `507,7:573,90`.
- SystemUI restarted PID 30827.
- DPI 440, punch-hole cutout enabled, Permissive.
- Screenshot: `roms/coloros/logs/v10-island-not-moving-restored.png`.

No KSU module, flash, reboot, wipe, or fastboot was used.
