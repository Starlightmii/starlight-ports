# Build Our Own OTA Updater (for new ports)

> Goal: give our Starlight ports a **self-hosted, signed, seamless (A/B) OTA updater**
> modeled on the OPPO/ColorOS reference we reverse-engineered, but with our own server,
> push channel, and signing keys. This is a playbook, not a finished project.

## A. What we already have (from the reference ROM)

- Full reference implementation to copy patterns from: `ota/apps/{Cota,OTA,RomUpdate}.apk`
  + decompiled sources (`jx_cota`, `jx_ota`, `jx_romupdate`).
- The A/B seamless-update plumbing is standard AOSP — our port already has it if it keeps
  `ro.build.ab_update=true` and `ro.product.ab_ota_partitions`.
- `cotad` (the native mount daemon) shows how to apply component-level updates without a
  full reboot.

## B. Architecture we should build

```
[ Device ]  --(TLS, check)-->  [ Our OTA server ]   (metadata: version, URL, hash, size)
    |                                  |
    |---(push notify)---[ push channel ] (self-hosted or FCM)
    |
    `-- download payload --> verify signature --> write inactive slot --> reboot
```

### 1. Server side
- A simple HTTPS API (e.g. FastAPI/Go) that:
  - Receives a check request with device build + per-partition version props.
  - Returns the latest build metadata if newer: `{ version, ota_url, sha256, size, url }`.
  - Serves the payload (the full OTA zip we already produce per port).
- Endpoint shape modeled on RUS: `POST /post/check`→ `.../post/`.

### 2. Device-side client
- Reuse the `OTA` app's state machine (check → download → verify → install → reboot).
- Replace the OPPO bits:
  - Server URL → our own (put it in a small config/`-features.xml` equivalent, like OPPO does).
  - Push → FCM or a self-hosted MQTT; keep the broadcast actions
    (`COTA_SHOW_UPDATE_DIALOG`, `COTA_START_DOWNLOAD`, `COTA_START_REBOOT_DIALOG`).
  - Signing → our own RSA/E CDSA keypair; pin our public key in the app.

### 3. Signing / verification
- Keep `com.oplus.ota.pubkey` concept: sign each payload with our private key,
  ship the public key in the client (or in our SMS `-features.xml`).
- Verify `sha256` of the downloaded payload before install.

### 4. A/B install
- Use the AOSP `UpdateEngine` (`android.os.UpdateEngine`) for A/B OTA — this is the
  supported, safe path and already present on all modern devices.
- Keep `ro.product.ab_ota_partitions` correct for the port.

## C. Minimal MVP for a port

1. Build the OTA zip (we already do: `build/final/*.zip`).
2. Stand up a tiny OTA server returning one JSON + serving the zip.
3. Patch the `OTA` app's URL config to point at it (or write a minimal check/download/verify
   script for Magisk/KernelSU that fetches the zip, verifies, and calls `update_engine_client`).
4. Test on a spare device: update from vN to vN+1, confirm slot switch.

## D. Gotchas
- OPPO's own servers/HeyTap push will not work for us — always substitute our own.
- The `:` `pki_sdk_biz_certs_sp.xml` and `com.oplus.ota.pubkey` are OPPO's keys; do not
  reuse them. Generate our own.
- Payload must be signed by a key we control; never ship OPPO-signed payloads.
- Keep AVB/verity: our vbmeta must let the new slot verify (or use our own vbmeta keys).

## E. Relevant files
- Reference server config: `ota/com.oplus.app-features.xml`
- Reference ports core APKs: `ota/apps/*.apk`
- Reference decompiled logic: `ota/apps/jx_*/`
- Reference A/B + cotad: `ota/bin/cotad`, `props/oplus_props.txt`
- Overview: `ota/README-OTA.md`
