# V4 Issue 10 — remove Screen-off gestures / Gestures & Motion completely

## State
task: 2026-11-03-gestures-removal-fix-v4
status: done — tree edit only; no flash, no DSU, no reboot, no /data wipe,
  no Settings.apk edit/re-sign
device: dd89fda1 (sweetin), adb root uid=0, no su
trees: /data/DNA/DNA_V3_MERGED (system root), /data/DNA/DNA_V2_FINAL
  (system_ext / product / vendor / my_stock source)
last_verified: 2026-11-03 21:45
  - OplusGestureUI source path gone; backup tree present (28,993,805 B)
  - `idmap2 create --ignore-overlayable` rc=0 → 5 mappings (bool + 4 xml)
  - overlay XML now carries android:key/title/fragment; 5 screen-off rows gone;
    gesture_settings 0 in both dashboards; nav row present
  - `find V3_MERGED V2_FINAL -newerct "2026-11-03 21:28:00" -type f` →
    exactly one file: `V2_FINAL/system_ext/overlay/StarlightSettingsOverlay.apk`
  - fixes #1–#7 + A + B + Settings.apk md5 identical to the pre-edit snapshot
next_step: V4 repack (system from V3 tree; system_ext/product/vendor/odm from V2
  tree), then boot/DSU test: Settings → System must have no "Gestures" row;
  if the gesture page is opened another way, no screen-off rows appear and the
  nav-bar / one-handed / power-menu rows still work.

## Change 1 — delete the backing app

`mv` (not rm) to `/data/DNA/v2_work/gestures-v4-backup-2026-11-03/`:

| Package | Tree path (removed) | Size | APK md5 |
|---|---|---|---|
| com.oplus.gesture (OplusGestureUI) | `V2_FINAL/system_ext/app/OplusGestureUI` | 28,993,805 B dir / 28,796,905 B apk | `2aa221557b940fa2666c03ddce4e7054` |

- Only copy in the tree: `V3_MERGED/system_ext` is an empty mountpoint, so there
  was no V3 duplicate.
- `ls` after move: `No such file or directory` for the source path; backup dir
  holds `OplusGestureUI/{OplusGestureUI.apk,oat/arm64/OplusGestureUI.vdex}`.
- Manifest components removed with the APK: `com.oplus.gesture.GestureApplication`,
  `GestureMainActivity`, `AllScreenOffGestureActivity`
  (`com.oplus.action.ScreenOffGestureList`), `AONGesture*Activity`
  (`AONGestureMenuActivity`, detail/slide/support/FAQ/learn),
  `ScreenOffGestureService`, `OplusGestureEngineService`, `OplusGestureReceiver`,
  `GestureSettingRecoveryService`, `AONGestureSwitchTileService`,
  `OplusInputRUSIntentService`, plus the boot receiver
  (`RECEIVE_BOOT_COMPLETED`). All are intra-app; deleting the APK removes them.
- No rc / init / permission / config file in either tree references
  `com.oplus.gesture` or `OplusGestureUI` (grep over the trees' `etc` and
  `config` dirs returned nothing), so there is no orphan boot trigger to neuter.

## Change 2 — hide the Settings entries (extend fix C's static RRO)

Same overlay as fix C (no second overlay, no Settings.apk edit):

| Field | Value |
|---|---|
| APK | `V2_FINAL/system_ext/overlay/StarlightSettingsOverlay.apk` |
| Package | `com.starlight.overlay.settingsupdates` (id `0x7e`) |
| Target | `com.android.settings` |
| `isStatic` / priority | `true` / `15` |
| `uses-sdk` | `34` / `34` (new — see "latent fix-C defect" below) |
| Signer | `overlay.jks` (`CN=Starlight Overlay, …`, SHA-256 `2713bcfc…a062b`) |
| Size / md5 / sha256 | 17,052 B / `b5c95b48518a10d21d5b495b89ad99dc` / `8c0d5cb6b7bf049eb9c1dd8e4aae48aeee5791d2b778b10c6a78df0a96663b24` |
| Placement | `0644 root:root u:object_r:vendor_overlay_file:s0` |

Source: `roms/coloros/fixes/system-updates-removal/src/` (same build.sh).
Resources replaced (idmap2 mapping, verified):

```
0x7f050074 -> 0x7e010000 (bool/config_show_system_update_settings)   [fix C, kept]
0x7f180110 -> 0x7e020000 (xml/gestures)                              [new, fix D]
0x7f180250 -> 0x7e020001 (xml/system_dashboard_fragment)             [fix C + D]
0x7f180251 -> 0x7e020002 (xml/system_dashboard_fragment_desktop)     [fix C + D]
0x7f180257 -> 0x7e020003 (xml/system_settings_preference)            [fix C, kept]
```

### `xml/system_dashboard_fragment*.xml`
The `gesture_settings` row (title `gesture_preference_title`, fragment
`GestureSettings`, controller `GesturesSettingPreferenceController`) is removed
from **both** dashboard XMLs. Deleting it is verified null-safe:
- `SystemDashboardFragment` (classes.dex) never calls `findPreference` for it.
- `AbstractPreferenceController.displayPreference()` uses
  `setVisible(screen, key, …)`, which null-checks `findPreference` — so the
  now-unregistered `GesturesSettingPreferenceController` is a no-op.
- `DashboardFragment.use(Class)` returns `null` only if some code calls it; no
  code calls `use(GesturesSettingPreferenceController.class)`.
The update-node hiding from fix C is preserved (3 × `isPreferenceVisible=false`
+ `searchable=false` in each dashboard).

### `xml/gestures.xml` (new overlay resource)
Removed rows (screen-off): `gesture_swipe_down_fingerprint_input_summary`,
`gesture_double_tap_power_input_summary`,
`gesture_double_twist_input_summary`, `gesture_tap_screen_input_summary`,
`gesture_prevent_ringing_summary`.

Kept unchanged: `gesture_system_navigation_input_summary`
(`SystemNavigationGestureSettings` — intentionally **not** removed, it is nav
bar mode), `gesture_one_handed` (`OneHandedSettings`), and
`gesture_power_menu_summary` (`PowerMenuSettings`) — neither is a screen-off
gesture.

Kept but hidden: `gesture_double_tap_screen_input_summary` and
`gesture_pick_up_input_summary`, with `settings:isPreferenceVisible="false"` and
`settings:searchable="false"`. Reason: `GestureSettings.onAttach()` executes
`use(PickupGesturePreferenceController.class).setConfig(...)` and
`use(DoubleTapScreenPreferenceController.class).setConfig(...)`. Removing those
nodes unregisters the controllers, `use()` returns `null`, and the page would
NPE. Both controllers are also unsupported on this device
(`config_dozePulsePickup=false`; `config_dozeDoubleTapSensorType=""`), so their
own `displayPreference()` would hide them anyway; the XML flags make it explicit.

Null-safety of the five deleted rows was checked in the decompiled target:
`GestureSettings.onAttach()` only looks up Pickup and DoubleTapScreen (both
retained). `TapScreenGestureSettings` gets its controller from its **own**
`tap_screen_gesture_settings.xml`; `PreventRingingGestureSettings` creates its
controllers in code; `DoubleTwistGestureSettings`/`DoubleTapPowerSettings` are
plain toggle pages. None of them calls `use()` on a parent-page controller, so
deleting the parent row cannot NPE those pages. The original rows already had
`settings:searchable="false"`, so no search row is lost.

### Latent fix-C defect found and fixed
The original v1.0 overlay manifest had no `<uses-sdk>`. With aapt2 2.19 and with
official build-tools 34, a manifest without uses-sdk is treated as minSdk=1 and
**every `android:*` attribute is silently stripped from linked XML**. The
deployed v1.0 APK (`097bdc49…`, backed up) therefore had no
`android:key`/`title`/`fragment`/`icon` data at all — a static RRO replacing
`system_dashboard_fragment.xml` wholesale with keyless preferences would have
broken Settings → System. Adding `<uses-sdk android:minSdkVersion="34"
android:targetSdkVersion="34" />` makes aapt2 keep the attributes; verified with
`aapt2 dump xmltree` (keys/titles/fragments now present) and
`idmap2 create` rc=0. This is the only reason the overlay hash differs from
fix C's; all other fix artifacts are untouched.

## Verification (real output)

- `ls -d V2_FINAL/system_ext/app/OplusGestureUI` → `No such file or directory`;
  backup `OplusGestureUI` is 28,993,805 B, apk md5 `2aa22155…`.
- `idmap2 create --ignore-overlayable --target-apk-path …/Settings.apk
  --overlay-apk-path …/StarlightSettingsOverlay.apk --idmap-path …` → `rc=0`;
  `idmap2 dump` → the 5 mappings above.
- `aapt2 dump xmltree` on the overlay:
  - `gesture_settings` count `0` in `system_dashboard_fragment.xml` and
    `_desktop.xml`;
  - `gesture_system_navigation_input_summary` count `1`;
  - the 5 removed row keys count `0` each;
  - `android:key`, `android:title`, `android:fragment` present on the kept rows;
  - `isPreferenceVisible=false` + `searchable=false` on the two kept-hidden rows;
  - fix C's `pref_software_update` count `0` and 3 hidden update nodes preserved.
- `zipalign -c -p 4` rc=0; `apksigner verify` rc=0.
- `find V3_MERGED V2_FINAL -newerct "2026-11-03 21:28:00" -type f` → exactly
  `V2_FINAL/system_ext/overlay/StarlightSettingsOverlay.apk` (the gesture app
  left the tree by `mv`, not by a file edit).
- Fix hashes (pre == post except the extended overlay):
  - #1 `ebd777d6…` V3 `my_product/build.prop`
  - #2 `9684a491…` `dms-hal-2-0.rc`, `c95b503e…`
    `vendor.dolby.hardware.dms@2.0-service.rc`
  - #3 `30671382…` `starlight-cts.sh`, `e3f09cfa…` `starlight-cts.rc`
  - #4 `bae56e90…` `my_product/etc/oplus_forceota_dexopt.xml`
  - #6 `b105b482…` torch sh, `acdb5584…` torch rc, `4357fccb…` torch
    privapp-permissions
  - #7 `38b3923a…` V3/V2 `compatibility_matrix.device.xml`,
    `f18c0c85…` vendor `compatibility_matrix.xml`
  - A `76bead3b…` `starlight-about.sh`, `59c51a22…` `starlight-about.rc`
  - B `831cf7a7…` `StarlightAboutOverlay.apk`; `Settings.apk` `ae1083f9…`
  - C overlay `097bdc49…` → `b5c95b48…` (intended: extended + uses-sdk fix)
- No image file under `V3_MERGED/images/` or `V2_FINAL_build/` was written.

## Orphan entries (left intentionally, harmless)

- `config/system_ext_fs_config` has 5 stale `system_ext/app/OplusGestureUI…`
  lines (lines 240–244) and `config/system_ext_file_contexts` has the matching 5
  `/system_ext/app/OplusGestureUI…` lines. mkfs.erofs ignores entries for
  missing files (same approach fix C took for its 5 removed packages).
- No new fs_config / file_contexts lines were needed: the overlay path is
  unchanged and its two lines are already present (`fs_config:4001`,
  `file_contexts:4002`).
- No stale `com.oplus.gesture` privapp-permissions / rc entry exists in the tree.

## Backup / rollback

- Backup dir: `/data/DNA/v2_work/gestures-v4-backup-2026-11-03/`
  - `OplusGestureUI/` (APK + oat, same inode tree, not deleted)
  - `StarlightSettingsOverlay.apk.before` (fix C v1.0, md5 `097bdc49…`, 25,715 B)
- Rollback:
  1. `mv /data/DNA/v2_work/gestures-v4-backup-2026-11-03/OplusGestureUI
     /data/DNA/DNA_V2_FINAL/system_ext/app/OplusGestureUI`
  2. `cp …/StarlightSettingsOverlay.apk.before
     /data/DNA/DNA_V2_FINAL/system_ext/overlay/StarlightSettingsOverlay.apk`
     (then chown root:root, chmod 0644, chcon vendor_overlay_file if desired)
  3. The source changes are in `roms/coloros/fixes/system-updates-removal/src/`;
     revert the two dashboard lines and remove `src/res/xml/gestures.xml` if a
     source-level rollback is wanted.
- No Settings.apk change to revert.

## Caveats

- Not boot/DSU tested. The live device runs the main ColorOS OS, not the V3
  image, so on-device UI is not evidence. The static RRO path is the same one
  fix B relies on; the idmap is regenerated on first boot.
- Because `com.oplus.gesture` is deleted, any OPPO Settings/SystemUI intent that
  targeted `com.oplus.action.ScreenOffGestureList` /
  `AONGestureMenuActivity` now resolves to nothing. The only Settings entry that
  did so (`gesture_settings`) is removed with this fix; no other caller exists in
  the trees.
- The gesture page can still be reached only if some other component launches
  `com.android.settings.gestures.GestureSettings` directly (no manifest entry
  exists for it). If reached, it shows nav-bar / one-handed / power-menu with no
  screen-off rows and no crash (the two code-referenced nodes are retained).
- Settings.apk still contains the sub-page activities/aliases for
  `DoubleTapPowerSettings`, `TapScreenGestureSettings`, etc. (e.g.
  `com.android.settings.Settings$GestureNavigationSettingsActivity` and the
  fragment activity entries at manifest lines ~10323/10333). Removing those
  would require patching/re-signing Settings.apk, which this fix deliberately
  avoids. They are no longer linked from the dashboard or `gestures.xml`, and
  the backing `com.oplus.gesture` app is gone, so they are inert/inaccessible
  from the normal UI.
- `product/overlay/SettingsResCommon_Sys.apk` also targets `com.android.settings`
  but does not overlay `xml/gestures` or either dashboard XML; our static
  overlay priority 15 has no competing mapping for these resources.
