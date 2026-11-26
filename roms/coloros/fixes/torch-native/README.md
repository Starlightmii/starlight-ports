# Native variable flashlight (Strength Torch) — ColorOS 17 / sweetin

20-step native flashlight (12..500 mA, fine dim end) plus a blink-speed
slider (40..1090 ms) in the OPLUS QS torch panel. Runtime path: LSPosed hook
→ 0666 level/blink files → supervised root daemon that re-arms `switch_2`.

## Mechanism

The OPLUS tile exposes its long-press strength panel only when
`FlashlightControllerImpl.mLevelAdjustSupport` is true; the Xiaomi camx HAL
reports `strengthMaximumLevel=1`, so the hook forces the flag.

The LED driver (`leds-qpnp-flash-v2.c`) only programs the current register in
`qpnp_flash_led_switch_set()`. `qpnp_flash_led_node_set()` (the
`torch_0/1/brightness` write) merely updates software state, and
`switch_set()` early-returns when the switch is already on. A brightness
change therefore needs a real re-arm:

    switch_2 = 0  ->  torch_0 = torch_1 = current  ->  switch_2 = 255

The daemon does those four writes back-to-back (~1 ms off), so the slider
changes brightness without the 13-26 ms cut/flicker of the old init triggers.

## Levels

`OplusFlashLightLevelHelper` is hooked to 20 steps (stock 4):
`mapToLevel$default` → `1 + round(v*19)`, `getMaxFlashLightLevel()` → 20,
`mapFromLevel` → `Pair(1.0, (level-1)/19)`.

| level | 1 | 2 | 3 | 4 | 5 | 6 | 7 | 8 | 9 | 10 |
|---|---|---|---|---|---|---|---|---|---|---|
| mA | 12 | 15 | 19 | 24 | 30 | 37 | 45 | 55 | 67 | 82 |

| level | 11 | 12 | 13 | 14 | 15 | 16 | 17 | 18 | 19 | 20 |
|---|---|---|---|---|---|---|---|---|---|---|
| mA | 100 | 122 | 148 | 178 | 213 | 253 | 300 | 355 | 420 | 500 |

`torch_0/1/max_brightness` is 500 mA, so 500 is the hardware/driver ceiling
(a write of 600 is clamped to 500). The driver clamps requests below ~12 mA,
so level 1 is the dimmest useful setting (8x dimmer than the old 100 mA floor).

## Blink slider

A second SeekBar is injected at the bottom of
`OplusQSFlashlightDetailView` (`inflateSecondaryLayout`). It writes
`/data/local/tmp/native_torch.blink`; the daemon toggles `switch_2`:

| slider | 0 | 1 | 25 | 50 | 75 | 100 |
|---|---|---|---|---|---|---|
| period | off | 1090 ms | 835 ms | 570 ms | 305 ms | 40 ms |

50/50 duty, 20 ms minimum half-period. The blink loop is generation-guarded
and exits on a new speed/off event - no `kill`, no stale PID. Level changes
during a blink are picked up by the loop on the next on-cycle.

## Hook details (v2.3)

- `getCameraId()` after → `mLevelAdjustSupport = true`.
- `setLevel(int)` before → clamp 1..20, write the level file, skip the camera.
- `setFlashlight(ZZ)` after → on: re-apply `mMemoryFlashlightLevel` after
  250 ms (covers the OPLUS first-touch path, which enables the torch without
  calling `setLevel`); off: write blink 0 + level 0 (stops a running blink).
- `setFlashlightWithUsageTrack(false)` before → same off cleanup.
- `mapToLevel$default`, `getMaxFlashLightLevel`, `mapFromLevel` → 20 steps.
- `inflateSecondaryLayout()` after → inject the blink SeekBar.

## Artifacts

| Path | What |
|---|---|
| `build/native-torch-ksu-v2.3.zip` | KernelSU module v2.3 (8.7 kB): supervised daemon, 20-level table, blink, sepolicy, initrc fallback |
| `hook/StarlightNativeTorch-v2.3.apk` | LSPosed module v2.3 (versionCode 6), scope `com.android.systemui` |
| `build/native-torch-ksu-v1.0.zip` | old v1.0 (init triggers, 4 levels) — kept |
| `build/native-torch-ksu-v2.0.zip` | old v2.0 (no-cut daemon) — kept |
| `files/SystemUI-patched.apk` | bake-in SystemUI (Starlight key, **not boot-safe** on release-keys) |

### Module internals

- `bin/torchd.sh` — the daemon: one `inotifyd` watches the level and blink
  files; `apply_level` does the switch re-arm with a 20-entry mA table;
  `blink_loop` is generation-guarded.
- `service.sh` — creates the 0666 files and starts a supervisor
  (`while true; do torchd.sh; sleep 1; done`), so the daemon restarts if it
  ever exits.
- `post-fs-data.sh` — creates `native_torch.level`, `.blink`, `.gen` (0666).
- `initrc/native-torch.rc` — legacy `vendor.torch.set` triggers (0..5,
  100..500 mA) for a missing/unwritable handoff file; they cannot change the
  current while the switch is on.
- `sepolicy.rule` — `platform_app` may write `shell_data_file`; `ksu` may
  write `sysfs`.

## Install (no reboot for the hook; module update applies on reboot)

Current boot (already done on the test device):

```bash
adb install -r -d hook/StarlightNativeTorch-v2.3.apk
# LSPosed: enable "Starlight Native Torch", scope com.android.systemui
# restart SystemUI (killall com.android.systemui) -> hook reloads
# push bin/torchd.sh to /data/local/tmp and start it (or let the module do it)
```

KernelSU module:

```bash
su -c 'ksud module install /data/local/tmp/native-torch-ksu-v2.3.zip'
# KernelSU-Next stages to /data/adb/modules_update/native_torch;
# it becomes active on the next boot. No reboot was performed here.
```

## Verify

```bash
cat /data/local/tmp/native_torch.level        # 0..20
cat /data/local/tmp/native_torch.blink        # 0..100
cat /sys/class/leds/led:torch_0/brightness    # 12..500 (level table)
cat /sys/class/leds/led:switch_2/brightness   # 255 on, 0 off
logcat -s starlight-torch-native              # daemon: level=.. current=.., blink speed=..
logcat -s StarlightNativeTorch                # hook: level=N -> file
```

## Why the SystemUI.apk is not a drop-in replacement

The live SystemUI is signed with OPPO's release platform key
(SHA-256 `e4980240...0bf9e`); SystemUI requests ~100 pure `signature`
permissions from `android`, so a re-signed APK loses `STATUS_BAR_SERVICE`,
`DEVICE_POWER`, etc. and crash-loops. The bake-in kit
(`files/SystemUI-patched.apk`, `bakein/apply-to-tree.sh`) is correct but must
be signed with the ROM platform key (or DSV). The runtime LSPosed path is
used instead.

## Bake-in (next image)

```
system_ext/priv-app/SystemUI/SystemUI.apk      <- files/SystemUI-patched.apk (platform-signed)
vendor/etc/init/hw/init.target.rc              <- append files/init/torch.rc
vendor/etc/selinux/vendor_sepolicy.cil         <- append files/sepolicy/torch.cil
vendor/etc/selinux/vendor_property_contexts    <- append files/vendor_property_contexts.add
vendor/etc/selinux/precompiled_sepolicy        <- REMOVE (+ .sha256 sidecars)
```

## Revert

```bash
roms/coloros/fixes/torch-native/revert.sh dd89fda1   # uninstalls the hook
# KernelSU manager -> remove the module -> reboot
```

Nothing under `/system`, `/vendor` or `/system_ext` is modified by the module.
