# Starlight Native Torch — KernelSU module (v2.3)

20-step variable flashlight (12..500 mA, fine dim end) plus a 40..1090 ms
blink-speed slider for the OPLUS QS torch panel on ColorOS 17 / sweetin.

## Why a daemon and a switch re-arm

`leds-qpnp-flash-v2.c` programs the current register only inside
`qpnp_flash_led_switch_set()`. `qpnp_flash_led_node_set()` (writing
`torch_0/1/brightness`) just updates software state, and `switch_set()`
early-returns when the switch is already on. A brightness change while the
torch is on is therefore a no-op unless the switch is re-armed:

    switch_2 = 0  ->  torch_0 = torch_1 = current  ->  switch_2 = 255

v1.0 did this per slider tick but with 13-26 ms between the writes (init
property round trip) -> visible flicker. v2.0/v2.1 tried to avoid the cut and
changed nothing at all. v2.3 does all four writes back-to-back in one process
(~1 ms off).

## How it runs

1. The LSPosed hook (`StarlightNativeTorch-v2.3.apk`) maps the panel to 20
   levels and writes `/data/local/tmp/native_torch.level` (plus
   `native_torch.blink` from the injected slider).
2. `post-fs-data.sh` / `service.sh` create those files `0666` (SystemUI is a
   normal app uid and cannot create them).
3. `service.sh` starts a supervisor:
   `while true; do torchd.sh; sleep 1; done`.
4. `bin/torchd.sh`: one `inotifyd` watches both files; `apply_level` does the
   switch re-arm with a 20-entry mA table; `blink_loop` toggles `switch_2`
   (50/50 duty, generation-guarded, no kill).

## Levels (mA)

    12 15 19 24 30 37 45 55 67 82 100 122 148 178 213 253 300 355 420 500

`torch_0/1/max_brightness` is 500 (hardware/driver ceiling; 600 clamps to
500). The driver clamps requests below ~12 mA, so 12 mA is the dimmest useful
level.

## Blink

    slider 0 -> off, 1 -> 1090 ms, 50 -> 570 ms, 100 -> 40 ms (20 ms half)

## Files

- `bin/torchd.sh` — supervised root daemon (switch re-arm, level table, blink).
- `post-fs-data.sh` / `service.sh` — 0666 handoff files + supervisor start.
- `initrc/native-torch.rc` — legacy `vendor.torch.set` triggers (0..5,
  100..500 mA) for a missing/unwritable handoff file.
- `sepolicy.rule` — `platform_app` -> `shell_data_file`, `ksu` -> `sysfs`.
- `apk/SystemUI.apk` — patched SystemUI (Starlight key), inert; not boot-safe
  on release-keys (see the fix README).

## Install

1. KernelSU manager -> Modules -> install `native-torch-ksu-v2.3.zip`
   (or `su -c 'ksud module install ...'`). KernelSU-Next stages it to
   `modules_update/native_torch`; it becomes active on the next boot.
2. Install/update `StarlightNativeTorch-v2.3.apk` and enable it in LSPosed
   (scope `com.android.systemui`).
3. Restart SystemUI for the hook; the module's boot scripts need the reboot.

## Verify

    cat /data/local/tmp/native_torch.level        # 0..20
    cat /data/local/tmp/native_torch.blink        # 0..100
    cat /sys/class/leds/led:torch_0/brightness    # 12..500
    cat /sys/class/leds/led:switch_2/brightness   # 255 on / 0 off
    logcat -s starlight-torch-native              # level=.. current=.., blink speed=..
    logcat -s StarlightNativeTorch                # hook level writes
