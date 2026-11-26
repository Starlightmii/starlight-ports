# ColorOS 17 v2 — Feature decisions (FROZEN)

Task: **V2-03 feature gate freeze** · Owner: OpenCode (ds-flash) · Date: 2026-11-19
Status: **FROZEN — 309/309 rows decided, 0 ASK.**
Donor: `/data/DNA/DNA_coloros_17_one_plus_15` — `CPH2747_17.0.1.201(EX01)`, ColorOS 17 / Android 17
(global), OnePlus 15 / SM8850.
Authority: `goal-v2.md` §3, §4, §7, §11, §13, §14, §15 + the V2-03 task rules. Gate procedure:
`sweet-rom-porting/references/12-feature-inventory-and-owner-decisions.md:3` (nothing is removed
without an owner decision; undecided rows stay as the donor shipped them).

## How this inventory was produced

The phone has no `python3`, so `feature_inventory.py` was **not** run. Instead the donor tree was
scanned read-only with `adb root`:

```
adb shell "su -c 'for p in system system_ext product my_product my_stock; do
  for k in app priv-app non_overlay/app non_overlay/priv-app del-app del-app-pre; do
    b=/data/DNA/DNA_coloros_17_one_plus_15/$p/$k; [ -d "$b" ] || continue
    for d in "$b"/*; do [ -d "$d" ] || continue
      s=$(du -sm "$d"|cut -f1); echo "$p/$k $(basename "$d") $s"; done; done; done'"
```

Notes:
- The donor `system/` partition has **no** `app/` or `priv-app/` directories (verified); ColorOS
  keeps apps in `system_ext`, `product`, `my_product`, `my_stock`. §13's "system 61 APKs" is an
  APK-file count, not a directory count.
- `system/my_*` are **empty mount-point dirs** (0 entries each, verified) — the real `my_*` content
  is in the top-level `my_*` trees.
- Sizes are `du -sm` MiB per app directory, rounded up. Summing 297 rounded rows can exceed a
  partition total by up to ~0.5 MB per row; treat totals as ±150 MB.

## Decision vocabulary

| Decision | Meaning |
|---|---|
| `KEEP` | Ship from the donor as-is (may be modified later by a feature fix). |
| `REMOVE` | Do not ship. |
| `REPLACE:<what>` | Drop the donor app, ship the named replacement. |
| `ADD:<what>` | Not donor content; bake it in. |
| `SKIP` | Donor source not ported at all (partition/image level). |

## Summary

| Bucket | Rows | Size MB (uncompressed / source) | Share of scanned |
|---|--:|--:|--:|
| **KEEP** | 241 | **5,598** | 59.4 % |
| **REMOVE** | 52 | **3,249** | 34.5 % |
| **REPLACE** (donor source freed) | 4 | **572** | 6.1 % |
| **SKIP** (not ported) | 7 | 4,868 | — |
| **ADD** (baked) | 5 | 95 | — |
| **Total decision rows** | **309** | 9,419 scanned + 4,963 skipped/added | — |

Partition split of the 297 scanned app rows:

| Partition | Rows | KEEP | REMOVE | REPLACE |
|---|--:|--:|--:|--:|
| system_ext | 122 | 780 + 361 = 1,141 MB | 169 + 38 = 207 MB | — |
| product | 7 | 8 MB | — | — |
| my_product | 68 | 1,285 MB | 1,837 MB | 268 MB |
| my_stock | 100 | 3,164 MB | 1,205 MB | 300 MB |

## Comparison with goal §14 / §15

| Metric | Goal estimate | Measured here | Verdict |
|---|---|---|---|
| Donor total size | ≈16 GB extracted (§14:322-323) | app dirs 9,419 MB + non-app ≈7 GB (odm 4,035, vendor 810, system core 1,195, region 117, …) | consistent |
| Biggest APKs | OppoGallery2 394, Velvet_CTS 332, Browser 311, Settings 280 … (§14:333-336) | 401, 321, 300, 280 … | ±5 % block rounding; ranking identical |
| Headroom-fill set | 219.8 MB (§15:373-379) | **221 MB** = system_ext 150 + del-app 71 | +1.2 MB rounding |
| Final packed size | ≈8.90 GB of 9.12 GB, ~220 MB margin (§15:383) | **not measured** (no images built in V2-03) | must be measured at V2-09 with `mkfs.erofs` |
| Removal lever | "heavy trimming mandatory" (§14:323-324) | **3,249 MB uncompressed** removed | this is what creates the margin |

Discrepancies / notes:
1. §14 sizes run 2–5 % **above** `du -sm` for most big APKs (Gallery and Camera are 1–2 % below) —
   different measurement basis, no decision changes.
2. §15's 219.8 MB vs 221 MB measured is per-app rounding (`du -sm` rounds each dir up).
3. §15's 8.90 GB / 220 MB margin is an **estimate**. Kept apps alone are 5,598 MB uncompressed;
   the final number depends on the EROFS ratio actually achieved (09-size-and-packing.md:14 uses
   0.55 as a rough figure) and on new vendor (1,427 MiB ext4) + cust (1,024 MiB). Measure at V2-09.
4. The del-app sweep is **8 apps / 842 MB**, not 12 / 913: four del-app entries
   (BackupAndRestore, OPForum, OPWidget, RiderMode = 71 MB) are restored per §15.
5. `GoogleVelvet_CTS` (321 MB) is removed by owner rule; Circle-to-Search (CTS) is baked into
   SystemUI/framework instead (§4:55, §15:401-402). Risk: CTS may resolve only inside Velvet —
   verify in V2-07, re-add Velvet if CTS breaks.
6. **Camera gap:** `OplusCamera` is removed and this freeze adds no camera app. V8 shipped LMC84
   GCam; V2-07 must bake a camera (LMC84 or Aperture) or the ROM ships with no camera app.
7. **NFC / Quick Share / torch have no donor app dirs:** only `NfcEngineerTest` existed (REMOVEd);
   Quick Share is GMS Nearby (§14:350-351); torch is SystemUI/framework code (§15:401-402).

## Rule → decision map (coverage check)

| Rule (task / goal) | Rows |
|---|---|
| AI core locked (§4:77-79, §13:304) | AIMemory, AIUnit, AIWriter, AISeal, aiassistant, dmp, AICore, AICallAssistant, AndroidSystemIntelligence_Features, DeepThinker, OBrain — KEEP |
| GMS / Play / Gboard / Gemini / Lens (§4:56-58, §13:301) | GmsCore, Phonesky, GoogleServicesFramework, SetupWizard, LatinImeGoogle, GoogleGemini, GoogleLens + the rest of the GMS stack — KEEP |
| Basic COS apps (§13:305) | Clock, Calculator2, OppoCompass2, Contacts, InCallUI, OppoGallery2, FileManager, PhoneManager, Melody, OppoWeather2, OplusScreenRecorder, SecurePay, SmartSideBar, Wallpapers, Keyguard*/WallpaperChooser — KEEP |
| IMS / telephony / Wi-Fi-BT (§15 #5) | ims, ImsDataChannelService, TeleService, Telecom, TelephonyProvider, MmsService, qcrilmsgtunnel, Stk, EuiccGoogle, QtiTelephonyService, CarrierConfig, WfdService — KEEP |
| Connectivity / cast / Quick Share / Android Auto (§13:306) | AndroidAutoStub, HeyCast, CrossDeviceServicesStub, LinktoWindows, OShare, OPSynergy, OplusNearComm — KEEP |
| Headroom fill (§15:373-379) | AccessibilityMenu, HTMLViewer, OplusMultiApp, OplusEyeProtect, UXDesign, SafeCenter, DFS, NotificationCenter, OPWidget, BackupAndRestore, OPForum, RiderMode — KEEP |
| Torch / Quick Share (no app dir) | torch = SystemUI/framework patch; Quick Share = GMS Nearby — no donor row to decide (§14:350-351) |
| Remove list (§13:303, V2-03 rules) | Velvet_CTS, Maps, Gmail2, Photos, YouTube, Meet, GPay3, GoogleWallet, Chrome64, CalendarGoogle, GoogleDialer→REPLACE, Messages→REPLACE, OplusCamera, Browser→REPLACE, Facebook trio, OplusGames, KeKeThemeSpace, KeKeUserCenter, Cota, Omacp, MDSService, OTA/SystemAppUpdateService/SAUHelper, OplusGestureUI, NfcEngineerTest, NtnSat/TTSat/Rsmc, atfwd, UpgradeGuide, PostmanService, NewSoundRecorder, engineer camera/mode/network, NFC services — REMOVE |
| Skip list (§3:39-43) | donor odm/vendor wholesale, dlkm, firmware, boot images, my_bigball/my_heytap/my_carrier/my_engineering, calendar port — SKIP |
| Add list (§4, §5, §7) | Starlight Lunaris Dolby, Kaorios 2.0.6.2, CTS, About banner, Starlight 1.0 identity — ADD |

---

## Full decision table


### system_ext (122 rows)

| Feature/App | Source | Size MB | Decision | Reason |
|---|---|--:|---|---|
| AccessibilityMenu | system_ext/app | 3 | KEEP | §15 headroom fill |
| Athena | system_ext/app | 4 | KEEP | system service/plugin; not on removal list — gate default KEEP |
| BTtestmode | system_ext/app | 1 | KEEP | system service/plugin; not on removal list — gate default KEEP |
| Battery | system_ext/app | 29 | KEEP | system service/plugin; not on removal list — gate default KEEP |
| CertInstaller | system_ext/app | 3 | KEEP | system service/plugin; not on removal list — gate default KEEP |
| CrsVcrbtSwitch | system_ext/app | 2 | KEEP | system service/plugin; not on removal list — gate default KEEP |
| EidService | system_ext/app | 1 | KEEP | system service/plugin; not on removal list — gate default KEEP |
| Fido2Client | system_ext/app | 10 | KEEP | system service/plugin; not on removal list — gate default KEEP |
| FidoAsm | system_ext/app | 1 | KEEP | system service/plugin; not on removal list — gate default KEEP |
| FrameworksUtilsSysService | system_ext/app | 1 | KEEP | system service/plugin; not on removal list — gate default KEEP |
| HTMLViewer | system_ext/app | 12 | KEEP | §15 headroom fill |
| HealthService | system_ext/app | 1 | KEEP | system service/plugin; not on removal list — gate default KEEP |
| ImsDataChannelService | system_ext/app | 1 | KEEP | §15 #5 never strip IMS/telephony |
| KeyChain | system_ext/app | 3 | KEEP | system service/plugin; not on removal list — gate default KEEP |
| KeyguardClockBase | system_ext/app | 9 | KEEP | §13 theme/lockscreen kept |
| KeyguardPersonalityClocks | system_ext/app | 17 | KEEP | §13 theme/lockscreen kept |
| KeyguardStyleWidget | system_ext/app | 12 | KEEP | §13 theme/lockscreen kept |
| LFEHer | system_ext/app | 1 | KEEP | system service/plugin; not on removal list — gate default KEEP |
| LogKit | system_ext/app | 27 | KEEP | system service/plugin; not on removal list — gate default KEEP |
| NetworkAssistSys_plugin_CellularAcc | system_ext/app | 1 | KEEP | system service/plugin; not on removal list — gate default KEEP |
| NetworkAssistSys_plugin_CellularCall | system_ext/app | 1 | KEEP | system service/plugin; not on removal list — gate default KEEP |
| NetworkAssistSys_plugin_CellularData | system_ext/app | 1 | KEEP | system service/plugin; not on removal list — gate default KEEP |
| NetworkAssistSys_plugin_CellularDataSwitch | system_ext/app | 1 | KEEP | system service/plugin; not on removal list — gate default KEEP |
| NetworkAssistSys_plugin_CellularNetwork | system_ext/app | 4 | KEEP | system service/plugin; not on removal list — gate default KEEP |
| NetworkAssistSys_plugin_CellularQoE | system_ext/app | 2 | KEEP | system service/plugin; not on removal list — gate default KEEP |
| NetworkAssistSys_plugin_CellularReg | system_ext/app | 3 | KEEP | system service/plugin; not on removal list — gate default KEEP |
| NetworkAssistSys_plugin_CellularVirtualData | system_ext/app | 2 | KEEP | system service/plugin; not on removal list — gate default KEEP |
| NetworkHealthService | system_ext/app | 3 | KEEP | system service/plugin; not on removal list — gate default KEEP |
| NetworkSense_plugin_NetPrediction | system_ext/app | 2 | KEEP | system service/plugin; not on removal list — gate default KEEP |
| NetworkSense_plugin_NetScore | system_ext/app | 1 | KEEP | system service/plugin; not on removal list — gate default KEEP |
| NetworkSense_plugin_NetworkSense | system_ext/app | 1 | KEEP | system service/plugin; not on removal list — gate default KEEP |
| NetworkSense_plugin_NwEstimate | system_ext/app | 1 | KEEP | system service/plugin; not on removal list — gate default KEEP |
| NfcEngineerTest | system_ext/app | 1 | REMOVE | V2-03 rule: NFC engineer test (sweet has no NFC) |
| NotificationCenter | system_ext/app | 36 | KEEP | §15 headroom fill |
| NtnSatApp | system_ext/app | 1 | REMOVE | V2-03 rule: NTN satellite stack unusable on sweet |
| OTA | system_ext/app | 22 | REMOVE | V2-03 rule: OTA/update stack removed (§15 #16 About overlay parity) |
| OTrace | system_ext/app | 5 | KEEP | system service/plugin; not on removal list — gate default KEEP |
| Olc | system_ext/app | 6 | KEEP | system service/plugin; not on removal list — gate default KEEP |
| OplusAtlasService | system_ext/app | 1 | KEEP | system service/plugin; not on removal list — gate default KEEP |
| OplusCommercialEngineerCamera | system_ext/app | 33 | REMOVE | V2-03 rule: engineer camera |
| OplusCommercialEngineerMode | system_ext/app | 15 | REMOVE | V2-03 rule: engineer mode |
| OplusEngineerNetwork | system_ext/app | 20 | REMOVE | V2-03 rule: engineer network |
| OplusEyeProtect | system_ext/app | 14 | KEEP | §15 headroom fill |
| OplusFlexibleWindowUI | system_ext/app | 11 | KEEP | system service/plugin; not on removal list — gate default KEEP |
| OplusGestureUI | system_ext/app | 31 | REMOVE | V2-03 rule / §15 left out (31 MB) |
| OplusLocationService | system_ext/app | 6 | KEEP | system service/plugin; not on removal list — gate default KEEP |
| OplusMultiApp | system_ext/app | 11 | KEEP | §15 headroom fill |
| OplusQualityProtect | system_ext/app | 2 | KEEP | system service/plugin; not on removal list — gate default KEEP |
| OwkService | system_ext/app | 1 | KEEP | system service/plugin; not on removal list — gate default KEEP |
| PostmanService | system_ext/app | 33 | REMOVE | V2-03 rule / §15 left out (33 MB) |
| PowerMonitor | system_ext/app | 3 | KEEP | system service/plugin; not on removal list — gate default KEEP |
| PowerSaveMode | system_ext/app | 1 | KEEP | system service/plugin; not on removal list — gate default KEEP |
| PrintSpooler | system_ext/app | 9 | KEEP | system service/plugin; not on removal list — gate default KEEP |
| QCC | system_ext/app | 2 | KEEP | system service/plugin; not on removal list — gate default KEEP |
| QtiTelephonyService | system_ext/app | 1 | KEEP | §15 #5 telephony |
| RsmcSatelliteAuth | system_ext/app | 1 | REMOVE | V2-03 rule: satellite (Rsmc) stack |
| SAUHelper | system_ext/app | 1 | REMOVE | V2-03 rule: SystemAppUpdateService helper |
| SafeCenter | system_ext/app | 29 | KEEP | §15 headroom fill |
| SecurityPermission | system_ext/app | 12 | KEEP | system service/plugin; not on removal list — gate default KEEP |
| SoterService | system_ext/app | 1 | KEEP | system service/plugin; not on removal list — gate default KEEP |
| Stk | system_ext/app | 8 | KEEP | §15 #5 telephony (SIM toolkit) |
| SubsysPlugins_plugin_AppSense | system_ext/app | 1 | KEEP | system service/plugin; not on removal list — gate default KEEP |
| SubsysPlugins_plugin_BorderPreSearch | system_ext/app | 1 | KEEP | system service/plugin; not on removal list — gate default KEEP |
| SubsysPlugins_plugin_CellMap | system_ext/app | 1 | KEEP | system service/plugin; not on removal list — gate default KEEP |
| SubsysPlugins_plugin_CellularQoe | system_ext/app | 2 | KEEP | system service/plugin; not on removal list — gate default KEEP |
| SubsysPlugins_plugin_MotionSense | system_ext/app | 1 | KEEP | system service/plugin; not on removal list — gate default KEEP |
| SubsysPlugins_plugin_WifiQoe | system_ext/app | 1 | KEEP | system service/plugin; not on removal list — gate default KEEP |
| SubsystemApp | system_ext/app | 2 | KEEP | system service/plugin; not on removal list — gate default KEEP |
| SystemAppUpdateService | system_ext/app | 9 | REMOVE | V2-03 rule: OTA/update stack |
| SystemUIPlugin | system_ext/app | 9 | KEEP | system service/plugin; not on removal list — gate default KEEP |
| TTSatelliteAuth | system_ext/app | 1 | REMOVE | V2-03 rule: satellite (TTSat) stack |
| UAFClient | system_ext/app | 1 | KEEP | system service/plugin; not on removal list — gate default KEEP |
| UXDesign | system_ext/app | 20 | KEEP | §15 headroom fill |
| WapiCertManage | system_ext/app | 1 | KEEP | system service/plugin; not on removal list — gate default KEEP |
| atfwd | system_ext/app | 1 | REMOVE | V2-03 rule: crash-loop service (§15 #6) |
| workloadclassifier | system_ext/app | 1 | KEEP | system service/plugin; not on removal list — gate default KEEP |
| AppBooster | system_ext/priv-app | 5 | KEEP | core system app; not on removal list — gate default KEEP |
| AvatarPicker | system_ext/priv-app | 5 | KEEP | core system app; not on removal list — gate default KEEP |
| BeidouMsgService | system_ext/priv-app | 1 | KEEP | core system app; not on removal list — gate default KEEP |
| BlockedNumberProvider | system_ext/priv-app | 2 | KEEP | core system app; not on removal list — gate default KEEP |
| BlurService | system_ext/priv-app | 2 | KEEP | core system app; not on removal list — gate default KEEP |
| BuiltInPrintService | system_ext/priv-app | 8 | KEEP | core system app; not on removal list — gate default KEEP |
| CalendarProvider | system_ext/priv-app | 2 | KEEP | §13 keep CalendarProvider |
| CallLogBackup | system_ext/priv-app | 1 | KEEP | core system app; not on removal list — gate default KEEP |
| CarrierConfig | system_ext/priv-app | 1 | KEEP | core system app; not on removal list — gate default KEEP |
| ContactsPicker | system_ext/priv-app | 15 | KEEP | core system app; not on removal list — gate default KEEP |
| ContactsProvider | system_ext/priv-app | 21 | KEEP | core system app; not on removal list — gate default KEEP |
| DFS | system_ext/priv-app | 25 | KEEP | §15 added back |
| DeepThinker | system_ext/priv-app | 22 | KEEP | §4/§13 AI core locked |
| DownloadProvider | system_ext/priv-app | 1 | KEEP | core system app; not on removal list — gate default KEEP |
| MmsService | system_ext/priv-app | 3 | KEEP | §15 #5 messaging support |
| MoseyApp | system_ext/priv-app | 6 | KEEP | core system app; not on removal list — gate default KEEP |
| OplusAppPlatform | system_ext/priv-app | 1 | KEEP | core system app; not on removal list — gate default KEEP |
| OplusExSystemService | system_ext/priv-app | 21 | KEEP | core OPLUS system service |
| OplusLauncher | system_ext/priv-app | 66 | KEEP | core launcher |
| OplusNearComm | system_ext/priv-app | 2 | KEEP | §13 Quick Share / nearby |
| OplusNrMode | system_ext/priv-app | 1 | KEEP | core system app; not on removal list — gate default KEEP |
| OplusVirtualComm | system_ext/priv-app | 2 | KEEP | core system app; not on removal list — gate default KEEP |
| Settings | system_ext/priv-app | 280 | KEEP | §5 About banner target; core app |
| SettingsIntelligence | system_ext/priv-app | 8 | KEEP | core system app; not on removal list — gate default KEEP |
| SettingsProvider | system_ext/priv-app | 6 | KEEP | core system app; not on removal list — gate default KEEP |
| StdID | system_ext/priv-app | 2 | KEEP | core system app; not on removal list — gate default KEEP |
| StorageManager | system_ext/priv-app | 13 | KEEP | core system app; not on removal list — gate default KEEP |
| SubsysInterfacePlugin | system_ext/priv-app | 5 | KEEP | core system app; not on removal list — gate default KEEP |
| SystemUI | system_ext/priv-app | 128 | KEEP | §15 #8 CTS/torch baked here |
| TeleService | system_ext/priv-app | 33 | KEEP | §15 #5 telephony |
| Telecom | system_ext/priv-app | 19 | KEEP | §15 #5 telephony |
| TelephonyProvider | system_ext/priv-app | 2 | KEEP | §15 #5 telephony |
| TrafficMonitor | system_ext/priv-app | 22 | KEEP | core system app; not on removal list — gate default KEEP |
| UpgradeGuide | system_ext/priv-app | 38 | REMOVE | V2-03 rule / §15 left out (38 MB) |
| VDCService | system_ext/priv-app | 12 | KEEP | core system app; not on removal list — gate default KEEP |
| VirtualCommService | system_ext/priv-app | 2 | KEEP | core system app; not on removal list — gate default KEEP |
| VpnDialogs | system_ext/priv-app | 1 | KEEP | core system app; not on removal list — gate default KEEP |
| WfdService | system_ext/priv-app | 1 | KEEP | §13 cast (Wi-Fi Display) |
| WirelessSettings | system_ext/priv-app | 25 | KEEP | core system app; not on removal list — gate default KEEP |
| com.qualcomm.location | system_ext/priv-app | 1 | KEEP | core system app; not on removal list — gate default KEEP |
| dcf | system_ext/priv-app | 1 | KEEP | core system app; not on removal list — gate default KEEP |
| dpmserviceapp | system_ext/priv-app | 1 | KEEP | core system app; not on removal list — gate default KEEP |
| ims | system_ext/priv-app | 2 | KEEP | §15 #5 IMS stack |
| qcrilmsgtunnel | system_ext/priv-app | 1 | KEEP | §15 #5 telephony |
| xrcbservice | system_ext/priv-app | 1 | KEEP | core system app; not on removal list — gate default KEEP |
| xrvdservice | system_ext/priv-app | 1 | KEEP | core system app; not on removal list — gate default KEEP |

### product (7 rows)

| Feature/App | Source | Size MB | Decision | Reason |
|---|---|--:|---|---|
| com.google.android.modulemetadata | product/app | 1 | KEEP | Mainline/telephony module — gate default KEEP |
| com.google.mainline.adservices | product/app | 1 | KEEP | Mainline/telephony module — gate default KEEP |
| com.google.mainline.telemetry | product/app | 1 | KEEP | Mainline/telephony module — gate default KEEP |
| uimgbaservice | product/app | 1 | KEEP | Mainline/telephony module — gate default KEEP |
| uimremoteclient | product/app | 1 | KEEP | Mainline/telephony module — gate default KEEP |
| uimremoteserver | product/app | 1 | KEEP | Mainline/telephony module — gate default KEEP |
| StatementService | product/priv-app | 2 | KEEP | system module — gate default KEEP |

### my_product (68 rows)

| Feature/App | Source | Size MB | Decision | Reason |
|---|---|--:|---|---|
| AONService | my_product/app | 24 | KEEP | always-on system service |
| AudioEffectCenter | my_product/app | 2 | KEEP | audio/Dolby effects (§4 Dolby) |
| CalendarGoogle | my_product/app | 30 | REMOVE | §13 no OEM calendar → remove Google Calendar |
| Chrome64 | my_product/app | 53 | REMOVE | §13 remove; Via replaces browser |
| Facebook-appmanager | my_product/app | 9 | REMOVE | §13 remove — Facebook |
| GPay3 | my_product/app | 70 | REMOVE | §13 remove |
| Gmail2 | my_product/app | 159 | REMOVE | §13 remove |
| GoogleContacts | my_product/app | 23 | KEEP | §4 keep Google stack intact |
| GoogleGemini | my_product/app | 6 | KEEP | §13 keep Gemini |
| GoogleLens | my_product/app | 4 | KEEP | §13 keep Lens |
| GoogleLocationHistory | my_product/app | 3 | KEEP | §4 keep Google stack intact |
| GoogleWallet | my_product/app | 28 | REMOVE | §13 remove |
| LatinImeGoogle | my_product/app | 76 | KEEP | §4 Gboard keyboard |
| Maps | my_product/app | 164 | REMOVE | §13 remove |
| Meet | my_product/app | 110 | REMOVE | V2-03 rule: remove (110 MB, unused) |
| OplusCamera | my_product/app | 190 | REMOVE | V2-03 rule: donor camera HAL unusable on sweet vendor; no replacement row added here — LMC84 GCam is the prior shipped camera (see logs/2026-11-07-lmc-gcam-mod.md), confirm in V2-07 |
| Photos | my_product/app | 154 | REMOVE | §13 remove |
| SpeechServicesByGoogle | my_product/app | 72 | KEEP | §4 GMS/Google stack |
| SwitchAccess | my_product/app | 12 | KEEP | §4 Google accessibility stack |
| TrichromeLibrary64 | my_product/app | 190 | KEEP | §4 keep Google stack (WebView lib) |
| WebViewGoogle64 | my_product/app | 244 | KEEP | §4 keep Google stack (WebView) |
| YouTube | my_product/app | 129 | REMOVE | V2-03 rule: remove (129 MB, unused) |
| clouddpc | my_product/app | 24 | KEEP | §4 GMS device policy |
| talkback | my_product/app | 43 | KEEP | §4 Google accessibility stack |
| AICallAssistant | my_product/priv-app | 30 | KEEP | §4/§13 AI core locked |
| AICore | my_product/priv-app | 1 | KEEP | §4/§13 AI core locked |
| AndroidAutoStub | my_product/priv-app | 4 | KEEP | §13 keep — Android Auto |
| AndroidDeveloperVerifier | my_product/priv-app | 3 | KEEP | system component |
| AndroidSystemIntelligence_Features | my_product/priv-app | 66 | KEEP | §4/§13 AI core locked |
| ConfigUpdater | my_product/priv-app | 4 | KEEP | §4 GMS config |
| CrossDeviceServicesStub | my_product/priv-app | 1 | KEEP | §13 keep — cross-device |
| EmergencyInfoGms | my_product/priv-app | 8 | KEEP | §4 GMS emergency info |
| EuiccGoogle | my_product/priv-app | 17 | KEEP | §15 #5 telephony/eSIM |
| Facebook-installer | my_product/priv-app | 1 | REMOVE | §13 remove — Facebook |
| Facebook-services | my_product/priv-app | 11 | REMOVE | §13 remove — Facebook |
| FamilyLinkParentalControls | my_product/priv-app | 31 | KEEP | §4 Google stack |
| GmsCore | my_product/priv-app | 29 | KEEP | §4 GMS |
| GoogleDialer | my_product/priv-app | 84 | REPLACE:InCallUI (my_stock/priv-app) | §13 replace with OEM InCallUI |
| GoogleFiles | my_product/priv-app | 27 | KEEP | §4 keep Google stack intact |
| GoogleOdad | my_product/priv-app | 2 | KEEP | §4 GMS |
| GooglePartnerSetup | my_product/priv-app | 2 | KEEP | §4 GMS |
| GoogleRestore | my_product/priv-app | 31 | KEEP | §4 GMS restore |
| GoogleVelvet_CTS | my_product/priv-app | 321 | REMOVE | V2-03 rule: remove 321 MB CTS-variant Velvet; CTS baked in SystemUI (risk: re-verify entrypoint) |
| Messages | my_product/priv-app | 184 | REPLACE:COS17 Messages 17.62.50 (fallback KEEP) | §13 replace with native COS17 Messages 17.62.50; KEEP Google Messages only if unusable |
| PersonalSafety | my_product/priv-app | 26 | KEEP | §4 Google stack |
| Phonesky | my_product/priv-app | 105 | KEEP | §4 Play Store |
| PlayAutoInstallConfig_OnePlus | my_product/priv-app | 1 | KEEP | §4 Play auto-install config |
| PrivateComputeServices | my_product/priv-app | 38 | KEEP | §4 GMS (Android System Intelligence) |
| RemoteControl | my_product/priv-app | 58 | KEEP | IR remote app (sweet has IR blaster) |
| SearchSelector | my_product/priv-app | 7 | KEEP | §4 Google search selector |
| SystemClone | my_product/priv-app | 17 | KEEP | OPLUS system clone service |
| Wellbeing | my_product/priv-app | 30 | KEEP | §4 Google stack |
| ConsumerIRApp | my_product/del-app | 36 | REMOVE | §14 donor-marked removable; del-app sweep |
| Drive_del | my_product/del-app-pre | 62 | REMOVE | §14 donor-marked removable (del-app-pre sweep) |
| Facebook | my_product/del-app-pre | 1 | REMOVE | §14 donor-marked removable (del-app-pre sweep) |
| GoogleFindMyDevice | my_product/del-app-pre | 19 | REMOVE | §14 donor-marked removable (del-app-pre sweep) |
| GoogleFitbit | my_product/del-app-pre | 50 | REMOVE | §14 donor-marked removable (del-app-pre sweep) |
| GoogleHome | my_product/del-app-pre | 118 | REMOVE | §14 donor-marked removable (del-app-pre sweep) |
| GoogleOne | my_product/del-app-pre | 26 | REMOVE | §14 donor-marked removable (del-app-pre sweep) |
| InstagramStub | my_product/del-app-pre | 1 | REMOVE | §14 donor-marked removable (del-app-pre sweep) |
| Videos_del | my_product/del-app-pre | 29 | REMOVE | §14 donor-marked removable (del-app-pre sweep) |
| YTMusic_del | my_product/del-app-pre | 66 | REMOVE | §14 donor-marked removable (del-app-pre sweep) |
| GoogleExtShared | my_product/non_overlay/app | 1 | KEEP | §4 GMS shared libs |
| GooglePrintRecommendationService | my_product/non_overlay/app | 1 | KEEP | §4 Google print |
| GoogleFeedback | my_product/non_overlay/priv-app | 1 | KEEP | §4 GMS |
| GooglePackageInstaller | my_product/non_overlay/priv-app | 4 | REPLACE:InstallerX 26.09 | V2-03 rule: replace stock installer with InstallerX 26.09 |
| GoogleServicesFramework | my_product/non_overlay/priv-app | 2 | KEEP | §4 GMS core (never remove) |
| SetupWizard | my_product/non_overlay/priv-app | 19 | KEEP | §11 setup wizard/region picker |

### my_stock (100 rows)

| Feature/App | Source | Size MB | Decision | Reason |
|---|---|--:|---|---|
| AIMemory | my_stock/app | 112 | KEEP | §4/§13 AI core locked |
| AIWriter | my_stock/app | 31 | KEEP | §4/§13 AI core locked |
| ARCore | my_stock/app | 2 | KEEP | §4 Google stack (AR) — not a COS app |
| Aod | my_stock/app | 47 | KEEP | §13 AOD (donor Aod.apk) |
| AssistantScreen | my_stock/app | 56 | KEEP | §13 keep — COS feature |
| BaseOcrScanner | my_stock/app | 7 | KEEP | COS native app — §13 KEEP |
| BeaconLink | my_stock/app | 42 | KEEP | COS native app — §13 KEEP |
| Browser | my_stock/app | 300 | REPLACE:Via (V8) | §13 remove CN Browser; Via from V8 replaces it |
| COSA | my_stock/app | 13 | KEEP | COS native app — §13 KEEP |
| Calculator2 | my_stock/app | 20 | KEEP | §13 keep — COS native app |
| ChildrenSpace | my_stock/app | 40 | KEEP | COS native app — §13 KEEP |
| ChromePartnerProvider | my_stock/app | 2 | KEEP | 2 MB partner provider; harmless, gate default |
| Clock | my_stock/app | 39 | KEEP | §13 keep — COS native app |
| ColorAccessibilityAssistant | my_stock/app | 55 | KEEP | COS native app — §13 KEEP |
| ColorDirectService | my_stock/app | 49 | KEEP | COS native app — §13 KEEP |
| Colorx | my_stock/app | 23 | KEEP | COS native app — §13 KEEP |
| DoubleWakeSettingsV2 | my_stock/app | 8 | KEEP | COS native app — §13 KEEP |
| EmailPartnerProvider | my_stock/app | 2 | KEEP | COS native app — §13 KEEP |
| FileEncryption | my_stock/app | 13 | KEEP | COS native app — §13 KEEP |
| FileManager | my_stock/app | 51 | KEEP | §13 keep — COS native app |
| FloatAssistant | my_stock/app | 37 | KEEP | COS native app — §13 KEEP |
| Gleaner | my_stock/app | 32 | KEEP | COS native app — §13 KEEP |
| LocationProxy | my_stock/app | 8 | KEEP | COS native app — §13 KEEP |
| MCS | my_stock/app | 27 | KEEP | COS native app — §13 KEEP |
| MSPService | my_stock/app | 23 | KEEP | §7 keep MSPService |
| Melody | my_stock/app | 37 | KEEP | §13 keep — COS native app |
| OpenCapabilityService | my_stock/app | 9 | KEEP | COS native app — §13 KEEP |
| OplusOperationManual | my_stock/app | 30 | KEEP | COS native app — §13 KEEP |
| OplusPhoneActivation | my_stock/app | 10 | KEEP | COS native app — §13 KEEP |
| OplusSecurityKeyboard | my_stock/app | 1 | KEEP | COS native app — §13 KEEP |
| OppoCompass2 | my_stock/app | 10 | KEEP | §13 keep — COS native app |
| OppoWeather2 | my_stock/app | 63 | KEEP | §13 keep — COS native app |
| OppoWeatherService | my_stock/app | 16 | KEEP | COS native app — §13 KEEP |
| PhoneNOAreaInquireProvider | my_stock/app | 4 | KEEP | COS native app — §13 KEEP |
| RomUpdate | my_stock/app | 3 | KEEP | COS native app — §13 KEEP |
| SceneMode | my_stock/app | 13 | KEEP | COS native app — §13 KEEP |
| SecurePay | my_stock/app | 15 | KEEP | §13 keep — COS feature |
| SmartEngine | my_stock/app | 23 | KEEP | COS native app — §13 KEEP |
| SmartSideBar | my_stock/app | 29 | KEEP | §13 keep — COS feature |
| StdSP | my_stock/app | 103 | KEEP | §7 keep StdSP |
| VariUIEngine | my_stock/app | 29 | KEEP | COS native app — §13 KEEP |
| WallpaperChooser | my_stock/app | 32 | KEEP | §13 theme/lockscreen kept |
| WifiBackupRestore | my_stock/app | 1 | KEEP | COS native app — §13 KEEP |
| ambientalert | my_stock/app | 19 | KEEP | §13 AOD ambient |
| AISeal | my_stock/priv-app | 4 | KEEP | §4/§13 AI core locked |
| AIUnit | my_stock/priv-app | 113 | KEEP | §4/§13 AI core locked |
| AccessoryFramework | my_stock/priv-app | 56 | KEEP | COS native/system app — §13 KEEP |
| BlackListApp | my_stock/priv-app | 17 | KEEP | COS native/system app — §13 KEEP |
| ColorfulEngine | my_stock/priv-app | 40 | KEEP | COS native/system app — §13 KEEP |
| Contacts | my_stock/priv-app | 70 | KEEP | §13 keep — COS native app |
| ContentPortal | my_stock/priv-app | 19 | KEEP | COS native/system app — §13 KEEP |
| Cota | my_stock/priv-app | 12 | REMOVE | V2-03 rule: OTA/update stack |
| DCS | my_stock/priv-app | 14 | KEEP | COS native/system app — §13 KEEP |
| DRS | my_stock/priv-app | 6 | KEEP | COS native/system app — §13 KEEP |
| DSF | my_stock/priv-app | 8 | KEEP | COS native/system app — §13 KEEP |
| DeviceHub | my_stock/priv-app | 34 | KEEP | COS native/system app — §13 KEEP |
| DeviceIntegrationService | my_stock/priv-app | 4 | KEEP | COS native/system app — §13 KEEP |
| GlobalDrag | my_stock/priv-app | 3 | KEEP | COS native/system app — §13 KEEP |
| GlobalSearch | my_stock/priv-app | 77 | KEEP | COS native/system app — §13 KEEP |
| HeyCast | my_stock/priv-app | 14 | KEEP | §13 keep — cast |
| InCallUI | my_stock/priv-app | 23 | KEEP | §13 OEM dialer (replaces GoogleDialer) |
| KeKeThemeSpace | my_stock/priv-app | 123 | REMOVE | V2-03 rule: theme store (assets baked instead) |
| KeKeUserCenter | my_stock/priv-app | 52 | REMOVE | V2-03 rule: account/user center |
| LinktoWindows | my_stock/priv-app | 83 | KEEP | §13 keep — cross-device |
| LockAssistant | my_stock/priv-app | 15 | KEEP | COS native/system app — §13 KEEP |
| MDSService | my_stock/priv-app | 5 | REMOVE | V2-03 rule: MDSService removed (per task rule) |
| Matrix | my_stock/priv-app | 27 | KEEP | COS native/system app — §13 KEEP |
| MediaTurbo | my_stock/priv-app | 8 | KEEP | COS native/system app — §13 KEEP |
| Metis | my_stock/priv-app | 22 | KEEP | COS native/system app — §13 KEEP |
| MyDevices | my_stock/priv-app | 28 | KEEP | COS native/system app — §13 KEEP |
| OPMemberShip | my_stock/priv-app | 34 | KEEP | COS native/system app — §13 KEEP |
| OPSynergy | my_stock/priv-app | 89 | KEEP | §13 keep — cross-device |
| OShare | my_stock/priv-app | 29 | KEEP | §13 keep — cross-device/Quick Share |
| Omacp | my_stock/priv-app | 8 | REMOVE | V2-03 rule: OMA client provisioning (carrier bloat) |
| OplusBootReg | my_stock/priv-app | 83 | KEEP | COS native/system app — §13 KEEP |
| OplusGames | my_stock/priv-app | 163 | REMOVE | V2-03 rule: game center (§14 skip) |
| OplusScreenRecorder | my_stock/priv-app | 17 | KEEP | §13 keep — COS feature |
| OppoGallery2 | my_stock/priv-app | 401 | KEEP | §13 keep — COS gallery |
| PhoneManager | my_stock/priv-app | 110 | KEEP | §13 keep — COS feature |
| SandboxRuntime | my_stock/priv-app | 1 | KEEP | COS native/system app — §13 KEEP |
| Screenshot | my_stock/priv-app | 54 | KEEP | §13 keep — COS feature |
| SecurityGuard | my_stock/priv-app | 7 | KEEP | COS native/system app — §13 KEEP |
| UMS | my_stock/priv-app | 89 | KEEP | COS native/system app — §13 KEEP |
| VideoGallery | my_stock/priv-app | 70 | KEEP | COS gallery companion |
| Wallpapers | my_stock/priv-app | 99 | KEEP | §13 theme/wallpapers kept |
| aiassistant | my_stock/priv-app | 69 | KEEP | §4/§13 AI core locked |
| dmp | my_stock/priv-app | 67 | KEEP | §4/§13 AI core locked |
| BackupAndRestore | my_stock/del-app | 30 | KEEP | §15 headroom fill — add back |
| EAOnePlusStore | my_stock/del-app | 69 | REMOVE | V2-03 rule: del-app sweep (store) |
| NewSoundRecorder | my_stock/del-app | 65 | REMOVE | V2-03 rule / §15 left out (65 MB) |
| OPBreathMode | my_stock/del-app | 60 | REMOVE | V2-03 rule: del-app sweep |
| OPForum | my_stock/del-app | 27 | KEEP | §15 headroom fill — add back |
| OPWidget | my_stock/del-app | 1 | KEEP | §15 headroom fill — add back (KEEP OPWidget) |
| OcrScanner | my_stock/del-app | 113 | REMOVE | V2-03 rule: del-app sweep (BaseOcrScanner kept) |
| OplusDocumentsReader | my_stock/del-app | 140 | REMOVE | V2-03 rule: del-app sweep (140 MB) |
| OppoNote2 | my_stock/del-app | 220 | REMOVE | V2-03 rule: del-app sweep (220 MB) |
| OppoTranslation | my_stock/del-app | 109 | REMOVE | V2-03 rule: del-app sweep |
| Pictorial | my_stock/del-app | 66 | REMOVE | V2-03 rule: del-app sweep |
| RiderMode | my_stock/del-app | 13 | KEEP | §15 headroom fill — add back |
| OBrain | my_stock/non_overlay/app | 3 | KEEP | §4/§13 AI core locked |

### SKIP — donor sources not ported (7 rows)

| Feature/App | Source | Size MB | Decision | Reason |
|---|---|--:|---|---|
| Donor `odm` (wholesale) | donor odm | 4035 | SKIP | §3:39 odm trimmed + identity cleaned; §3:42 donor odm not copied wholesale (§14:347-348) |
| Donor `vendor` (wholesale) | donor vendor | 810 | SKIP | §3:42 / §7:180-181 — build a new vendor from MIUI Global V14.0.9.0 |
| `vendor_dlkm` / `system_dlkm` | donor (not extracted) | 0 | SKIP | §3:42-43 skip dlkm; 0 MB present in the donor tree |
| Firmware / modem (`NON-HLOS`, `BTFM`, `xbl`, …) | donor payload | 0 | SKIP | §3:49 — base firmware comes from the new MIUI Global zip |
| `boot` / `init_boot` / `vendor_boot` / `dtbo` / `vbmeta` | donor `init_boot` | 19 | SKIP | §3:41-42 read-only for fstab/rc/IMS inspection; Reforge KSU-OEM kernel (§7:180) |
| `my_bigball`, `my_heytap`, `my_carrier`, `my_engineering` | donor | 4 | SKIP | §3:42-43 skip (1 MB each) |
| Calendar port (no OEM calendar exists) | — | 0 | SKIP | §13:312-313 — only CalendarGoogle existed → REMOVE row; CalendarProvider stays |

### ADD — baked additions (5 rows)

| Feature/App | Source | Size MB | Decision | Reason |
|---|---|--:|---|---|
| Starlight Lunaris Dolby (custom V8 app) | V8 `product/priv-app/LunarisDolby` + vendor DMS glue | 36 | ADD:system_ext/priv-app + vendor glue | §7:192-195, §13:304 — custom-modified V8 app, not stock Lunaris |
| Kaorios Toolbox 2.0.6.2 (baked) | `roms/coloros/fixes/kaorios-toolbox-v2.0.6.2` | 46 | ADD:baked framework/services smali + Toolbox priv-app | §4:96, §14:353-359 — BASIC + UPI, no module, never with KaoriosHelper |
| CTS (Circle to Search) baked | SystemUI / framework smali | 0 | ADD:baked patch (platform-signed) | §4:55, §15:401-402 — stock SystemUI is a stub; overlays/props cannot fix |
| Starlight About banner (default mp4) | `roms/coloros/fixes/starlight-banner/assets/starlight_default.mp4` | 13 | ADD:Settings asset (device-protected storage) | §5:126-131 — 1080×1080, 30 fps, 12.8 MB, sha256 ce590f7a… |
| Starlight 1.0 identity | props + About strings | 0 | ADD:identity | §5:106-111 — real donor version + `Starlight 1.0`, no "v1/v2" labels |

---

Totals: KEEP 5,598 MB · REMOVE 3,249 MB · REPLACE 572 MB · SKIP 4,868 MB · ADD 95 MB.
All 309 rows decided; `ASK` count = 0.

