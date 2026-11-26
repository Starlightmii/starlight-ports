# V4 Fix #4 — remove CN Sogou IME (Issue 8)

## State
task: 2026-11-03-sogou-removal-fix-v4 (V4 batch, fix #4)
status: done — app dir removed from merged tree, 1 config line removed, verified;
  no rebuild, no repack, no flash, no DSU, no reboot, no /data change
device: dd89fda1 (sweetin), adb root (uid=0), no su; tree /data/DNA/DNA_V3_MERGED
last_verified: `find /data/DNA/DNA_V3_MERGED/system -iname "*sogou*" | wc -l` -> 0;
  `ime list -a -s` -> Gboard only; `settings get secure enabled_input_methods`
  -> Gboard only; fix #1/#2/#3 hashes match the baseline captured at task start.
next_step: V4 repack of system.img from /data/DNA/DNA_V3_MERGED/system with
  /data/DNA/DNA_V3_MERGED/config/system_{fs_config,file_contexts}.merged.
  Expect 5 `info: ignored token` lines for the removed Sogou paths (harmless,
  see Config notes). Do NOT rebuild system from DNA_V2_FINAL (see below).

## Paths found (before removal)

`find /data/DNA/DNA_V3_MERGED/system -iname "*sogou*"` returned exactly:

| Path | Size | Notes |
|---|---|---|
| `system/my_product/app/SogouInput_U_Product/` | 96M dir | package dir, 0755 |
| `.../SogouInput_U_Product.apk` | 99,660,355 B | 0644, inode 209673 links=2 |
| `.../oat/arm64/SogouInput_U_Product.vdex` | 784,668 B | 0644, no .odex/.oat |

- No Sogou under `my_stock`, `product`, `system_ext`, `oem`, `vendor`, `odm`.
- The APK/vdex inodes were **hardlinked to `/data/DNA/DNA_V2_FINAL/my_product/app/...`**
  (same inode, links=2). A same-filesystem `mv` was therefore safe: it renames
  the V3 directory entry and decrements the link count, leaving V2_FINAL's entry
  and bytes intact.

## What was removed

1. `mv /data/DNA/DNA_V3_MERGED/system/my_product/app/SogouInput_U_Product`
   -> `/data/DNA/v2_work/sogou-v4-backup-2026-11-03/SogouInput_U_Product`
   (backup verified: 96M, both files present, link count now 2 = backup + V2).
   V2_FINAL copy still present (99,660,355 B, links=2 -> then 2).
2. One line removed from `system/my_product/etc/oplus_forceota_dexopt.xml`
   (line 56): `<force-ota>com.sohu.inputmethod.sogouoem</force-ota>`.
   That file is the OTA pre-dexopt package list; leaving a removed package there
   is inert but pointless, so it was cleaned. 62 -> 61 lines, 2752 -> 2695 B.
   Edit was done via a copy (`cp -p` + `sed` + `touch -r`) then `mv -f` over the
   original, which **broke the hardlink** shared with V2_FINAL; final file is
   inode 245342, links=1, 0644 root:root, `u:object_r:system_file:s0`,
   mtime preserved (2026-10-05 13:37:07), md5 ed31dc39f2957e0b0f13bbddb86066ab.
   `diff -u` vs backup = exactly one removed line, nothing else.
   V2_FINAL's copy is unchanged in content: md5 bae56e9095bf7916eea33fa1abff538a
   (link count dropped to 1, so its **ctime** moved — metadata only).

## IME-default edit — none needed (verified, not assumed)

There is **no static `enabled_input_methods` / `default_input_method` string in
the tree**. `grep -rl enabled_input_methods|default_input_method
/data/DNA/DNA_V3_MERGED/system` matches only `framework.jar`, `services.jar`,
`oplus-services.jar`, `oplus-framework.jar`, `uiautomator.jar` (code), plus
unrelated APK/XML hits. No build.prop key, no settings-defaults XML, no RRO
overlay carrying a Sogou IME string.

Live state on the running image (read-only check, no writes):

```
ime list -a -s
  com.google.android.inputmethod.latin/com.android.inputmethod.latin.LatinIME
settings get secure enabled_input_methods
  com.google.android.inputmethod.latin/com.android.inputmethod.latin.LatinIME;1594443099
settings get secure default_input_method
  com.google.android.inputmethod.latin/com.android.inputmethod.latin.LatinIME
```

Sogou is not even registered on the currently running system (`pm path
com.sohu.inputmethod.sogouoem` -> empty; `/my_product/app` has no Sogou dir), so
the V4 source tree was the only place it survived. With the APK gone, a fresh
`/data` boot can only register Gboard.

## Gboard — confirmed intact, untouched

- `pm path com.google.android.inputmethod.latin` ->
  `/oem/app/LatinImeGoogle/LatinImeGoogle.apk` (71,057,554 B).
- Gboard is on the **separate oem partition** (`/dev/block/sda33` on /oem), not
  in the merged system tree; `V3_MERGED/system/oem` is empty. The oem partition
  was not touched.
- `com.oplus.securitykeyboard` / `my_stock/app/OplusSecurityKeyboard` left in
  place (security keyboard, not an IME).

## Config notes (fs_config / file_contexts / residual refs)

- Orphan entries **left as-is on purpose** (no entries added, none removed):
  - `V3_MERGED/config/system_fs_config.merged` — 5 lines for the removed paths
  - `V3_MERGED/config/system_file_contexts.merged` — 5 lines
  - `V2_FINAL/config/my_product_{fs_config,file_contexts}` — 5 lines each
  Extra fs_config entries are harmless: e2fsdroid/mkfs.erofs ignore tokens whose
  file is absent. Precedent: the V3 `system_mkfs.log` already contains **423**
  `info: ignored token "..."` lines (0 errors). The V4 build will add 5 such info
  lines for `my_product/app/SogouInput_U_Product*`; not an error.
- Inert package-name references left alone (keyed lookup tables; a missing
  package simply never matches; editing them adds risk for zero functional gain):
  - `my_product/etc/vibrator/vibrator_customized_etc.json` (2400 ms key)
  - `my_product/etc/vibrator/effect_waveform.xml` (`effect_rm_sogou_keyboard...`)
  - `my_product/etc/vibrator_service_config/inputmethod_duration_map.xml`
    (`com.sohu.inputmethod.sogou`, a different/non-oem package)
  - `my_product/etc/refresh_rate_config.xml` (other sogou apps, not the IME)
  - `my_stock/etc/extension/sys_{mm_swap,osense_memory,osense_memcg,
    osense_feature_common,hans_hardcoded_app_type_list}*.xml`
- `my_manifest/etc/my_product.map` lines 21-22 already start with `//` (disabled),
  no action.
- Not touched, by design: build.prop (fix #1), vendor files (fix #2),
  AssistantScreen (fix #3), read-only base images, `/data` (except the backup
  dir under `/data/DNA/v2_work`, which the task designates).

## Verification (actual output)

```
find /data/DNA/DNA_V3_MERGED/system -iname "*sogou*" | wc -l   -> 0
du -sh /data/DNA/v2_work/sogou-v4-backup-2026-11-03            -> 96M
ime list -a -s                                                 -> Gboard only
settings get secure enabled_input_methods                      -> Gboard only
settings get secure default_input_method                       -> Gboard only
ls /data/DNA/DNA_V3_MERGED/system/my_stock/app/OplusSecurityKeyboard -> present
find ... -newerct "2026-11-03 18:30:00" -> only the forceota xml (V3+V2),
  its parent etc/ dir, and my_product/app (dir ctime); nothing else
```

Fixes #1/#2/#3 unchanged (identical to the baseline captured before editing):

```
ebd777d60d4b73b8ea78799e7b12df3b  V3 my_product/build.prop                       (#1)
9684a49198813c03cb1eb15d52118702  V2 vendor/etc/init/dms-hal-2-0.rc               (#2)
c95b503e0ff289e3e80a5728b3b45bc7  V2 vendor/etc/init/vendor.dolby...service.rc   (#2)
d1c21cb803a9624c5451300f7c4ee6d0  V3 my_stock/app/AssistantScreen/...apk          (#3)
92c8ebc3f6b426e9ca92ab434fe95904  V3 .../AssistantScreen/oat/arm64/...vdex        (#3)
11711 lines  V3 config/system_fs_config.merged          (unchanged)
11716 lines  V3 config/system_file_contexts.merged      (unchanged)
3625 lines   V2 config/vendor_fs_config                 (unchanged)
3630 lines   V2 config/vendor_file_contexts             (unchanged)
```

## Rollback

```
mv /data/DNA/v2_work/sogou-v4-backup-2026-11-03/SogouInput_U_Product \
   /data/DNA/DNA_V3_MERGED/system/my_product/app/
cp -p /data/DNA/v2_work/sogou-v4-backup-2026-11-03/oplus_forceota_dexopt.xml.orig \
   /data/DNA/DNA_V3_MERGED/system/my_product/etc/oplus_forceota_dexopt.xml
# then chown root:root, chmod 644, chcon u:object_r:system_file:s0
```

## Backup location

`/data/DNA/v2_work/sogou-v4-backup-2026-11-03/`
- `SogouInput_U_Product/` (apk + oat/arm64 vdex, 96M)
- `oplus_forceota_dexopt.xml.orig` (2752 B, md5 bae56e90...)

## Log
- 2026-11-03 18:34 located Sogou (my_product only), made backup dir, captured
  fix #1/#2/#3 baseline hashes.
- 2026-11-03 18:3x moved Sogou dir to backup; tree find -> 0 hits; V2_FINAL copy
  byte-identical and intact.
- 2026-11-03 18:3x removed 1 sogouoem forceota line, broke hardlink, preserved
  mode/owner/context/mtime; diff = 1 hunk / 1 line.
- 2026-11-03 18:3x verified IME list/settings = Gboard only, security keyboard
  intact, oem untouched, fixes #1-#3 hashes unchanged.
