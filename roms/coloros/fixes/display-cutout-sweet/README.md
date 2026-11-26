# Display cutout fix — sweet hole punch

**Status:** prepared, not applied. Values confirmed from two independent sweet
sources; on-device DSU verification pending.
**Component:** display / camera cutout
**ROM:** ColorOS 17.0.0 port for sweetin
**Target files:** `my_product/overlay/` and `product/overlay/`
`android_framework_res_overlay.display.product.24851.apk`

## Symptom

The v1 port shows the X9U camera cutout, not sweet's. The active static RRO
(`android_framework_res_overlay.display.product`, target `android`, priority
700) hard-codes the donor path:

```xml
<string name="config_mainBuiltInDisplayCutout">M 0,0 H -37 V 93 H 37 V 0 H 0 Z</string>
```

Sweet's physical hole is a radius-24.5 px circle centred at (0, 51.75), with a
-33..33 x 0..93 px rect approximation. The donor mask is 74 px wide and
rectangular, so the hole edge does not line up (reported as ~1 px off).

## Source of the correct values

Both sources agree byte for byte:

- **AxionOS 2.9 sweet** — `framework-res__ax_sweet__auto_generated_rro_vendor.apk`
  in the Axion vendor image (`/vendor/overlay`); kept as
  `reference/axion_sweet_vendor_framework-res-overlay.apk`
  (sha256 `bf34a568caf0155d9a590fc339847583b32be9d34344af3d0bbb30c1bf3bbc80`).
- **LineageOS** — `android_device_xiaomi_sweet`, branch `lineage-22.2`,
  `overlay/frameworks/base/core/res/res/values/config.xml`:
  > The hole punch dimensions are this: `M -24 51.75 a 24 24 0 1 0 48 0 a 24 24 0 1 0 -48 0`
  > but using a radius 24.5 circle to see the antialiasing.

## Patch

`patch/strings.xml` replaces the two cutout strings in the donor overlay:

```xml
<string name="config_mainBuiltInDisplayCutout">M -24.5 51.75 a 24.5 24.5 0 1 0 49 0 a 24.5 24.5 0 1 0 -49 0 Z</string>
<string name="config_mainBuiltInDisplayCutoutRectApproximation">M 0,0 H -33 V 93 H 33 V 0 H 0 Z</string>
```

`patched/android_framework_res_overlay.display.product.24851.apk` is the
rebuilt, zipaligned, and signed result (local test key, `CN=Starlight Overlay`).
Static RROs are not bound to the platform certificate in AOSP OMS; confirm at
the next DSU boot.

The overlay also keeps all donor resources except the two strings
(`config_availableColorModes`, `config_defaultRefreshRate`, corner radius,
status-bar heights) — only the cutout is changed.

## Build

Requires `apktool.jar`, Android build-tools `apksigner.jar` and `zipalign`
(the project cache currently has them under `~/.cache/work`). Override paths
with `APKTOOL_JAR`, `APKSIGNER_JAR`, `ZIPALIGN`.

```bash
./build.sh
```

The script decodes `source/...apk`, applies `patch/strings.xml`, rebuilds,
zipaligns, signs, and runs `apksigner verify`. The keystore is generated at
`$HOME/.cache/work/keys/overlay.jks` if missing (never committed).

## Apply to an image tree

```bash
./apply.sh /path/to/extracted/tree            # dry run
./apply.sh /path/to/extracted/tree --apply    # replace both copies
```

The tree must contain `my_product/overlay/...` and/or `product/overlay/...`.
The script verifies the before-hash, writes mode 0644 root:root, and reminds
about the file_contexts label. Use on the extracted donor images before the
image is packed; do not push to the read-only running system.

Final file metadata:

| Field | Value |
|---|---|
| mode | `0644` |
| owner | `root:root` |
| SELinux | `u:object_r:vendor_overlay_file:s0` |
| sha256 before | `ba6ac21ff79f5fc4a7b3d9b07e0096e77986d76ae99a186bf2d73e6db712bc40` |
| sha256 after | `79841bb52fa09dc50994bccfa8c2496baecf66f2227cbb65fd7ef69999740532` |

## Verification

```bash
./verify.sh
```

Checks the signature, decodes the patched APK, and confirms both strings.
Runtime checks at the next DSU: camera hole mask aligned with the panel, no
black offset or extra band at the hole, status bar content not clipped.

## Deferred

The same RRO also carries donor status-bar heights and
`rounded_corner_radius 100 px`. Sweet's device tree says
`status_bar_height_default 100 px`, `status_bar_height_landscape 30 dp`,
`rounded_corner_radius_top/bottom 90 px`. Those were not changed here to keep
the fix isolated; revisit only if the DSU shows a status-bar or corner
mismatch.
