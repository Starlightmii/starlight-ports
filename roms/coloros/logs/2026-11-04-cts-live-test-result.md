# 2026-11-04 — Circle to Search live test (V6 DSU): contextual_search_package

## State
task: cts-live-test-v6
status: done
device: dd89fda1 (sweetin, uid=0 su context), Android 17 / ColorOS 17 V6 DSU
build: CP2A.260605.016 Starlight build
last_verified:
- `cmd overlay lookup android android:string/config_defaultContextualSearchPackageName` -> "" (empty; sanity `android:string/ok` -> "OK")
- `service call contextual_search 1` -> "service: Service contextual_search does not exist"
- `service list | grep -i contextual` -> only `contextual_mode: [android.app.modes.IContextualModeManager]`
- after setting: `settings get secure contextual_search_package` -> com.google.android.googlequicksearchbox
- screenshot after: still "Circle to Search isn't available"
next_step: none for this test; to actually enable CTS the framework default must be set at build/boot time (see Verdict).

## Settings — before / after

| key | before | after |
|---|---|---|
| `secure contextual_search_package` | `null` | `com.google.android.googlequicksearchbox` |
| `secure voice_interaction_service` | `` (empty) | `com.google.android.googlequicksearchbox/com.google.android.voiceinteraction.GsaVoiceInteractionService` |
| `secure assist_touch_gesture_enabled` | `null` | `1` |

Also observed (pre-existing): `assistant` = GSA voice service, `assist_structure_enabled` = 1, `assist_screenshot_enabled` = 1.

## Entrypoint component note (important)
The component named in the task does **not exist** in V6's Velvet:
`com.google.android.googlequicksearchbox/com.google.android.apps.gsa.contextualsearch.ContextualSearchServiceEntrypoint`
-> `Error type 3 ... does not exist`.

`dumpsys package` shows the real V6 components:
- `com.google.android.apps.search.omnient.host.contextualsearch.ContextualSearchServiceEntrypoint`
- `com.google.android.apps.search.omnient.host.contextualsearch.GatewayActivity`
- `com.google.android.apps.lens.ContextualSearchEntrypoint` (also handles the same action)

Tests below use the real `...search.omnient.host...` component.

## Before (control, settings still null)
```
am start -W -a android.app.contextualsearch.action.LAUNCH_CONTEXTUAL_SEARCH \
  -n com.google.android.googlequicksearchbox/com.google.android.apps.search.omnient.host.contextualsearch.ContextualSearchServiceEntrypoint
Status: ok / Activity: ...GatewayActivity
```
logcat:
```
11-04 21:52:42.099 31619 31664 I cacj : Omnient is not available - no invocation type
```
Screen: Google Lens shell with **"Circle to Search isn't available"** (screenshot 46,537 B).

## After (all three settings applied, then relaunch)
Settings persisted and were re-read after every step.

- Run at 21:53:24 and a repeat at 21:54:18 (5 rapid screenshots):
  - GatewayActivity opens, immediately starts `...search.lens.LensientActivity`
  - LensientActivity is visible for ~2 s, then finishes back to launcher
  - **The `cacj: Omnient is not available - no invocation type` line is gone**
- Fresh-process verification (force-stop GSA at 21:55, relaunch):
  - still **no** `cacj` line
  - screen is still the same **"Circle to Search isn't available"** page (46,537 B, byte-identical size to the before shot)
- Focused run at 21:57 (pid 6421):
```
21:57:00.425 6421 6560 I A : Invoked omni from ContextualSearchService
21:57:00.544 6421 6421 D ActivityClient: activity finished by caller: ... GatewayActivity.finish ...
```
GatewayActivity calls `finish()`, LensientActivity shows the "isn't available" page, then exits.
No selection/camera UI, no working CTS session.

## Service check
```
service call contextual_search 1
  -> service: Service contextual_search does not exist
service list | grep -i contextual
  -> 95 contextual_mode: [android.app.modes.IContextualModeManager]
dumpsys -l | grep -i contextual
  -> contextual_mode
```
No `contextual_search` / `ContextualSearchManagerService` before or after.

## Why (matches the diagnosis, now confirmed live)
- `config_defaultContextualSearchPackageName` is empty (`cmd overlay lookup` -> "").
- SystemServer registers `ContextualSearchManagerService` (binder name `contextual_search`)
  **only at boot, and only when that resource is non-empty**.
- Writing `secure contextual_search_package` at runtime is just a Settings row; it cannot
  create a binder service. So the manager still never starts.
- GSA now gets past the "no invocation type" log line (it sees a package name), but with no
  `contextual_search` service there is still no working invocation/session, so the gateway
  refuses and shows the same "Circle to Search isn't available" page.

## Verdict
The hypothesis is **not confirmed as a runtime fix**. Setting the three secure keys alone does
**not** make CTS available:
- `contextual_search_package` is now set/persisted, but there is no consumer (no manager service).
- `cacj: Omnient is not available - no invocation type` disappears, but that is necessary, not sufficient.
- "Circle to Search isn't available" still appears, and the entrypoint still refuses.

To actually enable CTS, the framework default must be non-empty **before system_server starts**
(i.e. patched `framework-res` / RRO for `config_defaultContextualSearchPackageName`, then boot),
so that `contextual_search` is registered. A runtime `settings put` cannot do it.

## Caveats / notes
- No reboot, flash, or gsi_tool was run (per live-test rules). Because the gate is boot-time,
  a reboot with these settings persisted was not tested and, per AOSP SystemServer code, is
  unlikely to change anything while the resource stays empty.
- Side observation, unrelated to the test: at 21:54:02 `init` pid 4723 aborted (SIGABRT).
  pid 1 init and system_server (2574) stayed alive; `sys.boot_completed=1`, uptime 28 min,
  no reboot occurred.
- Settings were left applied (they match the intended V6 state); nothing on disk was modified
  except this log.

## Log
- 21:52 baseline: contextual_search_package=null, voice_interaction_service=, assist_touch_gesture_enabled=null
- 21:52:41 before-run -> GatewayActivity -> LensientActivity -> "Circle to Search isn't available"; cacj "no invocation type"
- 21:53:06 settings put (all three) -> readback OK
- 21:53:24 after-run -> surface still appears; cacj line absent
- 21:54:18 repeat -> same; screenshots identical
- 21:55:19 force-stop + fresh run -> no cacj; same surface
- 21:56 `service call contextual_search 1` -> does not exist
- 21:56 `cmd overlay lookup ...config_defaultContextualSearchPackageName` -> "" 
- 21:57 focused run -> "Invoked omni from ContextualSearchService", GatewayActivity.finish
