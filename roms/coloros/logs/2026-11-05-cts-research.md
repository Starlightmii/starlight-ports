# Circle to Search (CTS) Research — ColorOS 17 / sweet port

Date: 2026-11-05 (research only, no device/tree changes)

## Summary

- **What the real implementation looks like:** Stock ColorOS 17 SystemUI ships a working `com.android.systemui.navigationbar.OplusCircleToSearchManagerExImpl` (logcat shows `OplusCircleToSearchManagerExImpl-->updateInsetsTouchability ...` on real devices). It is injected by Dagger at case 1683 and is the OEM's gate between the nav-bar long-press and `ContextualSearchManagerService.startContextualSearch(ENTRYPOINT_LONG_PRESS_NAV_HANDLE=1)`. The ported SystemUI instead contains an empty stub (`interceptStartAssistInternal` returns nothing, `registerObservers` no-op), so `AssistManagerImpl.beforeStartAssistInternal` falls through to the legacy assistant and never calls `startContextualSearch`.
- **How OEMs/AOSP wire the trigger:** AOSP/Lineage/Statix wire it in `NavigationBar.onHomeLongClick` / `AssistManager` by calling `contextualSearchManager.startContextualSearch(ENTRYPOINT_LONG_PRESS_NAV_HANDLE)` directly (see Statix patch: `contextualSearchManager.startContextualSearch(ContextualSearchManager.ENTRYPOINT_LONG_PRESS_NAV_HANDLE)`). Pixel/OxygenOS additionally gate on config flags (`press_hold_nav_handle_to_search`, `oplus.software.navbar_hidden_contextual_search` is only a gate, not an impl selector). ColorOS's own path goes through the Oplus-specific manager + `OplusOcrScreenBusiness.onLongPressed`.
- **Known working community approach:** Xposed/LSPosed modules (`fuck-andes`, `Oplus-Assistant-Hook`) do NOT fix the stub; they **bypass** it. In SystemUI they hook `OplusOcrScreenBusiness.onLongPressed` (or the gesture-bar long-press) and call `IContextualSearchManager$Stub.asInterface(ServiceManager.getService("contextual_search")).startContextualSearch(1)` directly, while relaxing `ContextualSearchManagerService.enforcePermission("startContextualSearch")` for the SystemUI caller and forcing `getContextualSearchPackageName()` to GSA. They also spoof the device as Samsung S24 Ultra inside GSA.
- **No config-only fix:** There is no resource/feature flag that swaps the empty stub for a real impl; the class is compiled into the ported SystemUI APK. `config_defaultContextualSearchPackageName` / `contextual_search_package` only enable CSMS + GSA eligibility, which are already correct in our port.
- **Overlay-app fallback:** `oppo-cts` / `MiCTS` provide a non-native overlay (transparent touch area over nav bar) that calls the same binder with caller spoofing. Works without patching SystemUI but is not "native".

## References

- https://github.com/sunbiz1024/fuck-andes — `SystemUiHooks.kt` (direct binder trigger), `ContextualSearchHooks.kt` (service bootstrap + permission relaxation + package override)
- https://github.com/Andrea-lyz/Oplus-Assistant-Hook — module structure (GestureBarHooker, ContextualSearchHooker, DeviceSpoofHooker)
- https://github.com/ashiyalice/oppo-cts — overlay trigger + GMS flag injection + Samsung S24 Ultra spoofing
- https://github.com/parallelcc/MiCTS — cross-version CTS trigger (VIS/CSHelper/CSService); Android 15+ uses `ContextualSearchManager`
- Statix patch (review.statixos.com android_packages_apps_Statix_SystemUI ~15152) — minimal AOSP-style wiring: inject `ContextualSearchManager`, call `startContextualSearch(ENTRYPOINT_LONG_PRESS_NAV_HANDLE)` in `startAssist` case 2
- https://android.googlesource.com/platform/frameworks/base/+/master — `ContextualSearchManagerService.java`, `ContextualSearchManager.java` (entrypoint constants, ACCESS_CONTEXTUAL_SEARCH)
- ColorOS logcat evidence: `SystemUi--NavBar: OplusCircleToSearchManagerExImpl-->updateInsetsTouchability ...` (real impl present in stock)
- XDA: https://xdaforums.com/t/circle-to-search.4703477/ (MiCTS pointer); OnePlus community threads on CtS rollout

## Recommendation (for the port)

**Patch SystemUI smali** to make the nav-bar long-press path call `IContextualSearchManager.startContextualSearch(1)` directly, mirroring `fuck-andes/SystemUiHooks.kt` `triggerCircleToSearch()`. Concretely: in the method that handles long-press nav handle (or inside `AssistManagerImpl.beforeStartAssistInternal`'s Oplus branch), replace the empty `interceptStartAssistInternal` body with a call to `ServiceManager.getService("contextual_search")` → `IContextualSearchManager$Stub.asInterface` → `startContextualSearch(1)`, returning `true` to consume the event. Also ensure `ACCESS_CONTEXTUAL_SEARCH` is granted to SystemUI (privapp-permissions) — already present but inert until the call site exists.

Keep the existing platform plumbing (CSMS boot, `contextual_search_package`, GSA eligibility) and add device spoofing for GSA (Samsung S24 Ultra properties) as a separate, well-scoped step.

## Risk assessment

| Approach | Effort | Risk | Notes |
|---|---|---|---|
| **Smali patch SystemUI (recommended)** | Medium (one method body) | Medium | No runtime dependency; survives updates only if re-patched. Must preserve return semantics so AssistManager doesn't fall through. Risk of bootloop if smali mismatch; mitigate with backup + test on DSU first. |
| Config-only fix | Low | None but ineffective | No flag selects a real impl; stub remains empty. Not viable. |
| KSU/LSPosed module (fuck-andes style) | Low (install APK) | Low-Medium | Fastest validation; requires root + LSPosed on every device. Good for proving the trigger before baking. Doesn't fix the ROM itself. |
| Overlay app (oppo-cts/MiCTS) | Low | Low | Non-native UX, extra overlay permission, battery/latency overhead. Acceptable as interim. |
| Full OplusCircleToSearchManagerExImpl reimplementation in Java | High | High | Would need Dagger wiring + insets/touchability logic; only worth it if targeting "100% native" and stock sources available (we don't have them). |

**Suggested sequence:** validate with fuck-andes module on a rooted test build → bake the minimal smali patch into the ROM SystemUI → add GSA spoofing → package. Do not commit until tested.
