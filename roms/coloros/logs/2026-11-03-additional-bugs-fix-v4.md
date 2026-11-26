# V4 Fix E — remaining "additional bugs" (Issue 14 items 1–3)

## State
task: 2026-11-03-additional-bugs-fix-v4 (V4 batch, fix E)
status: done — documentation only, **0 tree edits**, 0 prop changes, 0 removals
device: dd89fda1 (sweetin), adb root uid=0, no `su`
trees: /data/DNA/DNA_V3_MERGED (merged 5-part system source)
       /data/DNA/DNA_V2_FINAL (full source: system_ext / product / vendor / odm)
constraints honoured: no flash, no DSU, no reboot, no /data wipe, no `rm`,
  no base-image writes, no changes to DMS/cts rc, build.prop fixes #1/#6/#A,
  or fixes #1–#7 + A + B + C + D artifacts.
last_verified:
  `md5sum` of every fix artifact -> identical to the values recorded by fixes
    #1–#7 + A + B + C + D (list in "Verification" below)
  `find /data/DNA/DNA_V3_MERGED /data/DNA/DNA_V2_FINAL -newer
   /data/local/tmp/fixE-marker-20261103-2153 -type f | wc -l` -> 0
  `dumpsys activity lastanr` -> `<no ANR has occurred since boot>`
  `service list | grep secure` -> `295 secure_element: [android.se.omapi.ISecureElementService]`
next_step: none for fix E. Native ColorOS torch-panel research is still pending
  (separate task); do not remove the torch APK/daemon until that lands.

## Log
- 21:44 `ls /data/DNA` -> DNA_V2_FINAL and DNA_V3_MERGED both present
- 21:44 `find ... -iname '*torch*'` -> APK + privapp xml in both trees;
  daemon script + rc only in V2_FINAL/vendor
- 21:45 `sha256sum` torch APK -> 282ed6bb… (matches the correct baked APK)
- 21:45 `dumpsys package com.android.se` -> present,
  codePath=/system/app/SecureElement, versionName=17.0.00, persistent, enabled=0
- 21:46 `dumpsys activity lastanr` -> no ANR since boot
- 21:46 `ps -A` -> `vendor.qti.secure_element@1.2-service` (pid 1243) and
  `com.android.se` (pid 3728) both running
- 21:47 `getprop persist.sys.timezone` -> Asia/Kolkata (already set)
- 21:48 `cat /sys/class/rtc/rtc0/since_epoch` -> 101118702 (1973-03-16)
- 21:50 `grep persist.sys.timezone` in both trees -> already present in
  my_product/build.prop:60 and my_region/build.prop:3
- 21:53 created marker `/data/local/tmp/fixE-marker-20261103-2153`
- 21:53 `find … -newer marker` -> 0 files (no tree edit made this session)

---

## Item 1 — StarlightTorch launcher icon / drop decision

### Finding (current tree state, read-only)

`com.starlight.torch` is present in **both** source trees; the two copies are
hardlinks of the same inode.

| Artifact | Path | Size | md5 | sha256 | mode / inode |
|---|---|---|---|---|---|
| APK | `V3_MERGED/system/system/priv-app/StarlightTorch/StarlightTorch.apk` | 16,880 B | `55b02b18…` | `282ed6bb…` | 0644 root:root, inode 228373 nlink=2 |
| APK (alias) | `V2_FINAL/system/system/priv-app/StarlightTorch/StarlightTorch.apk` | 16,880 B | same inode | same | 0644 root:root |
| privapp permissions | `V3_MERGED/system/system/etc/permissions/privapp-permissions-com.starlight.torch.xml` | 222 B | `4357fccb…` | — | 0644 root:root, inode 228293 nlink=2 |
| privapp permissions (alias) | `V2_FINAL/system/system/etc/permissions/privapp-permissions-com.starlight.torch.xml` | 222 B | same inode | — | 0644 root:root |
| daemon script | `V2_FINAL/vendor/bin/starlight-torchd.sh` | 2,515 B | `b105b482…` | `40ad4ac1…` | 0755 root:root |
| daemon init unit | `V2_FINAL/vendor/etc/init/starlight-torchd.rc` | 424 B | `acdb5584…` | `605ac77d…` | 0644 root:root |

Notes:
- The APK hash `282ed6bb…` is the **correct baked APK** (the stray `/data/app`
  update `86e0a90b…` from the 2026-11-03 live session is not in either tree).
- `privapp-permissions-com.starlight.torch.xml` grants only
  `android.permission.WRITE_SECURE_SETTINGS`.
- The daemon is in the **vendor** partition, so it exists only under
  `V2_FINAL/vendor`; `V3_MERGED` has no vendor tree (its vendor.img was packed
  from `V2_FINAL/vendor`). No second copy exists anywhere else.
- The daemon script is the **synced** copy (md5 `b105b482…`, includes the
  `first_run` boot guard documented in 2026-11-03-torch-app-fix-live.md).

### Action
**No action — note only. Nothing removed, nothing disabled.**

Reasoning (per the task decision and repo state):
- The V4 decision is to **drop the StarlightTorch APK** in favour of the stock
  ColorOS flashlight panel, but that native-panel research is still **pending**.
- The task explicitly says to prefer *not* removing unless the removal is
  clearly part of the drop, and to keep the daemon for the variable-brightness
  path until the native panel exists.
- Therefore the APK, its privapp-permissions xml, and the daemon script/rc are
  all left in place.

If the drop is confirmed later, the removal set is exactly:
1. `system/system/priv-app/StarlightTorch/` (both trees — same inode)
2. `system/system/etc/permissions/privapp-permissions-com.starlight.torch.xml`
   (both trees — same inode)
3. `vendor/bin/starlight-torchd.sh` + `vendor/etc/init/starlight-torchd.rc`
   **only if** the native panel also replaces the variable-brightness path.
   Keep the daemon while the native panel is still research.

## Item 2 — `com.android.se` / SecureElementService ANR at boot

### Finding
- `com.android.se` is present and healthy in the current build:
  - APK: `V3_MERGED/system/system/app/SecureElement/SecureElement.apk`
    (356,968 B, md5 `308b93a2…`, inode 204387 nlink=2; same inode as the
    `V2_FINAL` copy).
  - Package: `com.android.se`, versionName `17.0.00`, `SYSTEM HAS_CODE
    PERSISTENT ALLOW_CLEAR_USER_DATA`, data dir
    `/data/user_de/0/com.android.se`.
- The HAL it needs is **present and running**:
  - `/odm/bin/hw/vendor.qti.secure_element@1.2-service` (41,432 B)
  - runtime pid 1243, `S` state
  - declared in `V2_FINAL/odm/etc/vintf/manifest.xml:23` and
    `V2_FINAL/odm/etc/vintf/manifest_dsds.xml:31`
    (`android.hardware.secure_element` 1.2, instances SIM1/SIM2/eSE1)
- The service is registered and bound:
  - `service list` -> `295 secure_element: [android.se.omapi.ISecureElementService]`
  - `dumpsys activity service com.android.se` -> `SERVICE
    com.android.se/.SecureElementService e126f0c pid=3728 user=0`
  - `ps -A` -> `com.android.se` pid 3728, persistent
- **No ANR on the current boot** (uptime ~4 h 44 m):
  - `dumpsys activity lastanr` -> `<no ANR has occurred since boot>`
  - no `anr`/`system_app_anr` file in `/data/system/dropbox`; the 1000-entry
    dropbox is full of the legacy Dolby `SYSTEM_TOMBSTONE` records only.
- Fix #7 did **not** touch `secure_element`: the VINTF edit added
  `sepolicy-version 30.0` and removed only `perf2` / `cwb` / AIDL `gnss`.
  The secure_element HAL requirement is still declared in the ODM manifest.

### Judgment: **KEEP**
Reasoning:
- The ANR in the V3 diagnosis was a **one-time boot-time bind timeout**, not a
  crash loop. The service is persistent and binds successfully after the HAL
  starts; it is healthy on the current boot with no ANR record.
- The missing-HAL theory is false for this package: the QTI secure_element HAL
  binary exists and is running, and the ODM manifest declares it.
- `com.android.se` provides OMAPI / eSE and SIM secure-element access. On
  sweetin the QTI HAL supports SIM1/SIM2/eSE1; disabling the package could
  break NFC/eSE and SIM-based secure services. There is no evidence of a
  crash-loop source, so the conservative choice is to keep it enabled.
- No tree change, no `pm disable`, no prop change.

## Item 3 — RTC timestamp jumps (1970-01-01 / 1973-03-16 / 2026-11-03)

### Finding
- The tree **already sets the correct India timezone** in both sources:
  - `V3_MERGED/system/my_product/build.prop:60` -> `persist.sys.timezone=Asia/Kolkata`
  - `V3_MERGED/system/my_region/build.prop:3`  -> `persist.sys.timezone=Asia/Kolkata`
  - `V2_FINAL/my_product/build.prop:60`        -> `persist.sys.timezone=Asia/Kolkata`
  - `V2_FINAL/my_region/build.prop:3`          -> `persist.sys.timezone=Asia/Kolkata`
  (plus `persist.sys.oplus.region=IN`, `ro.product.locale=en-IN` in the same
  region props). Live `getprop persist.sys.timezone` -> `Asia/Kolkata`.
- Live time keeping:
  - wall clock `date` -> `Tue Nov  3 21:53:06 IST 2026`
  - `time_daemon` service -> `init.svc.time_daemon=running` (pid 1781)
  - `/mnt/vendor/persist/time/ats_*` files updated 2026-11-03 17:06
  - RTC: `/sys/class/rtc/rtc0/since_epoch` -> 101118822 -> `1973-03-16`
    (PM6150 `qcom,pm6150_rtc`; also `/proc/driver/rtc` shows rtc_date
    1973-03-16)
- No RTC HAL exists or is required: the vendor/ODM VINTF manifests have no
  `rtc` entry. Vendor only carries Qualcomm `time_daemon`
  (`V2_FINAL/vendor/etc/init/init.time_daemon.rc`) and
  `init.target.rc:52` writes `/sys/module/qpnp_rtc/parameters/poweron_alarm 1`.
- There is **no missing property**: `persist.sys.timezone` is already present,
  `ro.boot.timezone` being empty is normal (Android uses the persisted setting
  and the region config), and no `ro.rtc.*` prop is read by this stack.

### Action
**No action — cosmetic / low priority. No prop added.**

Reasoning:
- The 1970 and 1973 timestamps are the **pre-time-sync boot phases**: the
  kernel RTC on this PM6150 holds 1973-03-16 and is not written back from the
  system clock; `time_daemon` restores wall time from `/mnt/vendor/persist/time`
  (~34 s after boot, `ro.boottime.time_daemon=34064459485`). Once NITZ/NTP/
  time_daemon set the clock, logs jump to 2026-11-03. That is expected and only
  affects log correlation.
- Adding a duplicate `persist.sys.timezone=Asia/Kolkata` to `system/build.prop`
  would be redundant (it is already in two props that are loaded) and does not
  address the RTC itself.
- Making the kernel RTC follow the system clock would need kernel config
  (`CONFIG_RTC_SYSTOHC`) or an `hwclock`-style service, not a build.prop line —
  out of scope and explicitly discouraged by "do not over-engineer".
- Documented as **cosmetic, low priority**; no change to any `build.prop`.

---

## Verification (no flash, read-only)

### Fix artifact hashes (pre == post; this task changed none)

| Fix | File | md5 |
|---|---|---|
| #1 | `V3_MERGED/system/my_product/build.prop` | `ebd777d60d4b73b8ea78799e7b12df3b` |
| #2 | `V2_FINAL/vendor/etc/init/dms-hal-2-0.rc` | `9684a49198813c03cb1eb15d52118702` |
| #2 | `V2_FINAL/vendor/etc/init/vendor.dolby.hardware.dms@2.0-service.rc` | `c95b503e0ff289e3e80a5728b3b45bc7` |
| #3 | `V2_FINAL/vendor/bin/starlight-cts.sh` | `3067138276a96a2ea0e22b0b05bc666a` |
| #3 | `V2_FINAL/vendor/etc/init/starlight-cts.rc` | `e3f09cfa9e8f86e314ca75938e877a30` |
| #4 | `V2_FINAL/my_product/etc/oplus_forceota_dexopt.xml` | `bae56e9095bf7916eea33fa1abff538a` |
| #6 | `V2_FINAL/vendor/bin/starlight-torchd.sh` | `b105b48219f1bff7379897d55bf6e463` |
| #6 | `V2_FINAL/vendor/etc/init/starlight-torchd.rc` | `acdb5584782ae8c37188e0d5c52d8fff` |
| #6 | `V2_FINAL/system/system/etc/permissions/privapp-permissions-com.starlight.torch.xml` (and V3 alias) | `4357fccbde25a25837bdb6f0a33b3a65` |
| #7 | `V3_MERGED/system/system/etc/vintf/compatibility_matrix.device.xml` | `38b3923aeea99c64cabb1547374a1b14` |
| #7 | `V2_FINAL/system/system/etc/vintf/compatibility_matrix.device.xml` | `38b3923aeea99c64cabb1547374a1b14` |
| #7 | `V2_FINAL/vendor/etc/vintf/compatibility_matrix.xml` | `f18c0c8520f96cf3388f83e334f71fe7` |
| A | `V2_FINAL/vendor/bin/starlight-about.sh` | `76bead3b03a278866f1c67e85f84a6a8` |
| A | `V2_FINAL/vendor/etc/init/starlight-about.rc` | `59c51a229008d79d731462964f908370` |
| B | `V2_FINAL/system_ext/overlay/StarlightAboutOverlay.apk` | `831cf7a79b998ba0bc5dc3b14e89b3f5` |
| B | `V2_FINAL/system_ext/priv-app/Settings/Settings.apk` | `ae1083f97f21bb31ece13aaf95f06c3a` |
| C/D | `V2_FINAL/system_ext/overlay/StarlightSettingsOverlay.apk` | `b5c95b48518a10d21d5b495b89ad99dc` |

All values match the hashes recorded in the corresponding fix logs
(2026-11-03-{screenhole,dms-hal,vintf-alignment,about-rename,
about-github-button,system-updates-removal,gestures-removal}-fix-v4.md).

### Nothing else changed
```
touch /data/local/tmp/fixE-marker-20261103-2153
find /data/DNA/DNA_V3_MERGED /data/DNA/DNA_V2_FINAL \
     -newer /data/local/tmp/fixE-marker-20261103-2153 -type f | wc -l
-> 0
```
No image under `V3_MERGED/images/` or `V2_FINAL_build/` was written.
The only file this task wrote is this host-side log.

## Files changed by this task
- `roms/coloros/logs/2026-11-03-additional-bugs-fix-v4.md` (host, this file)

No device tree file was added, edited, moved, or removed.

## Risks / open items
- The native ColorOS torch panel is still research; until it lands, keep
  `com.starlight.torch` + the daemon (the QS tile/long-press path still works).
- The `com.android.se` ANR can recur on a slow first boot if the QTI
  secure_element HAL takes longer than the service bind timeout. It self-heals
  (persistent service, later bind succeeds). If it ever becomes a loop, the
  next step is to delay/`oneshot` the service start in the ODM rc, **not** to
  disable `com.android.se`.
- RTC 1973 is environmental/cosmetic; it does not affect wall-clock time after
  `time_daemon`/NITZ. No build.prop fix is appropriate.
