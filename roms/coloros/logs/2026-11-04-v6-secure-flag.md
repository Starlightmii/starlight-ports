# V6 — "turn OFF the secure flag": investigation + tree change

Date: 2026-11-04 20:13 IST
Task: `v6-secure-flag`
Status: **done** (tree edits applied; no images rebuilt, no reboot/flash)

## State

```
task: v6-secure-flag
status: done
device: dd89fda1 (adb root uid=0, no su)
hardware: SWEET / sweetin (DT model "SWEET", androidboot.cert=M2101K6I,
  hwversion=10.29.0)
running OS: ColorOS 17 MAIN OS with PLQ110/OnePlus identity
  (PLQ110_17.0.0.100(SP01CN01), ro.product.device=OP6113L1, no DSU)
trees touched: /data/DNA/DNA_V3_MERGED, /data/DNA/DNA_V2_FINAL
backup: /data/DNA/v2_work/v6-secure-backup-2026-11-04/
limits respected: no reboot, no flash, no gsi_tool, no /data wipe,
  no change to /data/DNA/DNA_V5_MERGED images
next_step: V6 repack — rebuild system.img from DNA_V3_MERGED and vendor.img
  from DNA_V2_FINAL with the existing mkfs.erofs invocation; boot.img needs
  no change for ro.secure
```

## 1. What "secure flag" means in this build

There are four different things that could be called "the secure flag"; only
the first is a build.prop knob we can change in these trees.

| Concept | Property / control | What it does |
|---|---|---|
| Secure adb/init mode | `ro.secure` | `1` makes adbd/init drop privileges to the shell user and refuse `adb root`. `0` keeps adbd privileged. This is the classic "secure flag". |
| Debuggable build | `ro.debuggable` | `1` lets adbd run as root, enables extra debug services/logging and `adb root`. Usually paired with `ro.secure=0`. |
| ADB authentication | `ro.adb.secure` | `1` requires the RSA key handshake / on-device authorisation. `0` lets any adb client connect without authorising. |
| Build type | `ro.build.type` | `user` vs `userdebug`/`eng`; affects Play/OTA policy. It is related but not the switch itself. |
| Verified boot | AVB / `vbmeta*` + bootloader | Bootloader-side; not set by any tree build.prop. |
| Encryption | fstab `fileencryption`/`forceencrypt` + `ro.crypto.*` | Runtime/fstab, not `ro.secure`. |

"Insecure state" for the first three is: `ro.secure=0`, `ro.debuggable=1`,
`ro.adb.secure=0`. That is what the running MAIN OS already reports (because
`/vendor/build.prop` already carried the insecure block), while the **system
source tree still carried the stock secure block**. V6 now has both halves
consistent.

## 2. Step A — measured current values

### Runtime (dd89fda1, MAIN OS)

```
ro.build.type        = user
ro.build.tags        = release-keys
ro.secure            = 0
ro.debuggable        = 1
ro.adb.secure        = 0
ro.force.debuggable  = 0
getenforce           = Permissive
ro.boot.avb_version  = 1.3
ro.boot.verifiedbootstate = orange
ro.boot.secureboot   = 1
ro.boot.flash.locked = 0
ro.boot.veritymode   = (empty)
ro.boot.vbmeta.device_state = (empty)
ro.crypto.state      = unsupported
ro.crypto.type       = (empty)
ro.hardware.keystore = (empty; keystore2 service is running)
vold.fbe.decrypted   = 1
```

`/proc/cmdline` includes:
`androidboot.selinux=permissive`, `androidboot.verifiedbootstate=orange`,
`androidboot.secureboot=1`, `androidboot.cert=M2101K6I`.

Note: the running system reports OnePlus/PLQ110 identity while the hardware is
SWEET (`/proc/device-tree/model` = `SWEET`, cert `M2101K6I`). So the runtime
values are from the currently installed test port, not from the V5 images.
The tree values below are the authoritative ones for V6.

### Trees — before the change

```
/data/DNA/DNA_V3_MERGED/system/system/build.prop
  50:ro.build.type=user
  226:ro.secure=1
  228:ro.adb.secure=1
  230:ro.debuggable=0
  233:ro.force.debuggable=0
  227:security.perf_harden=1

/data/DNA/DNA_V2_FINAL/system/system/build.prop
  (identical stock block: ro.secure=1, ro.adb.secure=1, ro.debuggable=0)

/data/DNA/DNA_V2_FINAL/vendor/build.prop
  652:ro.adb.secure=0
  653:ro.secure=0
  654:ro.debuggable=1
  (already insecure; unchanged)

/data/DNA/DNA_V2_FINAL/vendor/default.prop
  5:ro.adb.secure=1      <-- conflicting value
```

The V2 `vendor/build.prop` insecure block was already present before this
task; the running OS also reports `ro.secure=0`, which is consistent with its
vendor build.prop carrying that same block. V6's system tree did not agree
with it until this edit.

### AVB / verified boot

- `ro.boot.avb_version=1.3`, `ro.boot.verifiedbootstate=orange`,
  `ro.boot.flash.locked=0`, `ro.boot.secureboot=1`.
- `orange` = bootloader unlocked / verification not enforcing; this is the
  state in which modified images boot.
- `vbmeta`, `vbmeta_system`, `vbmeta_vendor` exist as physical partitions
  (`/dev/block/by-name/vbmeta*`) and were read-only hashed for the record:
  `vbmeta 5ff58815…b93f7`, `vbmeta_system a8f2844b…72526`,
  `vbmeta_vendor fa43239b…e471`.
- The vendor fstab (tree) uses `avb` / `avb=vbmeta_system` fs_mgr flags for
  system, system_ext, product, vendor, odm.
- **There is no tree build.prop flag that disables AVB.** It is controlled by
  the vbmeta partitions and the bootloader. We do not rebuild vbmeta in this
  project, and the device is already in the unlocked/orange state, so no tree
  change was made for AVB.

### Encryption

- Tree fstab (`/data/DNA/DNA_V2_FINAL/vendor/etc/fstab.default` and
  `fstab.emmc`): userdata has **no `forceencrypt` and no `fileencryption`**;
  it only has `metadata_encryption=aes-256-xts:wrappedkey_v0` and
  `keydirectory=/metadata/vold/metadata_encryption`.
- The port boot image ramdisk (`DNA_V2_FINAL_build/boot.img`, extracted to
  `/tmp/opencode/rd/`) has `fileencryption=...` and `metadata_encryption=...`.
- Runtime reports `ro.crypto.state=unsupported`, `vold.fbe.decrypted=1`,
  i.e. `/data` is currently **not encrypted**. There is nothing to turn off
  in the tree, and `ro.crypto.state` is a runtime value, not a build.prop
  switch.

### OPPO/ColorOS-specific "secure" strings

- `system_ext/etc/build.prop:63: persist.sys.oplus.disable_plugin_verify=true`
  — already disables OPPO plugin signature verification. Not the secure flag.
- `system/system/build.prop:227: security.perf_harden=1` — perf hardening,
  unrelated to adb/verity; left untouched.
- No `ro.oplus.*secure*`, no `ro.oplus.*verity*`, no other OPPO/ColorOS
  secure switch exists in the build.prop files.
- CTS/Android `flags.prop` and aconfig files contain ordinary framework
  feature flags (`advanced-protection`, `ENFORCE_...`); none is the
  Android-modding "secure flag".

### Interpretation

In this build the request means: **turn off secure mode / secure adb**, i.e.
`ro.secure=0`, `ro.adb.secure=0`, `ro.debuggable=1`. AVB is already
non-enforcing (`orange`) and is not tree-controlled; encryption is already
off at runtime and the tree fstab has no forceencrypt.

## 3. Step B — changes applied

All edits were done in-place (temp file copied back over the original) to
preserve inode, owner, mode and SELinux label. Backups are byte-identical
copies under `/data/DNA/v2_work/v6-secure-backup-2026-11-04/`.

| File | Old | New |
|---|---|---|
| `/data/DNA/DNA_V3_MERGED/system/system/build.prop` | `ro.secure=1` | `ro.secure=0` |
| same | `ro.adb.secure=1` | `ro.adb.secure=0` |
| same | `ro.debuggable=0` | `ro.debuggable=1` |
| `/data/DNA/DNA_V2_FINAL/system/system/build.prop` | `ro.secure=1` | `ro.secure=0` |
| same | `ro.adb.secure=1` | `ro.adb.secure=0` |
| same | `ro.debuggable=0` | `ro.debuggable=1` |
| `/data/DNA/DNA_V2_FINAL/vendor/default.prop` | `ro.adb.secure=1` | `ro.adb.secure=0` |

`/data/DNA/DNA_V2_FINAL/vendor/build.prop` already had
`ro.adb.secure=0`, `ro.secure=0`, `ro.debuggable=1` — **not changed**
(sha256 unchanged).

Left intentionally unchanged:
- `ro.build.type=user` (matches the running OS; changing it to `userdebug`
  would alter Play/OTA policy for no functional gain — the three real knobs
  above are already insecure).
- `ro.force.debuggable=0` (running OS also has 0).
- `security.perf_harden=1` (performance hardening, not the secure flag).

### Hashes

```
BEFORE
6ac57a98d454dd0dbe0dfb4eb4413e53db40c9459e05cf26cbd4578d0197c8d7  V3 system/system/build.prop
6ac57a98d454dd0dbe0dfb4eb4413e53db40c9459e05cf26cbd4578d0197c8d7  V2 system/system/build.prop
d1defef9af6bb2d58a1ee564d3aa8b819601218b6a9793536e9e9c8e4935b636  V2 vendor/build.prop
1573253a40165f31f8844f6d41f145f2cbda3385c80fa62787401e6a0268ff58  V2 vendor/default.prop

AFTER
411a71857868dec46a21bc4a483f06c6fb6363389466e2d18b445b0be04bb120  V3 system/system/build.prop
411a71857868dec46a21bc4a483f06c6fb6363389466e2d18b445b0be04bb120  V2 system/system/build.prop
d1defef9af6bb2d58a1ee564d3aa8b819601218b6a9793536e9e9c8e4935b636  V2 vendor/build.prop (unchanged)
0c27acebb0490e1f4105d45cb0bba3c0fd3aa4e0d7f0a81fc0333823ec4d8acb  V2 vendor/default.prop
```

Attributes preserved:
`600 root:root` + `system_file` for both system build.prop files;
`644 root:root` + `system_data_root_file` for vendor/default.prop.

## 4. Boot-image / non-tree items (reported, not changed)

- **`ro.secure` is not in the boot image.** `DNA_V2_FINAL_build/boot.img`
  was unpacked (`unpack_bootimg`, header v2). Its ramdisk contains only
  `system/etc/ramdisk/build.prop` with `ro.bootimage.*` (sweet, Android 14
  userdebug) and fstab/init. `grep -a "ro.secure"` over `boot.img`, the
  kernel and the DTB returned nothing. So **no boot-image rebuild is needed
  for this specific change**; the V6 boot rebuild can ignore it.
- The boot image cmdline already contains `androidboot.selinux=permissive`
  (runtime `getenforce` = Permissive).
- **AVB**: controlled by `vbmeta`, `vbmeta_system`, `vbmeta_vendor` and the
  bootloader. Not rebuilt here. Device is `verifiedbootstate=orange`; a
  locked device would reject the modified images, an unlocked one tolerates
  them.
- **Encryption**: the only `fileencryption` entry is in the boot ramdisk
  fstab, not the vendor tree fstab; runtime is `ro.crypto.state=unsupported`.
  No tree edit can change that status.
- `/data/DNA/DNA_V5_MERGED` consists of images only and was **not** modified.
  V5 system.img still predates this change; a V6 repack is required.

## 5. Verification commands / output

```
# tree values after
$ adb shell grep -nE "^ro\.(secure|adb\.secure|debuggable|build\.type)=" \
    /data/DNA/DNA_V3_MERGED/system/system/build.prop \
    /data/DNA/DNA_V2_FINAL/system/system/build.prop
V3: 50:ro.build.type=user  226:ro.secure=0  228:ro.adb.secure=0  230:ro.debuggable=1
V2: 50:ro.build.type=user  226:ro.secure=0  228:ro.adb.secure=0  230:ro.debuggable=1

$ adb shell grep -nE "^ro\.(secure|adb\.secure|debuggable)=" \
    /data/DNA/DNA_V2_FINAL/vendor/build.prop \
    /data/DNA/DNA_V2_FINAL/vendor/default.prop
vendor/build.prop:652:ro.adb.secure=0  653:ro.secure=0  654:ro.debuggable=1
vendor/default.prop:5:ro.adb.secure=0

# no remaining secure values anywhere in the two trees' *.prop files
$ (find ... -name '*.prop' | while read f; do grep -Hn \
    '^ro\.secure=1\|^ro\.adb\.secure=1\|^ro\.debuggable=0' "$f"; done)
(no output)
```

Diff (V3, identical diff for V2):

```
-ro.secure=1
+ro.secure=0
-ro.adb.secure=1
+ro.adb.secure=0
-ro.debuggable=0
+ro.debuggable=1
```

## 6. What V6 has to do next

1. Rebuild `system.img` from `/data/DNA/DNA_V3_MERGED/system` (build.prop
   changed).
2. Rebuild `vendor.img` from `/data/DNA/DNA_V2_FINAL/vendor` (default.prop
   changed).
3. `system_ext.img`, `product.img`, `odm.img` need no rebuild for this change.
4. `boot.img` needs no change for `ro.secure` (it was never in the ramdisk).
5. AVB/vbmeta re-signing is out of scope and was not touched; the device is
   unlocked/orange.

## 7. Explicit non-actions

- No reboot.
- No fastboot / no flash / no `gsi_tool`.
- No wipe or reformat of `/data`.
- No deletion of ROM images, donor trees, backups or ZIPs.
- No edits to `/data/DNA/DNA_V5_MERGED` images.
