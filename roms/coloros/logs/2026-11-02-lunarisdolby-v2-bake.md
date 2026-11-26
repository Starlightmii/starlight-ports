# LunarisDolby v2.0 bake-in — 2026-11-02

## State
task: lunarisdolby-v2-bake
status: done (device tree patched; not rebooted, not flashed)
last_verified: 2026-11-02 ~10:40 IST — `unzip -t` OK, 4 files in tree with matching sha256,
  modes 0644 root:root, labels verified with `ls -Z`, config coverage 1/1 each, `du -sk` recorded.
tree: /data/DNA/DNA_V2_FINAL (adb serial dd89fda1, adb shell uid=0)
source: `My Collected data/LunarisDolby [Port v2.0].zip` (authoritative; loose LunarisDolby.apk NOT used)
next_step: boot test on a DSU/flash build; nothing else in this task.

## Log
- Source zip sha256 `941a611e6f9f6b761c864ea933a074db7f4abaedca8b343c5af4ae648128b9bd`,
  size 14,575,011 B. `unzip -t` -> "No errors detected", 18 entries.
- Extracted to /tmp/opencode/lunaris/zip. File sha256:
  - `system/product/priv-app/LunarisDolby/LunarisDolby.apk` 47,835,220 B
    -> `25efb4f8ed504421b4ffbb8d88245d2748d0fe03d9f404f2faaee4d2ba1663fd`
  - `system/vendor/etc/dolby/dax-default.xml` 90,261 B
    -> `794964eedb9239fbf6670a49eb9893e97be5c057d296f67d6aad9dfacffd80e0`
  - `system/product/etc/permissions/privapp-permissions-dolby.xml` 217 B
    -> `4665ec9446e748b9c5beed60112adde5c49817c40766e24dde97827834d5f284`
  - `system/product/etc/sysconfig/hiddenapi-whitelist-dolby.xml` 120 B
    -> `f30b0d1a9c94abf24cd61edeeb18a3dab65cf4b46336dcbe1074dc0028e6bdf9`
- apktool 2.9.3 decode of the zip APK: package `org.lunaris.dolby`,
  versionName `v2.0.0`, versionCode `33`, minSdk `33`, targetSdk `37`, compileSdk `37`.
- App components: `org.lunaris.dolby.service.DolbyEffectService`,
  `AppProfileMonitorService`, `DolbyNotificationListener`, `tile.DolbyTileService`,
  `ui.DolbyActivity` (MAIN/LAUNCHER + DISPLAY_AUDIO_EFFECT_CONTROL_PANEL, settings
  category `ia.sound`), `BootCompletedReceiver`. No `com.dolby`/`daxservice` package.
- Declared signature|privileged permission: only `PACKAGE_USAGE_STATS`
  (`dumpsys package` -> `prot=signature|privileged|development|appop|retailDemo`).
  It is allowlisted by the zip XML. Other declared perms are normal or signature-only
  (BIND_NOTIFICATION_LISTENER_SERVICE=signature, QUERY_ALL_PACKAGES=normal, etc.),
  so no other privapp entry is required. **No missing privileged permission.**
- hiddenapi whitelist: `<hidden-api-whitelisted-app package="org.lunaris.dolby"/>`,
  package matches the APK.
- Dolby service pairing verified:
  - APK references effect UUID `9d4921da-8225-4f29-aefa-39537a04bcaa`.
  - `/vendor/etc/audio_effects.xml:106` registers `<effect name="dap" library="dap"
    uuid="9d4921da-8225-4f29-aefa-39537a04bcaa"/>`, library `libhwdap.so`.
  - `libhwdap.so` connects to the Dobly native service; vendor ships
    `vendor.dolby.hardware.dms@2.0-service` (+ VINTF manifest + init rc).
  - `vendor/lib64/libdlbdsservice.so` hardcodes `/vendor/etc/dolby/dax-default.xml`
    (confirmed with `strings`). New dax file is placed at exactly that path.
  - Zip dax is format_version 3.4 (old file in tree was 3.3, 85,045 B, backed up).
- Branding (resources only, no code): in 7 locales' `strings.xml`
  - `dolby_title`: `Dolby Atmos` -> `LunarisDolby · Starlight`
  - `dolby_notification_listener_label`: `Dolby Atmos Service` -> `LunarisDolby · Starlight Service`
  - classes.dex/classes2.dex/classes3.dex sha256 unchanged after rebuild;
    `res/values/public.xml` identical (all resource IDs preserved).
  - Rebuilt with apktool, `zipalign -p 4`, signed with
    `/home/starlight/.cache/work/keys/overlay.jks` (alias overlay, CN=Starlight Overlay).
    `apksigner verify` -> Verified, v3 scheme, 1 signer.
  - Signed APK: 37,189,305 B, sha256
    `2e719472e488ba4f6d970dc70782b7183704769db698e03f6fc3d2a62b8f2fdd`.

## Files in tree (all sha256 match the source/signed artifacts)
| Path (under /data/DNA/DNA_V2_FINAL) | Mode | Owner | SELinux |
|---|---|---|---|
| product/priv-app/LunarisDolby | 0755 | root:root | u:object_r:system_file:s0 |
| product/priv-app/LunarisDolby/LunarisDolby.apk | 0644 | root:root | u:object_r:system_file:s0 |
| product/etc/permissions/privapp-permissions-dolby.xml | 0644 | root:root | u:object_r:system_file:s0 |
| product/etc/sysconfig/hiddenapi-whitelist-dolby.xml | 0644 | root:root | u:object_r:system_file:s0 |
| vendor/etc/dolby | 0755 | root:root | u:object_r:vendor_configs_file:s0 |
| vendor/etc/dolby/dax-default.xml | 0644 | root:root | u:object_r:vendor_configs_file:s0 |

Label note: the task parenthetical said `vendor_file:s0` for vendor/etc/dolby, but
`plat_file_contexts:388` assigns `/(vendor|system/vendor)/etc(/.*)?` to
`vendor_configs_file`, the pre-existing `config/vendor_file_contexts` entries for
`/vendor/etc/dolby` also use `vendor_configs_file`, and all other `/vendor/etc/*`
files carry that label. `vendor_configs_file:s0` is therefore the sibling-matching,
policy-correct label and was used. No `vendor_file:s0` override was added.

## Config updates (/data/DNA/DNA_V2_FINAL/config/)
- product_fs_config: +4 (priv-app dir 0755, apk 0644, 2 XMLs 0644).
- product_file_contexts: +4 (`system_file:s0`).
- vendor_fs_config / vendor_file_contexts: `vendor/etc/dolby` and
  `vendor/etc/dolby/dax-default.xml` already present (1 entry each, correct modes
  and `vendor_configs_file:s0`); duplicates from the append were removed. Final
  coverage check: each of the 6 new paths has exactly 1 fs_config and 1 file_contexts
  entry, 0 duplicates.
- Backups: `/data/DNA/v2_work/lunarisdolby-backup-2026-11-02/`
  (old dax-default.xml sha256 `75422049664469ed8eaccb887edc04b11df185c1f8f18d092006a6ee9b3ffcf0`,
  plus pre-edit copies of the 4 config files).

## Final
- `du -sk /data/DNA/DNA_V2_FINAL` -> `10370751` (previous 10334379, +36372 KiB).
- device uptime 117696 s, `sys.boot_completed=1`; no reboot, no flash performed.
- `pm path org.lunaris.dolby` -> empty (not installed as data app), so no signature
  collision with an existing user copy on this boot.

## Risks / follow-up
- Not boot-tested (reboot forbidden). The app is a priv-app with a Starlight signature;
  a clean boot must confirm PMS accepts it and the existing vendor DAP effect is visible.
- The zip contains no `com.dolby.daxservice` APK. The vendor DMS HAL + `libhwdap.so`
  are the service side; if the UI reports "effect not available", the next step is to
  inspect logcat for the DAP UUID and the dms HAL, not to add a second service.
- `dax-default.xml` moved 3.3 -> 3.4 (v2.0 module). Revert = copy the backup file back.
- APK was rebuilt with apktool, so resources were recompressed (37 MB vs original
  47 MB); dex bytes and resource IDs are identical. Signature scheme is v3 only
  (apksigner default for minSdk 33); fine for Android 17.

Repo record: `roms/coloros/fixes/lunarisdolby-v2/` (`manifest.yaml`, `revert.sh`,
`files/` with the two small XMLs). Revert restores the pre-edit configs from
`/data/DNA/v2_work/lunarisdolby-backup-2026-11-02/config/` and the 3.3 dax file.
