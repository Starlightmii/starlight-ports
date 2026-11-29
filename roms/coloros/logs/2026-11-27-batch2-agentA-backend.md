# Batch 2 / Agent A — backend scripts implementation (2026-11-27)

Scope: only the six owned scripts in `roms/coloros/fixes/starlight-colorui-unified/`.
No webroot, rro, assets, manifest/README edits. No reboot, no `ksud install`, no zip rebuild.
Read all three Batch 1 logs first (Agent 1 themes, Agent 2 bootlogo, Agent 3 audio).

## 1. THEME (ctl.sh)

- `ctl.sh:120-124` — `verify_overlays()` now prints the real active overlay APK path for
  `com.android.settings.overlay`, `com.android.systemui.overlay`, `com.android.launcher.overlay`
  via `cmd overlay dump <pkg> | grep -m1 -iE 'mBaseCodePath|overlay path'`. This is the only
  reliable theme check (overlay `list` is unchanged because the APK package names are identical
  across themes).
- `ctl.sh:173-183` — new `apply_theme()` helper: validates theme (`material|normal|v1|v1_setting|
  v1_systemui|v2|base`, default `material` when config is empty), removes the eight theme overlay
  APKs, and copies the saved theme's APKs into `system/product/overlay/`. Logic is the exact body
  formerly in the `theme)` case; theme APK contents untouched (Agent B owns them).
- `ctl.sh:468-477` (`theme)` case, call at `ctl.sh:471`) — theme case now calls `apply_theme "$2"`
  instead of inlining the copy logic; config write/`need_reboot`/log unchanged.
- `ctl.sh:672` — `apply)` case now calls `apply_theme` first, so the saved theme is re-applied on
  every boot (WebUI Apply / `service.sh` restore path).

## 2. BOOT LOGO

### post-fs-data.sh
- `ctl.sh:185-195` — new `bootanim_bind_active()` helper compares module-local staged zips with
  the live `/my_product/media/bootanimation/*.zip` using `cmp -s` (content, not just mount table),
  so a Mountify directory overlay hiding our file binds is detected correctly.
- `ctl.sh:197-204` — new `restart_bootanim_after_bind()` helper: idempotent (per-shell
  `BOOTANIM_RESTARTED` guard), requires `BOOT_BIND_OK=1` **and**
  `getprop init.svc.bootanim = running` before `setprop ctl.restart bootanim`; logs the restart.
- `post-fs-data.sh:48` — `BOOT_BIND_OK=0` initialized with the boot block.
- `post-fs-data.sh:70` — bind loop sets `BOOT_BIND_OK=1` only on a successful `mount --bind`.
- `post-fs-data.sh:78-81` — guarded `setprop ctl.restart bootanim` after the boot-zip bind loop,
  logged to `post-fs-data.log`. Multi-target fallback binds
  (`/my_product/media -> /product/media -> /system/product/media -> /system/media`) at
  `post-fs-data.sh:59-76` are intact.

### ctl.sh
- `ctl.sh:206-243` — `apply_bootanim()`:
  - `ctl.sh:213` initializes `BOOT_BIND_OK=0`;
  - `ctl.sh:227` records success of each bind;
  - `ctl.sh:242` calls the guarded restart after the bind + Mountify-source (`system/`) copy.
  - Multi-target fallback binds at `ctl.sh:219-230` preserved verbatim.
- `ctl.sh:560-567` — new `bootanim rebind` case: no-op when `bootanim_bind_active` says the live
  files match, otherwise `apply_bootanim` + guarded restart. Used by `service.sh`.
- `ctl.sh:580-581`, `ctl.sh:605-606`, `ctl.sh:626-627` — `bootanim frames`, `bootanim custom` and
  `bootanim NAME` success paths now call `apply_bootanim` + `restart_bootanim_after_bind` so a
  WebUI selection takes effect immediately (duplicate restarts suppressed by the helper).
- `ctl.sh:710` — help text mentions `bootanim rebind`.

### service.sh
- `service.sh:16-17` — after the second `ctl.sh apply`, an explicit late bind guard runs
  `ctl.sh bootanim rebind`. It is idempotent: it checks live-file content first and only rebinds
  (with restart) when Mountify's snapshot has hidden/clobbered our bind.

### package.sh
- `package.sh:9-13` — default boot variant is read from `config.bootanim` in the repo if present
  (whitespace stripped, name validated, existence checked), otherwise `oneplus`. Both
  `my_product/media/bootanimation/` and `system/my_product/media/bootanimation/` are cleared and
  seeded with that variant's `bootanimation.zip` + `rbootanimation.zip`. No zip was built.
- `package.sh:25` — prints `bootanim=<variant>` in the packaging output for traceability.
- Note: `config.bootanim` is not currently present in the repo, so this run's default resolves to
  `oneplus` until Agent/device supplies a repo-level config.

### Competing boot-logo module (guarded, only if safe)
- `customize.sh:37-44` — if `/data/adb/sweet_logo_studio/state.prop` exists and contains exactly
  `bootanim_active=1`, back it up once to `state.prop.starlight-bak` and change that one value to
  `0` (other lines untouched). No action when the file/property is absent or already 0.
- `customize.sh:61` — prints a one-line notice when the guard was changed.
- `uninstall.sh:13-17` — same guarded/backupped cleanup at uninstall time, silent, before
  `$DATA` removal. Neither script disables or removes the other module itself.

## 3. AUDIO / HOLD (ctl.sh)

- `ctl.sh:252-261` — `apply_hold()` now sources `stock|starlight` from
  `assets/hold/<name>.mp4` (where Agent B will place the silent files), falling back to
  `assets/hold_full/<name>.mp4`, then to the known-silent `assets/live/default.mp4`.
- `ctl.sh:258` — `base|material|big|galaxy|pui_v2|pui_v3|pui_material` still use `assets/hold_full/`.
- Hold overlay enable/disable list, `custom:*` import path, mute logic and `status` output are
  unchanged.

## 4. Verification

`sh -n` run on every edited file (host `sh`):

```
ctl.sh               OK
post-fs-data.sh      OK
service.sh           OK
package.sh           OK
customize.sh         OK
uninstall.sh         OK
```

No device commands, no reboot, no install, no release zip rebuild. `git diff` shows no output
because the whole module directory is currently untracked in this worktree.
