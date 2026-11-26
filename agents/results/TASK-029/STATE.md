# TASK-029 — Vendor sepolicy and APEX policy values

## State
task: TASK-029
status: done
last_verified: 2026-11-02 00:40 IST on live device dd89fda1 (adb shell, root)
next_step: none — verification-only task; tree already matches reference, no edits made

## Environment
- Work tree: `/data/DNA/DNA_V2_FINAL` (on-device, root)
- Live reference: currently booted working ROM on `dd89fda1`
  (`ro.product.name=sweet_global`, `ro.build.display.id=PLQ110_17.0.0.100(SP01CN01)`,
  `ro.vendor.build.fingerprint=OnePlus/PLQ110/OP6113L1:17/...`)
- No reboot, no flash, no image write. Read-only except none (no edit required).

## 1. Sepolicy / VNDK versions — PASS
- tree `/data/DNA/DNA_V2_FINAL/vendor/etc/selinux/plat_sepolicy_vers.txt` -> `30.0`
- live `/vendor/etc/selinux/plat_sepolicy_vers.txt` -> `30.0`
- tree `vendor/default.prop` -> `ro.vndk.version=30`
- live `getprop ro.vndk.version` -> `30`
- Whole tree vendor/etc/selinux dir is sha256-identical to live /vendor/etc/selinux
  (`diff` of `sha256sum *` output -> no output, printed `SELINUX_IDENTICAL`).

## 2. ro.apex.updatable — PASS, no edit needed
- live `getprop ro.apex.updatable` -> `true`
- live `/vendor/build.prop:433` -> `ro.apex.updatable=true`
- tree `vendor/build.prop:433` -> `ro.apex.updatable=true` (before = after = true)
- tree `system/system/build.prop:289` -> `ro.apex.updatable=true` (consistent)
- Tutorial's `true->false` recommendation deliberately NOT applied: reference
  port ships `true`, and `ro.*` is set-once (load order decides), so tree is left
  matching the reference. No other tree file defines the prop.

## 3. Tutorial "port->stock vendor copies" evaluation
- vendor/etc/selinux: complete set present (plat_pub_versioned.cil 923204,
  precompiled_sepolicy 897350, 3x .sha256, vendor_* contexts/cil, vndservice,
  seapp, mac_permissions, denial_metadata). Byte-identical to live reference.
  - precompiled_sepolicy IS present but its companion `.sha256` values do NOT
    match the current system/product/system_ext mapping hashes:
    vendor plat `7f9686...` vs system `ff6152...`;
    vendor product `fba4e7...` vs product `e85752...`;
    vendor sysext `5f5698...` vs system_ext `85c443...`.
    This is IDENTICAL to the live reference (same files/hashes), so it is the
    reference behaviour: init hash-check fails -> falls back to compiling split
    policy from CIL. Required inputs exist: `system/etc/selinux/plat_sepolicy.cil`,
    `system/etc/selinux/mapping/30.0.cil` (+compat), same under system_ext and
    product, plus `vendor/etc/selinux/vendor_sepolicy.cil`. Kept as-is.
- vendor/etc/passwd / group: present (291 B / 171 B), 8 vendor_* QTI uids
  (diag/qdss/rfs/rfs_shared/adpl_odl/qrtr/thermal/fastrpc). sha256-identical to
  live reference. Appropriate; nothing to add, nothing replaced.
- vendor/overlay: exactly one file, `FrameworksResTarget.apk` (16877 B,
  sha256 `97263e8b...`), identical to live reference. Package
  `android.overlay.target`, targetPackage `android`, static, priority 6;
  live `cmd overlay dump android.overlay.target` -> `mState=STATE_ENABLED`,
  `mBaseCodePath=/vendor/overlay/FrameworksResTarget.apk`,
  idmap target `/system/framework/framework-res.apk`. Contains only
  `res/xml/power_profile.xml` + `res/xml/irq_device_map.xml` + resources.arsc
  (framework power/IRQ RRO) — no cutout/donor display overlay. The cutout RRO
  lives in my_product/product (`android.frameworkres.overlay.display.product`),
  separate fix, not vendor. No extra/donor overlay added.
- Tree vendor vs live vendor deltas are the intended v2 prep, not stale copies:
  NFC stack stripped (libnfc-nci/nxp conf, nfc@1.x libs, nfc service rc),
  `ro.nfc.port`/`ro.vendor.nfc.repair` removed, identity set to sweetin
  (M2101K6I / Redmi Note 10 Pro Max), `ro.telephony.default_network=9,9`.
  `vendor/dsp`, `vendor/bt_firmware`, `vendor/firmware_mnt` are empty mountpoint
  dirs in the tree; on the live device they are separate mounted partitions.

## 4. Verification commands (actual)
- `cat tree/vendor/etc/selinux/plat_sepolicy_vers.txt` -> `30.0`
- `getprop ro.vndk.version` -> `30`
- `getprop ro.apex.updatable` -> `true`; tree `grep` -> `true` (2 files)
- `sha256sum` passwd/group/overlay tree vs live -> equal (3/3)
- `diff <(sha256sum tree selinux/*) <(sha256sum live selinux/*)` -> identical
- `du -sk /data/DNA/DNA_V2_FINAL` -> `10337335` (vendor 1790439, system 1497710,
  system_ext 1750993, product 164472, odm 8236)

## Notes / risks
- Live reference is `getenforce = Permissive`. Tree vendor carries no permissive
  prop; enforcement comes from boot cmdline (`androidboot.selinux=permissive`,
  patch_selinux plugin), outside TASK-029 scope.
- Tree system_ext was rebuilt after the live v1 (mapping sha differs:
  tree `85c443...` vs live `b32b2d...`), so the vendor precompiled hash will not
  match the v2 system either. Harmless while init recompiles from CIL, but the
  precompiled_sepolicy is effectively dead weight; do not "fix" by copying a
  donor precompiled policy.
- No tutorial copy was performed: no donor selinux dir, no wholesale
  passwd/group replacement, no donor overlay, and `ro.apex.updatable` was NOT
  flipped to false.
