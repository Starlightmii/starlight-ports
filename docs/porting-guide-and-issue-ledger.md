# How to Port a ROM — Starlight Ports consolidated guide + issue ledger

> Superset of everything learned porting ColorOS 17 → sweet/sweetin across V1–V10.
> The authoritative step-by-step recipe is `sweet-rom-porting/references/02-oplus-port-recipe.md`
> (+ 03/04/05/09). This file is the combined "how", "what's needed", and the full
> issue ledger from every port so future ports don't repeat them.

---

## Part A — How porting works (high level)

Port a ColorOS/OPPO (OPLUS) ROM to a Xiaomi device = **take the donor's userspace
(system/system_ext/product/my_*) and glue it onto the target's vendor + boot + kernel + dtbo**
using Android's Treble contracts. It is not a file copy.

### The pipeline
1. **Get donor** — unpack `payload.bin` (system, system_ext, product, my_product, my_stock,
   my_region, my_manifest, my_bigball/carrier/engineering/heytap). Do NOT use donor vendor/
   odm/boot/vbmeta/firmware.
2. **Pristine copy** — keep the original images; work on a copy.
3. **Treble glue** — the 7 system↔vendor contracts (see below).
4. **Make donor stop believing it's the donor phone** — identity props, feature XMLs,
   cutout overlay, density.
5. **Merge `my_*` into system** (SAR) OR keep as logical partitions (must match boot/fstab).
6. **Shrink** — debloat, trim my_stock, remove extra VNDK APEXes.
7. **Pack** — ext4 or EROFS, super with geometry copied from a booting reference.
8. **Test** — DSU first, then OrangeFox flash.
9. **Polish** — camera, Wi-Fi/BT/RIL, identity, cutout, debloat round 2.

### The 7 Treble contracts (the "what's needed")
| # | Contract | Where | If broken |
|---|----------|-------|----------|
| 1 | SELinux version map | `<vendor>/etc/selinux/plat_sepolicy_vers.txt` → mapping `<ver>.cil` in system/system_ext/product | fatal panic at init |
| 2 | VNDK APEX | `system_ext/apex/com.android.vndk.v<N>.apex` (N = vendor `ro.vndk.version`) | HALs die `CANNOT LINK` |
| 3 | VINTF | vendor `manifest.xml` target-level ↔ framework compatibility matrices | HAL registration fails |
| 4 | Launch API level | `ro.product.first_api_level` / `ro.board.first_api_level` | don't ship donor 34 over vendor 30 |
| 5 | HIDL service manager | `system/bin/hwservicemanager` | vendor HIDL HALs can't register |
| 6 | APEX set | system/system_ext apex (wifi, runtime, vndk) | apexd-bootstrap / Wi-Fi fail |
| 7 | Kernel features | BPF, cgroup, PSI, EROFS, binderfs, SELinux | silent HAL/service failures |

### The fixed "kit" that every port on sweet needs
- **SELinux mapping 30.0** (`30.0.cil` + `30.0.compat.cil`) in system, system_ext, product
- **VNDK v30 APEX** (`com.android.vndk.v30.apex`, ext4 payload) in system_ext/apex
- **Remove donor `ro.product.first_api_level=34`** (let vendor 30 govern)
- **Fix VINTF**: add `<sepolicy-version>30.0</sepolicy-version>`; drop vendor-ndk 30 / schedulerservice / unsatisfiable HAL reqs
- **Zygote**: `ro.zygote=zygote64_32` needs `init.zygote64_32.rc` (or force 64-bit)
- **Cutout**: `ro.oplus.display.screenhole.positon=507,7:573,90` (misspelled key!) + framework overlay `config_mainBuiltInDisplayCutout` + `status_bar_height_*` + `rounded_corner_radius` + density 440
- **Boot/fstab layout** must match how you merged my_* (SAR root `/` vs logical partitions)
- **EROFS**: sweet's 4.14 kernel lacks EROFS → use ext4, OR `mkfs.erofs -zlz4 -E legacy-compress` (not lz4hc, not `-C>4096`)
- **Identity**: ODM-first property order — set identity on vendor/ODM, not just system

---

## Part B — Issue ledger (every problem hit, across V1–V10)

Legend: Vx = version phase. Each row = symptom → root cause → fix. This is the condensed
version; details in `roms/coloros/logs/`.

### Boot / layout / first-stage
| Issue | Symptom | Root cause | Fix |
|-------|---------|-----------|-----|
| SAR/non-SAR mismatch | fastboot within ~5s | donor SAR image (`system/system/init`) + non-SAR boot | use reference boot/fstab |
| Missing SELinux mapping | panic/fastboot | no `30.0.cil` | stage mapping CIL |
| Missing VNDK 30 | HAL `CANNOT LINK` | no v30 APEX | add APEX |
| Wrong fstab EROFS opts | mount fails `EINVAL` | `ro,barrier=1,discard` | only `erofs ro` |
| liblp metadata shifted | first-stage abort | super geometry offset 0 vs 4096 | fix metadata head offset |
| `proc` pre-mount | `Device or resource busy` | double mount | remove pre-init mounts |
| linkerconfig APEX path | init fails | hardcoded `/apex/.../linkerconfig` | path to `/system/bin/linkerconfig` |
| `reboot_on_failure` loop | bootloop boringssl | 32-bit self-test missing linker | remove from apexd/boringssl rc |
| exec-label corruption | apexd-bootstrap failed | crude relabel → all system_file | proper binlabels |
| framework/services.jar mismatch | system_server crash loop | jar pair mismatched | copy matched pair |
| EROFS feature mismatch | first-stage hang | big_pcluster/compr_cfgs on 4.14 | `lz4` + `legacy-compress` |
| Oversized system | can't fit extent | rebuilt image too big | trim |
| Mi logo forever | system_server never starts | missing `init.zygote64_32.rc` | force zygote64 |

### Services / HAL / crash-loops
| Issue | Symptom | Root cause | Fix |
|-------|---------|-----------|-----|
| `mi_ric_run` SIGABRT loop | tombstone every 5s | `u:r:mi_ric:s0` undefined in policy | comment out `start` trigger |
| `vendor.atfwd` SIGSYS loop | search every 5s | seccomp policy lost `gettid`/`setpriority` | `disabled` service + remove start |
| Dolby DMS HAL | DolbyEffectService crash-loop | dms-hal never started | new rc `class late_start` + boot trigger |
| perf2 HAL lookup spam | log spam | manifest-declared, no binary | leave (cosmetic) |
| OPLUS HAL services | crash-loop/log spam | donor ODM services, no binaries | trim to keep-list, none critical |
| 17 missing-binary services | audit flags | donor leftovers; init refuses to start | leave |
| `atlasservice` CVE | security | binder from any UID → system() | label/fix |

### Treble / VINTF / SELinux / AVB
| Issue | Symptom | Root cause | Fix |
|-------|---------|-----------|-----|
| "Internal problem with your device" | dialog at boot | VINTF sepolicy-version + vendor-ndk mismatch | add sepolicy 30.0, remove vendor-ndk |
| first_api_level conflict | launch/keystore weirdness | donor 34 over vendor 30 | delete donor line |
| Enforcing UI crash | black screen / EGL abort | mislabeled /dev/ion + dolby data | `chcon ion_device` / `vendor_audio_data_file` + CIL |
| CIL compile fail | secilc error | compat.cil wrongly an input; pub_versioned.cil needed | corrected compile cmd; regen precompiled_sepolicy hashes |
| Empty AVB | vbmeta 4096 no descriptors | synthetic vbmeta | flags=3 vbmeta |
| AVB "corrupt" | bootloader screen | verity/verification on | disable verity; correct padding |

### Cutout / Display / Dynamic Island
| Issue | Symptom | Root cause | Fix |
|-------|---------|-----------|-----|
| Status-bar right cluster squeezed | green pill, no icons | donor X9U screenhole rect on 1080p | `screenhole.positon=507,40:573,123` (keep typo) |
| Cam ring opaque | black ring | `oplus_rc_cutout.png` opaque | transparent asset |
| Media island overflow | capsule > hole | `capsule_layout_max_height=30dp` vs 24dp | platform-signed SystemUI (blocked) |
| Island doesn't track screenhole | capsule stationary | property moves cutout, not art | expected |
| Cutout prop crash | NumberFormatException | non-integer value | integer `left,top:right,bottom` |
| Density wrong | wrong layout | 480 vs 440 | `ro.sf.lcd_density=440` + vendor `vendor.display.lcd_density=440` |
| Cutout not in framework-res | wrong hole | vendor RRO / overlay | patch display overlay path |

### Overlay / RRO traps
| Issue | Symptom | Root cause | Fix |
|-------|---------|-----------|-----|
| `STATE_NO_IDMAP` | overlay "ignored" | path-alias bookkeeping (benign) | verify resource value, not state |
| `idmap2 create` fails | all overlays | policy default public | always `--ignore-overlayable` |
| Manifest without `<uses-sdk>` | android:* attrs stripped | minSdk=1 | add `uses-sdk 34/34` |
| Missing fs_config canned entry | mkfs fatal | stray subtree / missing entry | config_sync + remove stray |
| Overlay not applied | feature missing | priority/RRO not built | static RRO with priority |

### CTS / Circle-to-Search
| Issue | Symptom | Root cause | Fix |
|-------|---------|-----------|-----|
| Circle-to-Search won't fire | long-press nothing | area=domestic + voice_interaction_service empty + SystemUI stub | exp area + set VIS + (SystemUI trigger blocked) |
| GSA "not available" | helper shows | `config_defaultContextualSearchPackageName` empty | framework RRO |
| launcher isExp=false | blocked | CN_VERSION empty params | `args="boolean:false"` |

### Identity / Apps / Debloat
| Issue | Symptom | Root cause | Fix |
|-------|---------|-----------|-----|
| Stale fingerprint/SoC | About shows qti/SM8850 | donor props | fix to Starlight/SM7150 |
| ODM-first leak | runtime OP6113L1 | ODM props win | set identity on ODM/vendor |
| OPPO camera crash | NoClassDefFoundError | missing CameraAdapterUtils | remove OplusCamera; use GCam |
| Sogou IME | unwanted IME | donor + forceota line | remove APK + line |
| System updates row | Settings shows OTA | 4 donor OTA packages | remove + Settings RRO |
| Gestures row | unwanted | OplusGestureUI | remove + RRO |
| Account login fails | com.oplus.account missing | skipped in debloat | restore APK (needs donor) |
| Account brand whitelist | "cannot work on device" | brand hash check | Google sign-in (no live fix) |
| CN→global provider conflict | install fails | CN owns authority/permission | baked build swap |

### Integrity / Attestation
| Issue | Symptom | Root cause | Fix |
|-------|---------|-----------|-----|
| BASIC black | all verdicts red | checker from Uptodown / GMS state | Play-installed checker + clear vending |
| NO_INTEGRITY | verdict withheld | PIF props lost after reboot | reapply PIF + gms_certified_props |
| STRONG unreachable | BASIC ceiling | no strongbox, no valid keybox, unlocked | BASIC is realistic cap |
| Keybox revoked | DEVICE/STRONG fail | all keyboxes share public/revoked leaf | only valid private keybox helps |
| Keybox EACCES | unreadable | wrong SELinux label on cos_attest.xml | restore system_file label + policy |
| OMK/Duck bootloop | bootloop | module conflicts | disable modules via recovery |
| STRONG via OTA only | V10 can't reach | baked at-boot stack (rc + policy + KeyMint) | needs rebuild/flash, not live |

### Packaging / recovery / OTA
| Issue | Symptom | Root cause | Fix |
|-------|---------|-----------|-----|
| Installer ERROR 1 | abort | missing metadata/otacert | mirror reference META-INF |
| BusyBox applet 127 | hash fail | argv[0] basename | rename + symlinks |
| Live super self-reboot | adb died | dd super while mounted | flash from recovery |
| `dd` size change | liblp corrupt | `cp` changes extents | `dd conv=notrunc` same size |
| DSU /data full | no space | 40% free needed | free space |

### Cross-cutting lessons
- **One change at a time** — never stack untested fixes.
- **The vendor's own file wins** over tutorial values (plat_sepolicy_vers, vndk.version).
- **Verify by evidence, not state** (overlay idmap, perf2 lookup).
- **ro.* props are frozen at boot** — build-side only.
- **Hardlink discipline** — edit via `cat > target`; preserve labels; config_sync before packing.
- **EROFS** — use ext4 unless kernel supports it; `lz4` + `legacy-compress` for old kernels.
- **Data wipe** — never silently; encryption/format must be owner-approved.
- **Camera** — OPLUS camera needs donor vendor HALs; on sweet use GCam/Starlight camera; 64MP GW3 needs tint fix module.

---

## Part C — The reusable toolkit (`sweet-rom-porting/scripts/`)
- `audit_tree.py` — port sanity (0 FAIL before proceeding)
- `fs_probe.py`, `bootimg_info.py`, `lp_from_lpdump.py` — image/partition/boot introspection
- `compare_trees.py`, `facts_bundle.py`, `facts_matrix.py` — diff / compare everything
- `size_budget.py`, `debloat_plan.py` — budget & owner-gated debloat
- `feature_inventory.py`, `xml_feature_toggle.py`, `apply_prop_plan.py` — the "ask owner first" gate
- `config_sync.py`, `needed_check.py`, `apex_info.py`, `find_donor_strings.py`
- `baseline_capture.sh`, `backup_partitions.sh` — working-ROM baselines & backups

## Part D — Live-ROM reference collection (the "working port" evidence)

[`roms/coloros/coloros17-sweet-17.0.0.181-live/`](../roms/coloros/coloros17-sweet-17.0.0.181-live/)
is a **5.4 GB reference build** pulled from the running device (`CPH2573_17.0.0.181(EX01)`,
OnePlus 12-family ColorOS 17 on the Xiaomi sweet vendor). Use it as "what a working port
ships":

- **Vendor/boot chain** — `vendor-boot/` (boot.img, dtbo, vbmeta, firmware-boot, vendor
  config/selinux/vintf/init/seccomp/drivers/camera/audio/lib64-hw/lib-hw/hal-bin)
- **Framework** — `framework/` (matched framework/services.jar + framework-res.apk), `framework/more/`, `system_ext-framework/`
- **Apps** — `apps/oplus/` (57) + `apps/google/` (33) system APKs + package lists
- **Configs** — `system/`, `system_ext/`, `product/`, `my_product/`, `my_stock/`, `odm/`,
  `permissions/`, `vintf/`, `selinux/`, `config/`
- **Kernel** — `kernel/` (config/cmdline/DT ids), `inventory/` (full lib/bin/app lists)
- **Specialized** — `integrity/` (keybox, cos-keybox.jar), `ota/`, `cutout-dynisland/`,
  `perf-optimization/`, `donor-abi/`, `live-fix-reference/`
- **Fix-ref audit** — which failure-report fixes map to live files: `logs/2026-11-30-fix-reference-collect.md`
