# 12 - Feature inventory and owner decisions (the "ask first" gate)

**Rule:** the agent never removes, disables, replaces or "converts" a user-visible feature on its own. It inventories what the donor ROM has, explains what can and cannot work on sweet, offers options, and the **owner decides**. Until a row is answered, that feature is left exactly as the donor shipped it.

Why this exists: COS/OOS/RUI/HOS builds are full of unique and AI features (OPLUS camera and Hasselblad modes, AI gallery tools, voice assistant, cross-device sharing, game center, wallets, themes). Many need things a port does not bring: the donor's **vendor-side camera/HAL pieces**, **kernel hooks**, an **NPU**, or **China-region cloud accounts**. Some can be replaced or bridged. Which ones the owner cares about is the owner's call - not the agent's.

Tags: [V] verified public source, [F] first-hand, [U] owner/community, [I] engineering inference, [?] unknown.

## 1. The workflow
1. **Inventory** (read-only):
   ```
   python3 scripts/feature_inventory.py --root /data/DNA/DNA_COS17 --out /data/DNA/DNA_COS17/FEATURE_DECISIONS.md
   ```
   It scans app folders (`app`, `priv-app`, `del-app`, `del-app-pre`, `preinstall`), `<feature name=.../>` flags in `etc/permissions|extension|sysconfig`, and init services, and maps them to `assets/feature_catalog.json`. Output: a table with one row per feature found, every row **ASK**, plus the largest unmatched apps for information. Re-running keeps earlier answers.
2. **Ask the owner** (see section 3 for the wording). Camera and AI features first.
3. **Record answers** in the DECISION column: `KEEP`, `REMOVE`, `REPLACE:<what>`, `CONVERT:<how>`, `ADD:<what>`, `SKIP`. Leave `ASK` if unanswered.
4. **Act only on answered rows.** The tools enforce it:
   - `debloat_plan.py --apply`, `xml_feature_toggle.py --apply`, `apply_prop_plan.py --apply` all **refuse (exit 3)** without `--decisions FEATURE_DECISIONS.md` and while any row is still `ASK`.
   - `debloat_plan.py` removes an app only if its feature is `REMOVE`/`REPLACE:*` (or the owner approved the `unknown-apps` row and the app is on an owner-approved drop list). Core apps and the safelist are never touched.
   - `audit_tree.py` reminds you when the decisions file is missing or has undecided rows.
5. **Implement the chosen option** (section 4), one feature at a time, then boot-test it and log it in `PORT_STATE.md`.

## 2. Reading the outlook column honestly
| outlook | meaning | typical examples |
|---|---|---|
| likely | works if the glue is right | launcher, SystemUI, settings, AOD on the AMOLED, keyboards |
| partial | the app runs, parts of it do not | gallery (browsing yes, AI tools depend on cloud/models), notes/recorder, sharing, game UI, themes |
| unlikely | needs donor vendor pieces / NPU / CN cloud | OPLUS camera, voice assistant, wallets/secure element, Dolby tuning, ADFR/LTPO display options |
All of these are judgements [I]. After the first boot, **test** each feature the owner kept and report results; do not promise.

## 3. How to ask (copy this shape; it is deliberately short)
> **Camera (OPPO camera app).** What it is: the ColorOS camera with the Hasselblad/portrait modes. On your sweetin it will probably not open, because it needs camera pieces from the Find X9's own hardware side that a port does not carry. Options: (A) keep it anyway, (B) replace it with a Google Camera port for sweet, (C) use the plain AOSP/Aperture style camera, (D) try bringing the Xiaomi/MIUI camera from the base ROM (more work, results vary), (E) no camera app. My recommendation: B or C first, D only if you want the stock Xiaomi look. Which one?

Rules: one feature per question (or a small group), plain words, what it is - will it work on sweet and why - options - recommendation. Offer the interactive option chips when the chat supports them. Write the answer back into the file. Never bundle "I'll remove all the bloat" into one yes/no; show the **size** it frees so the owner can trade space against features (`size_budget.py`).

## 4. Options per feature class (what "convert" can honestly mean)
**Camera (the example the owner raised).**
- The OPLUS camera app cannot be "ported from the base ROM": the base ROM is Xiaomi's (MIUI/HyperOS), so what it contains is the **Xiaomi camera**, not the OPPO one. The OPPO app is tied to the OPLUS camera HAL extensions and tuning of the donor's vendor [I].
- Options in order of effort: **GCam port** (community builds for Xiaomi SM7150 phones exist; check one for sweet [?]) -> **AOSP/Aperture/Camera2** from a base ROM (needs the vendor HAL to expose Camera2; basic feature set) -> **MIUI/HyperOS camera port from the base ROM** (needs its framework hooks, vendor tags and libs; known to work on some Xiaomi devices in custom ROMs, results on sweet [?]) -> keep the OPLUS app (likely broken).
- Always keep the vendor camera libs from the base; the owner's `sweetin_camera_tint_fix.zip` is for the 64 MP S5KGW3 unit only. Check the sensor first: `ro.boot.cert` (`M2101K6I` = 108 MP S5KHM2) or the HAL `CHIUSECASE ... physical camera 0 name` line; the unified vendor contains both `*s5kgw3*` and `*s5khm2*` libs, so `ls` is not proof.
- If the owner picks a replacement: install it as a system/priv app **and** make sure the donor camera app is not set as the default/removed in a way that breaks intents (`CameraIntent` handlers) - test taking a photo from another app.

**AI features** (gallery tools, assistant, summaries, translation, search, mind-space style helpers)
- Classify each by what powers it: **cloud** (needs the manufacturer account and servers, often China-only), **on-device model** (needs model files and compute; sweet has no NPU), **Google** (needs GMS and OEM integration), **pure software** (may run on CPU, slowly). Present that classification to the owner; do not guess from names.
- Options: keep and test, hide the dead entry points (feature flags/props), replace with Google equivalents (needs GMS), remove.

**Cross-device / connectivity** (O+ Connect style, phone link, casting, car link): can work over standard Wi-Fi/BT; account-based links need the manufacturer cloud. Options: keep, replace with Quick Share/cast, remove.

**Gaming / performance / battery**: UI layers often run, boosts need donor kernel hooks and do nothing. Options: keep UI only, remove, hide toggles. The owner's charge-limit script needs sweet's battery node first (`baseline_capture.sh -> battery_nodes.txt`).

**CN services** (wallets, secure element payments, CN stores/clouds, community, theme store, CN browser): wallets cannot work (no donor secure element). The **theme store** is how users change themes: ask before removing it.

**Biometrics**: keep fingerprint if the vendor HAL is picked up (disable optical-FP flags); donor face unlock relies on hardware sweet lacks - ask before shipping a 2D software face unlock (weaker security).

**Telephony**: never remove IMS/VoLTE/telephony pieces without being asked; calls/data depend on them. The 5G flag is hardware-impossible and is a legitimate "convert" - still tell the owner and record it.

**Google services**: CN donors have none. `ADD:gms` is a deliberate decision (it changes which AI/search features can exist and needs package + permission XMLs: `google_apps_permissions.zip`).

**HyperOS/MIUI donors**: same-brand features survive better (same vendor tags/camera stack family), but cloud/AI parts still depend on Xiaomi servers and the donor phone's NPU.

## 5. Extending the catalog
`assets/feature_catalog.json` is data, not code: add an entry with `match.apps|features|services` regexes (case-insensitive), `needs`, `sweet_outlook`, `why`, `options`, `default`. Keep `default: "ASK"` for anything user-visible. Core system apps use `"KEEP"` and are never removed. When the owner reports an app the catalog does not know, add it with `[?]` honesty rather than guessing its function.

## 6. What the gate does NOT cover (agent judgement still required)
- Props that merely describe donor hardware (Dolby model names, resolution tables, ADFR keys) are applied by `apply_prop_plan.py` only after the gate is passed, but the *plan file* is still reviewed by the agent against the real file.
- Boot-critical glue (VNDK APEX, sepolicy mapping, first_api_level, disabling donor services that crash-loop) is **not a user-facing feature**: it is required for boot and the agent does it without asking, but reports it in plain words afterwards. If a fix would also switch off something the owner sees, ask first.
