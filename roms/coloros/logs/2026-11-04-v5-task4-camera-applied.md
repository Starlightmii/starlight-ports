# V5 task 4 — camera-cutout-mask applied to the V5 tree (2026-11-04)

## State

```
task: v5-task4-camera (apply camera-ring overlay fix)
status: done (tree applied + verified); repack + boot visual check remain
last_verified: apply.sh --apply rc=0; both targets sha256 d29444ff...; idmap2 create/dump rc=0
next_step: repack system.img (V3_MERGED) / product.img (V2_FINAL) excluding *.bak-2026-11-04
```

No reboot, no flash, no `gsi_tool`, no live/installed file modified. Device
`dd89fda1` (main OS, uid=0).

## What changed

`apply.sh` (from `roms/coloros/fixes/camera-cutout-mask/`) ran on the device with
`sh` (mksh; no bash on device), dry run then `--apply`, rc=0 both times.

| tree | file | before | after |
|---|---|---|---|
| `/data/DNA/DNA_V3_MERGED` | `system/my_product/overlay/oplus_framework_res_overlay.display.product.25022.apk` | 25419 B `9fe0d573…` | 21321 B `d29444ff…` |
| `/data/DNA/DNA_V2_FINAL` | `my_product/overlay/oplus_framework_res_overlay.display.product.25022.apk` | 25419 B `9fe0d573…` | 21321 B `d29444ff…` |

Only `res/drawable-xxhdpi-v4/oplus_rc_cutout.png` inside the APK changed: the
donor 89 px opaque black disc is now a fully transparent 170x168 PNG.
`resources.arsc`, `AndroidManifest.xml` (target `oplus`, static, priority 700,
versionCode 33) and the four 132 px corner drawables are byte-identical.
Mode `0644 root:root`, label reset with
`chcon u:object_r:vendor_overlay_file:s0` on both.

`DNA_V4_MERGED` contains only `images/` + `logs/` (no unpacked tree), so it was
not targeted. No other file in either tree was touched.

## Backups

Central: `/data/DNA/v2_work/v5-fix-backups-2026-11-04/camera/`

```
V3_MERGED__system__my_product__overlay__oplus_framework_res_overlay.display.product.25022.apk
V2_FINAL__my_product__overlay__oplus_framework_res_overlay.display.product.25022.apk
SHA256SUMS   (both 9fe0d573…)
README.md    (restore commands)
```

Script also left `<apk>.bak-2026-11-04` next to each target (documented
rollback). **Exclude `*.bak-2026-11-04` when packing.**

## Verification actually run

```
$ sha256sum <V3 target> <V2 target>
d29444ff5b8d601f890f7bb0e6d05f6ba0532b284031b8861c3a38a4dacd040b  ...V3.../oplus_framework_res_overlay.display.product.25022.apk
d29444ff5b8d601f890f7bb0e6d05f6ba0532b284031b8861c3a38a4dacd040b  ...V2.../oplus_framework_res_overlay.display.product.25022.apk

$ idmap2 create --target-apk-path /system_ext/framework/oplus-framework-res.apk \
    --overlay-apk-path <V3 target> --idmap-path /data/local/tmp/camera_cutout_mask.idmap \
    --ignore-overlayable   -> RC=0
$ idmap2 dump --idmap-path /data/local/tmp/camera_cutout_mask.idmap | grep oplus_rc_
    0x0c0802e4 -> 0x7f010002 (drawable/oplus_rc_cutout -> drawable/oplus_rc_cutout)
    0x0c0802f0 -> 0x7f010003 (drawable/oplus_rc_top_left -> drawable/oplus_rc_top_left)

$ ./verify.sh   (repo, same sha256 artifact)
Signer #1 certificate DN: CN=Starlight Overlay, OU=Ports, O=Starlight, C=IN
Signer #1 certificate SHA-256 digest: 2713bcfc20acb0272e78772f12b0770dd61521e334b10a533d57b7d2705a062b
zip alignment (-p 4) OK
resources.arsc / AndroidManifest.xml / 4 corner PNGs  ok (byte-identical)
cutout drawable alpha bbox: None
verify OK
```

`idmap2` without `--ignore-overlayable` fails with "no resources were overlaid"
(expected: oplus-framework-res declares no overlayable policies); the shipped
`verify.sh` uses the flag, and OMS loads this static RRO by target package.

## Not done (deliberately)

- No repack, no flash, no reboot, no `gsi_tool`.
- No change to `ro.oplus.display.screenhole.positon` (still the V4 decision).
- No other task touched.
