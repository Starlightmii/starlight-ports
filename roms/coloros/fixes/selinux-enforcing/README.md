# SELinux Enforcing — Known Issue

**Status: OPEN / NOT WORKING.** The ColorOS 17 port on sweetin boots and runs
stably only in **Permissive** mode. Do not describe enforcing as fixed,
working, or release-ready.

| Item | Value |
|---|---|
| Device | Redmi Note 10 Pro Max (`sweetin`) |
| ROM | Starlight ColorOS 17 (Android 17 / API 37) |
| Current mode | `Permissive` |
| Enforcing module | `starlight_selinux_enforcing` v2.0 (versionCode 4) |
| Module state | disabled, removed from `/data/adb/modules` on 2026-11-09 |
| Preserved copy | `/data/local/tmp/removed-modules/starlight_selinux_enforcing-2026-11-09/` |
| Blocker type | incomplete sepolicy allow rules, not a kernel bug |

## What happens when enforcing is enabled

The enforcing path was tested with an instrumented flip and a 3-strike
self-revert. It is not safe to leave enabled.

1. **Boot reaches system_server, then restarts (~2 min).** Denials on
   `vendor.qti.hardware.perf::IPerf` and `hal_audio_hwservice` cause the audio
   HAL to deinitialize; system_server is killed and the device reboots.
2. **Separate EGL/graphics crash at 2–17 s.** `EGL_NOT_INITIALIZED` occurs even
   before the enforcing flip. This is a graphics/display issue, not SELinux.
3. **30.8 s freeze is the KernelSU boot log timeout**, not a kernel lockup.
4. **Zygote `mounton` abort on an unlabeled path** was fixed separately and is
   no longer a blocker.

The first failure is policy completeness: the port is missing allow rules for
vendor HALs and services that ColorOS expects. Each fix requires a flip cycle,
so this is a multi-boot project, not a one-line change.

## What is safe today

- Permissive mode is stable and is the shipped state.
- CTS properties (`ro.debuggable=0`, `ro.secure=1`, `ro.adb.secure=1`,
  `ro.build.type=user`) are independent of SELinux mode and remain active.
- The permissive KSU module is disabled; it is redundant with the ROM's
  current permissive state.

## Do not

- Do not claim `SELinuxHostTest#testGlobalEnforcing` passes.
- Do not publish an enforcing ZIP as a working release asset.
- Do not enable the v2.0 module on a daily device.
- Do not combine the enforcing flip with a first-boot test; the 3-strike
  self-revert is a safety net, not a fix.

## Finish criteria

Enforcing can be marked done only when all of these are true:

1. `getenforce` returns `Enforcing` after a full boot.
2. The device stays up for at least 60 s with no HAL deinit or system_server
   restart.
3. `dmesg` / `logcat` show no repeated `avc: denied` for the vendor perf and
   audio HAL paths.
4. CTS `SELinuxHostTest#testGlobalEnforcing` passes.
5. The 3-strike self-revert remains in place for safety.

## Next investigation

Instrument the flip and collect denials in one pass:

```sh
adb shell su -c 'dmesg -w' > dmesg-enforcing.log &
adb shell su -c 'setenforce 1'
# wait 60 s or until restart
```

Add the smallest allow rule for each repeated denial, rebuild the
`sepolicy.rule`, and repeat. Keep `boot-completed.sh`'s health check and
self-revert until the 60 s criterion is met.

## Release blurb

> **SELinux enforcing — known open issue.** The port currently runs in
> Permissive mode. An enforcing module exists but is disabled: the vendor
> sepolicy is incomplete, and flipping to enforcing causes audio HAL
> deinitialization and a system_server restart. There is no working enforcing
> ZIP in this release. Permissive is the stable, shipped state.

## Evidence

- `roms/coloros/logs/2026-11-09-selinux-enforcing-status.md`
- Device `dd89fda1`, 2026-11-09: `getenforce` → `Permissive`;
  `starlight_selinux_enforcing` carried a `disable` flag before removal.
