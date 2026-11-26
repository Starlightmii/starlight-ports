# Camera cutout mask fix — remove the fake black circle over sweet's punch-hole

**Status:** fix built and verified offline; tree apply pending (V4 tree is not
mounted on the current DSU boot). No live file was modified.
**Component:** display / camera cutout
**ROM:** ColorOS 17.0.0 port for sweetin
**Target file:** `oplus_framework_res_overlay.display.product.25022.apk`
in `my_product/overlay/` and `product/overlay/`

## Symptom

On the live V4 DSU a black filled circle is drawn around/under the front camera
punch-hole — larger than the physical hole and shifted down, so it reads as a
"fake black overlay ring" around the lens.

## Root cause

The donor panel RRO **`oplus.frameworkres.overlay.display.product`** (package
target `oplus`, `android:isStatic="true"`, priority 700, versionCode 33) was
carried into the port. It replaces the stock **transparent** generic
`oplus_rc_cutout` drawable with a donor-sized opaque black disc.

Live state (`cmd overlay dump`):

```
mTargetPackageName.....: oplus
mBaseCodePath..........: /my_product/overlay/oplus_framework_res_overlay.display.product.25022.apk
mState.................: STATE_NO_IDMAP
mIsEnabled.............: true
```

`/product/overlay` is an overlayfs mount whose lowerdirs are
`/my_region/overlay:/my_product/overlay:/my_stock/overlay:/product/overlay`;
the `my_product` copy wins. Both copies are byte-identical
(sha256 `9fe0d573e7d68d152e067fdfa677443086ae9d66753f30f90b22118b0af0f495`).

SystemUI picks this drawable through
`OplusCutoutDecorProviderImpl.inflateView()`:

```java
imageView.setImageDrawable(roundedCornerResDelegate.getCutoutDrawable());
imageView.setImageTintList(ColorStateList.valueOf(i2));
```

`OplusScreenDecorationsExImpl.getCutoutDrawable()` resolves
`oplus_rc_cutout` (suffix empty because `sys.oplus.roundcorners` is unset), and
`setImageTintList` (SRC_IN) only recolours the existing alpha shape.

### Geometry (why it looks like a ring)

| | value |
|---|---|
| donor PNG | 170x168, opaque black bbox `(41,36)-(129,124)` → ~89 px disc |
| ImageView (live dump) | `455,0-625,170`, FIT_CENTER at 170/168 → 1.0 scale, 1 px y offset |
| drawn on screen | x `496..584`, y `37..125`, centre `(540, 81)`, ~88 px |
| sweet cutout (`dumpsys display`) | path circle `r=24.5` at `(540, 51.75)` → 49 px, y `27.25..76.25`; `boundingRect Rect(507,0-573,93)` |

The donor disc is ~40 px wider than the hole and its centre sits ~29 px too
low: a black annulus around the camera plus a black bump below it. That is the
reported "fake black circle".

Proof the overlay resources are really the ones in use: the decor dump reports
`topRoundedSize` **170x170**, which matches the overlay's corner PNGs; the stock
`oplus-framework-res.apk` corners are 200x200 and its generic
`oplus_rc_cutout.png` is 320x320 **fully transparent**.

### The cutout-path RRO is not the culprit

`android.frameworkres.overlay.display.product.25022.apk` (target `android`)
**is present and enabled** (`mIsEnabled: true`, `STATE_NO_IDMAP`) and already
contains sweet's values:

```xml
M -24.5 51.75 a 24.5 24.5 0 1 0 49 0 a 24.5 24.5 0 1 0 -49 0 Z
M 0,0 H -33 V 93 H 33 V 0 H 0 Z
```

`cmd overlay list` prints it with a `---` marker, which is *not* "disabled".
The live `dumpsys display` cutout is correct; the fake circle is a separate
drawable overlay.

## Patch

Only the cutout mask is neutralised: `patch/oplus_rc_cutout.png` is a fully
transparent **170x168** PNG, substituted for the donor PNG inside the APK.
`resources.arsc`, `AndroidManifest.xml`, entry names/IDs and the four
rounded-corner drawables stay byte-identical. The APK is re-signed with the
project overlay key (`CN=Starlight Overlay, OU=Ports, O=Starlight, C=IN`, same
key as the already-working `android_frameworkres` static RRO).

The four corner drawables are deliberately kept: they are the 170x170 /
132 px-radius set currently rendering sweet's corners. Deleting the whole
overlay would fall back to the 200x200 stock set.

| Field | Value |
|---|---|
| source sha256 | `9fe0d573e7d68d152e067fdfa677443086ae9d66753f30f90b22118b0af0f495` |
| patched sha256 | `d29444ff5b8d601f890f7bb0e6d05f6ba0532b284031b8861c3a38a4dacd040b` |
| mode / owner | `0644` `root:root` |
| SELinux | `u:object_r:vendor_overlay_file:s0` |
| overlay target | `oplus`, static, priority 700 |

## Build

```bash
./build.sh          # direct zip entry replacement + zipalign + apksigner
./verify.sh         # signature, alignment, hashes, transparency, idmap2 map
```

`verify.sh` shows the idmap2 mapping used by OMS:

```
0x0c0802e5 -> 0x7f010002 (drawable/oplus_rc_cutout -> drawable/oplus_rc_cutout)
```

## Apply to an image tree

```bash
./apply.sh /data/DNA/DNA_V3_MERGED            # dry run
./apply.sh /data/DNA/DNA_V3_MERGED --apply    # system/my_product + product
./apply.sh /data/DNA/DNA_V2_FINAL --apply     # separate-partition tree, if used
```

`apply.sh` searches `system/my_product/overlay/`, `my_product/overlay/`,
`system/product/overlay/` and `product/overlay/`, verifies the before-hash,
writes `0644 root:root`, and saves `<file>.bak-2026-11-04` before replacing.
Repack `system.img` (and `product.img` if the product copy exists) with the
existing fs_config/file_contexts so the label stays
`u:object_r:vendor_overlay_file:s0`.

**Not applied in this session:** the current boot is a DSU with its own
userdata, so `/data/DNA/DNA_V3_MERGED` and `DNA_V2_FINAL` are not mounted.
A DSU-local copy of the artifacts is staged at
`/data/DNA/v2_work/camera-ring-fix-v4-backup-2026-11-04/` (lost when the DSU
userdata is recreated); the permanent copy is this folder.

## Rollback

Restore `<target>.bak-2026-11-04` over the patched file and repack.

## Deferred / notes

- `ro.oplus.display.screenhole.positon=507,40:573,123` still carries the
  donor y-range `40..123` (sweet's cutout is `0..93`). V4 fix #1 intentionally
  set that value for status-bar centring; it is not part of this fix.
- If a visible mask is ever wanted instead of transparent, the correct shape
  is a `r=24.5 px` circle at `(540, 51.75)`, i.e. inside the 170x170 view a
  ~49 px disc centred at `(85, 51.75)`, not the donor's 89 px disc at
  `(85, 80)`.
