# V7 — donor identity + debloat leftover cleanup

## State
task: v7-identity-cleanup
status: done — tree edits only; no image pack, no flash, no reboot, no live-ROM write
device: dd89fda1 (sweetin), LIVE MAIN OS, `adb root` uid=0, `u:r:su:s0`, no su
trees: `/data/DNA/DNA_V3_MERGED` (system.img source) and `/data/DNA/DNA_V2_FINAL`
       (system_ext / product / vendor / odm images), per the V5/V6 pack recipe
backup: `/data/DNA/v2_work/v7-identity-backup-2026-11-04/` — 27 files, 2.1 MiB,
        with `SHA256SUMS.txt`
last_verified: 2026-11-05 08:5x — identity greps show no PMA120/ossi/SM8850/6.1.141/
  android-oppo active props; residual-package scan over all `etc/permissions` and
  `etc/sysconfig` returns **0** hits; all 6 deleted paths gone; 30 files modified
  in the two trees, all modes kept 644/600 root:root; hardlinks V3<->V2 intact
  (inos 69095, 68803, 223139, each links=2); every edited XML parses as valid XML.
next_step: V7 pack (same mkfs.erofs recipe as v6-pack), then sign/verify; no
  further identity work known.

## Scope check (what was NOT touched)
- **Live main OS: untouched.** Only read-only `getprop`/`uname` and `adb pull`.
  All writes went to `/data/DNA/DNA_V3_MERGED`, `/data/DNA/DNA_V2_FINAL`, and
  `/data/DNA/v2_work/v7-identity-backup-2026-11-04/`.
- **No AI/feature configs removed or disabled.** `appfeature.cota_*.xml`,
  `feature_ota.xml`, `com.oplus.oplus-feature.xml`, `sys_hummingbird_scene_config.xml`,
  `engineer_camera_config.json`, `engineermode/*`, `system_engineermode.rc`,
  `cotad`/`cotad.rc`, and the camera SDK jars were deliberately left in place.
- **No image rebuild / flash / reboot.** V6 EROFS images were loop-mounted
  **read-only** to recover pre-edit originals, then unmounted (`mount | grep v6bak`
  -> empty; temp dir removed).

## 1. Identity props changed (old -> new)

Pre-scan confirmed the active device identity was already sweetin/Redmi
(`ro.product.device/name=sweetin`, `model=M2101K6I`, brand Redmi, manufacturer
Xiaomi, all fingerprints `Redmi/sweetin/sweetin:17/...Starlight-test`). The donor
leaks were OTA/display/version strings and hardware-ID props.

### V3 `system/my_manifest/build.prop` (hardlinked to V2 `my_manifest/build.prop`)
| prop | old | new |
|---|---|---|
| `ro.build.display.id.show` | `PMA120_17.0.0.106(CN01) Starlight build` | `CP2A.260605.016 Starlight build` |
| `ro.build.display.full_id` | `PMA120domestic_11_17.0.0.106(CN01)_2026100516310000` | `sweetin_11_17.0.0.106(IN01)_2026100516310000` |
| `ro.build.version.ota` | `PMA120_11.C.20_1200_202610051631` | `sweetin_11.C.20_1200_202610051631` |
| `ro.build.display.ota` | `PMA120_11_C.20` | `sweetin_11_C.20` |
| `ro.oplus.image.my_manifest.version` | `PMA120_11.C.20_1200_...ea79e81a` | `sweetin_11.C.20_1200_...ea79e81a` |
| `ro.oplus.version.my_manifest` | `PMA120_11.C.20_1200_...ea79e81a` | `sweetin_11.C.20_1200_...ea79e81a` |

### V3 `system/my_product/build.prop` (V2 `my_product/build.prop` mirrored for consistency)
| prop | old | new |
|---|---|---|
| `ro.com.google.clientidbase` | `android-oppo` | `android-xiaomi` |
| `ro.build.version.ota` | `PMA120_11.A.01_001_202610051607` | `sweetin_11.A.01_001_202610051607` |
| `ro.build.display.ota` | `PMA120_11_A.01` | `sweetin_11_A.01` |

### V2 `odm/etc/build.prop`
| prop | old | new |
|---|---|---|
| `ro.build.device_family` | `OPSM8850` | `OPSM7150` |
| `ro.build.kernel.id` | `6.1.141` | `4.14.357` |
| `ro.build.display.id.show` | `PMA120_17.0.0.106(CN01) Starlight build` | `CP2A.260605.016 Starlight build` |

`ro.product.oplus.cpuinfo=SM7150` was already correct. `4.14.357` was verified by
unpacking `/data/DNA/DNA_V2_FINAL_build/boot.img` read-only: kernel string
`4.14.357-Vortex-Hybrid-1.3-PORT-gb90ad463cac0` (0 hits for 6.1.x).

### V3 `system/system/system_dlkm/etc/build.prop` (hardlinked to V2 copy)
`brand oplus->Redmi`, `device ossi->sweetin`, `manufacturer oplus->Xiaomi`,
`model ossi->M2101K6I`, `name ossi->sweetin`.
(system_dlkm is not one of the 5 packed V7 images, but was a live donor leak in
the tree and would poison any future system_dlkm image.)

### V2 `vendor/bin/starlight-about.sh`
`WANT='PMA120_17.0.0.106(CN01) Starlight build'` ->
`WANT='CP2A.260605.016 Starlight build'`.
The boot-time setter must match the new static `.show` value or it would re-persist
the donor string into `persist.sys.oplus.ota_ver_display`.

### Deliberately left (reported, not guessed at)
| prop | value | why left |
|---|---|---|
| `ro.oplus.product.series` | `Find_series` | `Settings.apk` only knows OPPO enums (`Find_series`/`Reno_series`); an unknown value changes series-gated UI. Not user-visible. |
| `ro.product.cuptsm` | `REALME\|ESE\|01\|02` | eSE/TSM vendor metadata; sweetin has no NFC/eSE and there is no safe Xiaomi equivalent in the tree. |
| `ro.oplus.image.my_preload.type` | `domestic_25022_OPPO_CN_ALLNET` | OTA image metadata, not device identity; changing risks upgrade-service parsing. OTA clients are debloated. |
| `ro.oplus.image.my_stock.type` | `domestic_OPPO` (my_manifest + my_stock build.prop) | same OTA image metadata. |
| `ro.oplus.image.system_ext.brand` | `oppo` | same OTA image metadata. |
| `ro.vendor.oplus.audio.ozo.license` | `x3_x3pro` | audio DSP licence string; functional tuning, not displayed. |
| `ro.oplus.system.camera.flashlight` | `com.oppo.motor.flashlight` | feature prop, no replacement package exists in the trees; not identity. |
| comments `#...=oplus/ossi/ossi:17/...` | — | `post_process_props.py` provenance comments in `system/system` + `system_dlkm` build.props; inactive. |

## 2. Debloat leftovers removed

After the edits, a scan for `sogou|logtrial|engineercamera|engineermode|oplusgestureui|starlighttorch|com.oplus.camera|com.oppo.camera|com.oneplus.camera|com.oplus.ota|com.oplus.cota|com.oplus.sau` over every `build.prop`, every `etc/sysconfig` dir and every `privapp-permissions*` file in V3 + V2 partitions returns **0 hits**.

### Camera package references (stale -> actual port camera `com.android.camera`)
| file | old | new |
|---|---|---|
| V3 `system/system/build.prop` | `vendor.camera.aux.packagelist=android,com.oneplus.camera,com.oppo.camera,com.oplus.engineercamera,com.oplus.camera` | `android,com.android.camera` |
| same | `persist.vendor.camera.privapp.list=...4 donor packages` | `com.android.camera` |
| same | `persist.camera.privapp.list=...4 donor packages` | `com.android.camera` |
| V2 `system_ext/etc/build.prop` | `ro.oplus.system.camera.name=com.oplus.camera` | `com.android.camera` |

`com.android.camera` is the MiuiCamera package (delivered by the KSU module), the
only camera in the port. The donor packages have no APK anywhere in either tree.

### Permission / sysconfig cleanup
| file | removed |
|---|---|
| V3 `system/system/etc/permissions/privapp-permissions-oplus.xml` (+ identical V2 `product/...` copy) | `com.oplus.cota` block + its comment, `com.oneplus.camera.service`, `com.oneplus.camera` |
| V3 `system/my_stock/etc/permissions/privapp-permissions-oplus.xml` | `com.oplus.cota` block + comment |
| V2 `system_ext/etc/permissions/privapp-permissions-oplus-common.xml` | `com.oplus.cota` block + comment |
| V2 `system_ext/etc/permissions/privapp-permissions-oplus-common-ext.xml` | `com.oplus.engineermode`, `com.oplus.engineercamera` |
| V2 `system_ext/etc/permissions/privapp-permissions-oplus-domestic.xml` | `com.oneplus.camera` block + comment |
| V3 `system/my_stock/etc/permissions/default_grant_permissions_list.xml` | `com.oppo.camera`, `com.oplus.camera`, `com.oplus.cota` |
| V3 `system/my_stock/etc/permissions/oplus_default_grant_permissions_list.xml` | `com.oplus.engineercamera` |
| V2 `product/etc/permissions/sys_input_gesture_package_list.xml` | `<sprucedisable>` block for `com.oplus.camera` |
| V3 `system/system/etc/sysconfig/hiddenapi-package-whitelist.xml` | 3 camera lines (oneplus/oplus/oppo) |
| V3 `system/my_region/etc/battery/sys_deviceidle_whitelist.xml` | `com.oplus.ota`, `com.oplus.sau` |

### Files deleted (V3 + V2 hardlink paths)
- `my_product/etc/permissions/priapp-permissions-com.oplus.cota.xml`
- `my_product/etc/permissions/oplus_engineercamera_default_grant_permissions_list.xml`
- `my_product/product_overlay/etc/permissions/oplus_camera_default_grant_permissions_list.xml`

Matching 6 lines removed from `V3/config/system_fs_config.merged` and
`V3/config/system_file_contexts.merged` (2+2 for the first two files, 1+1 for the
overlay grant file) so the pack never references a missing path.

Kept: `com.oplus.camera.unit.sdk_product.xml` and the two camera SDK jars — they
declare shared libraries (`com.oplus.camera.unit.sdk*`, `androidx.camera.extensions.impl`),
not a package, and may be used by camera extensions.

## 3. Backup + integrity

`/data/DNA/v2_work/v7-identity-backup-2026-11-04/`
- `V3/` and `V2/` — pre-edit copies of every edited build.prop / script / config
  and the deleted permission files (content copies).
- `V6_PREEDIT/` — the 11 edited permission/sysconfig XMLs extracted read-only from
  the **V6 packed images** (they were edited before a direct backup existed) plus
  the pre-edit `system_ext/etc/build.prop`.
  Proof of fidelity: re-applying the exact removal script to these V6 copies
  reproduces the current tree files bit-for-bit (11/11 `sha256` MATCH).
- `DELETED/` — the removed product_overlay grant XML.
- `SHA256SUMS.txt` — 27 entries.

Hardlinks preserved (edits written through `cat > target`, never `sed -i`/`mv`):
`my_manifest/build.prop` ino 69095 links=2, `system/system/build.prop` ino 68803
links=2, `system_dlkm/etc/build.prop` ino 223139 links=2 (V3 and V2 both see the
new content). All modes/owners unchanged (644 except `system/system/build.prop`
600; `starlight-about.sh` 755). SELinux xattrs were not rewritten (`cat >` keeps
them; pack labels come from `*_file_contexts` anyway).

## 4. Verification (actual output summary)
```
# identity (active props, comments excluded)
ro.build.display.id.show=CP2A.260605.016 Starlight build          (my_manifest + odm)
ro.build.display.full_id=sweetin_11_17.0.0.106(IN01)_2026100516310000
ro.build.version.ota=sweetin_11.C.20_1200_202610051631            (my_manifest)
ro.build.version.ota=sweetin_11.A.01_001_202610051607             (my_product)
ro.oplus.version.my_manifest=sweetin_11.C.20_1200_...ea79e81a
ro.com.google.clientidbase=android-xiaomi
ro.build.device_family=OPSM7150   ro.build.kernel.id=4.14.357
ro.product.system_dlkm.* = Redmi/sweetin/Xiaomi/M2101K6I/sweetin
# residual donor tokens -> only the deliberately-left rows in §1
# debloat scan over build.prop + etc/sysconfig + privapp-permissions -> NONE
# modified files since 2026-11-05 08:40 -> 30 (all intended)
# unmount/cleanup -> no v6bak mounts, no /data/local/tmp/v7id_push.bin
```

## Log
- 2026-11-05 08:44 preflight: V3 tree = system.img source; V2 = system_ext/product/vendor/odm; my_manifest + system/system + system_dlkm build.props hardlinked V3<->V2.
- 2026-11-05 08:45 backup created (props/script/configs + deleted XMLs), 14 files.
- 2026-11-05 08:50 identity edits applied to 7 prop files + about script (assertions: exactly 1 old match each).
- 2026-11-05 08:51 camera package lists + `system.camera.name` corrected to `com.android.camera`.
- 2026-11-05 08:52 permission/sysconfig blocks removed in 11 XMLs, all validated with ElementTree; pushed and hash-verified.
- 2026-11-05 08:53 3 stale permission XMLs deleted (V3+V2), 6 config lines removed.
- 2026-11-05 08:54 V6 images loop-mounted ro; originals of the 11 XMLs recovered; re-application reproduces current files 11/11.
- 2026-11-05 08:55 final scans clean; V6 mounts unmounted; backup manifest = 27 files.
