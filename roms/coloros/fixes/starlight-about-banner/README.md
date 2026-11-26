# Starlight About banner (COS17 V4)

Restores the About-device banner card that the V4 `about-github-link` RRO
replaced with a single GitHub row, without patching `Settings.apk`.

## What it changes

| Resource / file | Value |
|---|---|
| `xml/device_info` | stock 35-key screen, with `AboutDeviceOtaUpdatePreference` on key `starlight_about_banner` |
| `string/about_phone_already_last_version` | `developer: starlight ⭐` |
| `drawable/about_device_top_bg_normal` | Starlight banner background |
| `drawable/about_device_top_video_last_frame_17` | Starlight banner background |
| `drawable/about_device_top_video_placeholder_17` | Starlight placeholder |
| `drawable/brand_logo` | Starlight logo |

The banner uses a private key because `OtaUpdateController` removes
`key_ota_update` when `com.oplus.ota` is missing (V4 debloated it). The card's
pill has no click listener in the no-update path, so `com.starlight.aboutlink`
(accessibility service) matches the pill text and opens
`https://github.com/starlightmii`.

## Build

```sh
./build.sh
# outputs: staged/StarlightAboutOverlay.apk, staged/StarlightAboutLink.apk
```

`build.sh` expects the pulled `framework-res.apk` and `Settings.apk` in
`/tmp/opencode/v4fix`, or set `TARGET_DIR=/path/with/both`.

## Apply (trees)

```sh
./scripts/apply-to-trees.sh --v3-tree /data/DNA/DNA_V3_MERGED \
                            --v2-tree /data/DNA/DNA_V2_FINAL
```

It backs up every replaced file under `/data/DNA/v2_work/backup-about-banner-*`
and patches:

- `system/my_product/build.prop` screen-hole to `507,40:573,123`
- `vendor/bin/init.qcom.early_boot.sh` 1080-width branch to density `440`

Then repack `system.img` (and `vendor` if you keep the density patch), sideload,
boot, and run `scripts/verify-on-device.sh`.

## Verification already done

- Host `idmap2` is not installed; the device's `/system/bin/idmap2` maps all six
  resources into `Settings.apk` (see the log).
- Stock vs new `device_info` key list: 35 vs 35, only the banner key changed.
- Helper is signed with the same key as the V2 helper (`versionCode 3 > 2`), so
  an existing data install upgrades instead of conflicting.
- SELinux/fs_config: `system_ext/overlay` -> `vendor_overlay_file`; priv-app and
  permissions -> `system_file`; no new contexts needed.

## Notes

- `vendor.display.lcd_density` was the only stale density (480). The framework
  already runs at 440 (`ro.sf.lcd_density` wins). The patch is consistency for
  vendor consumers, not a framework density change.
- The right status-bar cluster is already correct in V4:
  `ro.oplus.display.screenhole.positon=507,40:573,123`,
  `isHoleCenter=true`, padding 65/65. The old 679 donor value is re-asserted
  only in case an older tree is used.
- Rounded corners come from HWC (`RoundedCorners radius=132`) and the
  `oplus_rc_*` 170x170 drawables; no overlay change is needed.
