# 2026-11-04 — Circle-to-Search does not fire on live V5 (read-only diagnosis)

## State
task: cts-not-working-diagnosis
status: done (diagnosis only — **nothing was applied**)
device: `dd89fda1` (sweetin) booted into the **v5 ColorOS DSU**, adb `uid=0(root)` `u:r:su:s0`
constraints honoured: no reboot, no flash, no `gsi_tool`, no live file/tree edits,
no fastboot, `/data/media` untouched. Only `am start`, `input` taps/swipes,
`dumpsys`, `settings get`, `getprop`, and read-only `unzip -p` of APK/JAR.
host artefacts: `/tmp/opencode/` (`cts-entry.log`, `assist-key.log`, `gesture.log`,
`input_home.txt`, `systemui-svc.txt`, `vis.txt`, `jadx-sysui/`, `jadx-classes4/`,
`jadx-svc/`, `jadx-v6/`, `services3.dex`, `velvet6.dex`).

## Verdict

CTS cannot fire on this build for **three independent reasons**, in order of precedence:

1. **SystemUI never turns the assistant trigger on.**
   `dumpsys SystemUI` → `NavBarHelper.mAssistantAvailable=false`.
   `NavBarUtils.isAssistantAvailable()` requires `FeatureOption.isExpRegion()`, and the
   image ships `ro.oplus.image.system_ext.area=domestic`.
2. **No VoiceInteractionService is active.**
   `Settings.Secure.voice_interaction_service` is empty →
   `dumpsys voiceinteraction` → `(No active implementation)`.
   The assist path can never open a voice session; the system falls back to launching
   GSA's `HandsFreeActivity` (`ACTION_WEB_SEARCH`), which finishes itself in ~200 ms.
3. **This ColorOS SystemUI contains no CTS implementation at all.**
   `OplusCircleToSearchManagerExImpl` is an empty subclass of a stub whose
   `interceptStartAssistInternal()` returns `false`.

(1) is why the gesture "does nothing"; (2) is why the assist key does nothing useful;
(3) is why even a correct trigger on this SystemUI could not raise a CTS overlay.

**No custom gesture exists on this device.** The bottom strip is not a SystemUI touch
target: `NavigationBar_displayId_0` has `touchableRegion=<empty>` in `dumpsys input`, and
the only input holder covering it is the launcher-owned
`[Gesture Monitor] swipe-up` (pid 5347 / uid 10135). The home-handle long press is a
**launcher** gesture, and the launcher has been told by SystemUI
`onAssistantAvailable(false, …)` so it hands the press through to the workspace.
There is no separate corner gesture to enable, and nothing is missing from the
`NavigationBarView` — no new gesture needs to be authored.

## Evidence

### 1. Which gesture actually exists

`adb shell dumpsys input` (home screen, launcher focused):

```
0: name=9265198 NavigationBar_displayId_0, id=77, displayId=0,
   inputConfig=NOT_FOCUSABLE | TRUSTED_OVERLAY, frame=[0,2279][1080,2400],
   touchableRegion=<empty>, ownerPid=4650, ownerUid=10142
3: name=[Gesture Monitor] swipe-up, id=194, inputConfig=NOT_FOCUSABLE | TRUSTED_OVERLAY | SPY,
   touchableRegion=[-10800,-24000][10800,24000], ownerPid=5347, ownerUid=10135
   (uid 10135 = com.android.launcher)
```

Test (OplusLauncher in gesture nav, 1080x2400, nav bar y=2279..2400):

| input | y | result |
|---|---|---|
| `input swipe 540 2300 540 2300 900` | 2300 | launcher `PopupWindow` (workspace long-press) |
| `input swipe 540 2330 540 2330 1200` | 2330 | nothing |
| `input swipe 540 2360 540 2360 1200` | 2360 | `com.oplus.wallpapers/.personal.PersonalActivity` (wallpaper editor) |
| `input swipe 540 2370 540 2370 1200` | 2370 | nothing |

Logcat for the y=2360 run: `OplusAppSwitchListener: Detect com.oplus.wallpapers switch to
foreground`, `ActivityTaskManager ... baseIntent ... mCallingUid=10135` — i.e. the
**launcher** consumed it and opened the wallpaper editor. No `assist`, no
`ContextualSearch`, no `GatewayActivity` line was emitted.

The launcher APK (`/system_ext/priv-app/OplusLauncher/OplusLauncher.apk`, 70.5 MB) does
implement the callback: `onAssistantAvailable` appears in `classes.dex`, `classes2.dex`
and `classes4.dex`.

### 2. SystemUI's decision, and how it reaches the launcher

`dumpsys SystemUI`, block `com.android.systemui.navigationbar.NavBarHelper`:

```
NavbarTaskbarFriendster
  longPressHomeEnabled=true
  mAssistantTouchGestureEnabled=false   <-- hard-coded println, NOT a field
  mAssistantAvailable=false
  mNavBarMode=2
```

`NavBarHelper.updateAssistantAvailability()` (`NavBarHelper.java:427-428`):

```java
this.mAssistantAvailable = getUtilsStaticToolsEx()
        .isAssistantAvailable(this.mContext, this.mNavBarMode, this.mUserTracker.getUserId());
```

`NavigationBar$…updateAssistantAvailable()` (`views/NavigationBar.java:317-331`):

```java
launcherProxyService.getProxy().onAssistantAvailable(z /* false */, z2 /* true */);
...
navigationBar.reconfigureHomeLongClick();
```

So the launcher is explicitly told "assistant not available" and disables its
handle long press.

### 3. Why `isAssistantAvailable()` returns false

`com/oplus/systemui/navigationbar/utils/NavBarUtils.java:56-61` (classes4.dex):

```java
public static final boolean isAssistantAvailable(Context context, int navMode, int userId) {
    if (FeatureOption.isExpRegion()
            && !CustomizeFeatureOption.sIsSupportCircleToSearch
            && QuickStepContract.isGesturalMode(navMode)) {
        ComponentName assist = AssistManager.mAssistUtils.getAssistComponentForUser(-2);
        if (assist != null && !"com.heytap.speechassist".equals(assist.getPackageName())) {
            if (Settings.Secure.getIntForUser(cr, "assist_touch_gesture_enabled",
                    context.getResources().getBoolean(
                        android.R.bool.config_audio_ringer_mode_affects_alarm_stream) ? 1 : 0,
                    userId) != 0) {
                return true;
```

Measured values:

```
getprop ro.oplus.image.system_ext.area         -> domestic
getprop persist.sys.oplus.region               -> IN
getprop ro.oplus.image.my_region.type          -> IN_all
settings get secure assistant                  -> com.google.android.googlequicksearchbox/com.google.android.voiceinteraction.GsaVoiceInteractionService
settings get secure assist_touch_gesture_enabled -> null
settings get secure assist_long_press_home_enabled -> null
```

`FeatureOption.isExpRegion()` (`FeatureOption.java:1390`, Kotlin lazy, cached per process):

```java
!"domestic".equals(SystemProperties.get("ro.oplus.image.system_ext.area", "domestic"))
```

→ `false`, so the whole `if` is skipped and `isAssistantAvailable()` returns `false`
without ever looking at the assistant component or the gesture setting.

Related switch (`FeatureOption.java:7773`, evaluated in `initAppFeature`):

```java
CustomizeFeatureOption.sIsSupportCircleToSearch =
    isExpRegion() && context.getPackageManager()
        .hasSystemFeature("com.google.android.feature.CONTEXTUAL_SEARCH");
CustomizeFeatureOption.sIsSupportCircleToSearchNavbarHidden =
    sIsSupportCircleToSearch
    && OplusFeatureConfigManager.getInstance().hasFeature("oplus.software.navbar_hidden_contextual_search");
```

`pm list features` on the device does **not** contain
`com.google.android.feature.CONTEXTUAL_SEARCH`, and no XML under
`/system/etc /system_ext/etc /product/etc /my_product/etc /my_stock/etc /my_heytap/etc`
declares it (grep for the string returned nothing).

**Do not "fix" this by adding the feature.** `sIsSupportCircleToSearch` is an
*exclusion* in `NavBarUtils.isAssistantAvailable`; setting it true removes the assistant
trigger and hands the job to the (stubbed) native CTS path — see §6.

### 4. There is no active VoiceInteractionService

`dumpsys voiceinteraction`:

```
VOICE INTERACTION MANAGER (dumpsys voiceinteraction)
  mEnableService: true
  mTemporarilyDisabled: false
  mCurUser: 0
  mCurUserSupported: true
  ...
  (No active implementation)
```

`adb shell dumpsys activity services | grep -c voiceinteraction.GsaVoiceInteractionService`
→ `0`; full logcat since boot contains no `GsaVoiceInteractionSessionService` and no
`VoiceInteractionSession` at all.

The service is installed and enabled:

```
pm query-services -a android.service.voice.VoiceInteractionService
  -> com.google.android.googlequicksearchbox/com.google.android.voiceinteraction.GsaVoiceInteractionService
     processName=:googleapp  permission=android.permission.BIND_VOICE_INTERACTION  exported=true  enabled=true
```

`Settings.Secure.voice_interaction_service` is empty. Decompiled
`com.android.server.voiceinteraction.VoiceInteractionManagerService` (`services.jar`
`classes3.dex`) reads exactly that key:

```
:334  Settings.Secure.getStringForUser(cr, "voice_interaction_service", mCurUser)
:578  initForUserNoTracing: String curInteractorStr = ... "voice_interaction_service" ...
:720  switchImplementationIfNeededNoTracingLocked: ... "voice_interaction_service" ...
:799  getCurInteractor(userHandle): Settings.Secure.getStringForUser(cr, "voice_interaction_service", userHandle)
```

Nothing in that class derives the interactor from `Settings.Secure.assistant`, so
granting the ASSISTANT role alone (the V4/V5 `starlight-cts.sh` fix) cannot bind a VIS.

Consequence, observed: `input keyevent 231` (KEYCODE_VOICE_ASSIST) started

```
com.google.android.googlequicksearchbox/com.google.android.voicesearch.handsfree.HandsFreeActivity
  act=android.speech.action.WEB_SEARCH ... callingPackage=android callingUid=1000
```

which self-finished in ~200 ms (`checkFinished=true`), focus never left the launcher —
the classic "no VIS → activity fallback" path, not a CTS path.

### 5. The direct CTS entrypoint opens and then closes itself

```
am start -W -n com.google.android.googlequicksearchbox/com.google.android.apps.search.omnient.host.contextualsearch.ContextualSearchServiceEntrypoint
  Status: ok
  LaunchState: WARM
  Activity: com.google.android.googlequicksearchbox/...GatewayActivity
  TotalTime: 322
```

6 s later: `mCurrentFocus=Window{… com.android.launcher/com.android.launcher.Launcher}`.
Logcat contains no crash, no `SecurityException`, no permission denial and **no**
`heytap.intent.action.assistantscreen.window.server ... not found` line (the V3 bug is
indeed gone). Instead:

```
ActivityTaskManager: removeAppToken: ... activityDestroyed   (≈0.4 s after launch)
```

`ContextualSearchServiceEntrypoint` is an `<activity-alias>` with
`targetActivity=…GatewayActivity`. `GatewayActivity` (decompiled from Velvet
`classes6.dex`) is only a host that inflates `gateway_fragment`; it self-closes because a
bare `am start` carries none of the launch extras the CTS trigger normally supplies
(`invocation_type`, `invocation_source`, screenshot, `checkFinished`, …).

GSA manifest also registers the second entrypoint
`com.google.android.apps.lens.ContextualSearchEntrypoint` on
`android.app.contextualsearch.action.LAUNCH_CONTEXTUAL_SEARCH` — that is the action the
OS is expected to send.

### 6. The ColorOS SystemUI in this image has no CTS code

`classes2.dex` stub `com/android/systemui/navigationbar/otherbusiness/circlesearch/OplusCircleToSearchManagerEx.java`
(16 lines total):

```java
public class OplusCircleToSearchManagerEx {
    public boolean interceptStartAssistInternal(Bundle bundle) { return false; }
    public void registerObservers(Runnable runnable) { }
    public boolean updateInsetsTouchability(ViewTreeObserver.InternalInsetsInfo i, Region r) { return false; }
}
```

`classes4.dex` implementation, complete file:

```java
public final class OplusCircleToSearchManagerExImpl
        extends com.android.systemui.navigationbar.otherbusiness.circlesearch.OplusCircleToSearchManagerEx {
}
```

`com.oplus.systemui.shutdown.AssistManagerImpl.beforeStartAssistInternal()` line 55 is
therefore always false:

```java
if (zIsLockDeviceMode || this.circleToSearchManager.interceptStartAssistInternal(bundle)) {
    return;   // never taken for CTS
}
```

The only OPPO-side assist gates that remain are the legacy invocation types:

```java
if (FeatureOption.isExpRegion() && i == 5 && !navBarHelper.getLongPressHomeEnabled()) { return; }  // :59
...
if (!z2 && this.isPowerLongPressWithAssistant && i == 6) { ... OpAssistNavigationDialog ... }     // :82
```

i.e. **invocation type 5 = long-press home handle**, **type 6 = long press power with
assistant hint**. Both are behind `isExpRegion()`; the port is `domestic`, so neither
fires. `settings get secure power_long_press_with_assistant_hint` and
`op_assist_started` are both `null` — the power path is not configured either.

### 7. Not the cause (checked and excluded)

- Stale SystemUI cache: `NavBarHelper` registers `ContentObserver`s for `assistant`,
  `assist_long_press_home_enabled`, `search_all_entrypoints_enabled`,
  `assist_touch_gesture_enabled` on user `-1` and re-runs
  `updateAssistantAvailability()` (`NavBarHelper.java:126, 304, 320, 364`).
- ColourOS assistant screen: `com.coloros.assistantscreen` is running (pid 15061) and its
  `WatchService` **is bound** by the launcher —
  `ServiceRecord{480158e u0 com.coloros.assistantscreen/.watch.WatchService c:com.android.launcher}`,
  `hasBound=true`, `mCallingUid=10135`.
- Gesture mode itself: `mNavBarMode=2`, `QuickStepContract.isGesturalMode(2)==true`,
  `assistantGestureDisabled=false` and `backGestureDisabled=false` in the SysUI state dump.
- Long-press home flag: `longPressHomeEnabled=true`, `NavigationBar.mLongPressHomeEnabled=true`.
- Missing permission/role: ASSISTANT role holder = `com.google.android.googlequicksearchbox`;
  `assist_screenshot_enabled=1`; `assist_structure_enabled=1`.

## Recommended fix (not applied)

Order matters; each step is verifiable on the running DSU except step A (needs a rebuild).

### A. Ship the image as an export ("exp") region — required

Tree file (copy kept in repo at `agents/results/TASK-004/after/system_ext_etc_build.prop:195`):

```
ro.oplus.image.system_ext.area=domestic   ->   ro.oplus.image.system_ext.area=exp
```

This is a `ro.*` build prop: it cannot be changed with `setprop` at runtime (init rejects
it after `ro` properties are frozen), so it needs a `system_ext` rebuild + reboot.
`isExpRegion()` then returns true and `NavBarUtils.isAssistantAvailable()` can proceed.

Risk: `isExpRegion()` also gates a lot of unrelated SystemUI behaviour (scrim, assistant
UI, scenario assistant, etc.). It is the same switch a genuine OPPO export build uses, so
it is the least-hacky option, but it is a global behaviour change and must be regression
tested (status bar, QS, lock screen).

If a global switch is unacceptable, the alternative is to patch the single gate in
`NavBarUtils`/`NavBarHelper` smali, which is more fragile and must be re-applied on every
SystemUI update. Not recommended.

### B. Bind the Google VoiceInteractionService — required

Add to `roms/coloros/fixes/cts-role-fix/starlight-cts.sh` (after `grant_role`, before the
marker check, mirroring the existing idempotent pattern):

```sh
VIS=com.google.android.googlequicksearchbox/com.google.android.voiceinteraction.GsaVoiceInteractionService
cur=$(/system/bin/settings get secure voice_interaction_service 2>/dev/null)
[ "$cur" = "$VIS" ] || /system/bin/settings put secure voice_interaction_service "$VIS"
```

Also write the gesture flag explicitly instead of relying on the resource default:

```sh
/system/bin/settings put secure assist_touch_gesture_enabled 1
```

(The default is `android.R.bool.config_audio_ringer_mode_affects_alarm_stream`; the
setting is currently `null`, so pinning it to `1` removes one unknown from the gate.)

Both are runtime-writable, so B can be tested without a rebuild — it is *not* expected to
make the gesture work on its own while A is still `domestic`.

### C. Actual CTS overlay — required for "circle to search", optional for "assistant"

A+B give you (at best) the Google Assistant invocation. Real CTS additionally needs the
SystemUI-side CTS manager, which is empty in this image (§6). Options, in order of
preference:

1. Check whether the *export* ColorOS SystemUI (the `exp` variant of
   `SystemUI.apk`) ships a non-empty `OplusCircleToSearchManagerExImpl` and the
   `oplus.software.navbar_hidden_contextual_search` feature. If so, the port should use
   that SystemUI for the `exp` image instead of the domestic one.
2. Otherwise implement the AOSP contextual-search invocation in SystemUI: send
   `android.app.contextualsearch.action.LAUNCH_CONTEXTUAL_SEARCH` to
   `com.google.android.apps.lens.ContextualSearchEntrypoint` with the screenshot and
   invocation extras, and add `com.google.android.feature.CONTEXTUAL_SEARCH` to a
   permissions XML **only when this path exists** (adding it earlier re-disables the
   assistant trigger, see §3).
3. Defer CTS: ship A+B as "long press home handle → Google Assistant" and record CTS as
   not implemented in this base.

## What was NOT changed

- no setting was written (`voice_interaction_service`, `assist_touch_gesture_enabled`,
  region props all left as found);
- no file on the device or in the tree was modified; no APK/JAR was replaced;
- no reboot, no flash, no `gsi_tool`, no `/data` or `/data/media` write;
- the cited command outputs were captured read-only and stored under `/tmp/opencode/`.

## Resume notes

- Host: `/usr/bin/jadx`; device: `/apex/com.android.art/bin/dexdump`, `strings`, `unzip`.
- Dex sources pulled with `adb exec-out "unzip -p <apk> classesN.dex" > f.dex`.
- `jadx --single-class <fqcn>` works one class at a time and is the fast path for these
  70–98 MB APKs; full decompiles are too slow over this USB link.
- Velvet classes not yet inspected: 3,4,5,7..12 (only 2 and 6 pulled). `classes6.dex`
  holds `GatewayActivity`; the fragment that decides "should I keep running" is
  `cafv`, still unlocated.

---

# Live fix attempt (same session, 19:00–19:17) — runtime settings only

Second pass at the same live V5 DSU (`dd89fda1`, uptime unchanged, **no reboot**).
Allowed actions only: `settings put`, `setprop`, `am start`, `input`, `dumpsys`,
`logcat`, `screencap`. No tree/file edits, no flash, no `gsi_tool`.

## Result summary

| # | Live change | Applied? | Effect |
|---|---|---|---|
| 1 | `settings put secure voice_interaction_service …GsaVoiceInteractionService` | **yes** | VIS became active immediately and was bound by system_server |
| 2 | `settings put secure assist_touch_gesture_enabled 1` | **yes** | setting now `1`; no gate change on its own |
| 3 | `settings put secure assistant …GsaVoiceInteractionService` | already set | no-op |
| 4 | `setprop ro.oplus.image.system_ext.area exp` | **no** (refused) | `ro.*` frozen after boot; still `domestic` |
| — | CTS entrypoint `ContextualSearchServiceEntrypoint` | — | opens, draws, self-finishes (GSA returns `Failure`) |
| — | CTS helper `com.android.contextualsearch.LAUNCH` | — | **opens a real CTS surface** that says "Circle to Search isn't available" |
| — | bottom-handle long press | — | reaches SystemUI, still does **not** start assist |

## 1. voice_interaction_service — applied, and it works

```
$ adb shell settings put secure voice_interaction_service \
      com.google.android.googlequicksearchbox/com.google.android.voiceinteraction.GsaVoiceInteractionService
$ adb shell settings get secure voice_interaction_service
com.google.android.googlequicksearchbox/com.google.android.voiceinteraction.GsaVoiceInteractionService
```

`dumpsys voiceinteraction` changed from `(No active implementation)` to:

```
mUser=0
mComponent=com.google.android.googlequicksearchbox/com.google.android.voiceinteraction.GsaVoiceInteractionService
Session service=com.google.android.apps.gsa.nga.engine.viss.NgaVoiceInteractionSessionService
  processName=com.google.android.googlequicksearchbox:interactor  enabled=true exported=true
  permission=android.permission.BIND_VOICE_INTERACTION
```

It also bound for real (no reboot, no restart of system_server):

```
$ dumpsys activity services | grep -c GsaVoiceInteractionService   -> 8
* ServiceRecord{d32dbcf u0 …/com.google.android.voiceinteraction.GsaVoiceInteractionService c:android}
    intent={act=android.service.voice.VoiceInteractionService … mCallingUid=1000}
    Client AppBindRecord{d68c9d ProcessRecord{283e943 1677:system/1000}}
    ConnectionRecord{be6642e u0 CR FGS CAPS …}
```

So root cause 2 from the first pass is **fully fixable at runtime** — the ASSISTANT role
alone was never enough, but the setting change takes effect instantly.

## 2. assist_touch_gesture_enabled — applied

```
$ adb shell settings get secure assist_touch_gesture_enabled
1
```

No visible change by itself: `NavBarUtils.isAssistantAvailable()` still short-circuits on
`FeatureOption.isExpRegion()` before it ever reads this key.

## 3. area prop — refused, build-only confirmed

```
$ adb shell setprop ro.oplus.image.system_ext.area exp
Failed to set property 'ro.oplus.image.system_ext.area' to 'exp'.
rc=1
$ adb shell getprop ro.oplus.image.system_ext.area
domestic
```

`ro.*` properties are frozen once `init` has loaded build.prop, and there is no
`resetprop`/Magisk/KernelSU userland on this DSU (`/data/adb` is empty, no `resetprop`).
Even if the prop could be changed, `FeatureOption.isExpRegion()` is a Kotlin `lazy`
cached inside the running SystemUI process, so it would still need a SystemUI restart —
i.e. this is a **build-side fix only** (`system_ext/etc/build.prop`, then reboot).

`dumpsys` after the settings changes: `mAssistantAvailable=false` (unchanged), while
`longPressHomeEnabled=true`.

Bottom-handle long press at the handle itself (y=2385, 1200 ms) reaches SystemUI:

```
SystemUi--NavBar: NoBackGesture-->gestureBar animation: gestureBarNotHide = true,
                  isCorrectHomeHandle = true
```

…and stops there; `mCurrentFocus` stays `com.android.launcher/com.android.launcher.Launcher`,
no `startVoiceActivity`, no `GatewayActivity`, no assist log line. So the gesture wiring is
fine — it is gated out by the availability flag.

## 4. CTS entrypoint — opens, then GSA aborts it

```
$ am start -W -n …/com.google.android.apps.search.omnient.host.contextualsearch.ContextualSearchServiceEntrypoint
Status: ok   LaunchState: WARM   Activity: …GatewayActivity   TotalTime: 253
```

The window is created and drawn, then (~0.9 s later):

```
ActivityClient: activity finished by caller: … egns.finish:6
  com.google.android.apps.search.omnient.host.contextualsearch.GatewayActivity.finish:7
  cafx.n:45 elzn.n:21 emae.b:27 elzy.run:143 endk.run:24 …Executors$RunnableAdapter.call:520
```

Decompiled `cafx.n()` (Velvet `classes6.dex`) shows the rule: if the
`OmnientInvocationHandler$InvocationResult` is **not** `Success`, the activity finishes.
And `OmnientInvocationHandler.g()` (Velvet `classes2.dex`) has the first gate:

```java
if (!this.c.a()) {
    this.f.a(cagjVar, cagp.b);
    …p("Omni invocation failed: not enabled");
    return new cagu("Not enabled", true);   // -> InvocationResult.Failure -> finish()
}
```

i.e. GSA itself refuses the omnient/CTS invocation on this device.

## 5. The important new evidence: CTS says why

`ContextualSearchHelperEntrypoint` (action `com.android.contextualsearch.LAUNCH`) is the
entrypoint that actually renders the CTS surface:

```
$ am start -W -a com.android.contextualsearch.LAUNCH \
      -n …/com.google.android.apps.search.omnient.host.contextualsearch.ContextualSearchHelperEntrypoint
Status: ok   Activity: …GatewayActivity   TotalTime: 256
→ ActivityTaskManager: START u0 {… cmp=…/com.google.android.apps.search.lens.LensientActivity}
mCurrentFocus=Window{e455507 u0 com.google.android.googlequicksearchbox}
mFocusedApp=ActivityRecord{…/com.google.android.apps.search.lens.LensientActivity t31}
```

It **stays open**, and the screen shows the CTS UI with:

> **Circle to Search isn't available**

(screenshot: `/tmp/opencode/helper1.png`, 1080x2400, Google logo header, CTS icon,
close and overflow buttons). The string lives in Velvet `resources.arsc` among four
variants ("… isn't available", "… isn't available for this app", "… isn't available on
work profile apps.", "… isn't available. Try updating your Google app.") — we get the
generic one, i.e. a **device-eligibility** refusal, not an app/profile/locale-specific one.

`CONTEXTUAL_SEARCH` appears as a string in Velvet `classes2/3/6/7/8/9.dex` (13 refs in
classes3), consistent with a `hasSystemFeature("com.google.android.feature.CONTEXTUAL_SEARCH")`
eligibility check — the same capability this image does not declare anywhere (first-pass
§3).

## What this changes in the recommendation

- Root cause 2 (no VIS) is **not** a build-only problem: `settings put secure
  voice_interaction_service …` fixes it live and instantly. It must still be baked into
  `starlight-cts.sh` because a DSU re-install / data wipe resets secure settings.
- Root cause 1 (`area=domestic`) is confirmed **build-only** (ro prop + cached lazy).
- Root cause 3 is now sharper: it is not only that SystemUI's CTS manager is stubbed —
  **GSA itself reports the device as CTS-ineligible**. Adding
  `com.google.android.feature.CONTEXTUAL_SEARCH` to a permissions XML is therefore
  *required for GSA*, not just for SystemUI's `sIsSupportCircleToSearch`; but it must be
  paired with (a) the `exp` area and (b) a real SystemUI CTS trigger, otherwise enabling
  the feature only turns the assistant trigger off (`!sIsSupportCircleToSearch` in
  `NavBarUtils.isAssistantAvailable`) without giving CTS anything to fire.

## Risk / state left behind

- Two secure settings were changed on the live DSU (`voice_interaction_service`,
  `assist_touch_gesture_enabled=1`). Both are the values the build fix wants; they persist
  in this DSU's `/data` until it is wiped. Nothing else was modified.
- `setprop log.tag.cafy/ctkm/omnient VERBOSE` was set for diagnostics (harmless,
  non-persistent).
- No reboot, no flash, no `gsi_tool`, no tree or live-file writes, no `/data` wipe.
