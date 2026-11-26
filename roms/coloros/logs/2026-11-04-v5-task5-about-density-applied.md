# V5 task 5 — About banner RRO + density applied to trees (2026-11-04)

## State

```
task: v5-task5
status: tree-applied; boot/visual verification pending
device: dd89fda1 (sweetin), main OS (no DSU), adb root uid=0
trees touched: /data/DNA/DNA_V2_FINAL (system_ext + vendor + config), /data/DNA/DNA_V3_MERGED (system_ext stub)
backup: /data/DNA/v2_work/v5-fix-backups-2026-11-04/about/
```

No reboot, flash, gsi_tool, or live-system edit. Only tree files changed.

## 1. About banner RRO

Source fix: `roms/coloros/fixes/starlight-about-banner/`.

Installed the built files with the same hashes recorded in the fix manifest:

```
44cacff57b083840a85329506492ddac55003b0e54cc97c8138a070dee2224c2  934662  StarlightAboutOverlay.apk
9177eace2935691b92ad9789f7c07e6e56763f9f0cd0563845f10c7692accfd3   12767  StarlightAboutLink.apk
029e08ba8729bab882b26e9ce7c84bd060901ad4101563437fbc3803c13e85f9     364  privapp-permissions-com.starlight.aboutlink.xml
```

Effective pack source (per `v2_work/MERGE_PLAN.md` §2):

```
/data/DNA/DNA_V2_FINAL/system_ext/overlay/StarlightAboutOverlay.apk
/data/DNA/DNA_V2_FINAL/system_ext/priv-app/StarlightAboutLink/StarlightAboutLink.apk
/data/DNA/DNA_V2_FINAL/system_ext/etc/permissions/privapp-permissions-com.starlight.aboutlink.xml
```

Important: `/data/DNA/DNA_V3_MERGED/system/system_ext` is an **empty mountpoint
stub** — `system_ext.img` is packed from `DNA_V2_FINAL/system_ext`. The same
three files were also mirrored into the V3 stub as the task requested, but V2 is
the copy that lands in the V5 image.

Labels/modes (preserved, `install -m 0644 -o 0 -g 0` + `chcon`):

```
u:object_r:vendor_overlay_file:s0  .../system_ext/overlay/StarlightAboutOverlay.apk
u:object_r:system_file:s0          .../system_ext/priv-app/StarlightAboutLink/StarlightAboutLink.apk
u:object_r:system_file:s0          .../system_ext/etc/permissions/privapp-permissions-com.starlight.aboutlink.xml
```

Added the two new helper paths to the **V2 system_ext** pack configs (the
overlay path already had an entry):

```
system_ext_file_contexts:1272  /system_ext/etc/permissions/privapp-permissions-com.starlight.aboutlink.xml u:object_r:system_file:s0
system_ext_file_contexts:3870  /system_ext/priv-app/StarlightAboutLink u:object_r:system_file:s0
system_ext_file_contexts:3871  /system_ext/priv-app/StarlightAboutLink/StarlightAboutLink.apk u:object_r:system_file:s0

system_ext_fs_config:1272      system_ext/etc/permissions/privapp-permissions-com.starlight.aboutlink.xml 0 0 0644
system_ext_fs_config:3869      system_ext/priv-app/StarlightAboutLink 0 0 0755
system_ext_fs_config:3870      system_ext/priv-app/StarlightAboutLink/StarlightAboutLink.apk 0 0 0644
```

### idmap2 verification (device `/system/bin/idmap2`, target V2 Settings.apk)

```
idmap2 create --ignore-overlayable \
  --target-apk-path  /data/DNA/DNA_V2_FINAL/system_ext/priv-app/Settings/Settings.apk \
  --overlay-apk-path /data/DNA/DNA_V2_FINAL/system_ext/overlay/StarlightAboutOverlay.apk \
  --idmap-path /data/local/tmp/starlight-about.idmap      -> rc=0

Mappings:
0x7f08076d -> 0x7e010000 drawable/about_device_top_bg_normal
0x7f08076f -> 0x7e010001 drawable/about_device_top_video_last_frame_17
0x7f080777 -> 0x7e010002 drawable/about_device_top_video_placeholder_17
0x7f0807fe -> 0x7e010003 drawable/brand_logo
0x7f15006b -> 0x7e020000 string/about_phone_already_last_version
0x7f1800d4 -> 0x7e030000 xml/device_info
```

The same create/dump was repeated against the V3 stub copy -> rc=0, identical
six mappings. `string/about_phone_already_last_version` is
`developer: starlight ⭐`; the helper source opens
`https://github.com/starlightmii`.

## 2. Screen density

V4 finding: `vendor.display.lcd_density` is not in the vendor `build.prop`; the
stale 480 comes from `vendor/bin/init.qcom.early_boot.sh` 1080-width branch.
Applied both layers:

```
V2_FINAL/vendor/build.prop:
  old: (no vendor.display.lcd_density line; ro.sf.lcd_density=440 at line 619)
  new: vendor.display.lcd_density=440  (line 687, starlight-density block)

V2_FINAL/vendor/bin/init.qcom.early_boot.sh:
  line 81 old: setprop vendor.display.lcd_density 480
  line 81 new: setprop vendor.display.lcd_density 440
  other 480 kept at line 227 (product-specific msm8996 case; V4 said leave it)
```

Source verification:

```
$ grep -n lcd_density /data/DNA/DNA_V2_FINAL/vendor/build.prop
619:ro.sf.lcd_density=440
686:# Match ro.sf.lcd_density and physical 440; early_boot 1080 branch patched too.
687:vendor.display.lcd_density=440

$ sed -n '78,83p' .../init.qcom.early_boot.sh
        elif [ $fb_width -ge 1440 ]; then
           setprop vendor.display.lcd_density 560
        elif [ $fb_width -ge 1080 ]; then
           setprop vendor.display.lcd_density 440
```

The running main OS still reports `getprop vendor.display.lcd_density = 480`
because it is the old image; the tree now carries 440. Runtime re-check needs
the V5 repack + boot, which this task did not do.

## 3. Backups

All pre-change originals are under
`/data/DNA/v2_work/v5-fix-backups-2026-11-04/about/`:

```
v2/system_ext/overlay/StarlightAboutOverlay.apk.orig     b9ac7e8b..  12701 B
v2/vendor/bin/init.qcom.early_boot.sh.orig               ecfa06dc..  18731 B
v2/vendor/build.prop.orig                                dba5d8a7..  21100 B
v2/config/system_ext_file_contexts.orig                  334311 B
v2/config/system_ext_fs_config.orig                      257772 B
v3/system/my_product/build.prop.orig                     fbb17c34..   7644 B
```

(`v3/system/my_product/build.prop` was backed up although its screen-hole value
was already `507,40:573,123`; the apply script re-asserts it, so no change was
needed.)

## 4. What was NOT done

- No reboot, no fastboot, no sideload, no gsi_tool.
- No `/data/media` access and no live-system property edits.
- No change to the unrelated `480` at `init.qcom.early_boot.sh:227`, no change
  to `ro.sf.lcd_density` (already 440), no rounded-corner change.

## 5. Next

1. Repack `system.img` (V3_MERGED), `system_ext.img` and `vendor.img` (V2_FINAL).
2. Sideload, boot.
3. Run `roms/coloros/fixes/starlight-about-banner/scripts/verify-on-device.sh`.
4. Visually confirm: banner first, pill `developer: starlight ⭐`, tap opens
   `https://github.com/starlightmii`, categories intact, version `Starlight build`.
5. Re-check `getprop vendor.display.lcd_density` -> 440.
