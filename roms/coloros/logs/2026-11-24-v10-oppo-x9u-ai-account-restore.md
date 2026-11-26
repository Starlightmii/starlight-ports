# V10 × Oppo Find X9 Ultra donor — AI + account service restore (2026-11-24)

Live device `dd89fda1` — V10 ColorOS 17 (`CP2A.260605.016 Starlight build`, `sweetin`).
Donor: `roms/coloros/base/108a920669ac416ea67ea492150575d9.zip` — OPPO PMA120 / OP61BDL1
ColorOS 17 **domestic (CN)** payload, `ro.oplus.image.my_stock.type=domestic_OPPO`,
my_stock dated 2026-09-30. Payload v2, 65 partitions.

No flash, reboot, fastboot, wipe, format, image repack, `/system`/`system_ext`/`product`/`my_stock`
write, SELinux change, or KSU/LSPosed/Magisk/Zygisk module. Display/cutout state untouched.

## 1. Source handling (read-only, targeted)

`payload-dumper-go` (at `/home/starlight/go/bin/`) reads the signed ZIP directly — `payload.bin`
was never extracted from the ZIP. Partitions were dumped **one at a time** into
`/tmp/opencode/x9u-donor/img/`, mounted read-only with `erofsfuse`, and only the target APK
directories were copied out to `/tmp/opencode/x9u-donor/apk/`:

| Partition | Image size | Purpose |
|---|--:|---|
| `system` | 996 MB | checked for AICore / ASI / Gemini / Lens — none present (generic AOSP only) |
| `system_ext` | 934 MB | DeepThinker, CloudAccService, Credential, OwkService, Atlas, SubsystemApp |
| `product` | 160 MB | symlink-style mirror of my_product (no extra AI apps) |
| `my_product` | 1.5 GB | AICallAssistant, OVoiceManagerService, AONService, GmsCore |
| `my_stock` | 4.4 GB | AIUnit, AIMemory, AIWriter, AISeal, AIWidgets, Matrix, dmp, Metis, SceneService, SpeechAssist, **account/cloud/tas**, PhoneManager |

Temporary note: to fit the 4.4 GB `my_stock` image inside the `/tmp` tmpfs user quota, the previous
session's scratch tree `/tmp/opencode/dnaapks` (5.7 GB of APKs extracted from the DNA archive) was
**moved** — not deleted — to
`/run/media/starlight/Windows-SSD/v10/tmp-dnaapks`. It can be moved back or re-extracted at will.

## 2. Installed (4)

| Package | Version | APK source member | Verification |
|---|---|---|---|
| `com.oplus.account` | CN_10.00.114_74460cb (1000114) | `my_stock/priv-app/KeKeUserCenterAccount` | `pm path` → `/data/app/~~doRLOJh…/base.apk`; process running (pid 24415) |
| `com.heytap.cloud` | 11.0.24 (110024) | `my_stock/app/CloudService` | `pm path` → `/data/app/~~FK2CP6D…/base.apk`; installed, not launched |
| `com.heytap.tas` | 5.50.9 (550095) | `my_stock/app/TasWallet` | `pm path` → `/data/app/~~dDbfcPD…/base.apk`; installed, not launched |
| `com.heytap.speechassist` | 13.2.0 | `my_stock/priv-app/HeyTapSpeechAssist` | installed, then **disabled-user** (see §6) |

```
$ adb install -r KeKeUserCenterAccount.apk  -> Success
$ adb install -r CloudService.apk           -> Success
$ adb install -r TasWallet.apk              -> Success
$ adb install -r HeyTapSpeechAssist.apk     -> Success
```

`com.oplus.account` is the Heytap user-centre app: it exposes `UserCenterContentProvider`
(`com.usercenter.action.provider.TOKEN_SAFE`), `uc.action.phonemanager.SERVICE`
(`PhoneManagerService`), `CloudSyncService` and the MCS push service. It uses its own content
provider, not Android `AccountManager`, so no new entry appears in `dumpsys account` (that list still
shows only Google/Microsoft/calendar authenticators — expected).

## 3. Enabled (1) — Phone Manager launcher entry

`com.coloros.phonemanager` **was already installed at exactly the donor version** (17.6.8 /
1700006008, 103 MB, `/my_stock/priv-app/PhoneManager`), so nothing needed restoring. Its launcher
entry is an `activity-alias` (`com.oplus.phonemanager.FakeActivity` → `FakeActivity2`) whose
`android:enabled` is a **resource boolean**, so the icon was hidden and
`cmd package query-activities … LAUNCHER` returned nothing.

```
$ adb shell pm enable --user 0 com.coloros.phonemanager/com.oplus.phonemanager.FakeActivity
Component {com.coloros.phonemanager/com.oplus.phonemanager.FakeActivity} new state: enabled

$ adb shell cmd package query-activities --brief -a android.intent.action.MAIN -c android.intent.category.LAUNCHER | grep phonemanager
com.coloros.phonemanager/com.oplus.phonemanager.FakeActivity

$ adb shell monkey -p com.coloros.phonemanager 1
Events injected: 1
$ adb shell dumpsys window | grep mCurrentFocus
mCurrentFocus=Window{4de48e2 u0 com.coloros.phonemanager/com.oplus.phonemanager.FakeActivity2}
```

Phone Manager now resolves for the launcher and its UI opens. Revert:
`pm disable --user 0 com.coloros.phonemanager/com.oplus.phonemanager.FakeActivity`.

## 4. Already present — AI set left untouched (no downgrades)

| Package | Live V10 | Donor X9U | Action |
|---|---|---|---|
| `com.oplus.aiunit` | 17.0.36 | 17.0.31 | live newer — skip |
| `com.oplus.aimemory` | 17.3.302 | 17.2.12 | live newer — skip |
| `com.oplus.aiwriter` | 17.0.42 | 17.0.42 | equal — skip |
| `com.oplus.aiseal` | 17.0.15-a0f10af | 17.0.15-a0f10af | equal — skip |
| `com.oplus.aiwidgets` | 17.0.2 | 17.0.2 | equal — skip |
| `com.oplus.aicall` | 17.7.13 | 17.7.13 | equal — skip |
| `com.aiunit.aon` | 17.0.06 | 17.0.06 | equal — skip |
| `com.oplus.ovoicemanager` | 16.1.16 | 16.1.16 | equal — skip |
| `com.oplus.ovoicemanager.wakeup` | 17.0.126oplusFull | 17.0.126oplusFull | equal — skip |
| `com.oplus.deepthinker` | 17.0.0 | 17.0.0 | equal — skip |
| `com.oplus.matrix` | 17.510.20 | 17.3.0 | live newer branch — skip |
| `com.oplus.metis` | 17.31.439 | 17.31.439 | equal — skip |
| `com.coloros.sceneservice` | 17.9.10 | 17.9.10 | equal — skip |
| `com.coloros.assistantscreen` | 17.0.56 | 17.0.48 | live newer — skip |
| `com.oplus.dmp` | 17.18.30 | 17.17.50 | live newer — skip |
| `com.oplus.acc.gac` | 17.0.1 | 17.0.1 | equal — skip |
| `com.oplus.credential` | 2.4.2_94884c4_260715 | 2.4.2_94884c4_260715 | equal — skip |
| `com.oplus.owkservice` | 17.0.1 | 17.0.1 | equal — skip |
| `com.oplus.atlas` | 17.0.1 | 17.0.1 | equal — skip |
| `com.oplus.subsys` | 17 | 17 | equal — skip |
| `com.oplus.smartengine` | 13.00.05 | 13.00.05 | equal — skip |
| `com.oplus.ether` / `com.oplus.owork` | 17.0.1 / 17.4.8 | same | equal — skip |
| `com.coloros.floatassistant` | 17.1.14 | 17.1.14 | equal — skip |
| `com.oplus.thirdkit` | 5.4.2 | 5.4.2 | equal — skip |
| `com.oplus.pantanal.ums` | 17.20.25 | 17.20.25 | equal — skip |
| `com.oplus.obrain` | 17.0.21 | (non_overlay/app/OBrain) | present — skip |
| `com.oplus.aiassistant` (Mind Pilot) | 17.5.18 | not in donor tree | data app — skip |
| `com.oplus.vip` (KeKeUserCenter) | 99.03.0 | 99.03.0 | equal — skip |
| `com.heytap.openid` | 5.1.6 | 5.1.6 | equal — skip |
| `com.coloros.activation` | 17.1.4 | 17.1.4 | equal — skip |
| `com.oplus.pay` | 8.3.5.0 | 8.3.5.0 | equal — skip |
| `com.google.android.aicore` | 0.stub.oem.stub_aicore_20260302.01_RC00.877448964 | **absent from CN donor** | skip |
| `com.google.android.as` (ASI_Features) | C.5.playstore.oemfull.948771517 | **absent** | skip |
| `com.google.android.apps.bard` (Gemini) | 1.0.946899233 | **absent** | skip |
| `com.google.android.apps.lens` | absent | **absent** | not available in this donor |

## 5. Not installed — donor content deliberately excluded

- `my_stock/del-app/*` (34 dirs: PhoneManagerLite, OcrScanner, OppoTranslation, OPPOStore,
  KeKeThemeSpace, Music, Calendar, FileManager, Clock, …) — these are the donor's own del-app
  removals; installing them would re-add CN bloat the port already dropped.
- `my_stock/etc/aisubsystem/Plugin/plugin-*` CN AI plugins and `my_region` AI plugins — CN-only.
- RRO/overlay APKs (`overlay/*`, `product_overlay/*`) — excluded by rule.
- `OplusCamera`, camera extensions, ODM/vendor HAL APKs — device-specific.

## 6. Blocked / non-functional (1)

| Package | Failure | Cause |
|---|---|---|
| `com.heytap.speechassist` | `java.lang.UnsatisfiedLinkError: dlopen failed: library "libspeech-cipher.so" not found` (9 crashes logged, 16:48–17:0x) | The APK contains **no** `lib/` entries; its 68 `.so` files ship as a sibling `lib/` dir in the donor partition (`libspeech-cipher.so`, `libbreeno_vad.so`, …). A data-app install cannot see them, and pushing them into a system lib dir is out of scope. |

Handled reversibly: `pm disable-user --user 0 com.heytap.speechassist` → `new state: disabled-user`
(stops the crash loop; re-enable with `pm enable --user 0 com.heytap.speechassist`, or bake the app +
`libspeech-cipher.so` into `my_stock` at build time to make it work).

No `BAD_SHARED_USER_ID` failure occurred in this round — `com.oplus.account`, `com.heytap.cloud`,
`com.heytap.tas` all declare no `sharedUserId` and installed cleanly as data apps.

## 7. Verification

```
$ adb shell pm list packages -d
package:com.oplus.remotecontrol        (owner debloat)
package:com.oplus.consumerIRApp        (owner debloat)
package:com.coloros.systemclone        (owner debloat)
package:com.heytap.speechassist        (added this task — missing native lib)
package:com.oplus.ohome
package:com.google.android.gms.supervision
package:com.android.virtualization.terminal
package:com.android.nfc
package:com.coloros.operationManual    (owner debloat)

$ adb shell pm list packages | wc -l   -> 475
$ adb shell pm list packages -u | wc -l -> 475
```

Crash buffer since the installs: only `com.heytap.speechassist` (handled) and the pre-existing
`com.coloros.weather2` loop (`libprivate-constants-v3.so` missing — present before this task).
No crashes from `com.oplus.account`, `com.heytap.cloud`, `com.heytap.tas` or Phone Manager.

Package-count note: 472 → 475 = +4 installs, −1 external removal. `com.oneplus.backuprestore`
disappeared from the device during the session (it is in neither `pm list packages` nor `-u`); it was
not touched by this task's commands.

## 8. Manual steps left for account login (not automatable here)

1. Settings → Account & Sync (账号与同步) → Add account → **OPPO / OnePlus account**; the entry is
   served by `com.oplus.account` (`UserCenterContentProvider`), which is installed and running.
2. If the entry is missing, `adb shell am start -a android.intent.action.VIEW -d "oplus://account"` or
   open Phone Manager → account card; `com.oplus.account` exposes `uc.action.phonemanager.SERVICE`
   for Phone Manager.
3. Sign-in requires network + the CN region endpoint; **no region/timezone was forced** and GMS data
   was not touched. If the login flow reports a signature/permission error, that is the expected
   limitation of a data-app install of a priv-app (would need baking into `my_stock`).
4. Reboot is **not** required for any change above; `pm` changes are live.

## 9. Final counts

| Bucket | Count |
|---|--:|
| Installed (data apps) | **4** |
| Enabled (component) | **1** |
| Blocked / non-functional | **1** (`com.heytap.speechassist`, disabled) |
| Already present, untouched | 36 AI/account/support packages (table §4) |
| Skipped (excluded donor content) | del-app 34 dirs, CN AI plugins, overlays, camera/HAL |
| Live packages before → after | 472 → 475 |

## 10. Confirmations

- No flash / fastboot / reboot / wipe / format / repack; no system or vendor partition write.
- No KSU / LSPosed / Magisk / Zygisk module; no `adb root` remount.
- All changes are reversible package operations: `adb uninstall` (4 installs) and
  `pm disable` (Phone Manager alias) / `pm enable` (speechassist).
- Cutout/display state, SELinux, boot, super and any ZIP were not touched.
