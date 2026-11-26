# 10 - Polish and tweaks (after it boots)

Tags: [V] public source, [F] first-hand, [U] owner/community, [I] inference, [?] unknown - **take every sweet-specific number from a working sweet ROM**.

## 1. About-phone rebrand ("sweet" + developer name)
Goal from the owner: the ColorOS About page should say the device is sweet and show the developer's name like another phone's banner (`17.0 | KayokoProject`). Currently the donor values show: model **PLQ110**, processor **Snapdragon 8 Elite Gen 5** [U].
1. **Find where the strings live** (do not guess prop names):
   ```
   python3 scripts/find_donor_strings.py --root /data/DNA/DNA_COS17 --term PLQ110 --term "Find X9 Ultra" --term "Snapdragon 8 Elite" --term "8 Elite Gen 5"
   python3 scripts/find_donor_strings.py --root <reference port tree> --term Kayoko --term "KayokoProject"      # how did HE do the banner?
   ```
   Text hits = props/xml you can edit directly; `APK ... resources.arsc` hits = edit the string with MT Manager's ARSC editor (or the overlay APK that carries it).
2. Identity props usually involved on OPLUS builds [I - from experience, verify in your tree]: `ro.product.model`, `ro.product.name`, `ro.product.device`, `ro.product.marketname`, `ro.product.vendor.model`, `ro.vendor.oplus.market.name`, `ro.vendor.oplus.market.enname`, `ro.build.display.id`, `ro.build.version.oplusrom`, `ro.build.version.oplusrom.display`. Search them in `system`, `system_ext`, `product`, `odm`(from base!), `my_*`. Note that **odm and vendor come from the base**, so overriding `ro.product.vendor.*` there changes the base - do it only if the reference does.
3. Processor name often lives in a string resource or an extension XML rather than a prop; the tool above finds it.
4. After each change: reboot, open Settings -> About phone; screenshot; note which edit changed which field in `PORT_STATE.md`.
5. Keep the donor's *real* ROM version number honest (`17.0`), and credit the donor and any reference developer in a README; do not impersonate other developers' branding.

## 2. Display, cutout, status bar, density
Sweet: 1080x2400, density **440** [V], punch-hole near the top centre [I].
Get the numbers from a working sweet ROM (stock MIUI or Lineage/Axion):
```
adb shell wm size ; adb shell wm density
adb shell dumpsys window displays | grep -i -E "cutout|rounded"
adb shell cmd overlay list | grep -i -E "cutout|display"
adb pull /system/framework/framework-res.apk          # open resources.arsc: config_mainBuiltInDisplayCutout, status_bar_height_default/portrait/landscape, rounded_corner_radius*
```
Edit the donor overlay `android_framework_res_overlay.display.product_*.apk` (merged path `system/my_product/overlay/`): set the same dimen/string names with sweet's values; in ARSC Editor edit the base **and** every `dimen-sw###dp` qualifier you find. Since Android 12L, `status_bar_height_default`, `_portrait`, `_landscape` are read by the framework; `status_bar_height` stays for legacy lookups [V: AOSP change]. Cutout syntax and the display-cutout contract: https://source.android.com/docs/core/display/display-cutouts [V]. Remove donor-only `ro.oplus.display.screenhole.position` or set it from a working port [U].

## 3. Features that do not exist on sweet
`assets/feature_disable_plan.txt` via `xml_feature_toggle.py`: optical FP, curved display, LM vibrator, 5G, ADFR, resolution switch, alert slider, sharpness switch [U]. Also check: haptics (`oplus.software.vibration*`), under-display camera/Hasselblad (donor camera features), Dolby (props pruned), `oplus.hardware.biometrics.*`. Test one subsystem at a time (fingerprint, audio, camera) - they depend on the **vendor HAL names**, which differ from the donor's.

## 4. Camera (an OWNER DECISION - see `12-feature-inventory-and-owner-decisions.md`)
- The OPLUS camera app needs OPLUS camera HAL extensions/algorithms from the donor's vendor side; on sweet's Xiaomi/Qualcomm vendor expect it **not to work**. It cannot be "ported from the base ROM" (the base is Xiaomi: it has the Xiaomi camera). Ask the owner to choose: Google Camera port, AOSP/Aperture camera, MIUI/HyperOS camera port from the base ROM, keep as-is, or none [I].
- 64 MP S5KGW3 unit tint: owner's module `sweetin_camera_tint_fix.zip` [F]; apply only on GW3 hardware — the unified vendor also contains `*s5kgw3*` libs, so confirm with `getprop ro.boot.cert` (`M2101K6I` = 108 MP, skip) or the HAL `CHIUSECASE ... physical camera 0 name` line; for a baked ROM replace the three kinds of files in the base `vendor/`.

## 5. AOD, charging, double-tap
- AOD: `scripts/fixed-aod-fix.sh` (original had a glued first line) on a booted ROM; sweet is AMOLED so AOD is hardware-capable [I]; ColorOS also checks features (`oplus.software.display.aod*`) [?].
- Charge limit: owner's `Limit-Charging-Fix.sh` writes a Magisk module that loops on `settings get system regular_charge_protection_switch_state` and writes `charging_enabled`/`input_suspend`/`batt_slate_mode` if present [F]. Sweet's node names must come from `battery_nodes.txt` of a baseline; a baked init.rc implementation needs an SELinux domain for the script (a user-build policy has none) -> keep it as a root-module for now [I].
- DT2W: owner's module writes `1` to `/sys/devices/virtual/touch/touch_dev/double_tap` [F]; that is not known to exist on sweet [?]. Look at `touch_nodes.txt` from a baseline.

## 6. Google services on a CN donor
CN ColorOS has no GMS. Add GMS (MindTheGapps/NikGapps-style) into `product/priv-app/...`; the owner's `google_apps_permissions.zip` supplies `product/etc/default-permissions/default-permissions-google.xml` and four `privapp-permissions-*` XMLs [F]. Match package names to the GMS build you use; wrong privapp permission files make PackageManager abort at boot ("Missing privapp-permissions whitelist") [I]. Set the region/locale props so SetupWizard shows (`persist.sys.oplus.region` / `ro.oplus.image.my_region.type` on OPLUS builds [?]).

## 7. Nice-to-have order
1. Stable boot -> 2. Wi-Fi/BT/data -> 3. fingerprint/face -> 4. audio/speakers/mic -> 5. camera (replacement app) -> 6. sensors/NFC/IR -> 7. About-page branding -> 8. AOD/charging/DT2W -> 9. debloat round two -> 10. update the README with known issues.
