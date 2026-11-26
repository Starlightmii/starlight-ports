# Torch variable brightness — live app-fix session (2026-11-03)

Device: sweetin dd89fda1, ColorOS 17 V3 via DSU, root adb (uid=0, su domain).
Live-debug only: no reboot, no flash, no writes outside `/data/local/tmp`
(plus the sanctioned `settings put` / `start` calls).

## Root cause

**The vendor daemon `starlight-torchd` was not running.**

At session start:

```
$ getprop init.svc.starlight-torchd   -> stopped
$ ps -A | grep -iE 'torchd|starlight' -> only com.starlight.torch (u0_a90)
$ settings get global starlight_torch_on    -> 0
$ settings get global starlight_torch_level -> 432
$ cat /sys/class/leds/led:torch_0/brightness -> 432
$ cat /sys/class/leds/led:switch_2/brightness -> 0
```

The app was writing `starlight_torch_on` / `starlight_torch_level` correctly
(WRITE_SECURE_SETTINGS is granted — see below), but with the service in
`stopped` state nothing translated those settings into sysfs writes, so the
slider changed the settings value and nothing lit up. The tile still appeared
to "toggle" because its on/off state is drawn from the same Settings.Global
value, independent of the daemon.

Secondary findings (not the cause of the slider symptom, but must not ship):

1. A **stray `/data/app` update** of `com.starlight.torch`
   (`sha256 86e0a90b…`, installed 15:03 today, not present in the repo) is
   active instead of the baked `/system/priv-app/StarlightTorch/StarlightTorch.apk`
   (`sha256 282ed6bb…`, identical to `fixes/torch-variable/files/StarlightTorch.apk`).
   Its `LevelActivity` is byte-for-byte equivalent in behaviour, but its
   `TorchTile.onClick()` is a level-cycling experiment **with a real bug**:

   ```java
   public void onClick() {
       if (isOn(this)) {
           setOn(this, true);          // BUG: was meant to turn OFF
       } else {
           int level = getLevel(this);
           if (level < 125) i = 125;
           else if (level < 250) i = 250;
           else if (level < 375) i = 375;
           else if (level < 500) i = MAX_LEVEL;
           else setOn(this, false);    // then immediately re-enabled below
           setLevel(this, i);
           setOn(this, true);
       }
       updateTile();
   }
   ```

   Result: the QS tile can never switch the torch off, and at level 500 a tap
   looks like a no-op. This build is **not** in `fixes/torch-variable/src/`
   (the repo source has the correct `setOn(this, !isOn(this))` toggle).
2. **Repo script drift**: the deployed `/vendor/bin/starlight-torchd.sh`
   (`sha256 40ad4ac1…`) contains the `first_run` boot guard; the repo copy
   `fixes/torch-variable/files/starlight-torchd.sh` (`sha256 92deb17c…`) does
   **not**. Building V4 from the fix folder as-is reintroduces the
   "stale starlight_torch_on=1 turns the torch on at boot" bug.

## Why the daemon was stopped

No init history survived: the dmesg ring only reaches back ~7 minutes
(`[12418]` at session time vs uptime 12436 s) and logd rotated past the
relevant window, so no `init: Service 'starlight-torchd' ...` line exists.

Evidence collected:

- `init.svc.starlight-torchd=stopped`, no matching process.
- `kill -9 <init daemon pid>` → init immediately respawned it
  (`svc=running`, new pid 15898), so init's restart path itself is healthy.
- `/data/local/tmp/starlight-torchd-fixed.sh` + `torchd.log` dated 14:57,
  and a **second, manual copy of the daemon was already running as pid 3783**
  (`sh /data/local/tmp/starlight-torchd-fixed.sh`, parent init).

The most probable cause is therefore an explicit `stop starlight-torchd` in the
earlier debugging session that then ran the manual copy in its place (the
14:57 artifacts match that sequence); init's crash-restart limit
(4 restarts / 4 min → permanently `stopped`) is the other possibility and
cannot be excluded without a longer dmesg. Both failure modes have the same
symptom and the same hardening requirement below.

## Live fix applied

1. `kill -9 3783` — removed the stale manual daemon so only one consumer runs.
2. `start starlight-torchd` — service back to `running` (pid 11774, respawned
   as 15898 after the resilience test).
3. No permission change was needed: `dumpsys package com.starlight.torch`
   already shows `android.permission.WRITE_SECURE_SETTINGS: granted=true`, and
   `/system/etc/permissions/privapp-permissions-com.starlight.torch.xml` exists
   and grants it.
4. No APK change made live (installing/uninstalling would write outside the
   permitted paths). See "V4 tree changes" for the required action.

## Live test results

Daemon only (adb `settings put`, same provider path the app uses):

| action | settings | led:torch_0 | led:switch_2 |
|---|---|---|---|
| start | on=0 level=432 | 432 | 0 |
| on=1, level=100 | on=1 level=100 | **100** | **1** |
| level=350 | on=1 level=350 | **350** | 1 |
| on=0 | on=0 level=350 | 350 | **0** |

App only (init daemon only, manual daemon killed; real touch events via
`input swipe` on the SeekBar of `com.starlight.torch/.LevelActivity`):

| action | settings | led:torch_0 | led:switch_2 |
|---|---|---|---|
| open LevelActivity (onCreate writes on=1) | on=1 level=113 | 113 | 1 |
| swipe thumb right | on=1 level=**328** | **328** | 1 |
| tap "Turn off" button | on=**0** level=328 | 328 | **0** |

Latency from `settings put` to sysfs ≈ **0.94 s** (0.4 s poll + SettingsProvider
async flush), which is the reason a slow drag can feel unresponsive.

Resilience test: `kill -9` on the daemon pid → init respawned it within 2 s,
`init.svc.starlight-torchd=running`, new pid.

Final state left on device: `init.svc.starlight-torchd=running`,
`starlight_torch_on=0`, `starlight_torch_level=300`, torch_0=300,
switch_2=**0** (torch OFF).

## Does the app work end-to-end?

**Yes, for the slider and the Turn-off button**, with the daemon running.
Real touch on the SeekBar changed `starlight_torch_level` 113 → 328 and the LED
current followed exactly; the activity's "Turn off" button set `on=0` and the
daemon dropped `switch_2` to 0. No `SecurityException` appears in logcat and
the permission is granted at runtime.

The one broken app behaviour on the live device is the **stray tile build**,
whose click handler cannot turn the torch off.

## V4 tree changes required

1. **Do not ship the stray APK.** Rebuild `files/StarlightTorch.apk` from
   `src/` (the repo source has the correct tile toggle) and verify
   `sha256 = 282ed6bb…` or update the manifest hash after a rebuild. The
   `/data/app` update `86e0a90b…` must not be part of any image or installer.
   Test DSU builds on clean userdata, because a persisted `/data/app` update
   silently overrides `/system/priv-app`.
2. **Sync the daemon script**: copy the deployed
   `/vendor/bin/starlight-torchd.sh` (`40ad4ac1…`, includes the `first_run`
   boot guard) over `fixes/torch-variable/files/starlight-torchd.sh`, then
   update `manifest.yaml`'s `script_sha256` to `40ad4ac1…`. The exact delta is
   the added `first_run=1` plus the `if [ "$first_run" = "1" ] … on=0` block in
   the poll loop.
3. **Harden the init unit** (`files/starlight-torchd.rc`) so a `stop` or a
   crash-limit stall self-heals:

   ```
   service starlight-torchd /system/bin/sh /vendor/bin/starlight-torchd.sh
       class late_start
       user root
       group root system
       seclabel u:r:init:s0

   on property:sys.boot_completed=1
       start starlight-torchd
   ```

   The `on property:` trigger must be a separate top-level block (it is not a
   service option). Keep the service non-oneshot so init's respawn works; do
   **not** mark it `critical` (a repeat crash would reboot the device).

4. **Reduce latency** in the script: `POLL=0.4` → `POLL=0.15`. The 0.94 s
   observed response is dominated by the poll interval; 0.15 s keeps CPU cost
   negligible (one `stat` per tick) and makes the slider feel live. Optionally
   skip the `abx2xml`+`sed` parse when `on`/`lvl` are unchanged (already
   effectively done via the signature check).

5. **No Java change is required for the slider.** `LevelActivity` and
   `TorchTile.setLevel/setOn` in `src/` are correct and were exercised live.
   The only source-level defect found is in the *stray binary* (`onClick`
   calling `setOn(this, true)` in the on-branch); the repo source already has
   `setOn(this, !isOn(this))`, so no edit to
   `fixes/torch-variable/src/` is needed — just make sure V4 is built from it.

6. **Privapp permissions are already correct** —
   `privapp-permissions-com.starlight.torch.xml` granting
   `android.permission.WRITE_SECURE_SETTINGS` is present and granted at runtime;
   keep it and keep the APK in `/system/priv-app` (moving it to `/product` or
   `/app` would drop the grant).

## Reproduction / verification commands

```
getprop init.svc.starlight-torchd          # must be "running"
ps -A -o PID,ARGS | grep starlight-torchd  # exactly one sh
settings put global starlight_torch_level 123
cat /sys/class/leds/led:torch_0/brightness # 123 when on=1
am start -n com.starlight.torch/.LevelActivity
# drag the SeekBar; `settings get global starlight_torch_level` must change
```
