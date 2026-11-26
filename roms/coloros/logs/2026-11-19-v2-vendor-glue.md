# V2-04 — New vendor glue audit

Date: 2026-11-19 (audit re-run 2026-11-20) · Agent: ds-flash · Task: `goal-v2.md` §16 V2-04
Status: **done — glue staged, audit 0 FAIL, edit plan recorded. No image was edited, packed or flashed. V2-05 not started.**

Scope: read-only verification of the new MIUI Global V14.0.9.0 vendor and the Treble glue the
ColorOS 17 system must supply. Device access was read-only (`mount -o loop,ro`; transient
`setenforce 0` only around loop mounts, immediately restored to Enforcing). No fastboot, no
wipe, no live-partition write, no reboot.

---

## 1. Verified new-vendor facts

Re-mounted `/data/DNA/v2_work/fw/vendor.img` (1,496,313,856 B, ext4, sha256
`5d3e175c4f1af55f283f5cc53beac0741549b6759d17bcf8ec7162d65c2950df`) read-only and re-read the
facts directly from the image. All values below are from the mount, not from the old report.

| Fact | Value | Source in image |
|---|---|---|
| `ro.vndk.version` | **30** | `/vendor/default.prop` (not in build.prop) |
| `plat_sepolicy_vers.txt` | **30.0** (single line, no trailing junk) | `/vendor/etc/selinux/plat_sepolicy_vers.txt` |
| VINTF manifest | `<manifest version="2.0" type="device" target-level="5">`, `<kernel target-level="5"/>` | `/vendor/etc/vintf/manifest.xml` (25,254 B, md5 `5f32f30c…3ede`) |
| VINTF device matrix | `type="device"`, `<vendor-ndk><version>30</version>`, `<system-sdk>30</system-sdk>`, 10 HAL entries | `/vendor/etc/vintf/compatibility_matrix.xml` (2,785 B, md5 `f580558d2f362c7c29f8ea24e7e61d87`) |
| `ro.apex.updatable` | **true**, and **no `/vendor/apex` directory** | `/vendor/build.prop`; `ls /vendor/apex` -> No such file or directory |
| `ro.product.first_api_level` | **30** | `/vendor/build.prop:3` |
| `ro.vendor.build.version.sdk` | 30 (Android 13 vendor) | `/vendor/build.prop` |
| `ro.vendor.build.fingerprint` | `Redmi/sweet_global/sweet:13/RKQ1.210614.002/V14.0.9.0.TKFMIXM:user/release-keys` | `/vendor/build.prop` |
| vendor sepolicy | `<sepolicy><version>30.0</version></sepolicy>` in the device manifest | `/vendor/etc/vintf/manifest.xml` tail |

Matches V2-02 (`2026-11-19-v2-extract-compare.md`) exactly. No correction needed.

Donor (ColorOS 17) mapping dirs confirmed **without** 30.0:

```
system/system/etc/selinux/mapping: 202404 202504 202604 31.0 32.0 33.0 34.0 (+.compat where present)
system_ext/etc/selinux/mapping:   202404 202504 202604 31.0 32.0 33.0 34.0 (+.compat where present)
product/etc/selinux/mapping:      202404 202504 202604 31.0 32.0 33.0 34.0 (no .compat in donor)
```

So the 30.0 mapping must be supplied by the port (goal §16 exit check).

---

## 2. Glue inventory — staged and hashed

Staged under `/tmp/opencode/v2-04/glue/` (host). Every file was cross-checked against the **V8
EROFS images mounted read-only** (`v8_system.img`, `v8_system_ext.img`, `v8_product.img`,
`v8_vendor.img` in `/data/DNA/v2_work/`), plus the backup DNA tree as a second witness.

### 2.1 SELinux mapping — 5 files

Authoritative source: **V8 images** (mounted, sha256 below). The backup
`StarlightPorts-backup/DNA_DNA_WORKING_COS_17_SEP` copies are byte-identical; that tree was used
only as a hash witness, never as a system source.

| Apply path (partition-relative) | Bytes | sha256 | V8 source |
|---|---:|---|---|
| `system/system/etc/selinux/mapping/30.0.cil` | 126,395 | `50dcffe218ab56ed6a4701a10d00d242bba373b35b263af68b7a2668f0cce2c2` | `v8_system.img:/system/etc/selinux/mapping/30.0.cil` |
| `system/system/etc/selinux/mapping/30.0.compat.cil` | 2,849 | `ba1b503300c418ddff935d31dfe4591aa70f99edad07046278dfadfc90f8d566` | `v8_system.img:/system/etc/selinux/mapping/30.0.compat.cil` |
| `system_ext/etc/selinux/mapping/30.0.cil` | 12,834 | `942fdc251849354d2b238c64c2e1a894220de5a650fa621c39d451641a3c57b0` | `v8_system_ext.img:/etc/selinux/mapping/30.0.cil` |
| `system_ext/etc/selinux/mapping/30.0.compat.cil` | 214 | `ba5fe3df2d90d47c3a8c38e8284e2b0c0df3ef74a0b7f677fe6b809589bce8a2` | `v8_system_ext.img:/etc/selinux/mapping/30.0.compat.cil` |
| `product/etc/selinux/mapping/30.0.cil` | 1,448 | `87cd4032fef3f609a017047e3b435d7ea11c61e38637a15a7f814df494ba71ef` | `v8_product.img:/etc/selinux/mapping/30.0.cil` |

Notes:
- These are genuine CIL (`(type …)` / `(typeattribute …)`), not stubs. `30.0.cil` under system
  is the full AOSP mapping (126 KB); the system_ext one is the OPLUS additions (12.8 KB); the
  product one is the product additions (1.4 KB). They are **different files by design**.
- No `product/.../30.0.compat.cil` exists in the donor, V8 or backup tree. Do not create one.
- The live Lunaris AOSP system also ships a 30.0 mapping (126,277 B, sha256 `a6c77f83…85f9`) but
  it is a **different AOSP build**; it must not be used for a ColorOS 17 system.
- Ownership/mode/SELinux plan: `root:root 0644`, context inherited from the mapping directory
  (`u:object_r:system_file:s0`). Add to `system_fs_config.merged` / partition fs_config as
  `system/etc/selinux/mapping/30.0.cil 0 0 0644` (and the four siblings).

### 2.2 VNDK 30 APEX — 1 file

| Apply path | Bytes | sha256 |
|---|---:|---|
| `system_ext/apex/com.android.vndk.v30.apex` | 114,761,728 (109.45 MiB) | `af0c5575e50d067e46bf40a732dc27abbed87c57728d761d08e0c8e9bc6eb97b` |

Sources proven identical (sha256):
- host `/home/starlight/t030/vndk/com.android.vndk.v30.apex`
- `StarlightPorts-backup/DNA_DNA_WORKING_COS_17_SEP/system_ext/apex/com.android.vndk.v30.apex`
- **`v8_system_ext.img:/apex/com.android.vndk.v30.apex`**
- staged copy `/tmp/opencode/v2-04/glue/apex/com.android.vndk.v30.apex`

Verification performed:
- `unzip -t` -> `No errors detected in compressed data`.
- `apex_info.py` -> `name=com.android.vndk.v30 ver=1 payload=ext4 mode=0o644`.
- `apex_payload.img` = 114,651,136 B, CRC-32 `0x288ef4e2` matches the ZIP central directory.
- `file`/`blkid` -> ext4, UUID `7d1522e1-9dfa-5edb-a43e-98e3a4d20250`.
- `e2fsck -fn` -> clean, `596/608 files`, `27762/27769 blocks`.
- payload contains **242 `lib64/*.so` + 239 `lib/*.so`** and `apex_manifest.pb` naming
  `com.android.vndk.v30`; `etc/` present. It is the complete frozen VNDK, not a partial copy.

Apply plan: place at **`system_ext/apex/`** (the V8 location, and what `audit_tree.py` expects for
a vendor `ro.vndk.version=30`), `root:root 0644`, `u:object_r:system_file:s0`, fs_config line
`system_ext/apex/com.android.vndk.v30.apex 0 0 0644`. Because the vendor declares
`ro.apex.updatable=true` and ships no `/vendor/apex`, this system_ext copy is the one apexd will
activate.

### 2.3 VINTF glue — 2 reference files (apply in V2-05, see §6)

| Apply path | Bytes | sha256 | md5 (matches V4/V8 report) |
|---|---:|---|---|
| `system/system/etc/vintf/compatibility_matrix.device.xml` | 89,745 | `7b63d09ca5be111f0fb4a72ff36cbcfe34ae34890338d97352040e2d029d5a81` | `38b3923aeea99c64cabb1547374a1b14` |
| `vendor/etc/vintf/compatibility_matrix.xml` | 2,448 | `b22e37e3570b3afa2c236c5d9d395664e23d92fb7ff660e6b28865eaab9e635a` | `f18c0c8520f96cf3388f83e334f71fe7` |

Both are the **post-fix V8 files** (md5s match `2026-11-03-vintf-alignment-fix-v4.md` and
`2026-11-04-v4-final-verification.md` exactly). New vendor's raw matrix md5 is
`f580558d2f362c7c29f8ea24e7e61d87` (2,785 B), exactly the V4 *pre-edit* file, so the V4 fix
applies unchanged.

Staged at `/tmp/opencode/v2-04/glue/vintf/compatibility_matrix.device.xml` and
`.../vendor_compatibility_matrix.xml` (note the `vendor_` prefix is a staging name only; apply it
as `vendor/etc/vintf/compatibility_matrix.xml`).

---

## 3. `audit_tree.py` — 0 FAIL

Tool: `sweet-rom-porting/scripts/audit_tree.py`. The only available inputs are images on the
phone (EROFS) plus extracted subsets; the phone has no python3, so a representative tree was
assembled on the host:

```
/tmp/opencode/v2-04/audit/tree/
  system/       donor system subset: build.prop, bin/init, bin/hwservicemanager, etc/selinux,
                etc/vintf, etc/init, and the full donor system apex dir (36 APEX)
  system_ext/   donor SELinux/VINTF/init + bin/hwservicemanager + 3 donor APEX
  product/      donor product SELinux/VINTF/init + gmssystem APEX
  vendor/       new MIUI V14.0.9.0 vendor tree (build/default prop + bin + etc)
  odm/          donor ODM subset: build.prop + the 22 vendor.oplus init rc files + matching
                VINTF fragments (used only to measure the OPLUS-service risk)
```

Command and result (re-run 2026-11-20):

```
python3 sweet-rom-porting/scripts/audit_tree.py \
  --system /tmp/opencode/v2-04/audit/tree/system \
  --system-ext /tmp/opencode/v2-04/audit/tree/system_ext \
  --product /tmp/opencode/v2-04/audit/tree/product \
  --vendor /tmp/opencode/v2-04/audit/tree/vendor \
  --odm /tmp/opencode/v2-04/audit/tree/odm
-> exit 0
SUMMARY  FAIL=0  WARN=9  INFO=51  PASS=6
[PASS] sepolicy-mapping: found system/system/etc/selinux/mapping/30.0.cil
[PASS] sepolicy-mapping: found system_ext/etc/selinux/mapping/30.0.cil
[PASS] sepolicy-mapping: found product/etc/selinux/mapping/30.0.cil
[PASS] vndk-apex: com.android.vndk.v30 present for vendor (ro.vndk.version=30)
[PASS] hidl: hwservicemanager present for the vendor's 71 HIDL HALs
[PASS] size: estimated ext4 total fits the dynamic group (headroom 7.77 GiB)
```

Pre-glue baseline was `FAIL=5`: the three 30.0 mapping files, the v30 APEX, and
`system_ext/bin/hwservicemanager` (the stub lacked the donor binary; it is present in the real
donor tree, sha256 `e3d6f41dd464ddf2a03d1ce5ed0b4febdb533f9c0c91116b4738e4cb66054b91`).

### WARN disposition (9)

| WARN | Why it is not a blocker | Action |
|---|---|---|
| layout: boot/ramdisk fstab must mount system at `/` | The audit tree has no boot.img. The final boot/ramdisk comes from Reforge/MIUI and was SAR in V8. | Verify the ramdisk fstab in V2-09 host pre-flight. |
| 6 × APEX payload is EROFS | Kernel must support EROFS at `apexd-bootstrap`. Reforge KSU-OEM does (V8 shipped EROFS) | Re-check the kernel config in V2-09. |
| vendor target-level 5 has no level-5 framework matrix | V8 shipped the **same** matrix set (7, 8, 202404, 202504, 202604, no 5) with the same vendor target-level 5 and booted. The donor additionally has `compatibility_matrix.6.android17.xml`, which V8 did not. | No edit. See §6: the real VINTF blocker is the `.device.xml` sepolicy list, handled by the V8 fix. Never suppress with props. |
| 14 non-critical services point at binaries missing from the subset tree | The subset omits most product/odm/my_stock binaries; none are critical. | Resolved automatically when the full merged trees are audited in V2-05/V2-10. |

### Manual seven-contract checklist (`references/03-treble-glue.md` §1)

| # | Contract | Verdict | Evidence |
|---|---|---|---|
| 1 | SELinux version map 30.0 | **PASS** | All three mapping files staged, hashes = V8, audit PASS ×3. |
| 2 | VNDK 30 APEX | **PASS** | Staged APEX = V8, ext4 payload CRC OK, 242 lib64 sonames, audit PASS. |
| 3 | VINTF | **PASS after staged fix** | Raw donor `.device.xml` lists sepolicy 31.0–202604 and omits **30.0** → `Build.isBuildConsistent()` fails (V3 evidence). V8 post-fix file staged; vendor matrix needs its `<vendor-ndk>30</vendor-ndk>` removed (V4 evidence). Exact plan §6. |
| 4 | Launch API level | **PASS after one-line edit** | Donor `my_manifest/build.prop:21 ro.product.first_api_level=36`; new vendor =30. Remove the donor line (§5). |
| 5 | HIDL servicemanager | **PASS** | Donor `system_ext/bin/hwservicemanager` (120,400 B) is shipped and audit PASS for the vendor's 71 HIDL HALs. |
| 6 | APEX set | **PASS with WARN** | 39 donor APEX + v30 glue; 30 `.capex` need `/data` (present, not wiped); 6 EROFS payloads need kernel EROFS (kernel gate). |
| 7 | Kernel features (BPF, cgroup, PSI, EROFS) | **UNKNOWN (out of scope)** | Host-side kernel config is not in this task; the selected Reforge KSU-OEM kernel booted V8 with the same vendor/userland. Verify in V2-09 with `bootimg_info.py` + `/proc/config.gz` on first boot. |

Result: **0 FAIL**, one UNKNOWN (kernel, deliberately deferred), three WARNs explained.

---

## 4. What the glue changes vs the raw donor

| Item | Raw donor / raw new vendor | With V2-04 glue |
|---|---|---|
| 30.0 mapping | absent | present in system, system_ext, product |
| VNDK 30 | absent | `system_ext/apex/com.android.vndk.v30.apex` |
| System FCM sepolicy | `31.0 … 202604` (no 30.0) | V8 post-fix `.device.xml` includes `30.0` |
| Vendor DCM | requires `vendor-ndk 30` + schedulerservice | V8 post-fix removes both (VNDK 30 is an APEX, framework manifest declares 31–34 only) |
| `first_api_level` | donor `my_manifest` = 36 | line removed; vendor 30 governs |

---

## 5. Exact `first_api_level` edit (no image edit done yet)

Single donor definition found in the trees that will ship:

```
/data/DNA/DNA_coloros_17_one_plus_15/my_manifest/build.prop:21:ro.product.first_api_level=36
```

Edit plan for V2-05 (when `my_manifest` is merged as `/my_manifest/build.prop` in system):
- **Delete** that line (preferred), or replace with `ro.product.first_api_level=30`.
- Do not add `first_api_level` anywhere else. The new vendor `/vendor/build.prop:3` already sets
  `30`, and `ro.*` is set-once, so the late `my_manifest` definition would otherwise win.
- V8 evidence: `v8_system.img:/system/build.prop` has **no** `first_api_level`; the effective V8
  value was the vendor's 30, and V8 reported `ro.product.first_api_level=30`.
- Donor `vendor/build.prop` also carries `36` and `ro.board.first_api_level=202504`, but the donor
  vendor is **not** used; no action. New vendor has no `ro.board.first_api_level` /
  `ro.vendor.api_level`.
- Verify after build: `getprop ro.product.first_api_level` -> `30`.

---

## 6. VINTF edit plan (recorded only — not applied)

Goal §15 rule 3: fix VINTF from evidence, never suppress with props. The V3/V4 work already
established the two real boot-blockers. V8 contains the exact post-fix files (md5 match), so V2-05
should copy them rather than re-edit by hand.

1. **System FCM (boot-blocking)** — replace
   `system/system/etc/vintf/compatibility_matrix.device.xml` with the staged V8 file.
   - Adds `<sepolicy-version>30.0</sepolicy-version>` after `kernel-sepolicy-version`.
   - Removes unsatisfiable HAL blocks: `vendor.oplus.hardware.cwb` (hidl 1.0 + aidl 1-2),
     `vendor.qti.gnss` `ILocAidlGnss` (aidl 1-10), `vendor.qti.hardware.perf2` `IPerf`,
     `vendor.oplus.hardware.vendorclear`, and the donor's `subsys_radio` 1-2 form (replaced by a
     version-less entry). 364 → 359 HAL blocks; also drops a few donor-only instance names
     (`vircommslot3`, `oplus_app_slot3`, `OplusAppRadio2`, `oplusimsradio2`, …).
   - Do **not** hand-apply only the four blocks named in the V4 report — the full-file copy is the
     validated V8 artefact.
2. **Vendor DCM** — replace `vendor/etc/vintf/compatibility_matrix.xml` with the staged V8 file:
   remove `<vendor-ndk><version>30</version></vendor-ndk>` and the
   `android.frameworks.schedulerservice` HAL; keep `<system-sdk><version>30</version>`.
   Raw new-vendor md5 `f580558d…` == the V4 pre-edit file, so the fix is exactly applicable.
3. **Keep the new vendor device manifest** `vendor/etc/vintf/manifest.xml` (71 HALs,
   `target-level="5"`, `<sepolicy>30.0</sepolicy>`). V8 shipped a 65-entry copy with NFC /
   secure_element / nxp-NFC / esepowermanager / qti-perf-2.2 removed, but the **new MIUI vendor
   ships those binaries** (`/vendor/bin/hw/vendor.nxp.hardware.nfc@2.0-service`,
   `vendor.qti.esepowermanager@1.1-service`, `vendor.qti.hardware.perf@2.2-service`). Removing
   valid declarations would violate the "do not fix VINTF by deleting entries" rule. Divergence
   from V8 noted; revisit only with boot-log evidence.
4. **Keep donor FCMs** `compatibility_matrix.{6.android17,7,8,202404,202504,202604}.xml` untouched.
   No `compatibility_matrix.5.xml` exists in the donor or V8; the level-5 WARN is inherited from
   the known-booting V8 and is accepted. Do not ship a hand-written level-5 matrix, and do not
   add props to hide the check.
5. On first boot, if the dialog appears, capture the exact `E Build:` /
   `Vendor interface is incompatible` / `VintfObject` lines before touching anything.

Steps 1–2 are the only VINTF image edits planned; both files are staged with hashes in §2.3.

---

## 7. Donor init services that cannot work on sweet's vendor

### 7.1 OPLUS HAL services (donor ODM)

The donor ODM has **22** `vendor.oplus.*` / `oplus.hardware.*` services across 113 ODM init
files. **None is marked `critical`**, so none can abort init; the risk is crash-loop/log spam if
their binaries or their SoC-specific libs are absent. Five are already `disabled` by the donor.

```
service                                       exe (all /odm/bin/hw/…)                                  critical disabled class
vendor.oplus.vibrator                         vendor.oplus.hardware.vibrator-service                    no      no   late_start
oplus_wifi_aidl_service                       vendor.oplus.hardware.wifi-aidl-service                   no      no   hal
vendor.urcc-hal-aidl                          vendor.oplus.hardware.urcc-service                        no      no   hal
riskdetect                                    vendor.oplus.hardware.riskdetect-V1-service               no      no   late_start
powermodel-hal-aidl                           vendor.oplus.hardware.powermodel-service                  no      YES  hal
hal_olck_ca_oplus                             vendor.oplus.hardware.olck_ca-service                     no      no   hal
oplus.hardware.olc-2-0                        vendor.oplus.hardware.olc2-V3-service                     no      no   hal
oplusnfc_aidl_hal_service                     vendor.oplus.hardware.nfc_aidl-service                    no      no   hal
nfcExtnsService                               vendor.oplus.hardware.nfcExtns-service                    no      YES  (none)
opluslocation_aidl_hal_service                vendor.oplus.hardware.location_aidl-service               no      YES  hal
gameopt_hal_service-1-0                       vendor.oplus.hardware.gameopt-service                     no      YES  hal
gameinference                                 vendor.oplus.hardware.gameinference-service               no      YES  hal
fido2ca                                       vendor.oplus.hardware.fido.fido2ca@1.0-service            no      no   late_start
displaypanelfeature-service                   vendor.oplus.hardware.displaypanelfeature-service         no      no   hal
fidoca                                        vendor.oplus.hardware.fido.fidoca@1.0-service             no      no   late_start
hal_cryptoeng_oplus                           vendor.oplus.hardware.cryptoeng@1.0-service               no      no   hal
oplus_charger_hal_service                     vendor.oplus.hardware.charger-V12-service                 no      no   hal
oplus.hal.cammidasservice-1-0                 vendor.oplus.hardware.cammidasservice-V1-service          no      no   hal
fpay_hal                                      vendor.oplus.hardware.biometrics.fingerprintpay@1.0-svc   no      no   late_start
fps_hal                                       vendor.oplus.hardware.biometrics.fingerprint@2.1-svc_uff  no      no   late_start
face_hal                                      vendor.oplus.hardware.biometrics.face@1.0-service_uff     no      no   late_start
oplus.esim-1-0                                vendor.oplus.hardware.esim@1.0-service                    no      no   core
```

New firmware has no `/vendor/bin/hw/vendor.oplus.*` and its `odm.new.dat.br` is only 384 KB, so
none of these binaries exist outside the donor ODM.

**V8 evidence / trim target:** V8's ODM is 26 MB with only **8 init files: 6 OPLUS services**
(`cryptoeng`, `performance`, `powermonitor`, `charger-V3`, `olc2`, `stability.oplus_project`)
**+ 2 QTI services** (`esepowermanager@1.1`, `secure_element@1.2`), 8 matching binaries and
6 `/odm/etc/vintf` fragments. The other ~16 donor OPLUS services were dropped. Recommendation
for V2-05: follow the V8 ODM keep-list and drop the rest; if any kept block is left enabled, it
is non-critical and cannot abort boot.

### 7.2 `mi_ric_run` and `vendor.atfwd` (new-vendor services — crash-loop risks)

Both binaries exist in the new vendor (`/vendor/bin/MI_RIC`, `/vendor/bin/ATFWD-daemon`) and in
V8's vendor, but both crash-loop on this port. V8's exact fixes are the reference:

1. **`vendor/etc/init/mi_ric.rc`** — V8 commented out the boot trigger:
   ```
   on property:sys.boot_completed=1
       #start mi_ric_init
       #start mi_ric_run
   ```
   Reason recorded in V8: `u:r:mi_ric:s0` is absent from the loaded plat-only policy (vendor/ODM
   precompiled policy is rejected on this port), so `setexeccon()` fails and init SIGABRTs the
   service every ~5 s. Services stay `disabled`; `MI_RIC` binary untouched.
2. **`vendor/etc/init/hw/init.qcom.rc`** — add `disabled` to `service vendor.atfwd`:
   ```
   service vendor.atfwd /vendor/bin/ATFWD-daemon
       class late_start
       user system
       group system radio
       # V6: disabled. ATFWD-daemon SIGSYS's on gettid ...
       disabled
   ```
   Confirmed still required: the **new vendor's** `atfwd@2.0.policy` is the same trimmed file as
   V8's (md5 `b40cf4008ed1ce4c71d460b01cee01e3`) and contains **no `gettid` / `setpriority`**; the
   daemon calls `gettid()` at startup and dies with SIGSYS. It is not `critical` and has no
   explicit start trigger, so `disabled` is sufficient (binary/APK kept for a later re-enable).

Neither service is `critical`. Both fixes are vendor-image edits for V2-05; no edit was made in
this task.

---

## 8. Blockers and risks

- **No blocker for V2-04.** Glue is complete and verified; audit is 0 FAIL.
- **Must apply §6 VINTF fix in V2-05.** The raw donor system FCM will fail
  `Build.isBuildConsistent()` (V3 evidence). This is not visible to `audit_tree.py`.
- **Kernel contract 7 is UNKNOWN** until V2-09 (EROFS at `apexd-bootstrap`, BPF/cgroup/PSI).
- **OPLUS ODM trim is a V2-05 decision**, not a V2-04 blocker. None of the 22 services is critical.
- `mi_ric` / `atfwd` crash-loop fixes are confirmed against the new vendor's own files, not only
  inherited from V8.
- The phone was left as found: `getenforce` = `Enforcing`, `mount | grep mnt_v2_04` empty, no
  live partition written, no reboot.

---

## 9. Artifacts

- Staged glue (host, `/tmp/opencode/v2-04/glue/`):
  `mapping/…/30.0.cil` ×3 partitions + 2 `.compat.cil`, `apex/com.android.vndk.v30.apex`,
  `vintf/compatibility_matrix.device.xml`, `vintf/vendor_compatibility_matrix.xml`;
  `glue/SHA256SUMS.txt`.
- Audit: `/tmp/opencode/v2-04/audit/audit_glued_rerun.txt` (and `audit_glued_full.txt`),
  `audit_baseline.txt`, representative tree under `audit/tree/`.
- V8 evidence: `/tmp/opencode/v2-04/v8_fcm/`, `v8_vintf/`, `newvendor_manifest.xml`,
  `/tmp/opencode/v2-04/newvendor_bin_list.txt`.
- Phone (read-only work area): `/data/DNA/v2_work/v8_map_30/`, `v8_fcm/`, `v8_vintf/`,
  `mnt_v2_04/` (empty mount points), `v8_odm.img` (26 MB, pushed from the V2-02 host part).
- State: `agents/results/V2-04/STATE.md`.

**Next task: V2-05 — build trimmed trees + merge `my_*` (Pi). Do not start it from this result
file; this report is the V2-04 handoff.**
