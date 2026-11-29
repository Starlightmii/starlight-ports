# Batch 1 / Agent 2 — boot logo root cause (2026-11-27)

Read-only investigation. No repo files, module files, or device state were modified;
no reboot, install, or rebuild was performed by this agent. Another agent rebooted
the device at 19:31:03 IST during this investigation.

## 1. Task scope / files read

- `roms/coloros/fixes/starlight-colorui-unified/post-fs-data.sh` (bootanim block lines 43–77)
- `.../ctl.sh` (`apply_bootanim` 168–203, `install_bootanim` 368–379, `bootanim` case 517–578, `mountify_active` 90–92)
- `.../package.sh` (lines 9–11)
- `.../webroot/app.js` (`BOOTS` array 124–133)
- `.../service.sh`, `.../module.prop`, asset tree, `release/` zip
- `roms/coloros/logs/2026-11-27-boot-menu-logos.md` and `.../2026-11-27-bootanim-bind-clobber.md`
- Device `dd89fda1` (ColorOS 17, KernelSU 3.0.0, Mountify v2.0.5): config, live
  zip sizes/desc, `mountinfo`, `post-fs-data.log`, `service.log`, `dmesg`, props,
  `/data/adb/modules/mountify` scripts.

## 2. ROG centering fix — VERIFIED GOOD

`assets/bootanimation/rog/bootanimation.zip` (and identical `rbootanimation.zip`):

- size **1,573,463 B** (down from ~9.5 MB), both copies identical.
- `desc.txt` = `g 1080 2400 0 0 30` / `p 1 0 part0`. Global offsets `0 0` => centered.
- 81 JPEG frames, **all 1080x2400** (no more 1080x2340/2448 mismatch).
- PIL centroid over the 76 non-black frames: x mean **544.7** (screen centre 540,
  range 533.0–640.5), y mean **1185.4** (screen centre 1200, range 1130.5–1220.0).
  The logo is now centered; the old "top-right corner" symptom is resolved in the asset.

## 3. Tachibana / Gemini variants — VERIFIED GOOD, but LIVE/PRE-RELEASE ONLY

| Variant | files | desc | frames | WebUI |
|---|---|---|---|---|
| `tachibana` | both zips, 83,214,670 B each | `1080 2400 60` + `c 1 0 part0/1/2` (legacy format) | 505 JPG, 1080x2400 | yes (app.js:131) |
| `gemini` | both zips, 76,735,300 B each | `g 1080 2400 0 0 60` + `c 1 1`, `c 1 0`, `p 120 0`, `p 1 0`, `p 0 0` | 420 PNG, 1080x2400 | yes (app.js:132) |

Both zips present in each variant, desc well-formed, frames correct size; `ctl.sh`
generic name validation accepts them. No whitelist change needed.

## 4. Source sync / Mountify ordering — CHECKS

- `post-fs-data.sh:48–58` copies the selected asset into **both** module-local
  `my_product/media/bootanimation/` and `system/my_product/media/bootanimation/`
  (the latter is Mountify's copy source), then binds from the module-local path.
- `ctl.sh apply_bootanim` (168–203) and `install_bootanim` (368–379) also update both
  trees. The earlier `cmp -s` gate that made `apply` a no-op is gone.
- `package.sh:9–11` still seeds **both** trees with **oneplus** (1,776,049 B), not
  with the configured selection.

Timing (current boot, dmesg): KernelSU post-fs-data 7.23–8.63 s; Mountify
`metamount` 7.734–8.625 s (processing starlight at **7.774 s**);
bootanimation exec at **12.48 s**. So the post-fs-data sync and Mountify's
`cp -af` of the module `system/` tree **overlap/race**, and bootanim starts ~4 s
after Mountify finishes.

Mount topology confirms the shadowing:
- bind IDs 2000000000/2 = our post-fs-data binds on the two zip files, made on `/my_product`.
- mount ID **2000000022** = Mountify overlay on the parent directory `/my_product/media`,
  `lowerdir=/mnt/vendor/mountify/my_product/media:/my_product/media`, mounted **after**
  the binds — it hides them and serves the snapshot of the module `system/` tree.
- bind IDs 2000000045/49 = `sweet_logo_studio` guard rebinding on top of that overlay
  in late start. Our module has no late rebind of its own.

## 5. Live device state (at 19:40 IST, after the other agent's 19:31 reboot)

- `/data/adb/starlight_colorui/config.conf`: `bootanim=rog`, `bootanim_style=rog`.
- `/my_product/media/bootanimation/bootanimation.zip`: **1,573,463 B**, desc
  `g 1080 2400 0 0 30` / `p 1 0 part0` — i.e. the **new centred ROG**, not the old
  9.5 MB `1080 2340 30 / c 1 0 part0`. `rbootanimation.zip` same size.
- Module-local `my_product/...` and `system/my_product/...` copies: both 1,573,463 B.
- `post-fs-data.log`: `boot:bootanimation.zip -> ... (1573463) (src 1573463)` —
  the bind was correct at bind time; it was subsequently hidden by Mountify.
- `service.log`: `ctl.sh apply` ran at **19:31:16**, i.e. ~0.6 s **after** bootanim
  started at 19:31:15.4.
- `getprop`: `init.svc.bootanim=stopped`, `ro.boottime.bootanim=12388263192` ns.
- No `ctl.restart bootanim` anywhere in the module repo (grep: none).
- Competing module `sweet_logo_studio` is installed/active; its
  `post-fs-data.sh` restarts bootanim conditionally and its `/data/adb/service.d`
  guard rebinds its own animation (currently a byte-identical copy of the new ROG,
  so contents coincide, but it is a second owner of the same mount target).
- Its `sweet_logo_studio/scripts/common.sh` explicitly documents: *"The ROM starts
  bootanim before post-fs-data and loads its zip at once ... restart it to read the
  new file"*; its `last_boot.txt` recorded `not_running` at its post-fs-data step.

## 6. The release zip is stale — this is the remaining root cause

`release/Starlight-ColorUI-Unified-v2.0.zip` was built at **18:11**, before all of
the boot-logo work. `bash package.sh` has not been run since:

- contains **no** `assets/bootanimation/rog/`, `tachibana/`, or `gemini/` at all;
- its `system/my_product/media/bootanimation/bootanimation.zip` is the stale
  **oneplus** 1,776,049 B (the Mountify snapshot source);
- its `webroot/app.js` has **no** Tachibana/Gemini menu entries;
- its `post-fs-data.sh` / `ctl.sh` / `app.js` SHA256s differ from the live, fixed
  copies (`4a5293…`/`c96e9b…`/`73e21f…` in zip vs `091a53…`/`74da6c…`/`5c499c…` live).

Consequences:
1. **The reboot that "fixed" the live file did so only because scripts/assets were
   pushed live.** The moment the module is reinstalled/flashed from the current
   release zip, the old scripts return, `system/my_product/...` reverts to oneplus,
   the ROG/tachibana/gemini assets vanish, and the boot logo breaks again. This is
   the "final zip never rebuilt/reinstalled" case called out in the task — it is
   firmly confirmed.
2. Even with the live fixed scripts, the boot animation still has a **race**: the
   sync into `system/` overlaps Mountify's snapshot (7.77 s), Mountify's directory
   overlay hides our file binds, and bootanim loads its zip at 12.48 s while our
   late `apply` only corrects the file at ~13 s. Nothing restarts bootanim, so the
   animation actually played is the one Mountify served at load time (or the
   competing module's), not necessarily the config-selected zip. The "boot logo
   not worked" report is consistent with this.

The old "top-right" complaint itself is fixed (asset verified centered); it is the
"no boot logo / wrong logo at boot" half that these two issues explain.

## 7. Exact fix plan (not applied — read-only task)

1. **Rebuild and reinstall**: run `bash package.sh`, then install the new zip via
   the KernelSU manager. This is mandatory; without it none of the fixes persist.
2. **Remove the Mountify race** — stage the configured zip into the Mountify
   source *before* boot, not during the overlapping post-fs-data window:
   - in `customize.sh` (install time) copy the default/config-selected variant's
     two zips into `system/my_product/media/bootanimation/`; and
   - change `package.sh:9–11` to seed that path from the selected/default variant
     (or drop the hardcoded oneplus seed) so the shipped snapshot source is correct.
3. **Make the live target authoritative after Mountify**: in `service.sh`, after
   the two `sh "$MODDIR/ctl.sh" apply` calls, force `apply_bootanim` to rebind
   unconditionally onto the live path (do not gate on the module-local `$dest`;
   compare with the live target or just always `umount` + `mount --bind`), then:
4. **Restart the animation after the correct file is in place**: add
   `if [ "$(getprop init.svc.bootanim 2>/dev/null)" = running ]; then setprop ctl.restart bootanim; fi`
   to `post-fs-data.sh` (after the bind loop), to `ctl.sh apply_bootanim()` (so
   `service.sh` fixes the ~13 s bootanim start race), and to the `ctl.sh bootanim NAME`
   success path (so a WebUI selection takes effect without a reboot). Log each
   restart to the respective log.
5. **Resolve the competing owner**: `sweet_logo_studio` binds and guards the same
   `/my_product/media/bootanimation/*.zip`. Choose one module to own the boot
   animation (disable its animation in the other, e.g. clear
   `bootanim_active` in `/data/adb/sweet_logo_studio/state.prop`), otherwise its
   late-start guard will keep clobbering the selection on every boot.
6. Reboot once after 1–5 and verify: live size/desc equals the selected asset;
   `post-fs-data.log` shows `boot:` lines; the animation plays centered on screen;
   WebUI shows ROG / Tachibana Hikari / Gemini Intelligence.

## 8. Constraints

No files changed; no push; no reboot; no install; no rebuild; no flashing.
All device inspection was read-only (`getprop`, `stat`, `ls`, `cat`, `grep`,
`dmesg`, `mountinfo`, `sha256sum`, `adb pull` to `/tmp/opencode/bootinspect2/`).
