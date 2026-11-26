# V6 — STATE_NO_IDMAP on `oplus.frameworkres.overlay.display.product` and `android.frameworkres.overlay`

## State

```
task: v6-overlay-idmap
status: done
last_verified: live main OS NO_IDMAP overlay applies (base cutout "" vs live cutout string);
               both tree APKs signed/aligned/byte-identical; idmap2 --ignore-overlayable maps 5/5
next_step: none (no tree change required)
```

Read-only diagnosis. No reboot, no flash, no `gsi_tool`, no live-partition write.
Only writes: `/data/DNA/v2_work/v6-overlay-backup-2026-11-04/` (reference snapshot)
and this log.

## Verdict (short)

**STATE_NO_IDMAP is benign on this build. No tree change is needed.**

It is an OMS bookkeeping/path-alias artifact, not a failure of idmap generation
and not a reason the overlay is ignored. On this OPlus build the overlay
partition is visible under two paths:

```
/product/overlay  = overlayfs, lowerdir=/my_region/overlay:/my_product/overlay:...
/my_product/overlay = the real lower layer, same inodes
```

`dumpsys overlay` records `mBaseCodePath=/my_product/overlay/...` and then looks
for `/data/resource-cache/my_product@overlay@<name>.apk@idmap`. The idmaps that
actually exist — and that the resource runtime loads — are named
`product@overlay@<name>.apk@idmap` (created from the `/product/overlay` alias).
The lookup misses, the state field is computed as `STATE_NO_IDMAP`, but the
overlay is still applied.

## Proof that NO_IDMAP does not block overrides

Live main OS (`dd89fda1`), no reboot/flash:

| resource | value |
|---|---|
| base `/system/framework/framework-res.apk` `config_mainBuiltInDisplayCutout` | `""` (empty) |
| NO_IDMAP overlay `android_framework_res_overlay.display.product.24851` same resource | `M 0,0 H -37 V 93 H 37 V 0 H 0 Z` |
| live `dumpsys display` cutoutSpec | `M 0,0 H -37 V 93 H 37 V 0 H 0 Z` |

```
$ cmd overlay dump android.frameworkres.overlay.display.product
  mBaseCodePath..........: /my_product/overlay/android_framework_res_overlay.display.product.24851.apk
  mState.................: STATE_NO_IDMAP
  mIsEnabled.............: true
```

The live cutout can only come from that overlay (it is the only APK on
`/product`, `/system_ext`, `/my_product`, `/my_stock`, `/vendor` whose
`resources.arsc` contains `H -37 V 93`; base is empty). Therefore the NO_IDMAP
overlay is applied. This is the same situation as the two V5 overlays.

Secondary evidence that the state string is cosmetic: 24 of 130 listed overlay
entries on the main OS show `---` (NO_IDMAP), including stock OPlus frameworks
overlays that are visibly in effect. `idmap2 dump --idmap-path` shows populated
mappings for the same packages in `/data/resource-cache`.

### Why manual `idmap2 create` can look like a failure

A bare `idmap2 create` (no `--policy`, no `--ignore-overlayable`) fails with
`no resources were overlaid` for **every** overlay tested, including the stock
`framework_res_overlay.network.24851.apk` that is known to apply. The CLI
defaults to policy `public`; OMS passes the correct policy/overlay-name.
Re-running with `--ignore-overlayable` succeeds and maps by name. Do not use a
bare `idmap2 create` as a pass/fail gate.

## Per-overlay findings

### 1. `oplus.frameworkres.overlay.display.product`

- Tree file (both trees, byte-identical):
  `oplus_framework_res_overlay.display.product.25022.apk`
  sha256 `d29444ff5b8d601f890f7bb0e6d05f6ba0532b284031b8861c3a38a4dacd040b`
  - V3: `/data/DNA/DNA_V3_MERGED/system/my_product/overlay/`
  - V2: `/data/DNA/DNA_V2_FINAL/my_product/overlay/`
- Manifest: package `oplus.frameworkres.overlay.display.product`,
  targetPackage `oplus`, `isStatic=true`, priority `700`, min/targetSdk 37,
  compileSdk 31.
- Signature: `CN=Starlight Overlay` (SHA-256 `2713bcfc…5a062b`), `apksigner verify` OK.
- `zipalign -c -p 4` OK.
- vs pre-fix backup `9fe0d573…`: `resources.arsc`, `AndroidManifest.xml` and all
  four corner PNGs are **byte-identical**; only `oplus_rc_cutout.png` differs.
- Cutout PNG: 170x168 RGBA, 191 bytes, alpha bbox `None` (fully transparent).
- `idmap2 create --ignore-overlayable` against the V2 tree target
  (`/data/DNA/DNA_V2_FINAL/system_ext/framework/oplus-framework-res.apk`) maps
  all five drawables, including `0x0c0802e5 -> 0x7f010002`
  `drawable/oplus_rc_cutout`.
- Mode `0644 root:root`, label `u:object_r:vendor_overlay_file:s0` (V3 and V2).

**Cause of NO_IDMAP:** path-alias bookkeeping above (my_product vs product), not
an APK defect. **Change made: none — none needed.**

### 2. `android.frameworkres.overlay`

**Premise correction:** in the current trees this package is
`framework_res_overlay.network.25022.apk` (stock OPlus, target `android`,
static, priority 5), **not** `aon.frameworkres.overlay.product.apk`. The V5
`cmd overlay list` line `--- android.frameworkres.overlay` is the stock network
overlay. `aon.*` would appear under its own name.

- Content: one resource, `array/config_telephonyEuiccDeviceCapabilities`.
- Signed `CN=AndroidTeam, O=Oplus`; at least three stock `/product/overlay` APKs
  carry the same signature layout.
- It is a one-array OEM tunable. Whether it maps or not, nothing user-visible
  depends on it, and the same NO_IDMAP state is reported for stock OPlus
  overlays that do apply.
- **Change made: none.**

### 3. `aon.frameworkres.overlay.product.apk` (the file the task believed was #2)

- Manifest: package **`aon.frameworkres.overlay.product`** (not
  `android.frameworkres.overlay`), targetPackage `android`, static, priority
  `710`, versionCode 17000000.
- Contents: `AndroidManifest.xml`, `resources.arsc`, gradle metadata only.
  Overrides four AON tunables:
  `bool/config_adaptive_sleep_available`,
  `integer/config_attentionMaximumExtension`,
  `string/config_defaultAttentionService` (`com.aiunit.aon/...AONAttentionService`),
  `string/config_systemVisualIntelligence`.
- **Unsigned**: no `META-INF/` at all; `apksigner verify` -> `DOES NOT VERIFY /
  Missing META-INF/MANIFEST.MF`. It is stock (mtime 2026-10-05, sha256
  `eace07ed…`), not produced by us.
- Not listed by `cmd overlay list` and not in `pm list packages` on the main OS;
  its stale build-time idmap exists in `/data/resource-cache` but the APK is not
  registered as an overlay package.
- It is not an "empty placeholder" — it carries 4 real AON config values — but
  it is non-critical: without it AON falls back to framework defaults.
- **Change made: none.** Signing a stock, currently non-listed overlay would be
  an unrequested behavioural change with no evidence of a user-visible bug.
  (If V6 ever wants those 4 AON values applied, sign the APK with the existing
  `~/.cache/work/keys/overlay.jks` — do not do it silently.)

## Camera-ring reconciliation

The ring fix is genuine, not an accident caused by the overlay being skipped.

The V4 diagnostic log (`2026-11-04-camera-ring-overlay-fix.md`) already recorded
the **same** `STATE_NO_IDMAP` for
`oplus.frameworkres.overlay.display.product` *while proving the black disc was
being rendered* (`topRoundedSize=170x170`, screen-space disc 496..584 × 37..125,
centre (540,81)). So on this build NO_IDMAP coexists with application — exactly
as demonstrated live for the `android` overlay above.

Therefore V5 behaviour is explained directly:

- Pre-fix APK: overlay applied its black 89 px disc -> visible ring (V4).
- Post-fix APK: same overlay applied its transparent 191-byte PNG -> ring gone
  (V5, user-confirmed).
- The four 170x170 corner drawables in the same APK are still applied, which is
  why the panel corners were correct in V5.

The `verify.sh` idmap check that "proved" mapping used `--ignore-overlayable`;
that is a valid name-mapping check, but the real proof of application is the
resource value / visual result, which holds.

## Decision

No tree edit. The two V5 NO_IDMAP lines do not indicate a broken idmap, a bad
signature, a bad targetPackage, a stale target, or a packaging error. The APKs
are valid, signed, aligned, correctly targeted, and they apply. Editing them
would risk the working cutout fix for no benefit.

If a future build ever changes the mount topology so that only
`/my_product/overlay` is visible at runtime, OMS will generate
`my_product@overlay@…@idmap` itself at boot (this already happened for
`SystemUIResOverlay.25022` and others on 2026-11-03). It self-heals; do not
pre-seed `/data/resource-cache`.

## Verification commands actually run

```
# live state
adb shell cmd overlay dump android.frameworkres.overlay.display.product
  -> mState STATE_NO_IDMAP / mIsEnabled true / path /my_product/overlay/...24851.apk

# decisive application proof
aapt2 dump resources framework-res.apk | config_mainBuiltInDisplayCutout -> ""
aapt2 dump resources android_framework_res_overlay...24851.apk -> "M 0,0 H -37 V 93 H 37 V 0 H 0 Z"
adb shell dumpsys display | cutoutSpec -> "M 0,0 H -37 V 93 H 37 V 0 H 0 Z"

# APK integrity
apksigner verify -> CN=Starlight Overlay (both patched 25022 APKs + network overlay)
zipalign -c -p 4 oplus...25022.apk -> ALIGN_OK
sha256 V3 == V2 -> d29444ff… (oplus), b49596a8… (android display), eace07ed… (aon)

# idmap name mapping (correct flag)
idmap2 create --ignore-overlayable ... V2 target + patched oplus APK
  -> 5 mappings incl. 0x0c0802e5 -> 0x7f010002 drawable/oplus_rc_cutout
```

## Backup / evidence

`/data/DNA/v2_work/v6-overlay-backup-2026-11-04/`

```
README.md, SHA256SUMS
oplus_framework_res_overlay.display.product.25022.apk  (d29444ff…, current)
android_framework_res_overlay.display.product.25022.apk (b49596a8…, current)
aon.frameworkres.overlay.product.apk                   (eace07ed…, stock)
```

No original file was modified, so this is a reference snapshot, not a rollback
set.

## Safety statement

No reboot, no flash, no `gsi_tool`, no fastboot, no partition write, no change to
`/data/media`, no change inside `DNA_V2_FINAL` or `DNA_V3_MERGED`.
