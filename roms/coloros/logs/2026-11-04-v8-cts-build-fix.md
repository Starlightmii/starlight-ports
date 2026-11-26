# V8 — CTS build fix: CN_VERSION + navbar contextual-search feature

## State

```
task: v8-cts-build-fix
status: done (tree edits only; no image rebuild, no install, no reboot, no flash)
device: dd89fda1 (sweetin, MAIN OS, adb root uid=0, no su; USB flaky, no retries needed)
trees touched (hardlinked pairs — one inode shared by both trees):
  /data/DNA/DNA_V3_MERGED/system/my_region/etc/extension/com.oplus.app-features.xml
  /data/DNA/DNA_V3_MERGED/system/my_product/etc/extension/com.oplus.oplus-feature.xml
backup: /data/DNA/v2_work/v8-cts-backup-2026-11-04/
last_verified: 2026-11-05 10:29 — grep shows the new CN_VERSION args and the
  navbar feature in both V3_MERGED and V2_FINAL paths (same inode); XML_OK via
  xmllint; V7 overlay sha256 b368b836… unchanged; V3 config hashes unchanged;
  only the two intended files have mtime > 10:25 in their directories.
next_step: rebuild system.img from /data/DNA/DNA_V3_MERGED/system for V8 and
  verify at boot (see "Must validate at V8 boot").
```

## 0. Why these two edits

Prior diagnosis + live test on the V7 DSU:

1. `config_defaultContextualSearchPackageName` empty → manager never starts.
   Already fixed in V7 by `StarlightCtsFrameworkOverlay` (confirmed intact below).
2. Launcher `isExp` is false because the `com.android.launcher.CN_VERSION`
   app-feature row has empty parameters:
   - `isDefaultCNVersion()` → `AppFeatureProviderUtils.isFeatureSupport(cr, "com.android.launcher.CN_VERSION")`
   - row present + parameters empty → returns `true` → `isExp = false`.
3. `oplus.software.navbar_hidden_contextual_search` is a `READONLY_FEATURE`
   and was absent from every static feature XML.

## 1. CN_VERSION fix — set parameters to `boolean:false`

### Source of the row

The runtime DB is `/data/system/config_feature.db` (table `app_feature`),
regenerated at boot from the static extension XMLs. Evidence:

```
$ sqlite3 /tmp/opencode/config_feature.db \
    "select _id,featurename,parameters from app_feature where featurename like '%CN_VERSION%';"
262|com.android.launcher.CN_VERSION|            <- parameters empty (row id differs per build)

$ sqlite3 ... "select top row for a known boolean"
207|com.oplus.romupdate.is_exp|boolean:false    <- source XML uses args="boolean:false"
```

The only tree source of `com.android.launcher.CN_VERSION` is:

```
my_region/etc/extension/com.oplus.app-features.xml:9
```

(found by `grep -rln CN_VERSION` over `DNA_V3_MERGED/system` and `DNA_V2_FINAL`;
the only other hit is the OplusLauncher/OPSynergy code that reads the name).

### Change

```diff
-	<app_feature name="com.android.launcher.CN_VERSION"/>
+	<app_feature name="com.android.launcher.CN_VERSION" args="boolean:false"/>
```

Result: `isFeatureSupport()` returns `false` → `isDefaultCNVersion()=false` →
`isExp=true`, opening the launcher exp gates.

Note on the task wording: the task said `"boolean;false"` (semicolon). The
on-disk encoding is **colon** (`boolean:false`), used by every other row and
confirmed by row 207 above. The semicolon form would be parsed as an unknown
type. Implemented `args="boolean:false"`.

### Both trees are one file

`stat` shows `/data/DNA/DNA_V2_FINAL/my_region/etc/...` and
`/data/DNA/DNA_V3_MERGED/system/my_region/etc/...` are the **same inode**
(`66322:218200`, nlink=2). The edit was written with `cat tmp > file`, so the
inode, mode (0644), owner (root:root) and SELinux label (`u:object_r:system_file:s0`)
are preserved and both tree paths see the fix. V3_MERGED/system is the V8
`system.img` source; V2_FINAL reproduces the donor view.

Backup (copied before edit, hashes match original):
`/data/DNA/v2_work/v8-cts-backup-2026-11-04/DNA_V{2,3}*__my_region__com.oplus.app-features.xml`
sha256 `3a1c6bff64f89535e8e14187d11de22c26fb4ee1e88e560f536b30ee0e1338fb`.

## 2. Navbar feature XML — add to `/my_product/etc/extension`

Chosen file:

```
/data/DNA/DNA_V3_MERGED/system/my_product/etc/extension/com.oplus.oplus-feature.xml
```

(root `<oplus-config>`, already carries `oplus.software.*` static features)

```diff
 	<oplus-feature name="oplus.software.radio.nwpower_amc_lowpower_game"/>
+	<oplus-feature name="oplus.software.navbar_hidden_contextual_search"/>
 </oplus-config>
```

Why this location:

- `OplusFeatureConfigManagerService` (`oplus-services.jar`) builds
  `/data/system/config_feature.db` from `/etc/extension` trees; `/my_product/etc/extension`
  is one of the scanned roots named in the prior diagnosis and is what the stock
  `oplus.software.*` features in this very file already rely on.
- It is inside `system.img` (`V3_MERGED/system/my_product` → `/my_product`), so
  it ships with the V8 system image even though only 5 images are repacked.
- `system_ext/etc/permissions` also works, but `system_ext.img` is sourced from
  V2_FINAL; keeping the CTS feature edit in the V3 system tree matches the V7
  overlay placement and keeps one authoritative tree.

This file is also hardlinked to `/data/DNA/DNA_V2_FINAL/my_product/etc/extension/...`
(same inode `66322:14097`, nlink=2), so both trees are updated by one in-place write.

Backup: `.../v8-cts-backup-2026-11-04/DNA_V{2,3}*__my_product__com.oplus.oplus-feature.xml`
sha256 `e9d38735924f231d71478914dcf7c409d6186f3ead17665c3934eb1bca876fdb`.

## 3. V7 CTS framework overlay — confirmed, not duplicated

```
$ ls -l .../system/my_product/overlay/StarlightCtsFrameworkOverlay.apk
-rw-r--r-- 1 root root 8536 ... StarlightCtsFrameworkOverlay.apk
$ sha256sum ...
b368b836cb1527f14c7b251586c056fa6d8a2e73b97e1917da32255267481c40
```

`config_defaultContextualSearchPackageName = com.google.android.googlequicksearchbox`
is present in the RRO source
(`roms/coloros/fixes/cts-framework-rro/overlay-src/res/values/strings.xml`) and
the config lists still contain the APK line:

```
system_fs_config.merged:7931:      my_product/overlay/StarlightCtsFrameworkOverlay.apk 0 0 0644
system_file_contexts.merged:7936:  /my_product/overlay/StarlightCtsFrameworkOverlay.apk u:object_r:vendor_overlay_file:s0
```

No second overlay was added.

## 4. `OplusCircleToSearchManagerExImpl` stub — investigated, NOT touched

- The class exists only in `/data/DNA/DNA_V2_FINAL/system_ext/priv-app/SystemUI/SystemUI.apk`
  (the system_ext source packed for V8), sha256
  `a06bf8e0046a5e6a19347e09064e6ce8f79e0e963c78c8ce65f0fbf56d770e62`.
- Per the V6 decompile (`2026-11-04-v6-cts-fix.md` §3), it is an **empty final
  subclass** of a no-op base:
  `interceptStartAssistInternal(Bundle)` → `false`, `registerObservers` /
  `updateInsetsTouchability` empty.
- The feature added here flips the launcher/NavBar gate
  (`FeatureOption.isSupportCircleToSearchNavbarHidden`) but does **not** create a
  CTS trigger inside SystemUI. What is still needed for a true CTS surface:
  an `exp` ColorOS SystemUI with a non-empty implementation, or an AOSP
  contextual-search invocation (screenshot + `ContextualSearchConfig` +
  `LAUNCH_CONTEXTUAL_SEARCH`) inside SystemUI. That is an APK replace, out of
  scope for this tree-only task.
- SystemUI.apk was not modified.

## 5. Verification

```
$ grep -n CN_VERSION <my_region app-features.xml>
9:	<app_feature name="com.android.launcher.CN_VERSION" args="boolean:false"/>
  (same line via /data/DNA/DNA_V2_FINAL/my_region/... — same inode)

$ grep -n navbar_hidden_contextual_search <my_product oplus-feature.xml>
262:	<oplus-feature name="oplus.software.navbar_hidden_contextual_search"/>
  (same line via /data/DNA/DNA_V2_FINAL/my_product/... — same inode)

$ xmllint --noout <pulled copies>            -> XML_OK
$ stat -c "%d:%i %h %a %U:%G" <both files>   -> 66322:218200 2 644 root:root
                                                66322:14097  2 644 root:root
$ ls -Z <both files>                         -> u:object_r:system_file:s0 (unchanged)

$ sha256sum after:
8f2c142a5c5917609f54c6867c8ee1371bd0fb8263c8642e18e7c2dd8088cb8b  ...my_region...com.oplus.app-features.xml
ef40dbca2148d49a7769f98abf4675bba3b2db219c300444ea5613802cd207d2  ...my_product...com.oplus.oplus-feature.xml

$ sha256sum V3 configs (unchanged from V7 pack time):
9268833c4056f58c1cec3e5162ef1cd69b3ed3c8677f0ce618311f9bd39c8d18  system_fs_config.merged
cdeca988f00b412596db69ea2c8722f8ae9586f6eef1c9e84ff9134960a52e32  system_file_contexts.merged

$ find <both extension dirs> -newermt "2026-11-05 10:25" -type f
  -> only the two edited XMLs
```

No other file was changed. No APK/JAR was replaced. No config list was edited.

## 6. Must validate at V8 boot

1. `sqlite3 /data/system/config_feature.db "select parameters from app_feature where featurename='com.android.launcher.CN_VERSION';"`
   → expect `boolean:false` (DB is rebuilt at boot; on this boot its mtime was
   boot+~1 min).
2. `dumpsys activity service ...` / launcher log → `isExp` true and
   `FeatureOption.isSupportCircleToSearchNavbarHidden` true.
3. `dumpsys overlay` / `cmd overlay lookup android android:string/config_defaultContextualSearchPackageName`
   → `com.google.android.googlequicksearchbox`.
4. If the gesture still does not launch the CTS surface, the remaining blocker is
   the empty SystemUI `OplusCircleToSearchManagerExImpl` (§4), not the two edits
   in this task.
5. Confirm `ro.oplus.image.system_ext.area=exp` (V7 identity) and that GSA is the
   contextual-search package.

## 7. Limits honoured

No flash, no reboot, no `gsi_tool`, no `/data` or `/data/media` wipe, no ROM
deletion, no runtime settings write, no live-partition modification. All work was
tree edits under `/data/DNA/...` plus copying backups under `/data/DNA/v2_work/`.
