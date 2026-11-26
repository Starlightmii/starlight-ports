# V2-05 — Build trimmed trees + merge `my_*`

Date: 2026-11-20 · Agent: ds-flash · Task: `goal-v2.md` §16 V2-05
Status: **done — working tree built, `my_*` merged, glue applied, ODM/vendor services
disabled, configs merged and verified. No image, no super, no flash, no reboot.**

Tree: `/data/DNA/DNA_V2_MERGED` (phone, adb root). Pristine donor
`/data/DNA/DNA_coloros_17_one_plus_15` was never modified.

---

## 1. Copied tree (step 1)

`cp -a --preserve=motcxa` (toybox preserves mode/owner/time/context/xattr; verified
`security.selinux` survived the copy). Sources and destinations compared with `du -sb`:

| Tree | Source bytes | Working bytes | Match |
|---|---:|---:|---|
| system | 1,248,132,186 | 1,248,132,186 | OK |
| system_ext | 1,700,802,549 | 1,700,802,549 | OK |
| product | 171,751,445 | 171,751,445 | OK |
| my_product | 4,398,288,800 | 4,398,288,800 | OK |
| my_stock | 4,849,401,760 | 4,849,401,760 | OK |
| my_region | 121,396,854 | 121,396,854 | OK |
| my_manifest | 982,771 | 982,771 | OK |
| odm | 4,222,995,620 | 4,222,995,620 | OK |
| **total** | **16,961,005,560** | **16,961,005,560** | **OK** |

`my_bigball`, `my_heytap`, `my_carrier`, `my_engineering`, `init_boot`, `vendor` were not
copied (SKIP rows / donor vendor is not the port vendor).

## 2. Removed paths (step 2)

Every REMOVE row, every REPLACE donor source that is replaced, and the wholesale-ODM SKIP
was moved (not deleted) to `/data/DNA/DNA_V2_MERGED/_removed/` preserving path shape. Full
record: `_removed/MANIFEST.tsv` (57 lines: header + 56 rows) and the copy at
`agents/results/V2-05/removed-manifest.tsv`.

| Partition | Rows | Bytes removed | Notes |
|---|---:|---:|---|
| system_ext | 14 | 207,326,209 | 14 REMOVE (incl. `UpgradeGuide`) |
| my_product | 26 | 2,002,800,820 | 24 REMOVE + 2 REPLACE sources |
| my_stock | 15 | 1,569,288,075 | 14 REMOVE + `Browser` REPLACE |
| odm (wholesale) | 1 | 4,222,995,620 | SKIP row; trimmed ODM rebuilt, §3 |
| **total** | **56** | **8,002,410,724** | |

Biggest removed: ODM wholesale 4.22 GB, `GoogleVelvet_CTS` 335 MB, `Browser` 313 MB,
`OppoNote2` 230 MB, `OplusCamera` 198 MB.

REPLACE disposition (donor source freed):
- `GoogleDialer` → removed; `my_stock/priv-app/InCallUI` (KEEP row) is present.
- `GooglePackageInstaller` → removed; InstallerX 26.09 baked in V2-07.
- `Browser` → removed; Via baked in V2-07.
- `Messages` → **kept** (decision says `REPLACE … (fallback KEEP)`, native COS17 Messages
  is a V2-06 bake). This is the only REPLACE row not freed now.

After removal the active tree is **8,835,239,058 B** (system + system_ext + product + odm +
configs); `_removed/` is 8,002,465,338 B and is intentionally retained (reversible).

## 3. ODM trim (SKIP row) and disabled services

The donor ODM is 4.0 GB (SM8850 camera/NFC/biometrics payload) and the frozen decision is
`SKIP donor odm (wholesale)`. Following the V8 evidence in the V2-04 report (§7.1) the ODM
was rebuilt to a **6.2 MB / 49-file** subset:

- 6 donor service binaries + their 6 rc files: `cryptoeng`, `performance`,
  `charger-V12`, `olc2`, `powermodel`, `secure_element` (6 matching VINTF fragments,
  3 permission XMLs).
- 25 matching `lib64` libraries (cryptoeng/charger/olc2/performance/powermodel/
  secure_element/osense/PNscr) and `odm/build.prop`.

V8 kept `powermonitor` and `esepowermanager`; **neither exists in this donor** (they were
replaced by `powermodel` here, and `esepowermanager` is absent). Everything kept is
**`disabled`**, because the sweet MIUI vendor exposes none of these OPLUS HALs:

```
cryptoeng  hal_cryptoeng_oplus            disabled
performance oplus.performance.hal.service-1-0 disabled
charger    oplus_charger_hal_service      disabled
olc2       oplus.hardware.olc-2-0         disabled
powermodel powermodel-hal-aidl            disabled (was already)
secure_elem vendor.secure_element         disabled
helpers    wlschgd / gauged / ufcsd       disabled + their `start` actions commented
```

Donor ODM is untouched; the rejected full tree is at `_removed/odm_full/`.

## 4. `my_*` merge (step 3)

`system/{my_product,my_stock,my_region,my_manifest}` were empty mount-point dirs in the
donor. They were removed (empty `rmdir`) and the real trees moved in with `mv`:

```
/data/DNA/DNA_V2_MERGED/system/my_product   2.2G
/data/DNA/DNA_V2_MERGED/system/my_stock     3.0G
/data/DNA/DNA_V2_MERGED/system/my_region    116M
/data/DNA/DNA_V2_MERGED/system/my_manifest  981K
```

No top-level `my_*` remains. `system/system/build.prop` (line 304-307) now ends with the four
imports, each exactly once:

```
import /my_product/build.prop
import /my_region/build.prop
import /my_manifest/build.prop
import /my_stock/build.prop
```

## 5. Config merge + glue (steps 3–4)

`config/*_fs_config` / `*_file_contexts` were merged on the host (phone has no python3) and
written to `/data/DNA/DNA_V2_MERGED/config/`:

| File | Lines | Coverage |
|---|---:|---|
| system_fs_config | 11,764 | merged `my_*` incl. 5,890 files |
| system_file_contexts | 11,769 | same paths, escaped like the donor |
| system_ext_fs_config / _file_contexts | 3,273 / 3,275 | removed apps pruned |
| product_fs_config / _file_contexts | 279 / 281 | unchanged content + glue |
| odm_fs_config / _file_contexts | 58 / 60 | pruned to the 49 kept files |

Merge transform: `my_product/… → system/my_product/…` (fs) and
`/my_product/… → /system/my_product/…` (contexts), same for stock/region/manifest; root `/`
lines dropped; duplicate trailing-slash dir keys removed. All 5,890 files under the merged
`my_*` dirs have **both** an fs_config and a file_contexts entry (verified independently:
0 missing). `labels` remain the donor's (`system_file`, `vendor_overlay_file`, …); the added
`/system/my_*` wrapper dirs are `u:object_r:system_file:s0`.

Glue staged (hashes match V2-04 exactly):

| Path | Bytes | sha256 |
|---|---:|---|
| `system/system/etc/selinux/mapping/30.0.cil` | 126,395 | `50dcffe2…f0cce2c2` |
| `system/system/etc/selinux/mapping/30.0.compat.cil` | 2,849 | `ba1b5033…8f8d566` |
| `system_ext/etc/selinux/mapping/30.0.cil` | 12,834 | `942fdc25…3c57b0` |
| `system_ext/etc/selinux/mapping/30.0.compat.cil` | 214 | `ba5fe3df…8bce8a2` |
| `product/etc/selinux/mapping/30.0.cil` | 1,448 | `87cd4032…94ba71ef` |
| `system_ext/apex/com.android.vndk.v30.apex` | 114,761,728 | `af0c5575…eb97b` |
| `system/system/etc/vintf/compatibility_matrix.device.xml` | 89,745 | `7b63d09c…029d5a81` |

Modes: `root:root 0644`. `system_ext/apex` now has 3 APEX (2 donor + v30). The VINTF device
matrix was **replaced** (donor md5 `f49b5a1a…` → fixed md5 `38b3923a…`).

`first_api_level`: the only text definition in the tree was
`my_manifest/build.prop:21 ro.product.first_api_level=36`; removed in place (91 → 90 lines,
inode/xattr preserved). No other `.prop` under the working tree defines it, so the new
vendor's `30` governs.

### Product 30.0.compat.cil

The task text asks for `30.0.cil` + `30.0.compat.cil` in all three cookies. No
`product/.../30.0.compat.cil` exists in the donor, V8, or backup tree (V2-04 §2.1), so only
`30.0.cil` was placed under `product/` — creating an empty/stub compat file would be worse.

### Mapping label note

The donor labels `system/system/etc/selinux/mapping/31.0.cil` as **`sepolicy_file`** and the
system_ext/product mapping files as `system_file`. The new `30.0` entries follow the local
siblings: `sepolicy_file` under system, `system_file` under system_ext/product. (V2-04 prose
said `system_file` for all; init can read both. Flagged for the V2-08 AVC pass.)

## 6. Vendor glue staged (vendor is not part of this tree)

The donor tree has no `vendor` (new MIUI Global vendor is assembled in V2-09), so the two
vendor-path edits required by V2-04 could not be applied in-place. They are staged
byte-exact under `/data/DNA/DNA_V2_MERGED/_glue_vendor/`:

| Staged file | Bytes | Change |
|---|---:|---|
| `vendor/etc/vintf/compatibility_matrix.xml` | 2,448 | V8 post-fix DCM (md5 `f18c0c85…`), removes `vendor-ndk 30` + schedulerservice |
| `vendor/etc/init/mi_ric.rc` | 791 | `start mi_ric_init` / `start mi_ric_run` commented (V8 fix) |
| `vendor/etc/init/hw/init.qcom.rc` | 35,925 | `service vendor.atfwd` + `disabled` (V8 fix) |

All three were extracted from the new vendor's own files
(`/data/DNA/v2_work/newvendor_tree.tar`, `vendor.img`) — no hand-invented content.
V2-09 must copy these three files over the new vendor tree before packing `vendor.img`.

## 7. Verification performed (step 6)

All on-device via `adb root`; no live partition was read-write, no reboot.

| Check | Command | Result |
|---|---|---|
| source = copy | `du -sb` on 8 trees | 16,961,005,560 B both sides |
| first_api gone | `find … -name '*.prop' -exec grep -Hn first_api_level` | no output |
| imports | `grep -n '^import' system/system/build.prop` | 4 lines, once each |
| merged dirs | `ls -ld system/my_*` | 4 dirs, 3/21/12/14 entries |
| top-level gone | `ls -d my_*` | No such file or directory ×4 |
| removed gone | `test -e` on OTA/Maps/Browser | absent |
| stale config refs | `grep -c` removed paths | 0 in all 4 config pairs |
| fs_config coverage | `config_sync.py` on a shadow of the tree | **MISSING in fs_config: 0** (all 4 partitions) |
| my_* coverage | independent script, 5,890 files | 0 missing fs, 0 missing context |
| glue hashes | `sha256sum` | match V2-04 `SHA256SUMS.txt` |
| VINTF md5 | `md5sum` | `38b3923a…` / `f18c0c85…` |
| apex | `ls system_ext/apex` | 3 entries incl. `com.android.vndk.v30.apex` |
| donor untouched | `du -sh` + top-level `ls` | 16G, all 15 dirs present |
| mounts | `mount \| grep mnt_v2_04` | empty |
| SELinux | `getenforce` | `Enforcing` |
| images/super | `find -maxdepth 2 -name '*.img' -o -name 'super*'` | none |

`config_sync.py` reports large “MISSING in contexts” counts by design: `file_contexts` is
pattern-based (directory regexes), so not every file has an exact line. fs_config, which is
exact-path, is 0 missing. The 1 “stale” fs entry per partition is the image-root line.

## 8. Deviations / blockers

1. **Vendor edits are staged, not applied** — the V2-05 tree is donor-only. `_glue_vendor/`
   holds the fixed vendor DCM + the two rc files; V2-09 must apply them. This is the only
   step-4/step-5 item not physically inside the tree.
2. **`powermonitor` / `esepowermanager` absent from this donor** — the trimmed ODM uses the
   donor's `powermodel` and `secure_element` instead; all ODM services are `disabled`.
3. **`Messages` replacement deferred** to V2-06 (fallback KEEP). GoogleDialer,
   GooglePackageInstaller and Browser sources were freed; replacements land in V2-06/07.
4. **ODM identity not cleaned** (`odm/build.prop` still says `CPH2745` / `OPLSM8850`).
   This is the V2-07 identity pass; it must be done before first boot (ODM is first in
   property order). Flagged, not silently changed.
5. **`_removed/` is 7.4 GiB on /data.** Kept deliberately (reversible, never delete ROM
   material without asking). Cleanup can be approved after V2-09 packs successfully.
6. Product `30.0.compat.cil` intentionally not created (no source file).
7. No kernel/EROFS/APEX-integrity check was possible here; those stay in V2-09/V2-10.

## 9. Artifacts

- Working tree: `/data/DNA/DNA_V2_MERGED/` (active 8.84 GB, + 7.4 GiB `_removed/`)
- Merged configs: `/data/DNA/DNA_V2_MERGED/config/` (8 files, hashes in §5 build log)
- Removal manifest: `_removed/MANIFEST.tsv`; repo copy
  `agents/results/V2-05/removed-manifest.tsv`
- Vendor glue: `/data/DNA/DNA_V2_MERGED/_glue_vendor/`
- State: `agents/results/V2-05/STATE.md`

**Next task: V2-06 (telephony bake). Do not pack images/super yet (V2-09).**
