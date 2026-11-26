# V10 global CN cleanup + AI stack — 2026-11-24

Task: move live V10 ColorOS 17 (Redmi Note 10 Pro Max, `sweetin`, device
`dd89fda1`) away from CN-only services toward a global experience, keep the AI
stack working, and re-test the account-centre brand block.

## Rules honoured

No flash / fastboot / reboot / wipe / format / repack / system push. No
KSU/LSPosed/Magisk/Zygisk **modules**. `adb root` used only for read-only
inspection plus reversible `pm disable-user` and one reverted `resetprop` test.
Display/cutout state untouched. GMS, Play Store, Gboard, telephony, Dolby,
Kaorios, account/cloud packages left enabled.

## Snapshot

| | Before | After |
|---|--:|--:|
| Installed packages | 478 | 478 |
| Disabled packages | 9 | **42** |
| Uninstalled records (`-u`) | 478 | 478 |

`pm list packages -d` diff = exactly the 33 packages below, nothing else.

## CN-only services disabled (33)

All reversible with `pm enable --user 0 <pkg>`. None is in the protected list
(GMS, Play Store, Gboard, telephony, camera, Dolby `com.oplus.audio.effectcenter`,
Kaorios `com.kousei.kaorios`, account/cloud/authenticator, AI core).

| # | Package | What it is / why CN-only |
|--:|---|---|
| 1 | `com.opos.ads` | OPPO Ads SDK (CN ad delivery) |
| 2 | `com.oplus.themestore` | `KeKeOplusThemeStore-CN` — CN theme store (only theme store in this base; no global variant in the DNA donor) |
| 3 | `com.oplus.thirdkit` | OplusThirdKit — CN third-party SDK/push bundle |
| 4 | `com.oplus.contentportal` | ContentPortal — CN content feed (launcher/lockscreen) |
| 5 | `com.oplus.appdetail` | KeKeAppDetail — CN app-market detail page |
| 6 | `com.oplus.viewtalk` | ViewTalk — CN video customer support |
| 7 | `com.oplus.ocar` | OCar — CN car connectivity |
| 8 | `com.oplus.acc.gac` | CloudAccService — GAC (Chinese car brand) integration |
| 9 | `com.oplus.postmanservice` | PostmanService — CN after-sales / repair detection |
| 10 | `com.oplus.owork` | OWork — CN enterprise IM |
| 11 | `com.oplus.owkservice` | OWork time-sync service |
| 12 | `com.oplus.travelengine` | TravelEngine — CN outbound-travel / roaming app |
| 13 | `com.oplus.beidouservice` | BeiDou helper service (CN constellation) |
| 14 | `com.oplus.phonenoareainquire` | CN phone-number area lookup |
| 15 | `com.oplus.cell.map` | CN cell-tower map |
| 16 | `com.oplus.blacklistapp` | CN blacklist feature |
| 17 | `com.oplus.trafficmonitor` | CN data-traffic monitor |
| 18 | `com.oplus.eid` | CN eID |
| 19 | `com.oppo.ctautoregist` | CN CTA auto-registration |
| 20 | `com.coloros.activation` | CN activation service |
| 21 | `com.coloros.bootreg` | CN boot registration |
| 22 | `com.coloros.codebook` | CN emergency-number codebook |
| 23 | `com.coloros.karaoke` | CN karaoke (mic) feature |
| 24 | `com.nearme.instant.card` | NearMe instant cards (CN) |
| 25 | `com.oplus.statistics.rom` | ROM telemetry |
| 26 | `com.oplus.onetrace` | OPPO telemetry |
| 27 | `com.oplus.olc` | OPPO log collector (**persistent** — see caveat) |
| 28 | `com.oplus.logkit` | Log tool |
| 29 | `com.oplus.oplussatelliteext` | Satellite extension (CN) |
| 30 | `com.oplus.rsmcsatellite` | Satellite messaging (CN) |
| 31 | `com.oplus.ttsatellite` | Satellite messaging (CN) |
| 32 | `com.oplus.bttestmode` | Bluetooth engineering test app |
| 33 | `com.oplus.nfcengineertest` | NFC engineering test app |

Restore all in one line:

```
for p in com.opos.ads com.oplus.themestore com.oplus.thirdkit com.oplus.contentportal \
 com.oplus.appdetail com.oplus.viewtalk com.oplus.ocar com.oplus.acc.gac \
 com.oplus.postmanservice com.oplus.owork com.oplus.owkservice com.oplus.travelengine \
 com.oplus.beidouservice com.oplus.phonenoareainquire com.oplus.cell.map \
 com.oplus.blacklistapp com.oplus.trafficmonitor com.oplus.eid com.oppo.ctautoregist \
 com.coloros.activation com.coloros.bootreg com.coloros.codebook com.coloros.karaoke \
 com.nearme.instant.card com.oplus.statistics.rom com.oplus.onetrace com.oplus.olc \
 com.oplus.logkit com.oplus.oplussatelliteext com.oplus.rsmcsatellite com.oplus.ttsatellite \
 com.oplus.bttestmode com.oplus.nfcengineertest; do adb shell pm enable --user 0 $p; done
```

### Named targets that do not exist on this build (nothing to disable)

`com.sohu.inputmethod.sogou*` (CN Sogou IME), `com.oplus.aiunit.plugin.pcr`,
`com.oplus.aiunit.plugin.fullsearchllm`, `com.oplus.aiunit.plugin.livephotomatting`,
`com.oplus.aiunit.plugin.cloudEntityExtraction`, `com.oplus.promoniter`,
`com.coloros.regservice`, Cota, Omacp, MDSService — **none installed** (verified
against the full 478-package list). They were already excluded by the port.

### Deliberately kept (checked, not CN-only or load-bearing)

`com.oplus.beaconlink` (it is the **InCallService** / dialer UI, despite the
name), `com.coloros.colordirectservice` (stylus + flash-notes services),
`com.oplus.cosa` (game SDK used by Game Assistant), `com.oplus.matrix`
(AgentOS service), `com.oplus.melody` (OPPO earbuds), `com.heytap.htms`
(`MSPService` push used by cloud/account), `com.heytap.mydevices` (IoT),
`com.oplus.vip` (My OPPO container), `com.oplus.nhs` (network health),
`com.oplus.vdc`, `com.oplus.ether`, `com.oplus.lfeh`, `com.oplus.appplatform`.

## AI stack — all present, all enabled, no newer donor build

Live versions equal the DNA (OnePlus 15 global donor) versions byte-for-byte in
`versionCode`; the 7 AI APKs were extracted from the donor archive to
`/tmp/opencode/ai-donor` and parsed to confirm. Nothing to install, nothing
disabled, nothing blocked.

| Item | Package | Version | State | Donor |
|---|---|---|:--:|---|
| AICore | `com.google.android.aicore` | `0.stub.oem.stub_aicore_20260302.01_RC00` | enabled | n/a (Google stub, no Nano model) |
| AIUnit | `com.oplus.aiunit` | 17.0.36 | enabled | = base |
| AIUnit AON | `com.aiunit.aon` | 17.0.06 (17000006) | enabled | 17000006 = live |
| AIMemory | `com.oplus.aimemory` | 17.3.302 (17003302) | enabled | = live |
| OBrain | `com.oplus.obrain` | 17.0.21 (17000021) | enabled | 17000021 = live |
| aiassistant | `com.oplus.aiassistant` | 17.5.18_manus | enabled | = live |
| AIWriter | `com.oplus.aiwriter` | 17.0.42 (17000042) | enabled | 17000042 = live |
| AISeal | `com.oplus.aiseal` | 17.0.15 (170000015) | enabled | 170000015 = live |
| AIWidgets | `com.oplus.aiwidgets` | 17.0.2 (1700002) | enabled | 1700002 = live |
| AndroidSystemIntelligence | `com.google.android.as` | C.5.playstore.oemfull.948771517 | enabled | n/a |
| ASI (OSS) | `com.google.android.as.oss` | 1.0.release.960885322 | enabled | n/a |
| DeepThinker | `com.oplus.deepthinker` | 17.0.0 (17000000) | enabled | 17000000 = live |
| SmartEngine | `com.oplus.smartengine` | 13.00.05 (130005) | enabled | 130005 = live |
| GoogleGemini | `com.google.android.apps.bard` | 1.0.946899233 | enabled | n/a |
| GoogleLens | `com.google.ar.lens` | 1.18.250714006 | enabled | n/a |
| Breeno Shortcuts | `com.coloros.shortcuts` | 17.7.2 (17007002) | enabled | installed earlier from Downloads |
| SearchService | `com.oplus.dmp` | 17.20.01 (17020001) | enabled | installed earlier from Downloads |
| Metis | `com.oplus.metis` | 17.32.453 (17032453) | enabled | installed earlier from Downloads |
| OSee | `com.coloros.ocrscanner` | 17.4.2 (170402) | enabled | installed earlier from Downloads |
| Mind Pilot | — | — | **absent** | not in this base or donor |

Runtime check: `com.oplus.aiunit`, `com.oplus.metis`, `com.oplus.deepthinker`
processes alive; `monkey -p com.google.android.apps.bard` → pid 9583, no crash.

`com.heytap.speechassist` (Breeno Voice, CN) remains disabled from the previous
task — its `libspeech-cipher.so` is missing from the APK (shipped as a sibling
`lib/` dir in the donor), so it cannot be enabled without a baked install.

## Account centre — runtime brand test (FAILED, revert clean)

Exact props on the device (all `Redmi`):

```
ro.product.brand            = Redmi
ro.product.system.brand     = Redmi
ro.product.vendor.brand     = Redmi
ro.product.odm.brand        = Redmi
ro.product.product.brand    = Redmi
ro.product.bootimage.brand  = Redmi
ro.product.system_ext.brand = Redmi
```

Test performed (2026-11-24 17:46):

```
am force-stop com.oplus.account
/data/adb/ksu/bin/resetprop ro.product.brand ONEPLUS     # getprop -> ONEPLUS
am start -n com.oplus.account/com.platform.account.userinfo.ui.AcUserCenterActivity
→ mCurrentFocus = com.oplus.account/com.heytap.msp.sdk.brand.BrandEnvActivity
→ same "cannot work on this device" dialog, account activity still self-finishes
resetprop ro.product.brand Redmi                          # getprop -> Redmi
am force-stop com.oplus.account
```

**Result: still blocked.** Reason: `android.os.Build` is a preloaded class
initialised inside **zygote** at boot; `Build.BRAND` is captured there and
inherited by every forked app process. A runtime `resetprop` (or `setprop`)
changes the property area but not the already-initialised `Build.BRAND`, so
`md5(Build.BRAND)` in `com.heytap.msp.sdk.brand.a.a` still sees `Redmi`.

**Therefore the account centre is baked-only.** The fix must set the brand
before zygote starts, i.e. in the image:

- `ro.product.brand`, `ro.product.system.brand`, `ro.product.vendor.brand`,
  `ro.product.odm.brand`, `ro.product.product.brand`,
  `ro.product.bootimage.brand`, `ro.product.system_ext.brand` = `OPPO` or
  `ONEPLUS` (whitelist hashes: `OPPO` 67843bc0…, `REALME` 60c89617…,
  `ONEPLUS` 5836b6c1…, one unknown alias aa322c17…).
- This is a **global identity change**; it was tested and reverted, not applied.
  Owner decision required before baking.

Alternative baked fix: patch `com.heytap.msp.sdk.brand.a.a` to always return
true and re-sign — rejected for now because `com.oplus.account` serves
signature-protected account AIDL/tokens to other OPPO apps.

## Verification after cleanup

| Check | Result |
|---|---|
| `pm list packages -d` | 9 → **42** (exactly the 33 listed) |
| Disabled packages still running | only `com.oplus.olc` (PERSISTENT; process survives disable, will clear on next boot) |
| `logcat -d -b crash` | **0** entries |
| Settings launch | pid 4138, focused, no crash |
| Play Store launch | pid 13808, no crash |
| Gemini launch | pid 9583, no crash |
| GMS / Play / Gboard / Phone / Dolby / Kaorios / account / cloud / tas / openid | all present and enabled |
| AI packages disabled | none |
| Telephony | stack intact; `gsm.sim.state=ABSENT`, service OUT_OF_SERVICE — no SIM inserted (pre-existing, unrelated) |
| Brand props after test | all `Redmi` (verified) |

## Caveats

- `com.oplus.themestore` is the **only** theme store in this base
  (`KeKeOplusThemeStore-CN`). With it disabled, Settings' Themes entry may be
  hidden or show an error. Restore with `pm enable --user 0 com.oplus.themestore`
  if the owner wants themes back before a global store is baked.
- `com.oplus.olc` is flagged `PERSISTENT`; its process (pid 8491, parent 907)
  keeps restarting even while the package is disabled. It will disappear on the
  next reboot. Package state is `disabled-user`.
- `com.google.android.aicore` is a stub build (no Gemini Nano model) — expected
  on non-Pixel hardware; Gemini app uses cloud inference.
- `com.coloros.activation` and `com.oppo.ctautoregist` are CN activation /
  registration services. If a future account/cloud fix needs them, restore with
  `pm enable --user 0 <pkg>` — nothing else was changed to compensate.
- No reboot, no flash, no image change; everything above is live and reversible.

## Final counts

- CN-only packages disabled: **33** (total disabled 9 → 42)
- AI stack: **19 present + enabled**, 0 installed, 0 blocked, 1 absent (Mind Pilot)
- Account centre: **blocked** (baked-only brand change; runtime test reverted)
- Packages: 478 (unchanged)
