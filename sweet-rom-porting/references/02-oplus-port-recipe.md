# 02 - OPLUS (ColorOS / OxygenOS / realme UI) -> sweet port recipe

Built from the owner's "Big Research on Porting ROMs" notes (three community tutorials), with corrections, reasons, and verification steps.
**Order matters less than evidence**: after each phase run `scripts/audit_tree.py` and fix FAILs before moving on.
Tags: [U] = from the owner's notes (unverified on sweet), [F] first-hand check of an upload, [V] public source, [I] inference.

Notation: `DNA/<x>` = folder inside the DNA project (e.g. `/data/DNA/DNA_COS17/<x>`). In a **system-as-root** extraction the real `/system` is `DNA/system/system`.

## Corrections to the notes before you start
- Notes say "(i think sweet/in has A/B boot idk)": **wrong** - sweet is **non-A/B**, single slot, header-v2 boot [U: handoff, verified there]. Pick "A-only" super geometry, not "ab".
- Notes say "super 8.5 GB": exact numbers are **9,126,805,504 B device / 9,122,611,200 B group** [V]. Enter bytes, not "8.5/9.0".
- Notes use **"uncomment"** to mean "wrap in `<!-- -->`" (= comment out = disable). Same for `#` in build.prop. Typos in the notes (`presist.`, `ture`, `desity`, `opticial`, `resoultion`, `displa_features`, `multimdedia`, `vnek`) are typos; match the real file with regexes (`assets/*_plan.txt` already do).
- "Any value can be here" in the notes means the key is deleted/neutralised; there is no magic value.
- The notes were written for other devices (Lenovo halo, an MTK phone). Values like `plat_sepolicy_vers=30.0`, `vndk.v30`, `vendor.build.version.sdk=32`, `ro.apex.updatable` are **per-vendor**: read them from sweet's own vendor.

## Phase A - get the donor
1. DNA: create project (e.g. `/sdcard/DNA/COS17`, tool moves it to `/data/DNA/...`), copy `payload.bin` into it, **Project menu -> Unpack payload.bin** (tick "Automatically unpack extracted IMGs") [U]. PC alternative: `payload-dumper-go -o out payload.bin`.
   Donor ROM sources the notes mention: `roms.danielspringer.at`, OTA via "OS Updater" app [U].
2. Needed images for OPLUS donors: `system`, `system_ext`, `product`, `my_product`, `my_engineering`, `my_stock`, `my_carrier`, `my_region`, `my_bigball`, `my_heytap`, `my_manifest` (`my_company`, `my_preload`, `my_version` if present). `odm` only to read props/files. **Do not** use donor `vendor`, `odm`, `*_dlkm`, `boot`, `vendor_boot`, `init_boot`, `dtbo`, `vbmeta*`, firmware images [U + I].
3. Run `fs_probe.py` on every extracted `.img`: record ext4 vs EROFS. Hash the payload (sha256) into `PORT_STATE.md`.
4. Make a **read-only pristine copy** of the extracted trees (or keep the `.img`s) so you can diff later: `cp -a` or `compare_trees.py --a pristine --b work`.

## Phase B - glue (details in `03-treble-glue.md`)
5. **Remove donor `ro.product.first_api_level=34`** from `DNA/my_manifest/build.prop` (after merging: `DNA/system/my_manifest/build.prop`) and from any other donor prop file (`audit_tree.py` lists every file defining it) [U].
   Why [I]: Android derives launch-API-dependent behaviour (keystore/vendor-interface expectations) from `ro.product.first_api_level` / `ro.board.first_api_level`; a 34 on a vendor that launched on 30 makes the system demand features the vendor lacks. The vendor's own value must win.
6. **VNDK APEX** for the vendor: put `com.android.vndk.v30.apex` (from the owner's `apex.zip`; ext4 payload [F]) into `DNA/system_ext/apex/` (SAR donors often keep APEXes in `system_ext/apex`). Owner root:root, mode 0644 (MT Manager: Properties -> permissions rw-r--r--, owner/group 0). Remove unused VNDK versions only after the audit shows v30 is the vendor's `ro.vndk.version`. The 31/32/33 APEXes cost 40-45 MiB each [F].
7. **sepolicy mapping** for the vendor's `plat_sepolicy_vers.txt` (30.0 expected; read it!): copy `30.0.cil` and `30.0.compat.cil` (the owner's `vndk30.zip`) into `system/system/etc/selinux/mapping/`, `system_ext/etc/selinux/mapping/`, `product/etc/selinux/mapping/`. The zip's folder names are relative to a *merged* layout - map them onto your actual partition folders [F].
8. **Wi-Fi/location**: only if the donor lacks them. Check `ls DNA/system/system/apex | grep -i wifi` and `ls DNA/system_ext/priv-app | grep -i qualcomm`. The Find X9 Ultra is Qualcomm so `com.qualcomm.location` is likely already present; the notes' fix is for MTK donors [I]. If missing: copy `com.qualcomm.location` app (+ `oat/arm64/*.odex|*.vdex`) to `system_ext/priv-app/com.qualcomm.location/`; copy `com.android.wifi.apex` to `system/system/apex/`; **delete** `com.google.android.wifi_compressed.apex` when both exist (one Wi-Fi module only); permissions root:root 0644 [U].
9. Vendor-side edits only on the BASE vendor you ship: `references/../assets/vendor_prop_checklist.md`.

## Phase C0 - ask the owner about features (before Phase C/D edits that remove or convert anything)
`python3 scripts/feature_inventory.py --root DNA --out DNA/FEATURE_DECISIONS.md`, show it, ask (camera and AI features first), record answers (`12-feature-inventory-and-owner-decisions.md`). Steps 10, 11 and 14 below only run with `--decisions DNA/FEATURE_DECISIONS.md` and no `ASK` rows.

## Phase C - make the donor stop believing it is a Find X9 Ultra
10. **my_product/build.prop**: `python3 scripts/apply_prop_plan.py --plan assets/my_product_prop_plan.txt --file DNA/my_product/build.prop --decisions DNA/FEATURE_DECISIONS.md` (dry run first; `--apply` is refused until the owner has answered). Handles Dolby tags, alert slider (set 0), under-screen light sensor, VRR/ADFR, resolution/density keys, `ro.sf.lcd_density` (set 440 [V]), `persist.sys.oplus.anim_level=2`.
    Then grep for leftovers (`find_donor_strings.py --term PLQ110 ...`).
11. **Feature XMLs** in `my_product/etc/permissions/` (+ `etc/extension/`): `python3 scripts/xml_feature_toggle.py --dir DNA/my_product/etc --plan assets/feature_disable_plan.txt --decisions DNA/FEATURE_DECISIONS.md` (dry run, then `--apply`). Files named in the notes: `com.oplus.android.features.xml`, `com.oppo.features_allnet_android.xml`, `oplus.feature.android.xml`, `oplus.features.network.xml`, `oplus.product.display_features.xml`, `oplus.product.feature_multimedia.xml`. Remove the `.bak` files before packing.
12. **Camera cut-out / status bar**: `my_product/overlay/android_framework_res_overlay.display.product_<id>.apk` (merged path `system/my_product/overlay/...`) -> MT Manager: long-press APK -> View -> `resources.arsc` -> ARSC Editor -> package `android.frameworkres.overlay.display.product` -> dimen: add/set `status_bar_height_default`, `status_bar_height_portrait`, `status_bar_height_landscape`, `rounded_corner_radius` (px for sweet) in the base `dimen` AND every `dimen-sw###dp` variant; strings: `config_mainBuiltInDisplayCutout` (SVG-path of the punch hole), plus `ro.oplus.display.screenhole.position` in `my_product/build.prop` if present [U]. Values come from a *working sweet ROM*, not another phone (`10-polish-and-tweaks.md` shows how). After Android 12L the framework reads `status_bar_height_default/portrait/landscape`; legacy `status_bar_height` remains for apps using `getIdentifier` [V: AOSP commit].
13. **Offline charging / quickboot**: compare `system_ext/etc/media/quickboot/` with a working port (reference) and copy missing files [U].

## Phase D - shrink and merge
14. **Debloat** (`debloat_plan.py --decisions DNA/FEATURE_DECISIONS.md`; only apps whose feature the owner marked REMOVE/REPLACE move): folders from the notes: `my_product/{app,del-app,del-app-pre,priv-app}`, `my_stock/{app,del-app,priv-app}`. The owner's `Oplus-debloater.sh` list is built in (`--use-builtin-list`), review it - e.g. `Browser`, `Music`, `Health` are user-visible. Budget: `size_budget.py` (`09`).
15. **Merge `my_*` into system** (needed for the SAR/reference boot): DNA plugin `my_partition_merge` (English extension by kakashi1v1) does, per partition [F: script read]:
    - `mv DNA/<my_x> DNA/system/<my_x>`;
    - rewrites contexts: drops the `/` header line and any regex (`?`) lines, prefixes `/system`, appends `/system/<my_x> u:object_r:system_file:s0`;
    - rewrites fs_config: prefixes `system/`, appends `system/<my_x> 0 0 0755`; 
    - appends `import /<my_x>/build.prop` to `DNA/system/system/build.prop`.
    Verify with `audit_tree.py` ("merged into system root", imports present). The result only works if the booted ramdisk/first-stage mounts the system image as `/` so that `/my_product` exists [I - see `04`].
16. Run `config_sync.py` for every partition you touched (`--part system|system_ext|product --prune`), then `--apply`.

## Phase E - pack and test (details in `09`)
17. Pack singles: DNA "Repack single partition": ext4, Read/Write (`rw`), size auto, format IMG, "compress ext4 space" **unticked** [U]; keep a pristine copy of the previous good `.img`. Tutorial totals: three images came to 8.02 GB, "then test with vendor" [U].
18. Test set = base `vendor.img` (+ `odm`, `mi_ext`, `*_dlkm` if the base has them) + your `system`, `system_ext`, `product`. **DSU** zip: images at zip root named by partition [U: MT Manager zip]; see `05`.
19. Final: build `super.img` using geometry from the reference's `lpdump` (`lp_from_lpdump.py`), assemble the flashable zip on the reference zip's installer (`07`, `09`), flash in OrangeFox, collect logs.

## Verification checklist (copy into PORT_STATE.md)
- [ ] `audit_tree.py` has 0 FAIL (and every WARN explained)
- [ ] `needed_check.py --vendor <base vendor>` clean (strict mode if you unpacked a VNDK APEX)
- [ ] `size_budget.py` fits with >=150 MiB headroom
- [ ] `config_sync.py` reports nothing missing
- [ ] `bootimg_info.py <boot.img> --cat fstab` shows how `system`, `system_ext`, `product`, `vendor`, `odm` (and `my_*` if separate) are mounted - and that matches the image layout
- [ ] pstore readable from recovery (`ls /sys/fs/pstore`) and a DSU/adb log path ready before the first flash (optional: debug-cmdline experiment, see `04` sec. 4)
- [ ] backups exist (`backup_partitions.sh`) and are off the phone
