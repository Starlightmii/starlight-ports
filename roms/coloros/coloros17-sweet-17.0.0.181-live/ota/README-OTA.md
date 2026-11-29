# OTA Update System — Reverse-Engineered Knowledge Base

> Source: live OS `CPH2573_17.0.0.181(EX01)` (ColorOS 17 on sweet).
> Method: decompiled the OTA apps with jadx, strings from the `cotad` native daemon,
> and read the on-device OTA config/state. No OPPO cloud tampering.

---

## 1. Core components (assets saved in this `ota/` folder)

| Component | Package / binary | Saved copy | Version | Role |
|-----------|------------------|-----------|---------|------|
| OTA client | `com.oplus.ota` | `apps/OTA.apk` | 17.0.3 | main update UI, check/download/install |
| Cota (carrier/CloudOTA) | `com.oplus.cota` | `apps/Cota.apk` | 2.2.4 | carrier + system + component updates |
| ROM update engine | `com.oplus.romupdate` | `apps/RomUpdate.apk` | 17.0.8 | ROM-side update logic/provider |
| Native daemon | `cotad` | `bin/cotad` | — | AIDL `ICotaService`, mounts Cota module images |
| Upgrade guide | `com.oplus.upgradeguide` | `apps/UpgradeGuide.apk` | 17.0.2 | post-update guide UI |

Decompiled sources live under `apps/jx_ota/`, `apps/jx_cota/`, `apps/jx_romupdate/`.
The region server config is saved as `com.oplus.app-features.xml` (from
`/my_region/etc/extension/com.oplus.app-features.xml`), and the raw OTA props in `props/`.

---

## 2. How an update flows (logic)

```
Trigger  →  Check  →  Notify  →  Download  →  Verify  →  Install (A/B)  →  Apply (cotad)  →  Reboot
```

1. **Trigger** — `com.oplus.cota` fires on: boot (`BootReceiver`), network connect
   (`ConnectivityJobService`, `FirstConnectNetOrWifiJobService`), alarm
   (`AlarmReceiver`, action `oplus.cota.action.ALARM_RECEIVER`), SIM change
   (`COTA_SIM_STATE_CHANGED`), and periodic query.
2. **Check** — Cota queries the RUS server with device identity: `ro.build.display.ota`,
   fingerprint, and per-partition versions `ro.oplus.image.*` (system, system_ext, product,
   vendor, my_product, my_stock, my_region, my_manifest, my_bigball, my_carrier,
   my_engineering, my_heytap). The server responds with available updates + download URL.
3. **Notify** — delivery via **HeyTap MCS push** (`com.heytap.mcssdk.PushService`,
   register keys in `h8/b.java`) and `EnterprisePushService` (permission
   `com.heytap.mcs.permission.RECIEVE_MCS_MESSAGE`). CotaService handles
   `COTA_SHOW_UPDATE_DIALOG`, `COTA_START_DOWNLOAD`, `COTA_DOWNLOAD_BACKGROUND`,
   `COTA_SHOW_REBOOT_DIALOG`, `START_SERVICE` (with `queryUpdate`).
4. **Download** — to cache; WiFi-appointment or cellular opt-in; battery gate via
   `LowBatteryForegroundService`; can be postponed (`pref.query_refuse_time`, `trigger_mode`).
5. **Verify** — payload signature checked with the pinned RSA public key
   (`com.oplus.ota.pubkey`, ver `1615896309308`); TLS root certs pinned in
   `pki_sdk_biz_certs_sp.xml`. `cotad` uses SHA256/SHA512 + ML-DSA (post-quantum) for
   image hashes.
6. **Install** — **A/B seamless update**: `ro.build.ab_update=true`,
   `ro.product.ab_ota_partitions` lists all partitions; `ABUpdateManager`/`ABOTAUpdate`
   drive slot switching (`ro.boot.slot_suffix`). The inactive slot is written while the
   active slot keeps running.
7. **Apply** — `cotad` (ICotaService) mounts Cota module images into the live tree
   (`cota-module-list-desc`, `cota_info.prop`, `/data/cota/cota_slot.prop`,
   `sys.cota.slot.info`) for component-level updates.
8. **Reboot** — `COTA_SHOW_REBOOT_DIALOG` → switch slot → boot into new slot.

---

## 3. The servers (from `com.oplus.app-features.xml`)

| Feature key | Endpoint | Purpose |
|-------------|----------|---------|
| `com.oplus.romupdate.url` | `https://rus-service-in.allawnos.com/post/` | **main ROM/firmware OTA** (RUS) |
| `com.oplusos.sau.url` | `https://sau-server-in.allawnos.com/post/` | System/App Update (SAU) |
| `com.oplusos.sau.opex.url` | `https://opex-service-in.allawnos.com/` | OPEX module updates |
| `com.oplus.ota.component_update_url` | `https://ota.serverhive.in` | Cota component/image updates |
| `com.oplus.ota.recruit_promote_url` / `recruit_type_url` | `https://ota.serverhive.in` | recruit / recruit-type API |
| `com.oplus.ota.new_appointment_url` | `https://ota.serverhive.in/recruit/url` | appointment scheduling |
| `com.oplus.ota.contributors_url` | `https://icontributor-service-in.allawnos.com/contributor/home` | contributors |
| `com.oplus.cota.cota_biz_name` | `cota-crypto-in.allawnos.com` | Cota crypto/biz domain |
| `com.oplus.rsa.rsa_host_url` | `https://icota-service-in.allawnos.com` | integrity / attestation host |
| `com.oplus.daydreamvideo.rus` | `https://rus-service-in.allawnos.com` | video update |

- Region-qualified hosts: `-in`=India, `-eu`, `-fr`, `-sg`.
- Host is injected from the region feature XML (not hardcoded), keyed by
  `com.oplus.cota_domainType_0.xml`.
- Live verification (this session): `rus-service-in.allawnos.com` → HTTP 304, IP `129.227.29.185`;
  `ota.serverhive.in` → HTTP 200, Cloudflare.

---

## 4. Device state & props

- `persist.sys.oplus.ota_ver_display` = `CPH2573_17.0.0.181(EX01)`
- `ro.build.display.ota` = `CPH2573_11_H.11`; `ro.build.version.ota` = `CPH2573_11.H.88_3880_202611261700`
- `ro.oplus.image.*` — per-partition versions (drive the update check)
- `ro.oplus.mainline.version.name` = `2026-07-01S+`
- `persist.sys.sota_fwk.version=10`, `persist.sys.sota.state=none`
- `/data/oplus/os/os_version_info.xml` → `V17.0.0`
- `/data/oplus/opex/OpexResult`; `/data/oplus/os/upgrade_package/`; `/data/oplus/os/dataupdate/manual_package_operation.xml`

---

## 5. Reuse for building OUR OWN OTA

**Reusable (standard AOSP):**
- The A/B partition plumbing: `ro.product.ab_ota_partitions`, `ABUpdateManager`,
  `ABOTAUpdate`, slot switching. This is upstream AOSP and is the foundation for any
  seamless-update system.
- `cotad` mount service pattern (AIDL `ICotaService` for mounting module images).
- The check/download/verify/install state machine in `Cota`/`OTA` apps (as a reference UI).

**Not reusable directly (OPPO-cloud bound):**
- OPPO's servers, HeyTap MCS push, and OPPO-signed payloads.
- For our own OTA we must substitute: our own server, our own push (e.g. Firebase or
  self-hosted FCM), and our own signing keys.

See `BUILD-YOUR-OWN-OTA.md` for the concrete playbook.
