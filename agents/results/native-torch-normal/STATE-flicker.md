# native-torch flicker fix — work state

## State
task: native-torch-flicker (v2.0)
status: in_progress
last_verified: 2026-11-10 device high-res sampler: each `vendor.torch.set=N` change runs the init trigger `switch_2=0 -> torch_N=N*100 -> switch_2=255`; sw=0 window <=13-26 ms per tick; daemon never applies (logcat tag starlight-torch-native empty). Non-root (uid 10382) can write the three LED nodes after chmod 0666. SystemUI uid=10151, domain platform_app, SELinux Permissive.
next_step: build Hook v2.0 (direct sysfs smooth apply + property fallback) and module v2.0 (smooth rc, chmod post-fs-data, daemon v2), install live, kill SystemUI to reload hook.

## Root cause (confirmed)
`roms/coloros/fixes/torch-native/module/native-torch/initrc/native-torch.rc` writes
`led:switch_2=0` then `torch_0/1 = N*100` then `switch_2=255` for EVERY level
property change. A slider drag = several level ticks (OPLUS dispatcher applies
at ~50 ms cadence), so the LED supply is cut once per tick -> visible flicker.

## Evidence
- 13 ms sampler, step 2->3->4: sw drops to 0 (idx 50) and recovers next sample; off window <26 ms.
- rapid 1..4 at 30 ms spacing: torch current jumps without sw ever being sampled at 0 in some ticks (window too short) but init still executes 0->N->255 each time.
- `logcat -s starlight-torch-native` empty -> fallback daemon never applies; only init triggers run.
- `/sys/class/leds/led:{torch_0,torch_1,switch_2}/brightness` = `-rw-r--r-- system system`; SystemUI uid 10151 cannot write (DAC) until chmod 0666.
- non-root write test after chmod 0666: 100 -> sw 255 -> 300 (sw stays 255) -> 400 (sw stays 255) -> sw 0 OK.
- SystemUI SELinux: u:r:platform_app:s0; getenforce = Permissive.
- Local sysfs test proved smooth sequence: change torch_0/1 while sw=255, never drop sw on level change.

## Plan
1. hook v2.0: setLevel -> sysfs smooth apply (read state, write torch_0/1, write sw=255 only if off); fallback to `vendor.torch.set` on failure; log level changes.
2. module v2.0: rc smooth sequence, post-fs-data+service chmod 0666 nodes, daemon smooth apply, sepolicy allow platform_app sysfs, version bump.
3. Install: pm install -r hook, kill SystemUI, ksud module install, restart daemon. No reboot.
4. Update README/manifest/REPORT/STATE.
