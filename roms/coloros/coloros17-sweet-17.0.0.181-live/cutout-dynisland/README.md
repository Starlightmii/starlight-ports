# Camera Cutout / Dynamic Island — How it works in this ROM & how to port it

> Reverse-engineered from live ColorOS 17 (`CPH2573_17.0.0.181(EX01)`) on sweet.
> The Dynamic Island (pill around the punch-hole camera) works perfectly here, and the
> whole mechanism is captured below so other ports can replicate it.

---

## The 5 layers that make it work

| Layer | What | Where it lives | File saved here |
|-------|------|----------------|-----------------|
| 1. Cutout shape | The punch-hole path + rect | `android.frameworkres.overlay.display.product` (product RRO) | `overlays/framework_res_overlay.display.product.apk` |
| 2. Cutout position | Camera hole coordinates | `ro.oplus.display.screenhole.positon` | `props/cutout_props.txt` |
| 3. Per-app cutout mode | show/hide per app | `oplus-framework.jar` → `OplusDisplayCompatUtils` | `framework/OplusDisplayCompatUtils.java` |
| 4. Compatibility config | app blacklist/sizelist | `/system_ext/etc/sys_display_compat_config.xml` | `config/sys_display_compat_config.xml` |
| 5. Dynamic Island UI | the pill animation | `SystemUIPlugin.apk` → `SeedlingPluginService` | `plugin/SystemUIPlugin.apk` |
| + Status bar overlay | systemui cutout layout | `SystemUISweetOverlay.apk` | `overlays/SystemUISweetOverlay.apk` |

---

## 1. The cutout shape (the most important part)

The punch-hole shape is defined in **`android.frameworkres.overlay.display.product`**,
which overlays `framework-res.apk`. Its resources (as extracted):

```
string/config_mainBuiltInDisplayCutout          = "M -24.5 51.75 a 24.5 24.5 0 1 0 49 0 a 24.5 24.5 0 1 0 -49 0 Z"
string/config_mainBuiltInDisplayCutoutRectApproximation = "M 0,0 H -33 V 93 H 33 V 0 H 0 Z"
dimen/rounded_corner_radius      = 90px
dimen/rounded_corner_radius_top  = 90px
dimen/rounded_corner_radius_bottom = 90px
dimen/status_bar_height_default   = 100px
dimen/status_bar_height_portrait  = 100px
```

- `config_mainBuiltInDisplayCutout` = an SVG path for the hole. On sweet it is a circle:
  `M -24.5 51.75 a 24.5 24.5 ... Z` → radius 24.5 (at density 2.75 → ~67px diameter).
- `config_mainBuiltInDisplayCutoutRectApproximation` = the safe/reduced rect.

**Live value (authoritative, from `dumpsys display`):**
```
DisplayCutout{insets=Rect(0, 93 - 0, 0) ... boundingRect=Rect(507, 0 - 573, 93) ...}
```
So the hole is centered around x=540 (middle of 1080), width ~66, top inset 93px — exactly matching
the screenhole prop below.

## 2. The position prop

```
ro.oplus.display.screenhole.positon = 515,30:565,80
```
Format: `x1,y1:x2,y2` = top-left and bottom-right of the camera hole in pixels.
The `OplusPropertyList.PROPERTY_SCREENHOLE_POSITION` constant reads it, and
`OplusDisplayCompatUtils.SCREEN_REGION_STR` parses it into the cutout region.

Also relevant: `ro.miui.notch = 1`, `ro.sf.lcd_density = 440`.

## 3. Per-app cutout mode (the engine)

`OplusDisplayCompatUtils` (in `oplus-framework.jar`) decides whether each app lays out
inside/around the cutout:
- Modes: `CUTOUT_MODE_DEFAULT=0`, `CUTOUT_MODE_SHOW=1`, `CUTOUT_MODE_HIDE=2`.
- Cutout positions: `LEFT=1`, `MIDDLE=2`, `NONE=0`.
- It maps supplier types (14,4,5,6,18,16,17,10,11) to a mode, and maintains per-app lists:
  - `key_display_nonimmersive_local_apps` (default/non-immersive)
  - `cutout_hide_app_list` (hide)
  - `key_display_immersive_local_apps` (show/immersive)
- `setDisplayCutoutType()` reads `ro.oplus.display.screen_heteromorphism` (or the screenhole
  position) and sets cutout type 1 or 2 based on hole coordinates (`x1>=50 || x2>=300`).

## 4. The compatibility config

`/system_ext/etc/sys_display_compat_config.xml` (version 20260811) tells the framework which
apps need display-compat layout (share, blacklist, sizelist). This is what stops apps from
drawing under the hole / letterboxing badly.

## 5. The Dynamic Island pill (Seedling)

`SystemUIPlugin.apk` (`com.oplus.systemui.plugins`) contains **`SeedlingPluginService`**
(`com.oplus.systemui.plugins.seedling.plugin.SeedlingPluginService`) — this renders the
"seedling"/Dynamic Island pill that grows out of the camera hole for notifications, calls,
timer, etc. It is a plugin loaded by SystemUI.

`SystemUISweetOverlay.apk` (`com.android.systemui.overlay.sweet`) is the SystemUI RRO that
lays out the status bar around the punch hole (targets `com.android.systemui`).

---

## How to port Dynamic Island to another ROM

### Must-have (to get the punch-hole cutout itself)
1. **Set the prop** in the port's `build.prop` (or a module):
   ```
   ro.oplus.display.screenhole.positon=515,30:565,80
   ro.miui.notch=1
   ro.sf.lcd_density=440
   ```
2. **Add the framework overlay** `framework_res_overlay.display.product.apk` → or set
   `config_mainBuiltInDisplayCutout` + `config_mainBuiltInDisplayCutoutRectApproximation`
   in a `framework-res` overlay for the target density. The path/rect must match the actual
   camera hole position of the target device.
3. **Carry the OPLUS display-compat engine**: `oplus-framework.jar`
   (`OplusDisplayCompatUtils`/`OplusDisplayCompatData`) so per-app cutout modes work.
4. **Add `sys_display_compat_config.xml`** to `/system_ext/etc/`.

### For the animated Dynamic Island pill
5. **Add `SystemUIPlugin.apk`** (Seedling plugin) and enable it; it plugs into SystemUI.
6. If the target SystemUI is not OPLUS, the Seedling plugin needs the OPLUS SystemUI plugin
   host — you can pair it with the `SystemUISweetOverlay` RRO and the OPLUS SystemUI bits.

### Gotchas
- The cutout coordinates are per-device. sweet's hole is centered at x≈540, y≈46 (66px wide,
  top inset 93). Other devices must set their own `screenhole.positon` and path.
- Density matters: the path is in dp-ish units; at 440 density the 24.5 radius ≈ 67px hole.
- If `config_mainBuiltInDisplayCutout` is empty and no overlay supplies it, the display reports
  no cutout → no Dynamic Island. That's the #1 thing to check.
- The `screen_heteromorphism` prop also triggers the cutout type logic.

---

## Files in this folder
- `props/cutout_props.txt` — all live cutout/notch/density/sensor props
- `overlays/framework_res_overlay.display.product.apk` — the cutout-shape RRO (the key file)
- `overlays/SystemUISweetOverlay.apk` — SystemUI cutout layout RRO
- `plugin/SystemUIPlugin.apk` — the Seedling (Dynamic Island) plugin
- `framework/OplusDisplayCompatUtils.java` + `OplusDisplayCompatData.java` + `OplusPropertyList.java` — decompiled engine
- `config/sys_display_compat_config.xml` — per-app display-compat config
