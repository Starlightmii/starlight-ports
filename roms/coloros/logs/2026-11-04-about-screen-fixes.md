# About banner restoration + screen/density audit (V4, 2026-11-04)

## State

```
task: about-screen-fixes-2026-11-04
status: built-verified; tree apply + boot test pending
device: dd89fda1 (sweetin), V4 DSU, adb root (uid=0)
live density: wm density 440, ro.sf.lcd_density 440, vendor.display.lcd_density 480
live display: 1080x2400 @120, cutout Rect(507,0-573,93), roundedCorners radius 132
trees: /data/DNA/DNA_V3_MERGED and DNA_V2_FINAL not mounted (DSU owns /data)
```

No reboot, flash, or live read-only edit was performed.

## 1. About page regression

### What V4 shipped

`about-github-link` replaced `xml/device_info` with a 35-key screen whose first
row was a `SettingsSimpleJumpPreference` titled `developer: starlight ⭐`. The
category entries were **not** stripped (key-list parity below); the regression
was that the **banner card was gone** and the standalone row took its place.

The banner is `AboutDeviceOtaUpdatePreference` (`key_ota_update`). V4 removed
`com.oplus.ota`, so `OtaUpdateController.getAvailabilityStatus()` returns
unavailable and removes that key. Keeping the stock key would remove the
restored banner again.

### Fix

New fix folder: `roms/coloros/fixes/starlight-about-banner/`.

- Full stock `device_info.xml` (35 keys) with the banner on a private key:

```xml
<com.oplus.settings.widget.preference.AboutDeviceOtaUpdatePreference
    android:title="@com.android.settings:string/about_device"
    android:key="starlight_about_banner"
    android:order="@com.android.settings:integer/key_ota_update_order" />
```

- `string/about_phone_already_last_version` -> `developer: starlight ⭐`
  (the no-update path sets `mUpdateTxt` from `0x7f15006b`; verified in
  `AboutDeviceOtaUpdatePreference.smali:6041`).
- Drawables from `starlight-about-branding`: banner background (also used as
  the video last frame), placeholder, brand logo.
- The video itself is already Starlight on V4:
  `/my_product/decouping_wallpaper/common/wallpaper_group/00_ColorOS15/ColorOS1506.mp4`
  (`5fbe054c7f4fb6005f2bad9fd1f21f18`, 13,245,870 B).
- Click: rebuilt `com.starlight.aboutlink` (versionCode 3) with a
  case-insensitive `developer` + `starlight` button match and a
  `BOOT_COMPLETED` receiver that self-enables the accessibility service using
  `WRITE_SECURE_SETTINGS` (privapp whitelist). Same signer as the V2 helper, so
  an existing data install upgrades cleanly.

### Verification

```
# key parity: live stock Settings.apk vs new overlay
stock=35 new=35
-only key_ota_update
+starlight_about_banner

# device idmap2 create --ignore-overlayable
0x7f08076d -> 0x7e010000 drawable/about_device_top_bg_normal
0x7f08076f -> 0x7e010001 drawable/about_device_top_video_last_frame_17
0x7f080777 -> 0x7e010002 drawable/about_device_top_video_placeholder_17
0x7f0807fe -> 0x7e010003 drawable/brand_logo
0x7f15006b -> 0x7e020000 string/about_phone_already_last_version
0x7f1800d4 -> 0x7e030000 xml/device_info

# helper
versionCode=3 versionName=1.2
uses-permission WRITE_SECURE_SETTINGS
uses-permission RECEIVE_BOOT_COMPLETED
signer SHA-256 5ef3aa15... same as assets/StarlightAboutLink.apk (v2)
```

Built outputs:

```
44cacff57b083840a85329506492ddac55003b0e54cc97c8138a070dee2224c2  934662  StarlightAboutOverlay.apk
9177eace2935691b92ad9789f7c07e6e56763f9f0cd0563845f10c7692accfd3   12767  StarlightAboutLink.apk
029e08ba8729bab882b26e9ce7c84bd060901ad4101563437fbc3803c13e85f9          privapp-permissions-com.starlight.aboutlink.xml
```

## 2. Status-bar right cluster / screen corners

This was **already fixed in V4** and is not a remaining defect.

```
/my_product/build.prop:83
ro.oplus.display.screenhole.positon=507,40:573,123

dumpsys ...SystemUIService
isHoleCenter:true isHoleRight:false lastHoleLeft:507 screenSize:1080
statusBarPaddingLeft=65 statusBarPaddingRight=65
status_bar_end_side_content 0,0-235,70   (not the old 62 px box)
statusIcons 0,0-130,55 ; battery_icon_view 3,5-83,49
```

The V3 diagnosis line `679,40:762,123` was the donor 1440-space hole; the V4
tree already carries the measured 1080 value. The screenshot (`current-home.png`,
1080x2400) shows the battery icon at the far right, not clipped.

## 3. Density

```
wm density                 -> Physical density: 440
ro.sf.lcd_density          -> 440
ro.oplus.density.fhd_default -> 440
vendor.display.lcd_density -> 480
```

Effective framework density is already correct (440). The only stale value is
`vendor.display.lcd_density`, set by
`/vendor/bin/init.qcom.early_boot.sh` in the `fb_width >= 1080` branch:

```
line 80-81: elif [ $fb_width -ge 1080 ]; then
                setprop vendor.display.lcd_density 480
```

`init.qcom.rc:97` copies it into `ro.sf.lcd_density`, but the read-only
`ro.sf.lcd_density=440` from `/vendor/build.prop:619` wins, so the framework
stays at 440. The 480 remains visible to vendor consumers only.

**Decision:** patch only the 1080 branch to 440 in the tree. Do **not** touch the
second `480` at line 227 (product-specific `msm8996` case). `ro.sf` and
`ro.oplus.density.fhd_default` are already 440 and need no edit.

## 4. Rounded corners / camera cutout

- `DisplayDeviceInfo` reports `RoundedCorners{[TopLeft/TopRight/BottomRight/BottomLeft radius=132]}`
  and cutout `Rect(507,0-573,93)`. These come from the display device/HWC.
- `android.frameworkres.overlay.display.product` is enabled and resolves
  `android:dimen/rounded_corner_radius` to `132.0px`; `cmd overlay dump` shows
  `STATE_NO_IDMAP` for the `/my_product` copy, but resource resolution uses the
  identical `/product` copy (`md5 15f27daf...`). No idmap change is needed.
- `sys.oplus.roundcorners` empty only disables the optional `_suffix` drawable
  selection in `OplusScreenDecorationsExImpl`; it is not the corner radius.
- The `oplus_rc_*` corner drawables are 170x170 / 132 px arcs and match the
  panel. The camera-ring black-disc issue is the separate
  `camera-cutout-mask` fix (already built, tree apply pending).
- Conclusion: no corner-radius change in this task.

## 5. Tree apply (blocked this session)

`/data/DNA` contains only `v2_work`; `DNA_V3_MERGED` and `DNA_V2_FINAL` are not
mounted while the DSU owns `/data` (dm-5). The fix is staged in the repo.

Apply when the trees are reachable:

```sh
cd roms/coloros/fixes/starlight-about-banner
./scripts/apply-to-trees.sh \
  --v3-tree /data/DNA/DNA_V3_MERGED \
  --v2-tree /data/DNA/DNA_V2_FINAL
```

The script backs up every replaced file under
`/data/DNA/v2_work/backup-about-banner-<timestamp>/`, installs:

```
system/system_ext/overlay/StarlightAboutOverlay.apk
system/system_ext/priv-app/StarlightAboutLink/StarlightAboutLink.apk
system/system_ext/etc/permissions/privapp-permissions-com.starlight.aboutlink.xml
```

and patches `system/my_product/build.prop` + `vendor/bin/init.qcom.early_boot.sh`.
It was dry-run against a fake tree (twice, to prove idempotency): screen-hole
`679 -> 507`; early_boot 1080 branch `480 -> 440`, the other `480` untouched.

SELinux / fs_config: `/system_ext/overlay` -> `vendor_overlay_file`,
`/system_ext/priv-app` and `/system_ext/etc/permissions` -> `system_file`,
mode 0644 root:root. No new contexts required.

## 6. Remaining steps

1. Mount the trees; run `apply-to-trees.sh`.
2. Repack `system.img`; repack `vendor` only if the density patch is kept.
3. Sideload, boot.
4. Run `scripts/verify-on-device.sh` and visually check:
   - About shows the banner first; pill reads `developer: starlight ⭐`.
   - Tapping the pill opens `https://github.com/starlightmii`.
   - About categories still present; version `Starlight build`.
   - Status bar right cluster visible; 65 px corner padding.
5. If the helper does not self-enable (OEM restriction), run once as root:
   `settings put secure enabled_accessibility_services com.starlight.aboutlink/com.starlight.aboutlink.AboutLinkService`
   then `settings put secure accessibility_enabled 1`.

## Risks

- The overlay is 934 KB (banner PNGs) vs 12.7 KB before; harmless but larger.
- The banner video path is unchanged; if a future build moves
  `ColorOS1506.mp4`, the card falls back to the last-frame drawable.
- The helper relies on accessibility events; if Settings changes the pill class
  away from `*Button`, the match must be updated.
- Tree apply requires root and exclusive access to the trees; do not run while
  they are mounted read-only or owned by another agent.
