# Donor Verification Report — OnePlus 12 Global (CPH2573) + v181 → v198 Update

> Verified 2026-11-30 from the live device (`CPH2573_17.0.0.198(EX01)`) and
> cross-checked against public device databases (GSMArena, DeviceAtlas, DevCheck,
> PhoneDB, XDA, OnePlus community).

---

## 1. The donor is the OnePlus 12 (India variant)

The system identity reported by the live ROM maps unambiguously to **OnePlus 12**:

| Live ro / label | Value | Matches |
|-----------------|-------|---------|
| `ro.product.model` | `CPH2573` | OnePlus 12 **IN/India** variant [DeviceAtlas, DevCheck, PhoneDB, XDA] |
| `ro.product.device` | `OP595DL1` | OnePlus 12 device codename [DevCheck] |
| `ro.product.brand` | `OnePlus` | OnePlus |
| `ro.oplus.product.series` | `flagship_series` | flagship (OnePlus 12 family) |
| `persist.sys.oplus.region` | `IN` | India |
| `ro.system_ext.build.fingerprint` | `oplus/ossi/ossi:17/...` | OPLUS/ColorOS 17 (Android 17) |
| `ro.build.fingerprint` | `OnePlus/CPH2573IN/OP595DL1:17/...` | OnePlus 12, Android 17 |

**OnePlus 12 variant matrix (public sources):**
| Model | Region | OS |
|-------|--------|-----|
| `PJD110` | China | ColorOS (16) |
| `CPH2573` | **India (IN)** | **OxygenOS/ColorOS 17** (this build) |
| `CPH2581` | Global (GLO/EU) | OxygenOS |
| `CPH2583` | US/NA | OxygenOS |

So the donor is the **OnePlus 12, India variant (CPH2573)**, shipped as **ColorOS 17 / Android 17** (compileSdk 37).

**Donor SoC:** Snapdragon 8 Gen 3 (`SM8650`). But note the **live ROM runs on sweet's SM7150 vendor** — the port swapped the 64-bit ColorOS 17 userspace onto the Xiaomi sweet vendor (see `donor-abi/`).

---

## 2. The version (v198)

- **Display build:** `CPH2573_17.0.0.198(EX01)`
- **OTA:** `CPH2573_11.H.105_4050_202611291841`
- **Android:** 17 / API 37
- **Security patch:** 2026-11-01
- **Mainline:** 2026-07-01S+
- **SELinux policy version:** `202604`
- **VINTF target-level:** 7
- **VNDK APEX:** v34

---

## 3. v181 → v198 diff (the OTA update)

Both are **the same donor** (OnePlus 12 IN CPH2573) — v198 is an incremental OTA, not a new donor.

### Changed (real OTA delta)
| Item | v181 | v198 |
|------|------|------|
| `services.jar` (system_server) | md5 `86ff97e5…` | md5 `c38865f6…` **DIFF** |
| `oplus-services.jar` (OPLUS services) | md5 `b9d98f05…` | md5 `48788f6d…` **DIFF** |
| OTA | `11.H.88_3880_...` | `11.H.105_4050_...` |

Both changed jars have **identical string sets** (services.jar: 457,853 strings each, 0 unique; oplus-services.jar: only 7 new + 4 removed strings, no donor-marker changes) → same code lineage, recompiled.

### Prop-level changes
- LMK/PSI tuning: thrashing_limit 50→60, critical 100→150, psi_complete 150→250, psi_partial 50→70, + new `ro.lmk.filecache_min_kb=153600`
- New: `persist.oplus.display.screen.widthgroup=1080,1080` + `heightgroup=2400,2400`
- `ro.oplus.colorx.newvkfw_support`: 1 → 0
- `ro.oplus.storage.super_size`: 8416141312 → 8290488320

### Unchanged (verified byte-identical)
- `framework.jar`, `framework-res.apk`, `oplus-framework.jar`, `boot-oplus-framework.vdex`, `oplus-service-jobscheduler.jar`
- Apps: Settings, SettingsIntelligence, SystemUI, OplusLauncher, BlurService
- `my_product`/`my_stock`/`my_region`/`my_manifest` partitions (same image hashes)
- SELinux `202604`, VINTF level 7, VNDK v34

---

## 4. Conclusion

- **Donor:** OnePlus 12, India (CPH2573), ColorOS 17 / Android 17 — confirmed via multiple public sources.
- **v198** = incremental OTA on the same donor; only `services.jar` + `oplus-services.jar` changed (system-server code) plus device/LMK tuning.
- The v181 collection remains ~95% valid; the two jars are now updated to v198 in `v198-update/`.

## 5. Files
- `v198-update/services.jar.v198`, `v198-update/oplus-services.jar.v198` (collected)
- `v198-update/README.md` (this report)
