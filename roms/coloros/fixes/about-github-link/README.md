# About GitHub link (static RRO)

Replaces the ColorOS 17 Settings **About device** update-check card with a
`developer: starlight ⭐` row that opens https://github.com/starlightmii.

This is a static RRO in `system_ext/overlay`; it does **not** modify or re-sign
`Settings.apk`. The target APK is OPPO-signed and uses
`android:sharedUserId="android.uid.system"`, so editing it would break the
platform shared UID.

## What it does

- `src/res/xml/device_info.xml` replaces the target `xml/device_info`.
- `AboutDeviceOtaUpdatePreference` (`key_ota_update`) is removed.
- `SettingsSimpleJumpPreference` key `starlight_developer_github` is added at
  order 150 with title `developer: starlight ⭐` and
  `ACTION_VIEW https://github.com/starlightmii`.
- The rest of the About screen is copied verbatim; all target references use
  `@com.android.settings:` and
  `xmlns:settings="http://schemas.android.com/apk/res/com.android.settings"`.

## Build

Needs `aapt2` (2.19), `zipalign`, `apksigner` and the target `Settings.apk` +
`framework-res.apk` for `-I`.

```sh
AAPT2=/tmp/opencode/settings/aapt2 \
FRAMEWORK=/tmp/opencode/settings/framework-res.apk \
SETTINGS_APK=/tmp/opencode/settings/Settings.apk \
sh build.sh
```

The default keystore is `~/.cache/work/keys/overlay.jks` (alias `overlay`,
password `starlight`). Override with `KEYSTORE`, `KS_PASS`, `OUT`.

## Verify

```sh
idmap2 create --ignore-overlayable \
  --target-apk-path /system_ext/priv-app/Settings/Settings.apk \
  --overlay-apk-path build/StarlightAboutOverlay.apk \
  --idmap-path /tmp/about.idmap
idmap2 dump --idmap-path /tmp/about.idmap
# 0x7f1800d4 -> 0x7e010000 (xml/device_info -> xml/device_info)
```

## Install into the tree

Copy `build/StarlightAboutOverlay.apk` to
`V2_FINAL/system_ext/overlay/StarlightAboutOverlay.apk` (0644 root:root,
`u:object_r:vendor_overlay_file:s0`) and append the two lines from
`manifest.yaml` to `V2_FINAL/config/system_ext_{fs_config,file_contexts}`.
Rebuild `system_ext.img` from `V2_FINAL/system_ext` with `pack.sh`.

## Rollback

Remove the APK and the two config lines. `Settings.apk` was never changed.
