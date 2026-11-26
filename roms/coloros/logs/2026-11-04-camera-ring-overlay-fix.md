# Camera punch-hole "fake black ring" — diagnosis + fix (V4, 2026-11-04)

## State

```
task: camera-ring-overlay-fix (V4, ColorOS 17 / sweetin)
status: diagnosis done; fix built + verified offline; tree apply pending (blocked)
last_verified: patched RRO verifies/idmaps + idmap2 map on live device
next_step: on a boot with the V4 tree mounted:
  roms/coloros/fixes/camera-cutout-mask/apply.sh /data/DNA/DNA_V3_MERGED --apply
  (and DNA_V2_FINAL if it feeds product/my_product), then repack + DSU test.
```

No reboot, no flash, no `gsi_tool`, no live file modified.

## TL;DR

The black circle is **not** the Android cutout path and **not** a missing custom
cutout RRO. It is a donor **panel overlay** that is enabled and paints a black
disc:

`oplus.frameworkres.overlay.display.product` (target package `oplus`, static,
priority 700) at `/my_product/overlay/oplus_framework_res_overlay.display.product.25022.apk`
replaces the stock **transparent** generic `oplus_rc_cutout` drawable with a
170x168 PNG containing an opaque black disc of ~89 px at image centre
`(85, 80)`.

SystemUI draws it in `ScreenDecorOverlay` as the `display_cutout` ImageView at
`455,0-625,170`. With FIT_CENTER at scale 1.0 (170/168) the disc lands on screen
at **x 496..584, y 37..125, centre (540, 81), ~88 px diameter**.

Sweet's real hole is a **49 px circle at (540, 51.75)**, bounding rect
`507,0-573,93`. The donor disc is ~40 px wider and its centre ~29 px too low →
a black annulus around the camera plus a black bump below it. Exactly the
reported "fake black overlay ring around the punch-hole".

## Live evidence

Device `dd89fda1`, DSU V4, `ro.build.version.release=17`, `ro.product.name=sweetin`.

### 1. The cutout itself is correct

```
$ adb shell dumpsys display | grep -A6 'DisplayDeviceInfo.*sweet'
    cutout: insets=Rect(0, 93 - 0, 0), boundingRect Rect(507,0-573,93)
    cutoutPathParserInfo: density={2.75}, scale={1.0}
      cutoutSpec={M -24.5 51.75 a 24.5 24.5 0 1 0 49 0 a 24.5 24.5 0 1 0 -49 0 Z}
```

`cmd overlay list` shows the cutout-path RRO under `android`, and `cmd overlay
dump` proves it is **enabled** (the `---` list marker does not mean disabled):

```
mTargetPackageName.....: android
mBaseCodePath..........: /my_product/overlay/android_framework_res_overlay.display.product.25022.apk
mState.................: STATE_NO_IDMAP
mIsEnabled.............: true
```

It already contains sweet's values, so the premise "custom cutout RRO does not
appear in the list" is incorrect.

### 2. The culprit overlay is enabled

```
$ adb shell cmd overlay dump oplus.frameworkres.overlay.display.product
mTargetPackageName.....: oplus
mBaseCodePath..........: /my_product/overlay/oplus_framework_res_overlay.display.product.25022.apk
mState.................: STATE_NO_IDMAP
mIsEnabled.............: true
```

`/product/overlay` is an overlayfs mount:
`lowerdir=/my_region/overlay:/my_product/overlay:/my_stock/overlay:/product/overlay`
— the `my_product` copy wins. Both copies are byte-identical
(sha256 `9fe0d573e7d68d152e067fdfa677443086ae9d66753f30f90b22118b0af0f495`).
The APK contains only five drawables + resources.arsc; its manifest declares
`targetPackage=oplus`, `isStatic=true`, priority 700, versionCode 33.

### 3. The drawable is the fake ring

APK contents (drawable-xxhdpi-v4):

| file | size | opaque content |
|---|---|---|
| `oplus_rc_cutout.png` | 170x168 | black disc bbox `(41,36)-(129,124)`, centre `(85,80)`, ~89 px |
| `oplus_rc_top_left.png` | 170x170 | 132 px corner arc (currently in use) |
| `oplus_rc_top_right.png` | 170x170 | corner arc |
| `oplus_rc_bottom_left.png` | 170x170 | corner arc |
| `oplus_rc_bottom_right.png` | 170x170 | corner arc |

The stock `oplus-framework-res.apk` generic `oplus_rc_cutout.png` is 320x320
**fully transparent**; its corners are 200x200. The live decor dump reports
`topRoundedSize` **170x170**, which proves the overlay's resources (not the
stock ones) are the ones loaded.

SystemUI path:

```java
// OplusCutoutDecorProviderImpl.inflateView()
imageView.setImageDrawable(roundedCornerResDelegate.getCutoutDrawable());
imageView.setImageTintList(ColorStateList.valueOf(i2));   // SRC_IN: alpha shape is what draws
```

`OplusScreenDecorationsExImpl.getCutoutDrawable()` resolves `oplus_rc_cutout`
with an empty suffix because `sys.oplus.roundcorners` is unset. The tint only
recolours the opaque alpha; it does not shrink the disc.

Screen-space math:

```
ImageView 455..625 (170 wide), drawable 170x168 -> FIT_CENTER 1.0, +1 px y
disc x = 455 + 41 .. 455 + 129 = 496..584   (88 px)
disc y = 1 + 36 .. 1 + 124   =  37..125    (88 px)
centre = (540, 81)
sweet hole: 49 px circle at (540, 51.75), rect 507..573 x 0..93
=> ~20 px black annulus each side + ~48 px black tail below the hole
```

### 4. Not a screenshot artifact

`screencap` excludes display-decoration layers (`ScreenDecorOverlay`), so the
ring does not appear in `/data/local/tmp/ring.png` / `ring2.png`. The
`display_cutout` ImageView is in that excluded layer — another reason the bug
survives screenshots but is visible on the panel.

## Why this overlay was kept

The four corner drawables in it are the 170x170 / 132 px set that matches
sweet's panel and is currently rendering the display corners. Deleting the
whole overlay would fall back to the stock 200x200 set. So the fix changes
**only** the cutout drawable.

## Fix

`roms/coloros/fixes/camera-cutout-mask/`:

- `patch/oplus_rc_cutout.png` — fully transparent 170x168 RGBA.
- `build.sh` — replaces the single stored zip entry, `zipalign -p 4`, signs
  with `~/.cache/work/keys/overlay.jks` (`CN=Starlight Overlay`), and asserts
  `resources.arsc`, `AndroidManifest.xml` and the four corner PNGs are
  byte-identical.
- `verify.sh` — signature, alignment, hashes, transparency, and a live
  `idmap2` mapping check.
- `apply.sh` — tree patcher (dry run by default, `--apply` writes, backs up to
  `<file>.bak-2026-11-04`).

The same Starlight Overlay key is already used by the live
`android_framework_res_overlay.display.product.25022.apk`, which is loaded as a
static RRO — that proves test-key signing works for static overlays on this
build.

### Artifacts

| | sha256 |
|---|---|
| source APK | `9fe0d573e7d68d152e067fdfa677443086ae9d66753f30f90b22118b0af0f495` |
| patched APK | `d29444ff5b8d601f890f7bb0e6d05f6ba0532b284031b8861c3a38a4dacd040b` |
| transparent PNG | `baacc2e16d29fe8db3e5fe0c8775d4a76c44cbfbe70487ecb8092a7c9d4be7aa` |

Mode `0644 root:root`, label `u:object_r:vendor_overlay_file:s0`.

### Verification actually run

```
$ ./build.sh
Signer #1 certificate DN: CN=Starlight Overlay, OU=Ports, O=Starlight, C=IN
Signer #1 certificate SHA-256 digest: 2713bcfc20acb0272e78772f12b0770dd61521e334b10a533d57b7d2705a062b
cutout drawable: fully transparent (alpha bbox None)
resources.arsc, manifest and corner drawables byte-identical
built ... sha256 d29444ff...
```

```
$ ./verify.sh
== signature          ... CN=Starlight Overlay ...
== zip alignment      OK
== arsc/manifest/corners  ok (all six)
== cutout alpha bbox  None
== idmap2 mapping
    0x0c0802e5 -> 0x7f010002 (drawable/oplus_rc_cutout -> drawable/oplus_rc_cutout)
verify OK
```

`idmap2` was run on the live device against
`/system_ext/framework/oplus-framework-res.apk`; all five drawables map by
name, so OMS will apply the overlay exactly as before.

## Apply (pending — tree not mounted this boot)

The current boot is a DSU with its own userdata (`/dev/block/dm-5`,
`userdata_gsi`, 1.9 GB). `/data/DNA/` only contains `v2_work/`; the host
userdata that holds `DNA_V3_MERGED` / `DNA_V2_FINAL` is not mounted. The same
blocker is documented in `v2_work/cts-fix-v4-backup-2026-11-04/README.md`.

On the next boot that has the tree:

```bash
cd "/home/starlight/Projects/Starlight Ports/roms/coloros/fixes/camera-cutout-mask"
./apply.sh /data/DNA/DNA_V3_MERGED            # dry run; expect system/my_product + product
./apply.sh /data/DNA/DNA_V3_MERGED --apply
./apply.sh /data/DNA/DNA_V2_FINAL --apply     # separate-partition tree, if used
```

Tree targets searched by `apply.sh`:

- `system/my_product/overlay/oplus_framework_res_overlay.display.product.25022.apk`
- `my_product/overlay/oplus_framework_res_overlay.display.product.25022.apk`
- `system/product/overlay/oplus_framework_res_overlay.display.product.25022.apk`
- `product/overlay/oplus_framework_res_overlay.display.product.25022.apk`

Then repack `system.img` (and `product.img` if the duplicate exists) with the
existing `config/system_*.merged` fs_config + file_contexts, keeping the label
`u:object_r:vendor_overlay_file:s0`.

Expected visual result: the black disc is gone; the physical 49 px hole and the
existing 132 px rounded corners are unchanged.

Rollback: restore `<target>.bak-2026-11-04`.

## Backup / staging

DSU-local copy (lost when the DSU userdata is recreated):

`/data/DNA/v2_work/camera-ring-fix-v4-backup-2026-11-04/`

```
orig/oplus_framework_res_overlay.display.product.25022.apk   (9fe0d573...)
patched/oplus_framework_res_overlay.display.product.25022.apk (d29444ff...)
oplus_cutout_patch.apk, camera_cutout_mask.idmap, apply.sh, README.md, SHA256SUMS
```

Permanent record: this log + `roms/coloros/fixes/camera-cutout-mask/` +
`roms/coloros/manifest.yaml` entry `camera-cutout-mask`.

## Deferred

- `ro.oplus.display.screenhole.positon=507,40:573,123` still carries the donor
  y-range (`40..123` vs sweet's `0..93`). V4 fix #1 set it deliberately for
  status-bar centring; not changed here (see
  `2026-11-03-screenhole-fix-v4.md` / `2026-11-03-statusbar-tint-diagnosis.md`).
- If a mask is ever wanted instead of transparent, the correct sweet mask is a
  ~49 px disc at `(85, 51.75)` inside the 170x170 view, not the donor's 89 px
  disc at `(85, 80)`.
