# Native variable flashlight (Strength Torch) — V8 — report (v2.3)

Status: **live via the LSPosed hook + /data/local/tmp daemon; module v2.3 staged
for the next reboot.** The user confirmed v2.2 visibly changes brightness and
blinks; v2.3 keeps the same switch re-arm and widens both ranges.

## Outcome

| Item | Result |
|---|---|
| Root cause of "slider does nothing" | `qpnp_flash_led_node_set()` only updates software state; the current register is written only by `qpnp_flash_led_switch_set()`, which early-returns when the switch is on |
| Fix | daemon does `switch_2=0 -> torch_0/1=current -> switch_2=255` back-to-back (~1 ms off) |
| Levels | 20 steps: 12, 15, 19, 24, 30, 37, 45, 55, 67, 82, 100, 122, 148, 178, 213, 253, 300, 355, 420, 500 mA |
| Low end | 12 mA (driver clamps below ~12 mA); 8x dimmer than the old 100 mA floor |
| Max | 500 mA = `torch_0/max_brightness`; a write of 600 clamps to 500, so no safe way past it without a DT/kernel change |
| Blink | slider 0..100 -> off, 1090..40 ms period (50/50 duty, 20 ms min half) |
| Blink slider | injected at the bottom of the OPLUS detail panel; label shows the period |
| Hook | `StarlightNativeTorch-v2.3.apk`, versionCode 6, scope `com.android.systemui` |
| Module | `native-torch-ksu-v2.3.zip`, 8.7 kB (SystemUI.apk excluded), versionCode 230 |

## Mechanism

1. `getCameraId()` after → `mLevelAdjustSupport = true` (the OPLUS panel appears).
2. `mapToLevel$default` → `1+round(v*19)`, `getMaxFlashLightLevel()` → 20,
   `mapFromLevel` → `Pair(1.0, (level-1)/19)`.
3. `setLevel(int)` before → clamp 1..20, write `/data/local/tmp/native_torch.level`,
   skip the camera.
4. `setFlashlight(ZZ)` after → on: re-apply `mMemoryFlashlightLevel` after
   250 ms (OPLUS first-touch turns the torch on without calling setLevel);
   off: blink 0 + level 0.
5. `setFlashlightWithUsageTrack(false)` before → blink 0 + level 0.
6. `inflateSecondaryLayout()` after → blink SeekBar (writes
   `/data/local/tmp/native_torch.blink`).
7. Daemon: one `inotifyd` on both files; 20-entry table; generation-guarded
   blink loop; supervisor `while true; do torchd.sh; sleep 1; done`.

## Device verification (2026-11-12)

```
level 1/2/3/10/20 -> torch_0 12/15/19/82/500 mA, switch_2 255
level 0           -> switch_2 0
blink 1/50/100    -> ~1090 / 570 / 40 ms (sampled at 150/80/20 ms)
blink 0           -> switch stays on at the current level
tile off          -> blink 0, level 0, switch 0
UI swipe          -> levels 13..1 (hook log), blink label "28% (804 ms)"
tile on           -> re-applied memory level 13 (148 mA)
write 600 mA      -> readback 500 (hardware/driver clamp)
```

## Install state

- Hook v2.3: `pm install -r` -> versionCode 6/2.3, SystemUI restarted (pid 25541).
- Module v2.3: `ksud module install` -> `/data/adb/modules_update/native_torch`;
  KernelSU-Next applies it on the next boot. The active module is still v1.0
  and the current boot runs `/data/local/tmp/torchd-v23.sh` under a supervisor.
- No reboot was performed.

## Remaining doubts

1. Module v2.3 boot path (post-fs-data files + service.sh supervisor) needs one
   reboot to confirm; the live daemon is the same script, so risk is low.
2. Physical brightness/blink at the new extremes (12 mA, 40 ms) was not
   measured; the user's eye test is the final check.
3. The `flashv2 ... led_status1=8` IRQ log still appears on activation; it did
   not prevent current changes and is not explained.
4. A brightness change needs a ~1 ms switch cut; at 40 ms blink the LED is
   already switching, so no extra visible flicker.
5. The tile's memory level is whatever the OPLUS controller restored; after a
   SystemUI restart it may be 0 until the panel is used.
