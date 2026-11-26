# V4 — About-device update button -> `developer: starlight ⭐` GitHub link

## State
task: about-github-button-fix-v4
status: done — static RRO baked into the system_ext tree; no APK patch/re-sign,
  no rebuild, no flash, no DSU, no reboot, no /data change
device: dd89fda1 (sweetin), adb root uid=0, no su
trees: /data/DNA/DNA_V3_MERGED (system 5-part merged),
  /data/DNA/DNA_V2_FINAL (system_ext / product / vendor / odm source)
last_verified:
  `aapt2 dump xmltree` on the overlay -> `SettingsSimpleJumpPreference`,
    title `developer: starlight ⭐`, key `starlight_developer_github`,
    intent `ACTION_VIEW https://github.com/starlightmii`
  `idmap2 create --ignore-overlayable` -> rc=0;
    `idmap2 dump` -> `0x7f1800d4 -> 0x7e010000 (xml/device_info)`
  `grep -n StarlightAboutOverlay` in both system_ext configs -> 1 line each
  fixes #1-#7 hashes unchanged (list below)
next_step: V4 repack (system from V3, system_ext from V2), then a boot/DSU test:
  open Settings -> About device -> tap `developer: starlight ⭐` -> Via/GitHub

## Why an overlay, not an APK edit

`/data/DNA/DNA_V2_FINAL/system_ext/priv-app/Settings/Settings.apk`
(md5 `ae1083f97f21bb31ece13aaf95f06c3a`, 207,771,307 B) is OPPO-signed
(v3 scheme; `CN=AndroidTeam, OU=OSTeam, O=Oplus`) and declares
`android:sharedUserId="android.uid.system"`. Editing/re-signing it with the
Starlight key would break the platform shared UID. A static runtime resource
overlay avoids touching the APK.

Target facts verified from the decompiled APK:

- `res/xml/device_info.xml` (`xml/device_info` = `0x7f1800d4`) starts with
  `com.oplus.settings.widget.preference.AboutDeviceOtaUpdatePreference`
  (`android:key="key_ota_update"`, order `integer/key_ota_update_order` = 150).
- `AboutDeviceOtaUpdatePreference` sets the no-update pill text from
  `string/about_phone_already_last_version` (`0x7f15006b`, "Version up to date")
  and does **not** install a click listener on that pill. The surrounding card
  click is handled by `OtaUpdateController` and opens the OTA activity.
- `OtaUpdateController.displayPreference()` does
  `findPreference("key_ota_update")` and casts it to `SettingJumpPreference`.
  Replacing the key (not the class) is required, otherwise the cast/controller
  would overwrite the link intent.
- `aapt2 dump overlayable Settings.apk` -> empty (no `<overlayable>`).
- OPPO's `SettingsResCommon_Sys.apk` (`/product/overlay`) is a static,
  non-mutable overlay targeting `com.android.settings` with
  `mTargetOverlayableName: null` and is enabled on the live device.
- The Starlight `StarlightAnimOverlay.apk` (`/system_ext/overlay`) is a
  Starlight-signed static overlay targeting a platform package with no
  `<overlayable>` and is enabled. Both prove static preinstalled overlays are
  accepted despite the target/cl cert mismatch.

## Change

New static RRO:

| Field | Value |
|---|---|
| APK | `V2_FINAL/system_ext/overlay/StarlightAboutOverlay.apk` |
| Package | `com.starlight.overlay.settingsabout` (id `0x7e`) |
| Target | `com.android.settings` |
| `isStatic` / priority | `true` / `10` |
| Resource | `xml/device_info` |
| Signer | `CN=Starlight Overlay, OU=Ports, O=Starlight, C=IN` (overlay.jks) |
| Size / md5 / sha256 | 12,701 B / `831cf7a79b998ba0bc5dc3b14e89b3f5` / `b9ac7e8b4d6cf297b6d02518945c9f956ce7a0156166f34e5163d137d9b87e8b` |

The overlay replaces the whole `xml/device_info` screen and swaps the first
preference for:

```xml
<com.oplus.settings.widget.preference.SettingsSimpleJumpPreference
    android:title="developer: starlight ⭐"
    android:key="starlight_developer_github"
    android:order="@com.android.settings:integer/key_ota_update_order"
    settings:layoutCategory="no_icon_and_summary">
    <intent android:action="android.intent.action.VIEW"
            android:data="https://github.com/starlightmii" />
</com.oplus.settings.widget.preference.SettingsSimpleJumpPreference>
```

The new key is not handled by `OtaUpdateController` or any other controller, so
`Preference.onClick()` starts the VIEW intent and the row opens the browser.
The rest of the About screen (device name/storage, hardware info, legal,
contributors, etc.) is copied verbatim from the target XML and re-qualified with
`@com.android.settings:` / `http://schemas.android.com/apk/res/com.android.settings`
so aapt2 resolves every reference against the target package.

## Build (host, aapt2 2.19)

```sh
./aapt2 compile --dir overlay-src/res -o overlay-build/res.zip
./aapt2 link -o overlay-build/unsigned.apk \
  -I framework-res.apk -I Settings.apk \
  --manifest overlay-src/AndroidManifest.xml \
  --package-id 0x7e --allow-reserved-package-id --no-resource-deduping \
  overlay-build/res.zip
zipalign -p -f 4 overlay-build/unsigned.apk overlay-build/aligned.apk
apksigner sign --ks ~/.cache/work/keys/overlay.jks --ks-key-alias overlay \
  --ks-pass pass:starlight --key-pass pass:starlight \
  --out overlay-build/StarlightAboutOverlay.apk overlay-build/aligned.apk
```

`aapt2 link` rc=0. `zipalign -c -p 4` rc=0. `apksigner verify --print-certs`
rc=0, one v3 signer, cert SHA-256 `2713bcfc…a062b` (same as the other
Starlight overlays).

Reusable source/build script: `roms/coloros/fixes/about-github-link/`
(`src/`, `build.sh`, `manifest.yaml`, `README.md`). Re-running `build.sh` with
the same inputs produced byte-identical sha256 `b9ac7e8b…b87e8b`.

Aapt2 note for the next edit: inside an overlay, unqualified `@string/...`,
`@integer/...` and `@attr/...` references resolve against the **overlay**
package and fail. Prefix them with `@com.android.settings:` and set
`xmlns:settings="http://schemas.android.com/apk/res/com.android.settings"`.

## Placement / configs

Copied to the V2 system_ext tree (the source of `system_ext.img`; the V3
`system/system_ext` is an empty mountpoint):

```
/data/DNA/DNA_V2_FINAL/system_ext/overlay/StarlightAboutOverlay.apk
  0644 root:root  u:object_r:vendor_overlay_file:s0
```

Appended one line to each config (same format as `StarlightAnimOverlay`):

```
system_ext_fs_config:4000:
  system_ext/overlay/StarlightAboutOverlay.apk 0 0 0644
system_ext_file_contexts:4001:
  /system_ext/overlay/StarlightAboutOverlay.apk u:object_r:vendor_overlay_file:s0
```

Config hashes: `system_ext_fs_config`
`ed7c13c4e7761652ca1b9da052f6edc6` -> `00f5d623268ab5f3b7cbfd037909d3b7`
(+54 B); `system_ext_file_contexts`
`91a324e3902e639e0b08d2b77aa87e40` -> `8fe8eddad13ce69164d197a26009b320`
(+80 B). `diff -u` vs backup shows only the two appended lines.

## Verification (real output)

- `aapt2 dump xmltree --file res/xml/device_info.xml StarlightAboutOverlay.apk`
  -> `E: com.oplus.settings.widget.preference.SettingsSimpleJumpPreference`
  title `developer: starlight ⭐`, key `starlight_developer_github`,
  order `@0x7f0c0076`, `E: intent` action `android.intent.action.VIEW`,
  data `https://github.com/starlightmii`.
- `idmap2 create --ignore-overlayable --target-apk-path
  /system_ext/priv-app/Settings/Settings.apk --overlay-apk-path
  /data/local/tmp/StarlightAboutOverlay.apk` -> rc=0;
  `idmap2 dump` ->
  `0x7f1800d4 -> 0x7e010000 (xml/device_info -> xml/device_info)`.
  (Without `--ignore-overlayable` idmap2 fails because the target has no
  `<overlayable>`; OPPO's own static Settings overlay has the same shape and is
  enabled, so the boot-time static path accepts it.)
- Live proof of that path: `/data/resource-cache/product@overlay@
  SettingsResCommon_Sys.apk@idmap` (376 B, mtime 2026-11-03 10:49, i.e. created
  at boot) exists for the no-overlayable static Settings overlay. The
  equivalent `system_ext@overlay@StarlightAboutOverlay.apk@idmap` should be
  created on the first boot of the V4 image.
- `aapt2 dump resources Settings.apk` -> `xml/device_info = 0x7f1800d4`,
  `integer/key_ota_update_order = 0x7f0c0076` (150),
  `string/about_phone_already_last_version = 0x7f15006b`.
- `Settings.apk` md5 still `ae1083f97f21bb31ece13aaf95f06c3a` (not touched).
- `find /data/DNA/DNA_V2_FINAL /data/DNA/DNA_V3_MERGED -newerct
  "2026-11-03 20:35:00" -type f` -> exactly the 3 intended paths (2 configs +
  the overlay APK).
- Fixes #1-#7 unchanged:
  - `ebd777d6…` V3 `my_product/build.prop` (#1)
  - `9684a491…` `dms-hal-2-0.rc`, `c95b503e…` `vendor.dolby…service.rc` (#2)
  - `30671382…` `starlight-cts.sh`, `e3f09cfa…` `starlight-cts.rc` (#3)
  - `ed31dc39…` `oplus_forceota_dexopt.xml` (#4; path is
    `V3_MERGED/system/my_product/etc/`)
  - OplusCamera / EngineerCamera / EngineerMode / LogTrial dirs still absent (#5)
  - `b105b482…` `starlight-torchd.sh`, `acdb5584…` `starlight-torchd.rc`,
    `4357fccb…` torch privapp-permissions (#6; path is
    `system/system/etc/permissions/`)
  - `38b3923a…` `compatibility_matrix.device.xml` (V3+V2, `system/system/etc/vintf/`),
    `f18c0c85…` vendor `compatibility_matrix.xml` (#7)
- Fix A (about rename) unchanged: `76bead3b…` `vendor/bin/starlight-about.sh`,
  `59c51a22…` `vendor/etc/init/starlight-about.rc`; `odm/etc/build.prop` still
  `... Starlight build`.

## Backup / rollback

Backup: `/data/DNA/v2_work/settings-github-v4-backup-2026-11-03/`
- `system_ext_fs_config`, `system_ext_file_contexts` (`cp -a`, pre-append)
- `config.md5.before`
- `Settings.apk.md5` (`ae1083f97f21bb31ece13aaf95f06c3a`)
- `overlay-dir-before.txt`

Rollback:
1. remove `V2_FINAL/system_ext/overlay/StarlightAboutOverlay.apk`
2. delete the two appended config lines
3. (optional) restore the config backups with `cp -a`.

No Settings APK change to revert.

## Caveats

- Not boot/DSU-tested: the visual row and the browser click need a boot test.
  The structural evidence is strong (idmap mapping + two existing static
  Settings overlays enabled), but only a boot confirms the Settings UI.
- This replaces the whole OTA card with the link row. The old
  "Version up to date" pill and the animated banner are gone from About; the
  device name/storage, hardware, legal and contributor rows remain. This is
  intentional for V4 because the separate system-update removal fix removes the
  OTA surface anyway. If the banner must stay, the alternative is a
  `LayoutPreference` on `@layout/about_device_ota_item` with the same intent
  (whole card clickable) and the pill hidden — not built here.
- Locale: the label is a literal in the overlay XML, so it is locale-independent.
- The old `string/about_phone_already_last_version` resource still exists in
  Settings.apk (untouched); it is unused on the About page after this overlay.
