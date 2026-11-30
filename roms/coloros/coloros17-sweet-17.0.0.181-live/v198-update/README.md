# v181 → v198 OTA difference & donor analysis

> Device: `CPH2573_17.0.0.198(EX01)` (was `...181(EX01)`).
> Flash: 7.89 GB recovery **dirty** flash — booted clean, apps/data intact.

## Donor of this version (SAME as v181 — no donor change)

The v198 build still uses the **same hybrid donor** as v181:

| Layer | Identity |
|-------|----------|
| System / system_ext / product | **OnePlus CPH2573, ColorOS 17, Android 17** — `OnePlus/CPH2573IN/OP595DL1:17/CP2A.260605.016/...`, `oplus/ossi/ossi:17` |
| Vendor / ODM | **Xiaomi MIUI sweet** — `Redmi/sweet_global/sweet:13/V14.0.9.0.TKFMIXM` |
| Kernel | `4.14.357-openela-VantomKernel` (custom; unchanged) |

So the donor is the **OnePlus 12 family (CPH2573)** ColorOS 17, unchanged. v198 is an
**incremental OTA** on the same donor, not a new donor.

## What changed (v181 → v198)

### Real OTA delta (build-level)
| Item | v181 | v198 |
|------|------|------|
| OTA | `CPH2573_11.H.88_3880_202611261700` | `CPH2573_11.H.105_4050_202611291841` |
| Display build | `CPH2573_17.0.0.181(EX01)` | `CPH2573_17.0.0.198(EX01)` |
| `services.jar` (system_server) | md5 `86ff97e5…` | md5 `c38865f6…` **DIFF** |
| `oplus-services.jar` (OPLUS services) | md5 `b9d98f05…` | md5 `48788f6d…` **DIFF** |

### Verified UNCHANGED
- `framework.jar`, `framework-res.apk`, `oplus-framework.jar`, `boot-oplus-framework.vdex`, `oplus-service-jobscheduler.jar` — byte-identical
- Apps: Settings, SettingsIntelligence, SystemUI, OplusLauncher, BlurService — byte-identical
- `my_product` / `my_stock` / `my_region` / `my_manifest` — identical image hashes
- SELinux policy version `202604`, VINTF target-level 7, VNDK v34 APEX — unchanged

### Prop-level changes (some real, some runtime/dirty-flash)
- **LMK/PSI tuning (real):** thrashing_limit 50→60, critical 100→150, psi_complete 150→250,
  psi_partial 50→70, + new `ro.lmk.filecache_min_kb=153600`
- **New props:** `persist.oplus.display.screen.widthgroup=1080,1080` + `heightgroup=2400,2400`
- `ro.oplus.colorx.newvkfw_support`: 1 → 0
- `ro.oplus.storage.super_size`: 8416141312 → 8290488320
- Network/operator/IMS values (vowifi→volte, LTE, "Vi India", bootreason) = runtime state, not ROM

## Conclusion
v198 is an **incremental system update** that changed only the two system-server jars
(`services.jar`, `oplus-services.jar`) plus some device/LMK tuning. Everything else
(framework, apps, vendor, `my_*`) is identical to v181. The v181 collection remains
~95% valid; only these two jars are now v198.

## Collected (v198)
- `v198-update/services.jar.v198` (44.7 MB)
- `v198-update/oplus-services.jar.v198` (30.4 MB)
