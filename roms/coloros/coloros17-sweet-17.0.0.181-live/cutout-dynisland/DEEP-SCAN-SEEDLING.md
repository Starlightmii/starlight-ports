# Dynamic Island ("Seedling") — Deep Scan

> Decompiled from `SystemUIPlugin.apk` (`com.oplus.systemui.plugins`, v17.000.002).
> This is the full engine behind the punch-hole Dynamic Island pill. All 4272 source
> files are in `plugin/src/`. This doc maps the architecture and what a port must host.

---

## Package map

| Package prefix | What it is |
|----------------|------------|
| `com.oplus.systemui.plugins.seedling.*` | the Seedling (Dynamic Island) engine served by SystemUI |
| `com.oplus.seedling.sdk.*` | public SDK (`SeedlingSdk`) for apps to push a "seed" |
| `com.pantanal.server.*` | the "Pantanal" seed server-side (DB, protocols) |
| `com.oplus.systemui.livealert.seedling.*` | LiveAlert integration (origins + sources) |
| `pantanal.app.seedling.*` | card/UI rendering (SeedlingCard, engine) |

## Public SDK surface (`com.oplus.seedling.sdk`)

- `SeedlingSdk` — entry point. Key calls:
  - `init(context, EngineType, InitCallback)` — engine init.
  - `isSeedlingSupport(context, cb)` — checks feature support (gated by `SeedlingIntentUtil.queryIsSeedlingSupport`).
  - `isSupportFluidCloud(context, cb)` — checks cloud (Fluid Cloud) support.
  - `SeedlingSdk.isSupportFluidCloud` is called per-user by the origin controller.
- `SeedlingInitConfig`, `SeedlingSdkConfigBean`, `SeedlingConstants`, `SeedlingIntentUtil`,
  `SeedlingUtils`, `SeedlingClassLoader`, `SeedlingSdkPluginFileUtils`.
- `EngineType` (in SDK): the engine mode.
- `InitStatus`: `INITED=2`, `NOT_INITED=1`.
- `SeedlingPluginFeatures`: feature flags (init SDK w/ user context=1, plugin exchange git
  commit=2, notify gas blur=3, init in child thread=4, test=10000).

## Engine + Service

- `SeedlingPluginService` (com.oplus.systemui.plugins.seedling.plugin) — the SystemUI plugin
  service; wires everything. Depends on SystemUI plugin host:
  - `com.android.systemui.plugins.statusbar.SeedlingPlugin`
  - `com.android.systemui.plugins.statusbar.SysUiStateController`
  - `com.android.systemui.plugins.statusbar.TaskStackChangeController`
  - `com.android.systemui.plugins.OplusPluginDependency`
  - `com.android.systemui.plugins.annotations.Requirements/Requires`
- `SeedlingCardServerProvider`, `SeedlingServerProvider`, `SeedlingSourceProvider`,
  `SeedlingSdkController` (per-user init).
- `PluginDependencyManager`, `PluginProxyManager`, `LiveAlertStarterResolver`
  (loads starter classes from `R.array.live_alert_starter_class_list`).

## Render/UI

- `CapsuleContainerRoot`, `FakePluginFrame` — the capsule (pill) view that grows from the hole.
- `CardContainer`, `InstantContainer` — card (full island) vs instant (compact) containers.
- `SeedlingCardImpl`, `SeedlingEngine` (pantanal.app.seedling) — card lifecycle (init,
  intercept UI data + render, drag end, destroy data channel).
- `SeedlingType`: `LIVE=1`, `IMMEDIATE=2`.

## Data / persistence

- `SeedlingDatabase` — Room DB `seedling-upk-manager.db` (ver 4, migrations 1→2→3→4).
- `SeedlingDBManager`, `SeedlingConfig`, `upkDao()`, `SeedlingServiceInfo`.

## The "seed" event model

The Dynamic Island shows "seeds" from:
- **Notifications** (`ENTRY_NOTIFICATION=16`)
- **Status bar items** (`ENTRY_STATUS_BAR=8`)
- **AOD** (always-on-display) items (`ENTRY_AOD=4`)

`EntryType` enum `{ENTRY_STATUS_BAR(8), ENTRY_NOTIFICATION(16), ENTRY_AOD(4)}` drives where a
seed is rendered (capsule/instant/card) and which state machine handles it.

## How it plugs together

1. SystemUI loads the Seedling plugin service (`SeedlingPluginService`).
2. It resolves starter classes from `live_alert_starter_class_list`.
3. `SeedlingSdkController` initialises the SDK per-user (`SeedlingSdk.init`).
4. Sources (`SeedlingSourceProvider`) feed origins (`livealert/seedling/origin/*`) with events.
5. The state machine (`seedling/engine/statemachineengine/*`) drives capsule/card states.
6. UI renders into `CapsuleContainerRoot`/`CardContainer` anchored at the camera cutout.
7. The cutout anchor comes from the display cutout (see `README.md` — the screenhole prop
   + framework overlay path).

## What a NON-OPPO port needs to host this

This plugin is **tightly coupled to OPLUS SystemUI**. To reuse it on another ROM you need:
1. The **OPLUS SystemUI** (or its plugin host interfaces: `SeedlingPlugin`,
   `SysUiStateController`, `TaskStackChangeController`, `OplusPluginDependency`).
2. The cutout configured (screenhole prop + framework overlay) so the pill anchors correctly.
3. The dependencies the plugin imports: `com.heytap.log`, `com.oplus.osense`,
   `com.oplus.dispatch` (OCDHandler), `com.oplus.drs.statistics`, `com.oplus.pantanal.*`,
   `com.android.systemui.plugins.*`.
4. `SystemUIPlugin.apk` installed as a SystemUI plugin and loaded.

**Pragmatic port path:** if you don't want to port the whole OPLUS SystemUI, use the *cutout*
setup (README.md layers 1–4) to get a correct punch-hole, and implement a lightweight island
of your own using the `EntryType`/seed concept — the full Seedling plugin is heavy and depends
on OPLUS SystemUI internals.

---

## Files in `plugin/`
- `SystemUIPlugin.apk` — the plugin APK (v17.000.002).
- `src/**` — all 4272 decompiled source files (jadx).
