# V10 final cutout defaults and live tuning shorthand

Owner-confirmed final state on live V10, 2026-11-24. This is the default to save for future V10 repacks and live reapplication.

## Final verified values

| Item | Value |
|---|---|
| Device | sweetin / M2101K6I |
| Resolution | 1080x2400 |
| Physical density | 440 |
| Smallest width | 392 dp |
| Cutout property | `ro.oplus.display.screenhole.positon` |
| Final cutout value | **`507,7:573,90`** |
| V8 original value | `507,40:573,123` |
| Pointer location | Off (`settings get system pointer_location = 0`) |
| SELinux at save time | Permissive |
| Boot state | Boot complete |

Current framework cutout (verified at save time):
- `config_mainBuiltInDisplayCutout = M -24.5 51.75 a 24.5 24.5 0 1 0 49 0 a 24.5 24.5 0 1 0 -49 0 Z`
- `DisplayCutout` bounding rect: `Rect(507, 0 - 573, 93)`
- `density={2.75}`, `scale={1.0}`

Required Developer Options setting (owner decision 2026-11-24):
- **Display cutout = Punch Hole cutout — always use this.**
- Overlay that must be enabled: `com.android.internal.display.cutout.emulation.hole`.
- Other emulation overlays must stay disabled: corner, double, tall, waterfall.
- Fabricated overlays `com.android.shell:StarlightSweetCutoutFix` and `com.android.shell:StarlightSweetCutoutAligned` must stay disabled.
- Do not use the default/full cutout; owner says it is too big.

Current overlay state (verified after owner decision):
- `[x] com.android.internal.display.cutout.emulation.hole`
- `[ ] com.android.internal.display.cutout.emulation.corner`
- `[ ] com.android.internal.display.cutout.emulation.double`
- `[ ] com.android.internal.display.cutout.emulation.tall`
- `[ ] com.android.internal.display.cutout.emulation.waterfall`
- `[ ] com.android.shell:StarlightSweetCutoutFix`
- `[ ] com.android.shell:StarlightSweetCutoutAligned`
- With punch-hole emulation enabled, framework lookup becomes the emulation path `M 128,83 ... @left`; the saved Oplus property remains `507,7:573,90`.
- Density override from earlier testing was cleared; final is physical `440` only (no 441 override).

## Value format

`ro.oplus.display.screenhole.positon` format:

```text
left,top:right,bottom
```

Final value `507,7:573,90` means:

- left = 507 px
- top = 7 px
- right = 573 px
- bottom = 90 px
- width = 66 px
- height = 83 px
- center = approximately `(540, 48.5)` px

## Owner direction shorthand used in this tuning session

This is the shorthand the owner used while tuning the live cutout. It is not standard Android coordinate wording; follow it exactly for future requests unless the owner says otherwise.

| Owner says | Apply to property |
|---|---|
| `up N` | add `N` to both Y values: `top+N`, `bottom+N` |
| `down N` | subtract `N` from both Y values: `top-N`, `bottom-N` |
| `right N` | add `N` to both X values: `left+N`, `right+N` |
| `left N` | subtract `N` from both X values: `left-N`, `right-N` |

Examples from final value:

```text
current: 507,7:573,90

up 2    -> 507,9:573,92
down 2  -> 507,5:573,88
right 1 -> 508,7:574,90
left 1  -> 506,7:572,90
```

Important:
- Only integer pixels are accepted. A `.5` value caused `ScreenHoleHolder: NumberFormatException`.
- After every change, restart SystemUI and verify the property/UI.
- Keep DPI at 440. Do not use 480 or 560 for this device.

## Live reapply command

```sh
adb root
adb shell '/data/adb/ksu/bin/resetprop ro.oplus.display.screenhole.positon 507,7:573,90'
adb shell 'kill -9 $(pidof com.android.systemui)'
sleep 15
adb shell 'cmd overlay enable com.android.internal.display.cutout.emulation.hole'
adb shell 'cmd overlay disable com.android.internal.display.cutout.emulation.corner'
adb shell 'cmd overlay disable com.android.internal.display.cutout.emulation.double'
adb shell 'cmd overlay disable com.android.internal.display.cutout.emulation.tall'
adb shell 'cmd overlay disable com.android.internal.display.cutout.emulation.waterfall'
adb shell 'wm density reset'
adb shell 'wm density 440'
adb shell 'getprop ro.oplus.display.screenhole.positon; wm density; cmd overlay list | grep internal.display.cutout'
```

## Rollback value

V8 original cutout value:

```text
507,40:573,123
```

## Evidence

Final screenshot at this value:
- `roms/coloros/logs/v10-cutout-up1-more-3.png`

Related reports:
- `roms/coloros/logs/2026-11-24-v10-cutout-tap-alignment.md`
- `roms/coloros/logs/2026-11-24-v10-cutout-user-choice.md`
- `roms/coloros/logs/2026-11-24-v10-power-island.md`

No flash, reboot, fastboot, wipe, or KSU module was used to save these defaults.
