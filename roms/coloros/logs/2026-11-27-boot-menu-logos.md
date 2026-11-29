# Boot animation menu & logos — 2026-11-27

Scope: boot-animation variants only. Theme / sounds / gestural / banner code untouched.
No reboot, no `ksud module install`, no release-zip rebuild performed by this agent.

## 1. Source inspection

| Source file | Type | Inner bootanimation | Size | desc.txt | Frames |
|---|---|---|---|---|---|
| `Boot_Animation_Tachibana_Hikari_1080p_PREMIUM_BY_KAYOKO_PROJECT.zip` | Magisk-module wrapper | `system/product/media/bootanimation.zip` | 83,214,670 B | `1080 2400 60` (legacy: w h fps), `c 1 0` × part0/1/2 | JPEG 1080x2400; part0=170, part1=337, part2=1 (509 entries) |
| `Gemini Intelligence Boot Animation For OnePlus.zip` | Magisk-module wrapper | `my_product/media/bootanimation/bootanimation.zip` | 76,735,300 B | `g 1080 2400 0 0 60`; `c 1 1 part0`, `c 1 0 part1`, `p 120 0 part2`, `p 1 0 part3`, `p 0 0 part4` | PNG 1080x2400; 2/260/2/38/123 frames (426 entries) |
| `Logo For ColorUI.zip` | Loose asset pack | none | 103,497 B (9 files: `brand_logo.png`, `brand_logo_realme.png`, `about_device_easter_egg_logo*.xml`, `logo_view*.xml`, webp) | no `desc.txt`, no `part*` dirs, no `bootanimation.zip` | N/A — not a boot animation |
| `bootanimation.zip` | Direct bootanimation | itself | 9,524,427 B | `1080 2340 30` (legacy), `c 1 0 part0`, `p 0 0 part1` | PNG frames measure 1080x2448 (desc declares 1080x2340; Android scales). 81 + 1 entries |

Wrapper inner zips were extracted to `/tmp/opencode/bootinspect/` and copied in as the variants.

`Logo For ColorUI.zip` is an About-device / brand-logo asset pack, **not** a boot animation. It was therefore **not** registered as a bootanim variant (and no logo/theme code was touched). It remains available in Downloads if the main agent wants it for a separate branding fix.

## 2. Variants under `assets/bootanimation/`

| Variant | Files | SHA256 (`bootanimation.zip`) | Status |
|---|---|---|---|
| `tachibana` | `bootanimation.zip`, `rbootanimation.zip` (identical copies, 83,214,670 B each, 0644) | `e2da42c07e3f24c9cc9595806ee4bcf2072644dc06f091d98b12c6eea0d4b705` | NEW |
| `gemini` | `bootanimation.zip`, `rbootanimation.zip` (identical copies, 76,735,300 B each, 0644) | `08af05c33b16e6e62695da3317df152fcd3c061b88c55c3b080fb2e4c9415400` | NEW |
| `rog` | both zips, 9,524,427 B | `ccd6f7ca1e1358af50c6c2c6c8744c2c4c4ad6268e8a4dc04c20b8a1372e54aa` | VERIFIED, byte-identical to the Download; left untouched |
| `colorui_logo` | — | — | SKIPPED: source is not a boot animation |

Existing variants (`oneplus`, `oppofx`, `cherry_blossom`, `huiyeji`, `redminote`, `rog`) were not modified.

## 3. WebUI entries (`webroot/app.js`, `BOOTS` array)

```js
['rog', 'ROG', 'Anakin ROG 1080x2340 boot animation', ''],
['tachibana', 'Tachibana Hikari', 'Kayoko Project premium 1080x2400 JPG animation', ''],
['gemini', 'Gemini Intelligence', 'OnePlus Gemini Intelligence 1080x2400 animation', '']
```

Preview field left empty (`''`) for both new entries. `node --check` passes.

`ctl.sh bootanim NAME` uses generic validation (alphanumeric/`-`/`_` name + both zips present), so both new names are accepted with no whitelist change.

## 4. Code changes (boot-only)

- `post-fs-data.sh` — the bootanim override now loops over candidate target directories instead of binding only to `$t=/my_product/media/bootanimation/$z`. For each existing target file it unmounts, retries the bind up to 4×, then applies `chmod 0644` + `chcon u:object_r:system_file:s0` and logs the resolved path.
- `ctl.sh` — `apply_bootanim()` applies the identical multi-target bind loop.
- `webroot/app.js` — two `BOOTS` entries added.
- `package.sh` — unchanged; still seeds `my_product/media/bootanimation/` and `system/my_product/media/bootanimation/` from `oneplus`. `assets/bootanimation/**` is still included by `zip -r`, so the new variants land in the rebuilt zip.

`sh -n` passes on both shell scripts.

### Universal notes

Candidate order: `/my_product/media/bootanimation` → `/product/media` → `/system/product/media` → `/system/media`. ColorOS behaviour is unchanged because `/my_product/media/bootanimation/<zip>` is still first and still matched; AOSP devices that lack `/my_product` now get the live bind at `/system/media` or `/product/media` if that file exists. A missing candidate is silently skipped, so no boot-time failure on non-ColorOS ROMs.

The dual-path sync is preserved: the module mirrors the selected zips into both `my_product/media/bootanimation/` (Mountify bind source) and `system/my_product/media/bootanimation/` (Magisk system overlay), with 0644 + `system_file` on both. Live binds are re-established every boot in `post-fs-data.sh`, so AOSP targets are covered even though the module's `system/` overlay only contains the ColorOS path.

## 5. Live device state (no reboot / no install)

Live module: `/data/adb/modules/starlight_colorui_unified`. Pushed only boot-specific files:

- `post-fs-data.sh` (0755), `ctl.sh` (0755), `webroot/app.js` (0644)
- `assets/bootanimation/tachibana/*.zip`, `assets/bootanimation/gemini/*.zip` (0644, `system_file`)

Verified live `webroot/app.js` MD5 equals the repo copy (`cc2ce26c2cfcaabf3b8fbfadb45ddf44`) and both new menu entries are present. Config remains `bootanim=rog`; existing binds on `/my_product/media/bootanimation/*.zip` were not touched. No theme, sounds, gestural, banner, or release files were edited.

## 6. Main agent follow-up

1. Rebuild the release zip (`bash package.sh`) so `assets/bootanimation/tachibana` and `assets/bootanimation/gemini` are packaged (~320 MB added).
2. Install/flashing is required for the new scripts to survive a device reboot (live pushes are session-only across a module reinstall).
3. Verify in WebUI: Boot menu shows Tachibana Hikari and Gemini Intelligence; select each, then reboot and confirm the animation plays. Verify `bootanim=<name>` in `/data/adb/starlight_colorui/config.conf` and the bind log lines in `/data/adb/starlight_colorui/logs/post-fs-data.log`.
4. On an AOSP test device, confirm the fallback bind lands in `/system/media` or `/product/media`.
