# Google Play Store (TASK-014)

Status: applied to `/data/DNA/DNA_V2_FINAL` on 2026-11-02. Not rebooted, not flashed.

## What was already in the ROM

The v2 tree already contains the Google stack except the store:

| Item | Path | Size |
|---|---|---|
| GMS core | `product/apex/com.google.android.gmssystem.prodvic.apex` | 146,501,632 B |
| GSF | `my_product/non_overlay/priv-app/GoogleServicesFramework/` | 1.1 MB |
| GMS sidecar stub | `my_product/priv-app/GmsCore/m/independent/AndroidPlatformServices.apk` | 29,543,426 B |
| GMS updater stub | `my_product/priv-app/GooglePlayServicesUpdater/` | 25,247 B |
| WebView | `my_product/app/WebViewGoogle64CN/` | 243,784 KiB |
| Overlays/config | `my_product/overlay/GmsConfigOverlay*`, `etc/permissions/privapp-permissions-google-*.xml`, `etc/sysconfig/google.xml` | — |
| Play Store | **absent** | — |

The live ROM also has an updated `com.google.android.gms` and `com.android.vending`
under `/data/app` (user installs), which is where the Play Store APK came from.

## What was added

- `my_product/priv-app/PlayStore/PlayStore.apk` — 108,782,693 B, sha256
  `134e371023705f1057e4d32d4d4f1ce1cc0232572f1ea7aa545c59f8be46ffc7`,
  0644 root:root, `u:object_r:system_file:s0`.
- 2 entries each in `config/my_product_fs_config` and
  `config/my_product_file_contexts`.
- 3 privileged permissions appended to the `com.android.vending` block in
  `my_product/etc/permissions/privapp-permissions-google-product.xml`
  (`ACCESS_DOWNLOAD_MANAGER`, `ACCESS_DOWNLOAD_MANAGER_ADVANCED`,
  `BIND_REMOTEVIEWS`). They were the only requested privileged permissions
  missing from the donor allowlist.

## Size

Current packed estimate (mkfs.erofs `-zlz4hc -C 16384`, per partition):
**8.008 GB**, versus the 8.90 GB budget — ~892 MB headroom and ~1.12 GB below
the physical `super` size. Play Store on-disk in the packed image is 64,798,720 B.
GMS is already baked as the product APEX, so no GMS addition was needed.

## Verification

```sh
sha256sum /data/DNA/DNA_V2_FINAL/my_product/priv-app/PlayStore/PlayStore.apk
ls -lZ /data/DNA/DNA_V2_FINAL/my_product/priv-app/PlayStore
dump.erofs --path=/priv-app/PlayStore/PlayStore.apk /data/DNA/v2_work/pack/measure/my_product_v3.img
```

Boot test is pending (no reboot allowed). With Play Store as a priv-app, the
three allowlist entries are required because `ro.build.type=user` and
`ro.control_privapp_permissions` is unset (defaults to enforce).

## Known issue found while measuring

`config/my_product_file_contexts` contains the original Chinese-named WeChat
theme icons (line ~3262). `mkfs.erofs` 1.8.3 refuses the file with
`Non-ASCII characters found`, so a real pack that passes `--file-contexts` for
my_product fails. This predates this fix and needs its own fix before TASK-007.

## Not added

`com.google.android.googlequicksearchbox` (Google app / Velvet) is absent; it
fits the remaining budget but there is no local APK. Circle to Search therefore
stays pending. Source option: unpack the product image of
`axion-2.9-NOESIS-20261020-OFFICIAL-GMS-sweet.zip`.
