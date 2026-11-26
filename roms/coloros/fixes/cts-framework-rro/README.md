# CTS framework RRO (COS17 V7)

Static RRO against `framework-res` that makes Circle to Search possible.

## What it changes

| Target | Value |
|---|---|
| `android:string/config_defaultContextualSearchPackageName` (`0x01040298`) | `com.google.android.googlequicksearchbox` |

`SystemServer` registers `ContextualSearchManagerService` (binder
`contextual_search`) at boot **only** when this config string is non-empty. A
runtime `settings put secure contextual_search_package ...` cannot create the
binder service, which is why the V6 live test failed.

The V7 overlay sets the value at boot, so the manager starts, writes
`Settings.Secure.contextual_search_package`, and GSA's SDK-37
`CONTEXTUAL_SEARCH_SERVICE` invocation type becomes available.

## Build

```sh
./build.sh
# output: staged/StarlightCtsFrameworkOverlay.apk
```

Defaults use the same aapt2/zipalign/apksigner and Starlight overlay keystore as
the other Starlight RROs. Override `FRAMEWORK=` or `TARGET_DIR=` to point at the
target `framework-res.apk`.

## Apply (V3 merged system tree)

The overlay goes into `system/my_product/overlay/` (the OPlus framework-overlay
location, surfaced as `/product/overlay` by the product overlayfs):

```
/data/DNA/DNA_V3_MERGED/system/my_product/overlay/StarlightCtsFrameworkOverlay.apk
```

Also add the matching entries to the system image canned config:

```
my_product/overlay/StarlightCtsFrameworkOverlay.apk 0 0 0644
/my_product/overlay/StarlightCtsFrameworkOverlay.apk u:object_r:vendor_overlay_file:s0
```

(test `system_fs_config.merged` / `system_file_contexts.merged`), then rebuild
`system.img` from `/data/DNA/DNA_V3_MERGED/system`.

## Verify

```sh
idmap2 create --ignore-overlayable \
  --target-apk-path /data/DNA/DNA_V3_MERGED/system/system/framework/framework-res.apk \
  --overlay-apk-path /data/DNA/DNA_V3_MERGED/system/my_product/overlay/StarlightCtsFrameworkOverlay.apk \
  --idmap-path /data/local/tmp/cts-fw.idmap
idmap2 dump --idmap-path /data/local/tmp/cts-fw.idmap
```

Expected mapping:

```
0x01040298 -> 0x7e010000 (string/config_defaultContextualSearchPackageName -> string/config_defaultContextualSearchPackageName)
```

A bare `idmap2 create` (without `--ignore-overlayable`) fails for every overlay
on this build, including stock OPlus framework overlays; use
`--ignore-overlayable` as the gate.
