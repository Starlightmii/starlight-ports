# V4 Fix #7 — VINTF alignment (Issue 1 "Internal problem with your device" / Issue 14)

## State
task: 2026-11-03-vintf-alignment-fix-v4 (V4 batch, fix #7 — last tree fix)
status: done — 3 tree files edited (2 paths share one inode), backups taken,
  XML re-parsed, diffs verified; NO repack, no flash, no DSU, no reboot, no /data change
device: dd89fda1 (sweetin), adb root uid=0, no su
last_verified:
  `md5sum` tree files -> device.xml `38b3923aeea99c64cabb1547374a1b14` (89745 B),
    vendor cm `f18c0c8520f96cf3388f83e334f71fe7` (2448 B), both == local edited copies
  `python3 verify_edits.py` -> device matrix 369 -> 365 HAL entries, only the 4
    intended blocks removed, 0 added; sepolicy list now starts with 30.0;
    vendor matrix: vendor-ndk gone, schedsvc gone, hal count 10 -> 9
  `xmllint`-equivalent (ET.fromstring) OK on both edited files
  `find /data/DNA -newer <marker>` -> only the 3 edited paths (+ temp probes, removed)
next_step: V4 repack of system.img from /data/DNA/DNA_V3_MERGED/system (rootfs layout,
  see Path trap) and vendor.img from /data/DNA/DNA_V2_FINAL/vendor, then DSU/sideload
  test; confirm no "Internal problem" dialog and
  `adb shell dumpsys activity | grep -i Build` / logcat has no
  `Vendor interface is incompatible`.

## Root cause (verified from source, not assumed)

The dialog comes from `Build.isBuildConsistent()` ->
`VintfObject.verifyBuildAtBoot()` -> `VintfObject::checkCompatibility()` failing.
The 5 "missing HALs" in dmesg are runtime servicemanager lookup noise, **not**
the verify failure:

* Android 17 `HalManifest::checkCompatibility` (AOSP `main`, pulled to
  /tmp/opencode/vintf-v4/HalManifest.cpp) checks **only** type, vendor-ndk,
  system-sdk and sepolicy for the device manifest, and type/vendor-ndk/system-sdk
  for the framework manifest. **HAL requirements are no longer checked here.**
* Device `/system/lib64/libvintf.so` strings confirm it: the sepolicy message
  `" doesn't satisify the requirements."` and the VNDK message are present, while
  every legacy per-HAL incompatibility string is absent. `checkMissingHalsInMatrices`
  exists but takes build interface metadata -> host `checkvintf` tool, not boot.
* Two real mismatches remained, both sufficient to fail:

1. **sepolicy**: device manifest (`/vendor/etc/vintf/manifest.xml`) declares
   `30.0`; the only runtime-mandatory framework matrix
   (`compatibility_matrix.device.xml`, no `level` attr -> auto-filled to the
   device level 5 from `target-level="5"` -> merged with `addAll` = mandatory)
   listed `31.0 32.0 33.0 34.0 202404 202504 202604`. No match ->
   `E Build: Vendor interface is incompatible, error=1`
   (matches 2026-11-03-bugdata-v3-diagnosis.md Issue 1).
2. **vendor-ndk**: vendor device matrix
   (`/vendor/etc/vintf/compatibility_matrix.xml`) required
   `<vendor-ndk><version>30</version></vendor-ndk>`; the framework manifest
   (`vintf fm`) declares only VNDK 31/32/33/34 -> `checkVendorNdkCompatibility`
   fails as well. (VNDK 30 libs *do* exist at runtime, `/apex/com.android.vndk.v30`,
   the framework manifest just does not declare 30.)

All other matrices (7, 8, 202404, 202504, 202604) carry an explicit `level`
greater than the device level and are merged as **optional**
(`addAllAsOptional`), so they cannot fail the check.

## Per-HAL disposition (the 5 reported)

| Report | Reality in tree | Action |
|---|---|---|
| `vendor.dolby.hardware.dms@2.0::IDms/default` | **exists**, already declared by `/vendor/etc/vintf/manifest/manifest_vendor.dolby.hardware.dms.xml` | none needed |
| `android.hardware.secure_element@1.2::ISecureElement/{SIM1,SIM2,eSE1}` | **exists**: service `/odm/bin/hw/vendor.qti.secure_element@1.2-service`, declared by the ODM manifest (`override="true"`) | none; its runtime ANR is not VINTF |
| HIDL `android.hardware.gnss` 1.0/1.1/2.1, `vendor.qti.gnss` ILocHidlGnss | exist | left declared |
| AIDL `vendor.qti.gnss.ILocAidlGnss` | **absent** (no AIDL gnss anywhere) | requirement removed from device matrix |
| AIDL `vendor.qti.hardware.perf2::IPerf` | **absent** (only perf@2.0/2.1/2.2 HIDL libs) | requirement removed |
| AIDL/HIDL `vendor.oplus.hardware.cwb::ICwbService` | **absent** (no binary/lib) | both requirements removed |

Also removed: `android.frameworks.schedulerservice@1.0::ISchedulingPolicyService`
from the vendor device matrix — the ColorOS framework neither declares nor runs
it, so the mandatory requirement was unsatisfiable.

## Files changed

1. `/data/DNA/DNA_V3_MERGED/system/system/etc/vintf/compatibility_matrix.device.xml`
   and 2. `/data/DNA/DNA_V2_FINAL/system/system/etc/vintf/compatibility_matrix.device.xml`
   — **same inode** 212863, `links=2`; `cp` wrote in place, so one edit updated
   both trees. 90578 -> 89745 B, 0644 root:root, md5
   `9911263e7444ece15badd08da3bc58ec` -> `38b3923aeea99c64cabb1547374a1b14`.
   * added `<sepolicy-version>30.0</sepolicy-version>` (after `kernel-sepolicy-version`)
   * removed `<hal>` blocks: `vendor.qti.hardware.perf2` IPerf (aidl),
     `vendor.oplus.hardware.cwb` ICwbService (hidl 1.0 and aidl 1-2),
     `vendor.qti.gnss` ILocAidlGnss (aidl 1-10)
3. `/data/DNA/DNA_V2_FINAL/vendor/etc/vintf/compatibility_matrix.xml`
   — inode 128139, links=1; 2785 -> 2448 B, 0644 root:root, md5
   `f580558d2f362c7c29f8ea24e7e61d87` -> `f18c0c8520f96cf3388f83e334f71fe7`.
   * removed `<vendor-ndk><version>30</version></vendor-ndk>`
   * removed the `android.frameworks.schedulerservice` `<hal>` block
   `<system-sdk><version>30</version></system-sdk>` kept (framework declares 29-37).

Backups (pre-edit, md5 verified):
`/data/DNA/v2_work/vintf-v4-backup-2026-11-03/system/compatibility_matrix.device.xml`
and `.../vendor/compatibility_matrix.xml`.

## Path trap (important for the next agent)

`/data/DNA/DNA_V3_MERGED/system/etc` and `/data/DNA/DNA_V2_FINAL/system/etc` are
**symlinks to `/system/etc`**, i.e. the read-only live image (`dm-2`, ro).
`touch` there returns `Read-only file system`. The repack root mirrors the image
root, so the writable files are
`<tree>/system/system/etc/vintf/...` (see `config/system_fs_config.merged:1153`
which lists `system/etc/vintf/compatibility_matrix.device.xml`). Always resolve
with `readlink -f` before editing.

`roms/coloros/build/v3-offline/comp_matrix_device.xml` is a **pre-fix snapshot**
of the built image; do not use it as ground truth after this change.

## Verification

```
device matrix HAL entries: 369 -> 365
removed: perf2/IPerf, cwb/ICwbService (hidl 1.0 + aidl 1-2), vendor.qti.gnss/ILocAidlGnss
added  : none
sepolicy versions: ['30.0','31.0','32.0','33.0','34.0','202404','202504','202604']
vendor cm: vendor-ndk absent, schedsvc absent, system-sdk ['30'], 9 hal entries
```

Fixes #1-#5 untouched: `find /data/DNA -xdev -newer <marker>` returned only the
three edited paths (plus two temporary `.wtest` probes and staging files, all
deleted). No build.prop / DMS rc / cts rc / base image touched.

## Limits

No boot proof is possible without a V4 repack + reboot: `vintf` on device only
dumps, and the live `/system/etc/vintf` is still the V3 file (ro). The evidence
is AOSP source + device library strings + matrix level analysis. Expect the
dialog to disappear on the next system.img/vendor.img build; if it persists,
capture `E Build:` / `VintfObject` lines from logcat at boot.
