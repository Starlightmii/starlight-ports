# Live-Fix Reference — the working values (proof that each issue is solved)

> Collected from the **live, fully-working** build `CPH2573_17.0.0.181(EX01)`.
> This is the "evidence of the fix" for every issue in the porting ledger
> (`docs/porting-guide-and-issue-ledger.md`). Each section names the ledger issue it solves.

---

## A. Boot / layout — the winning fstab (issue: SAR mismatch, my_* merge)

This ROM uses **separate logical partitions** for `my_*` (NOT merged into system).
The vendor `fstab.default` (saved as `boot/fstab.default`) mounts each `my_*` as its own
logical partition with **dual ext4/erofs entries**:

```
system         /system      ext4  ro,barrier=1,discard   wait,logical,first_stage_mount
system         /system      erofs ro                     wait,logical,first_stage_mount
my_product     /my_product  ext4  ro,barrier=1,discard   wait,logical,first_stage_mount
my_product     /my_product  erofs ro                     wait,logical,first_stage_mount
... (my_stock, my_region, my_manifest, my_engineering, my_carrier, my_bigball, my_heytap)
```

Crucially, the app/lib content is layered with **overlayfs mounts** onto `/product`:

```
overlay-overlay /product/app        overlay ro,seclabel,noatime,lowerdir=/my_region/app:/my_product/app:/my_heytap/app:/my_stock/app:/my_engineering/app:/product/app
overlay-overlay /product/priv-app   overlay ... lowerdir=/my_region/priv-app:/my_product/priv-app:/my_heytap/priv-app:/my_stock/priv-app:/my_engineering/priv-app:/product/priv-app
overlay-overlay /product/lib64      overlay ... lowerdir=/my_region/lib64:/my_product/lib64:/my_heytap/lib64:/my_stock/lib64:/my_engineering/lib64:/product/lib64
overlay-overlay /product/etc/permissions overlay ... lowerdir=/my_product/product_overlay/etc/permissions:/product/etc/permissions
overlay-overlay /product/framework  overlay ... lowerdir=/my_product/product_overlay/framework:/product/framework
```

**Live mounts confirm all `my_*` are dm-* EROFS logical partitions**:
`/system_ext`=dm-1, `/product`=dm-2, `/vendor`=dm-5, `/my_product`=dm-3,
`/my_stock`=dm-6, `/my_region`=dm-7, `/my_manifest`=dm-4, `/my_engineering`=dm-8,
`/my_carrier`=dm-9, `/my_bigball`=dm-10, `/my_heytap`=dm-11 (all EROFS ro).

**Boot state:** `ro.boot.verifiedbootstate=green`, `veritymode=enforcing`,
`vbmeta.device_state=locked`, `ro.zygote=zygote64` (fixed the missing zygote64_32 rc issue).

## B. Cutout / Display / Dynamic Island (issues: screenhole squeeze, ring, density)

| value | live | fixes |
|-------|------|-------|
| `ro.oplus.display.screenhole.positon` | `515,30:565,80` | status-bar cluster squeeze |
| `ro.sf.lcd_density` | `440` | density |
| `dumpsys display` cutoutSpec | `M -24.5 51.75 a 24.5 ... Z` | punch-hole shape |

The misspelled `positon` key is present and correct. Cutout shape is the circle path.

## C. SELinux / enforcing (issue F1/F2: ion, dolby, KeyMint)

**Live = Enforcing.** Key labels/types present in the running policy:
- `/dev/ion` → `ion_device` (fixes EGL/UI crash)
- `/data/misc/oplus_hal/` → `oplus_hal_data_file`
- `/system/bin/oplus_hal_stubs` → `hal_oplus_port_exec`
- Types exist: `ion_device`, `hal_keymint_service`, `hal_keymint_system`,
  `cos_extras_service`, `cos_extras_prop`, `oplus_hal_data_file`

Saved in `selinux/enforcing_types_live.txt` and `integrity/selinux/`.

## D. Active overlays — the RRO set that fixes the UI (issues: status bar, cutout, PUI)

`overlays/overlay_list_active.txt` (251 entries). The key **enabled** RROs:
- `android.frameworkres.overlay.display.product` — cutout shape
- `android.frameworkres.overlay` — framework
- `android.framework.res.rro.oneplus` — OnePlus framework
- `com.android.launcher.overlay`, `com.android.launcher.PuiThemeTaskIcon`
- `com.android.systemui.PuiThemeLauncherAllAPPSContainerBackgroundColor`
- `com.coloros.smartsidebar.PuiThemeSmartSideBarDarkIcon`
- `com.oplus.overlay.comms.sweet`, `com.oplus.overlay.comms`, `.comms.mms`
- `com.oplus.overlay.aicore`, `com.oplus.android.overlay.aifunction.cicletosearch`
- `com.oplus.framework_bluetooth.overlay`
- `com.oplus.dtpb.dw.overlay` (double-tap)
- `com.oplus.bootreg.res.overlay`

This is the exact RRO set the working ROM relies on.

## E. VINTF / compatibility (issue: "Internal problem with your device")

`vintf/vintf_live.txt` = the live `/system/etc/vintf/compatibility_matrix.device.xml`
(version 9.0 framework matrix). The vendor `manifest.xml` target-level is read live.

## F. Identity (issue: ODM-first ordering)

```
ro.product.model       = CPH2573
ro.product.name        = CPH2573IN
ro.product.brand       = OnePlus
ro.product.device      = OP595DL1
ro.build.fingerprint   = OnePlus/CPH2573IN/OP595DL1:17/CP2A.260605.016/U.R4T3...:user/release-keys
ro.vendor.build.fingerprint = Redmi/sweet_global/sweet:13/TKQ1.221013.002/V14.0.9.0.TKFMIXM:user/release-keys
ro.odm.build.fingerprint    = Redmi/sweet_global/sweet:13/... (MIUI vendor)
```

The **sweet vendor fingerprint (Xiaomi V14.0.9.0.MIXM)** is what wins on ODM/vendor —
this is the "ODM-first" identity fix in action.

---

## Reuse: how this maps to the next port
1. Copy `boot/fstab.default` → the **separate-partition my_* + overlayfs** approach is the
   proven layout (don't merge my_* into system).
2. Use `ro.oplus.display.screenhole.positon=515,30:565,80` + the cutoutSpec + density 440.
3. Keep `/dev/ion`=`ion_device`, `oplus_hal_data_file`, `hal_keymint_*` types for enforcing.
4. Enable the same RRO set (overlay list) for the same UI behaviour.
5. Set vendor/ODM fingerprint to the MIUI base (ODM-first wins).
6. Use the VINTF framework matrix as the reference for `verifyBuildAtBoot` compatibility.
