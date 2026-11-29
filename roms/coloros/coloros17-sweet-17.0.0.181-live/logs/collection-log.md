# Collection log — 2026-11-29

Folder originally staged as `coloros17-sweet-v176`, renamed to `coloros17-sweet-17.0.0.181-live` because the device now runs a newer build (OTA `CPH2573_11.H.88_3880_202611261700`) than the v176 zip.

Method: live-device capture (adb + kernelSU root), no browser/visual verification.

- Pulled Sweet Extras APK (`/system_ext/priv-app/CosSweetExtras`) + privapp-permissions XML + dumpsys package.
- Decompiled APK with jadx (sweet-extras/decompiled/jadx).
- Pulled built-in keybox `/system/etc/security/cos_attest.xml` (4-cert chain, leaf=da993da3...).
- Pulled `cos-keybox.jar` and decompiled (k.* + com.oplus.port.compat) — documents re-sign + DroidGuard block + boot-hash attestation.
- Pulled `oplus_hal_stubs` (vendor `ICosExtras` implementation) + read its SELinux domain (hal_oplus_port).
- Captured SELinux rules from plat_sepolicy_debug.cil, plat_property/service_contexts, plat_file_contexts.
- Queried the live service `getConfig("status")` via binder (fields listed in manifest).
- Dumped partition mount map + full prop set + overlay inventory + firmware lists.

Note: The archived v176 zip has slightly older images; this folder supersedes it with live data.

## Everything-special sweep (2026-11-29)
- Pulled 29 OPLUS/OPPO APKs, 13 OPLUS framework jars (incl. oplus-framework/oplus-services), oplus/arm64 jni.
- Pulled vendor HALs: oplus_hal_stubs + cos_face_hal.
- Pulled 24 oplus/cos init .rc scripts.
- Pulled 19 PUI theme overlays + 31 OPLUS overlays (incl. 22 fingerprint animation overlays) + deduped.
- Pulled feature/oplus config XMLs (17 extension + 9 oplus).
- Pulled media/theme (2249 uxicons), touchstyle preview, quickboot charger images, HoloAudio, spatializer.
- Captured oplus_props.txt (440 lines) + full props.

## OTA mechanism investigation (2026-11-29)
- Identified 4-layer OTA stack: com.oplus.ota (OTA.apk 17.0.3) + com.oplus.cota (Cota.apk 2.2.4) + com.oplus.romupdate (RomUpdate.apk 17.0.8) + cotad native daemon + UpgradeGuide.
- Discovered HeyTap MCS push (PushService) + EnterprisePushService delivery channel.
- Mapped A/B seamless update: ro.build.ab_update=true, ro.product.ab_ota_partitions (all partitions), ABUpdateManager/ABOTAUpdate slot switch.
- cotad = AIDL ICotaService for mounting Cota module images; verifies via SHA256/SHA512 + ML-DSA (post-quantum).
- Server host is dynamic (domainType config maps operator/region -> server; active_url), TLS with pinned root certs (pki_sdk_biz_certs_sp.xml).
- Saved APKs + decompiled sources + cotad binary under ota/.
