# Batch 5 / Agent C — Boot menu + WebUI post-install verification (read-only) (2026-11-27)

Module: `roms/coloros/fixes/starlight-colorui-unified/`
Device: `dd89fda1` (CPH2573 / ColorOS 17), just rebooted at ~20:11 IST. Root adb, read-only.
All prior logs read first: batch1 agent1/2/3, batch2 agentA/B/C, batch3 agentA/B/C,
batch4 agentA/B/C.

Constraints honored: no module file, asset, script, zip or device state was modified;
no reboot, install, push, rebuild or flash. Device inspection used `stat`, `cat`, `getprop`,
`md5sum`, `unzip -p`, `grep`, `/proc/self/mountinfo` plus one `adb pull` to `/tmp/opencode/batch5C/`.
Only this report was written.

Overall verdict: **all 6 tasks PASS.** The stale-release-zip root cause from batch1/2 is
**RESOLVED** — the zip was rebuilt at 20:09. Two caveats in §1 and §5 are for the owning agent.

---

## 1. Boot logo on device — VERIFIED GOOD

`/my_product/media/bootanimation/bootanimation.zip` (and `rbootanimation.zip`):

- size **1,573,463 B** each; md5 `6899a495a2f33025e4ec3fd8fd068a86` for both and for the
  device-installed module copies; identical to `assets/bootanimation/rog/*.zip`.
- `desc.txt` = **`g 1080 2400 0 0 30`** / `p 1 0 part0` (global offsets 0 0 → centered).
- 81 JPEG frames (`anakin_rog_*`), all **1080x2400**; `zipfile.testzip()` clean.
- Mid frame `part0/anakin_rog_00112.jpg`: non-black bbox `(369, 1043, 714, 1349)` →
  bbox center **(541.5, 1196.0)** vs screen center (540, 1200), offset **dx +1.5 / dy -4.0 px**;
  luma centroid (564.0, 1189.9). Logo is centered.

**No old 9.5M top-right ROG remains:** no `bootanimation.zip` larger than 5 MB exists anywhere
on the device (`find /data/adb /my_product /product /system -size +5M` → empty). The only >5 MB
boot zips in the module repo are the legitimate `tachibana`, `gemini`, `cherry_blossom`, `oppofx`
variants, not ROG. Config confirms `bootanim=rog`, `bootanim_style=rog`.

**Current boot evidence (read-only):** `post-fs-data.log` shows
`boot:bootanimation.zip -> … (1573463) (src 1573463)`; `starlight.log` shows exactly **one**
`20:11:46 [INFO] Boot animation restarted after successful bind`, followed by the two
"Saved configuration applied" lines; `getprop starlight.bootanim.restarted=1`. Batch3's
"up to 3 restarts per boot" risk is resolved — batch4's cross-process guard works.

Caveat (non-blocking): `sweet_logo_studio` still puts its own bind on top of
`/my_product/media/bootanimation/bootanimation.zip` (mount IDs 2000000006/45/53/57). Its anim
file is **byte-identical to ROG** (1,573,463 B, same md5, same desc), so the visible logo is
correct today. However its `state.prop` reads `bootanim_active=anim_20261127185206_8749f0`,
**not** `bootanim_active=1`; `customize.sh:37-44` matches only the literal `=1`, so the guard did
not disable this competing owner this boot. It remains a second owner of the same mount target
and could clobber a future WebUI selection. Flagged for the owning agent — no action taken.

## 2. Eight boot variants — VERIFIED GOOD

All eight asset dirs contain **both** `bootanimation.zip` and `rbootanimation.zip`, all pass
`zipfile.testzip()`, all desc.txt parse (the first line is a comment for 5 variants; the real
`g`/legacy line is the next non-comment line): oneplus, oppofx, cherry_blossom, huiyeji,
redminote, rog (1,573,463), tachibana (83,214,670), gemini (76,735,300).

`webroot/app.js:124-133` `BOOTS` has exactly these **8** entries with distinct labels;
ROG description is the corrected "Anakin ROG 1080x2400 centered animation". Four preview MP4s
exist; redminote/rog/tachibana/gemini intentionally use `''`.

Code trace only — `ctl.sh bootanim NAME` (**not executed**), `ctl.sh:620-637`:
- name validated against `''|*[!A-Za-z0-9_-]*` → reject;
- requires `assets/bootanimation/$n/` **and both** zips present;
- `install_bootanim "$n"` (`ctl.sh:414-425`) copies both zips into module-local
  `my_product/media/bootanimation/` and `system/my_product/media/bootanimation/`;
- `setv bootanim/bootanim_style`, `apply_bootanim` (`ctl.sh:212-245`) re-copies and binds both
  zips over all four `$BOOT_BIND_TARGETS` (`/my_product/media/bootanimation`, `/product/media`,
  `/system/product/media`, `/system/media`), with `BOOT_BIND_OK` set on successful bind;
- `restart_bootanim_after_bind` (`ctl.sh:201-210`) → one guarded `ctl.restart bootanim`;
  `need_reboot` writes the reboot flag.

No whitelist and no per-name branch: the generic path accepts all 8. PASS.

## 3. WebUI ↔ backend — VERIFIED GOOD

- Command parity: all **11** verbs issued by `app.js` (`status, theme, wallpaper, mute, hold,
  bootanim, feature, apply, refresh, reboot, logs`) are valid top-level `ctl.sh` case labels
  (`ctl.sh:464-702`). `import` and `verify` are backend-only and present. `copylogs`/`open-about`
  are local WebUI actions — correct. `node --check webroot/app.js` → exit 0.
- Mute button: both render branches (`Unmute banner` when `status.mute==='1'`, else
  `Mute banner`, app.js:316-317) and handler `ctl.sh mute 0|1` (app.js:520-524).
- Import progress: `showImportProgress`/`hideImportProgress` (app.js:783-796), wired into the
  chunked base64 upload (849/857/868/884/890); `#importProgress*` (index.html:48-51) and
  `.import-progress/.ip-*` (style.css:186+).
- Copy logs: button at app.js:366, handler at 514 using `copyText`/`navigator.clipboard` (252).
- File-manager picker: `<input type="file" id="fileInput" accept="*/*" class="hidden" />`
  (index.html:55), opened via `data-file` handler (app.js:481-487).
- Mock reboot badge: `mockExec` now uses exact verb matching (`app.js:185-188`,
  `verbMatch = cmd.match(/ctl\.sh\s+([A-Za-z_-]+)/)`). Behavioral test of 7 command strings:
  `hold theme`, `wallpaper custom /tmp/theme.mp4`, `logs` → no reboot flag; `theme`, `bootanim`,
  `feature`, `reboot` → reboot flag. Batch3's `hold theme` false positive is gone.
- Docs: README and manifest claims checked against code (5 tabs, theme in Dashboard, wallpaper
  in About, honest full/partial theme sets, fallback chain, silent holds, static vs non-static
  RROs, crop-fill, copy-logs, picker import) — accurate; batch3/batch4 corrections are present.

## 4. Manifest / README artifact metadata — NO STALE SIZE OR SHA

`README.md` contains no artifact size/hash. `manifest.yaml:17-20` has no `size_bytes`/`sha256`
values — only `build_note`: "size_bytes and sha256 are regenerated by package.sh on each final
build; intentionally omitted here — the main agent fills final values after the final build".
Scan found **no** 40+ hex hash and none of the stale `549650441`, `25163788…`, `916MB -> 525MB`,
`5s clips` values from batch3 §5. PASS (open item: final values not yet filled in — not stale).

## 5. Release zip content — RESOLVED / VERIFIED GOOD

`release/Starlight-ColorUI-Unified-v2.0.zip`, rebuilt **20:09**, now **1,196,641,109 B**,
sha256 `e1a2e265df4ea1eeaeee13779922d64a1064c0a1de0e494b7eb86dd1fe981145` (372 entries).
The batch1/2 "stale 18:11 / 895 MB zip" root cause is fixed. `unzip -l` confirms:

- **all 8** boot variants with both zips, including `tachibana` (2 × 83,214,670) and `gemini`
  (2 × 76,735,300), and **`rog` at 1,573,463 B** (both zips);
- **9** `StarlightHold*.apk` (Stock/Starlight/Galaxy/Base/Material/Big/PuiV2/PuiV3/PuiMaterial);
- **9** `StarlightAbout*.apk` (Clear/default/base/big/galaxy/material/pui_material/pui_v2/pui_v3);
- owned scripts: `ctl.sh`, `post-fs-data.sh`, `service.sh`, `package.sh`, `customize.sh`,
  `uninstall.sh`, `action.sh`, `switch.sh` (+ `hook/build.sh`, `tools/bake-bootanimation.sh`);
- full `webroot/` (62 entries incl. `index.html`, `app.js`, `style.css`, `bg.js`, `glass.js`),
  `banner.png`, `module.prop`, `manifest.yaml`, `README.md`.

14 sampled entries (all owned scripts, webroot trio, manifest/README, ROG zip, Hold/About APKs)
are **byte-identical (SHA-256) to the working tree** — the zip is current, so the shipped mock
fix, reboot guard, silent holds and bright last frames are actually in it.

Caveat A (non-blocking): the zip's staged `my_product/media/bootanimation/` and
`system/my_product/media/bootanimation/` hold the **oneplus** 1,776,049 B zips (package.sh
default), not ROG. Runtime `apply_bootanim` restores ROG from `config.conf`, and batch4's late
`bootanim rebind` + restart guard covers the Mountify race (as seen this boot), so a fresh
flash should self-correct — but the first frames could be oneplus until that guard runs.
Caveat B: working-tree staged dirs are likewise oneplus — expected from the 20:09 `package.sh`
run; no stale 9.5 MB ROG anywhere.

## 6. Output

This report: `roms/coloros/logs/2026-11-27-batch5-agentC-boot-webui-verify.md`.
No other file was created or changed.
