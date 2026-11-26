# V4 Issue 9 — remove the System-software-update feature from Settings

## State
task: 2026-11-03-system-updates-removal-fix-v4
status: done — tree edit only; no flash, no DSU, no reboot, no /data change,
  no APK rebuild/re-sign of Settings
device: dd89fda1 (sweetin), adb root uid=0, no su
trees: /data/DNA/DNA_V3_MERGED (system root; my_stock folded in),
  /data/DNA/DNA_V2_FINAL (system_ext / my_stock / vendor source)
last_verified: 2026-11-03 21:17
  - four package dirs gone (originals absent; five backup paths present)
  - `idmap2 create --ignore-overlayable` rc=0 → 4 mappings (bool + 3 xml)
  - `find … -newerct "2026-11-03 20:55:00"` → exactly 3 files:
    StarlightSettingsOverlay.apk + the 2 system_ext configs
  - fixes #1–#7 + A + B hashes identical to the pre-edit snapshot
  - Settings.apk md5 still `ae1083f9…` (untouched)
next_step: V4 repack (system from V3 tree; system_ext/product/vendor/odm from
  V2 tree), then boot/DSU test: Settings → System should have no "System update"
  category, Additional settings → System settings no "Software update" row, and
  About device shows the fix-B GitHub row instead of the OTA card.

## Change 1 — remove the four update engines

`mv` (not rm) to `/data/DNA/v2_work/system-updates-v4-backup-2026-11-03/`:

| Package | Tree path (removed) | Size | APK md5 |
|---|---|---|---|
| com.oplus.ota | `V2_FINAL/system_ext/app/OTA` | 22,782,774 B | `3a0e9a95d62e228cb6633b7de5e637af` |
| com.oplus.sau | `V2_FINAL/system_ext/app/SystemAppUpdateService` | 8,513,009 B | `961a2be9056d019b91ce731cab8278aa` |
| com.oplus.sauhelper | `V2_FINAL/system_ext/app/SAUHelper` | 43,915 B | `bd72e916867e7cd9f65559f72de70b2a` |
| com.oplus.cota | `V3_MERGED/system/my_stock/priv-app/Cota` | 10,758,759 B dir / 10,611,923 B apk | `bfccdeabe6a9980666e8549569bb2699` |
| com.oplus.cota | `V2_FINAL/my_stock/priv-app/Cota` | same inode (nlink=2), same md5 | `bfccdeab…` |

Notes:
- The V3 system_ext location (`V3_MERGED/system/system_ext`) is an empty
  mountpoint; the real system_ext source is `V2_FINAL/system_ext` (same as fix B).
- Cota was a hardlink pair (ino 212680, nlink=2 across V2/V3). Both names were
  moved, so the backup holds the inode twice (`Cota-V2_FINAL/Cota.apk`,
  `Cota-V3_MERGED/Cota.apk`, still nlink=2, data stored once).
- Backup dir also holds pre-append copies of the two system_ext configs
  (`system_ext_fs_config.before`, `system_ext_file_contexts.before`).

## Change 2 — hide the Settings entries (static RRO, no APK edit)

New static RRO, same pattern as fix B's `StarlightAboutOverlay.apk`:

| Field | Value |
|---|---|
| APK | `V2_FINAL/system_ext/overlay/StarlightSettingsOverlay.apk` |
| Package | `com.starlight.overlay.settingsupdates` (id `0x7e`) |
| Target | `com.android.settings` |
| `isStatic` / priority | `true` / `15` |
| Signer | same `overlay.jks` (`CN=Starlight Overlay, …`, SHA-256 `2713bcfc…a062b`) |
| Size / md5 / sha256 | 25,715 B / `097bdc49e0e995bc9c6a54313411be16` / `25c289fbeeea7f9fa3d999cafccc93072d38dcca79e45a0527b3f9bd58e0d772` |

Resources replaced (idmap2 mapping, verified):

```
0x7f050074 -> 0x7e010000 (bool/config_show_system_update_settings)
0x7f180250 -> 0x7e020000 (xml/system_dashboard_fragment)
0x7f180251 -> 0x7e020001 (xml/system_dashboard_fragment_desktop)
0x7f180257 -> 0x7e020002 (xml/system_settings_preference)
```

Why this shape (verified from the target's smali, not guessed):

1. **`bool/config_show_system_update_settings = false`** is the decisive switch.
   It is read by exactly two consumers (32-bit constant scan over all 15 dex:
   `R$bool` + `SystemUpdatePreferenceController` + `OtaUpdateController`):
   - `SystemUpdatePreferenceController.getAvailabilityStatus()` returns
     `UNSUPPORTED` when false, so `AbstractPreferenceController.displayPreference`
     calls `setVisible(false)` while still finding the XML node.
     This matters because the class does
     `findPreference(key); Intrinsics.checkNotNull(preference)` — deleting the
     `system_update_settings` node would throw an NPE at screen creation. The
     node is therefore **kept** and hidden by the controller.
   - `OtaUpdateController.getAvailabilityStatus()` reads the same bool, so the
     OPPO `pref_software_update` controller also reports unavailable.
2. **`xml/system_dashboard_fragment.xml` and `…_desktop.xml`**
   (`SystemDashboardFragment.getResId()` chooses between them): the three update
   nodes are kept (`software_update_category`, `additional_system_update_settings`,
   `system_update_settings`) with `settings:isPreferenceVisible="false"` and
   `settings:searchable="false"` added. The category has no controller, so the
   XML visibility hides the empty "System update" header; the children are
   hidden by the bool above (belt-and-braces).
3. **`xml/system_settings_preference.xml`**: the first
   `SettingsPreferenceCategory` and its single `SettingsCornerMarkPreference
   android:key="pref_software_update"` are removed from the overlay copy.
   `SoftwareUpdatePreferenceController` (OPPO, extends `OtaUpdateController`) was
   inspected in smali and is null-safe: `displayPreference` null-checks
   `mOtaPreference` before `setIntent`, `updateState` null-checks before
   `setVisible`. Removing the node also avoids the controller re-showing it.
   The rest of the file is copied verbatim (locales / navigation / date-time /
   reset / developer options unchanged).
4. **`xml/oplus_uss_system_update_fragment.xml`** is already a bare empty
   `PreferenceScreen` in the target — nothing to hide; no overlay entry. Its
   `OplusUssSystemUpdateFragment` search provider only registers that empty XML,
   so it contributes no search rows.
5. **`com.oplus.settings.IsGotaOrOtaActivity`** stays in the Settings manifest
   (APK untouched). It is `exported=true` but protected by
   `com.oplus.permission.safe.SAFE_MANAGER` and only has the custom action
   `com.oplus.settings.IsGotaOrOtaActivity`; the only callers were the removed
   OTA/SAU packages, so it is unreachable/inert. Removing it would require an
   APK edit, which is out of scope/risk.
6. **About-page OTA card** is already covered by fix B: its
   `StarlightAboutOverlay.apk` replaces `xml/device_info`; a re-dump shows
   `key_ota_update` count **0** and the first row is
   `SettingsSimpleJumpPreference key=starlight_developer_github` (GitHub link).
7. **GMS untouched**: `android.settings.SYSTEM_UPDATE_SETTINGS` may still
   resolve to `com.google.android.gms/.update.SystemUpdateActivity`; no entry in
   Settings points at it anymore, and GMS was deliberately not modified.

### Source / build

`roms/coloros/fixes/system-updates-removal/` — `src/AndroidManifest.xml`,
`src/res/xml/{system_dashboard_fragment,system_dashboard_fragment_desktop,
system_settings_preference}.xml`, `src/res/values/bools.xml`, `build.sh`.
Built with host aapt2 2.19 (`--package-id 0x7e --allow-reserved-package-id
--no-resource-deduping`), `zipalign -p 4` (`-c` rc=0), `apksigner` v0.9.
Rebuilding produces the same sha256 (deterministic inputs).

### Placement / configs

```
V2_FINAL/system_ext/overlay/StarlightSettingsOverlay.apk
  0644 root:root  u:object_r:vendor_overlay_file:s0
```

Appended exactly one line to each config (same style as the two Starlight
overlays already there):

```
system_ext_fs_config:4001:
  system_ext/overlay/StarlightSettingsOverlay.apk 0 0 0644
system_ext_file_contexts:4002:
  /system_ext/overlay/StarlightSettingsOverlay.apk u:object_r:vendor_overlay_file:s0
```

Configs changed by design (they are shared with fixes A/B):
`system_ext_fs_config` `00f5d623…` -> `f0bb8eafb100f25074c9f768a01a57de`
(4000 -> 4001 lines); `system_ext_file_contexts`
`8fe8edda…` -> `f92e67f7748881bf1447350902cc8aa4` (4001 -> 4002 lines).
`diff` against `.before` copies shows only the two appended lines.

## Verification (real output)

- Four paths: `[ -e ]` -> all `gone`; `find … -path '*apk'` under those package
  names -> `none`.
- `idmap2 create --ignore-overlayable --target-apk-path
  V2_FINAL/system_ext/priv-app/Settings/Settings.apk --overlay-apk-path
  V2_FINAL/system_ext/overlay/StarlightSettingsOverlay.apk --idmap-path …`
  -> rc=0; `idmap2 dump` -> the 4 mappings listed above.
- `aapt2 dump resources` on the overlay -> `bool/config_show_system_update_settings
  () false`; `aapt2 dump xmltree` -> `isPreferenceVisible=false` and
  `searchable=false` on all three dashboard nodes; `pref_software_update`
  occurrences in `system_settings_preference.xml` -> `0`.
- `aapt2 dump xmltree` on fix B's overlay -> `key_ota_update` count `0`,
  `starlight_developer_github` present.
- `find /data/DNA/DNA_V3_MERGED /data/DNA/DNA_V2_FINAL -newerct
  "2026-11-03 20:55:00" -type f` -> exactly:
  `V2_FINAL/system_ext/overlay/StarlightSettingsOverlay.apk`,
  `V2_FINAL/config/system_ext_fs_config`,
  `V2_FINAL/config/system_ext_file_contexts`.
- Fixes #1–#7 + A + B md5 (pre == post):
  - `ebd777d6…` V3 `my_product/build.prop` (#1)
  - `9684a491…` `dms-hal-2-0.rc`, `c95b503e…` `vendor.dolby…service.rc` (#2)
  - `30671382…` `starlight-cts.sh`, `e3f09cfa…` `starlight-cts.rc` (#3)
  - `ed31dc39…` `oplus_forceota_dexopt.xml` (#4)
  - `b105b482…` `starlight-torchd.sh`, `acdb5584…` `starlight-torchd.rc`,
    `4357fccb…` torch privapp-permissions (#6)
  - `38b3923a…` V3 and `9911263e…` V2 `compatibility_matrix.device.xml`,
    `f18c0c85…` vendor `compatibility_matrix.xml` (#7)
  - A: `76bead3b…` `starlight-about.sh`, `59c51a22…` `starlight-about.rc`
  - B: `831cf7a7…` `StarlightAboutOverlay.apk`; `Settings.apk`
    `ae1083f9…` untouched.
- Live-image safety: no image file under `V3_MERGED/images/` or
  `V2_FINAL_build/` was written; only the source trees changed.

## Orphan entries (left intentionally, harmless)

- `system_ext_fs_config` / `system_ext_file_contexts` still contain 15 stale
  lines each (5 × OTA, SAUHelper, SystemAppUpdateService); mkfs.erofs ignores
  entries for missing files.
- `my_stock_fs_config` / `my_stock_file_contexts` still contain 5 stale Cota
  lines each.
- `system_ext/etc/permissions/privapp-permissions-oplus-common.xml` still has
  `<privapp-permissions package="com.oplus.cota">` (line 906). No package to
  grant it to.
- No new config entries were needed beyond the overlay itself.

## Backup / rollback

- Backup dir: `/data/DNA/v2_work/system-updates-v4-backup-2026-11-03/`
  (5 package trees/links + 2 config `.before` files).
- Rollback:
  1. `mv` `OTA`, `SystemAppUpdateService`, `SAUHelper` back to
     `V2_FINAL/system_ext/app/`; `mv Cota-V3_MERGED` back to
     `V3_MERGED/system/my_stock/priv-app/Cota`; `mv Cota-V2_FINAL` back to
     `V2_FINAL/my_stock/priv-app/Cota` (they re-link automatically).
  2. Delete `V2_FINAL/system_ext/overlay/StarlightSettingsOverlay.apk` and the
     two appended config lines (or restore the `.before` copies).
- No Settings.apk change to revert.

## Caveats

- Not boot/DSU tested. The live device runs the main ColorOS OS, not the V3
  image, so on-device `getprop`/UI is not evidence. The static-overlay path is
  the same one fix B relies on and is proven by OPPO's own
  `SettingsResCommon_Sys.apk`; the idmap file will be regenerated on first boot.
- If a future OTA app is restored, `config_show_system_update_settings=false`
  still keeps the Settings entries hidden until the overlay is removed.
