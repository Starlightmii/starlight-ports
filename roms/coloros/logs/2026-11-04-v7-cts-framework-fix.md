# V7 — CTS framework RRO baked into the system tree

## State

```
task: v7-cts-framework-fix
status: done (tree edits + built/signed APK installed; no image rebuild yet)
device: dd89fda1 (sweetin, adb root uid=0, no su; MAIN OS, no DSU)
trees touched:
  /data/DNA/DNA_V3_MERGED/system/my_product/overlay/StarlightCtsFrameworkOverlay.apk (new)
  /data/DNA/DNA_V3_MERGED/config/system_fs_config.merged (one line)
  /data/DNA/DNA_V3_MERGED/config/system_file_contexts.merged (one line)
backup: /data/DNA/v2_work/v7-cts-frameworkbackup-2026-11-04/
limits honoured: no reboot, no flash, no gsi_tool, no /data wipe,
  no runtime settings write, no live-partition modification
next_step: rebuild system.img from /data/DNA/DNA_V3_MERGED/system for V7
  (V6 pack command shape), then DSU boot and verify
  `service list | grep contextual_search` + `cmd overlay lookup`.
```

## 1. Overlay

| Field | Value |
|---|---|
| package | `com.starlight.overlay.contextualsearch` |
| target package | `android` (framework-res) |
| static | `true` |
| priority | `10` |
| version | `1` / `1.0`, min/target SDK 37 |
| resource | `string/config_defaultContextualSearchPackageName` = `com.google.android.googlequicksearchbox` |
| target resource id | `0x01040298` |
| overlay resource id | `0x7e010000` |
| APK | `StarlightCtsFrameworkOverlay.apk` (8,536 B) |
| sha256 | `b368b836cb1527f14c7b251586c056fa6d8a2e73b97e1917da32255267481c40` |
| signer | `CN=Starlight Overlay, OU=Ports, O=Starlight, C=IN` (same key as the other Starlight RROs) |

Source: `roms/coloros/fixes/cts-framework-rro/`
(`overlay-src/AndroidManifest.xml`, `overlay-src/res/values/strings.xml`,
`build.sh`). Built with aapt2 2.19 (`--package-id 0x7e
--allow-reserved-package-id --no-resource-deduping`), zipalign `-p -f 4`,
apksigner.

Manifest/badging check:

```
package: name='com.starlight.overlay.contextualsearch' versionCode='1' versionName='1.0'
overlay: targetPackage='android' priority='10' isStatic='true'
```

Resource table:

```
Package name=com.starlight.overlay.contextualsearch id=7e
  type string id=01 entryCount=1
    resource 0x7e010000 string/config_defaultContextualSearchPackageName
      () "com.google.android.googlequicksearchbox"
```

## 2. Placement

The overlay was copied into the V3 merged system tree, next to the other
framework overlays (`android_framework_res_overlay.*`,
`framework_res_overlay.network.*`):

```
/data/DNA/DNA_V3_MERGED/system/my_product/overlay/StarlightCtsFrameworkOverlay.apk
-rw-r--r-- 1 root root u:object_r:vendor_overlay_file:s0 8536 ... StarlightCtsFrameworkOverlay.apk
```

`my_product/overlay` is surfaced as `/product/overlay` by the product overlayfs
lowerdirs, so PackageManager/OMS scans it like the stock framework overlays.

Canned-config entries added (one line each, inserted after
`oplus_framework_res_overlay.display.product.25022.apk`, in place to preserve
inode/mode):

```diff
--- system_fs_config.merged (before)
+++ system_fs_config.merged (after)
@@
 my_product/overlay/oplus_framework_res_overlay.display.product.25022.apk 0 0 0644
+my_product/overlay/StarlightCtsFrameworkOverlay.apk 0 0 0644

--- system_file_contexts.merged (before)
+++ system_file_contexts.merged (after)
@@
 /my_product/overlay/oplus_framework_res_overlay.display.product.25022.apk u:object_r:vendor_overlay_file:s0
+/my_product/overlay/StarlightCtsFrameworkOverlay.apk u:object_r:vendor_overlay_file:s0
```

Hashes:

```
BEFORE
34e3487442b0406716c8608a19596dab53ba66a6f920200c1fc4ec21eb4e837b  system_fs_config.merged
6fa6b227c07688dd8ee700da0f53210bb9026cedea7f88a2ef9f49654c50ab61  system_file_contexts.merged

AFTER
7a1ebe9da8b155df3e4e7a978dd8a8aa378a9e746b2757cb8663669ccc8a97fe  system_fs_config.merged
76dfd00ae89dfcf06f3775617a4fc94a98389eeef85dbe650b5e45ad0d28fce6  system_file_contexts.merged
```

Installed APK hash matches the host build byte-for-byte, and the pulled copy
passes `zipalign -c -p 4` and `apksigner verify` (cert SHA-256
`2713bcfc20acb0272e78772f12b0770dd61521e334b10a533d57b7d2705a062b`).

## 3. idmap2 verification (on device)

Target is the exact `framework-res.apk` the V7 system image will ship
(`/data/DNA/DNA_V3_MERGED/system/system/framework/framework-res.apk`, sha256
`057bac0f…ef36e`, identical to the live `/system/framework/framework-res.apk`).

```
$ idmap2 create --ignore-overlayable \
    --target-apk-path /data/DNA/DNA_V3_MERGED/system/system/framework/framework-res.apk \
    --overlay-apk-path /data/DNA/DNA_V3_MERGED/system/my_product/overlay/StarlightCtsFrameworkOverlay.apk \
    --idmap-path /data/local/tmp/cts-fw2.idmap
RC=0

$ idmap2 dump --idmap-path /data/local/tmp/cts-fw2.idmap
Paths:
    target path  : /data/DNA/DNA_V3_MERGED/system/system/framework/framework-res.apk
    overlay path : /data/DNA/DNA_V3_MERGED/system/my_product/overlay/StarlightCtsFrameworkOverlay.apk
Constraints:
    None
Mapping:
    0x01040298 -> 0x7e010000 (string/config_defaultContextualSearchPackageName -> string/config_defaultContextualSearchPackageName)
```

Control: a bare `idmap2 create` (no `--ignore-overlayable`) fails with
`no resources were overlaid` for this overlay **and** for the stock
`framework_res_overlay.network.25022.apk` that targets `android` and is known to
apply on this build. That CLI default (`policy=public`) is not a pass/fail gate
(same finding as `2026-11-04-v6-overlay-idmap-fix.md`); OMS passes the correct
policy/overlay name.

No other overlay in the trees overrides
`config_defaultContextualSearchPackageName`, and no package named
`com.starlight.overlay.contextualsearch` exists elsewhere, so there is no
priority conflict.

## 4. Backups

`/data/DNA/v2_work/v7-cts-frameworkbackup-2026-11-04/`

```
system_fs_config.merged.bak
system_file_contexts.merged.bak
overlay-dir-before.txt
SHA256SUMS.before
StarlightCtsFrameworkOverlay.apk
StarlightCtsFrameworkOverlay.idmap
```

## 5. Why this is the right layer

- `config_defaultContextualSearchPackageName` is empty in framework-res, so
  `SystemServer.startOtherServices()` skips
  `new ContextualSearchManagerService(...)`; the binder `contextual_search`
  never exists.
- The V6 live test set the three secure settings and the "no invocation type"
  log disappeared, but `service call contextual_search 1` still returned
  "does not exist" and GSA still showed "Circle to Search isn't available".
- The config is read once at boot, so only a build-time value (RRO applied from
  a static overlay) can register the manager.

## 6. Constraints

No reboot, no flash, no `gsi_tool`, no wipe, no live-partition write and no
runtime settings change were performed. Only the V3 working tree and the new
backup directory were written.
