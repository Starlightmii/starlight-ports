# Batch 3 / Agent A — backend scripts deep verification (2026-11-27)

READ-ONLY task. No module file, asset, zip, device state, install or reboot was touched.
Only this report was written. All six prior batch logs were read first.

Module: `roms/coloros/fixes/starlight-colorui-unified/`
Scripts under test: `ctl.sh`, `post-fs-data.sh`, `service.sh`, `package.sh`, `customize.sh`, `uninstall.sh`

---

## 1. `sh -n` — all six PASS

```
ctl.sh               OK
post-fs-data.sh      OK
service.sh           OK
package.sh           OK
customize.sh         OK
uninstall.sh         OK
```

No syntax errors. (Host `sh`; note `package.sh` is `#!/usr/bin/env bash` with
`set -euo pipefail`, but it is also valid under `sh -n`.)

---

## 2. Function uniqueness and helper resolution — CLEAN

`ctl.sh` defines **24 functions, each exactly once**; no duplicate definitions were
introduced by `apply_theme`, `bootanim_bind_active` or the restart helper:

```
detect_banner_target 12   log_msg 30       read_logs 42      get 75
setv 76               need_reboot 85        mountify_active 90 zygote_pid 96
verify_overlays 101   resolve_file 128      hold_pkg 145      apply_about_clear 160
apply_theme 173       bootanim_bind_active 185 restart_bootanim_after_bind 197
apply_bootanim 206    apply_hold 245        apply_wallpaper 270 unbind_live 296
bind_live 316         refresh 343           apply_features 360 install_bootanim 412
status_lines 425
```

Every helper referenced in the six scripts resolves to a definition:
- new Batch2 helpers: `apply_theme` called at `ctl.sh:471,672`; `bootanim_bind_active`
  at `ctl.sh:561`; `restart_bootanim_after_bind` at `ctl.sh:242,566,581,606,627,673`.
- No orphan call, no redefinition, no typo found.

`customize.sh`/`uninstall.sh` only use flash-script builtins (`set_perm_recursive`,
`ui_print`, `abort`, `getprop`) — expected for KernelSU flashing, not shell functions.

---

## 3. `ctl.sh apply` order + `need_reboot` false positives — OK (one redundancy)

`ctl.sh:671-676`:
```
apply_theme; apply_wallpaper; apply_hold; apply_about_clear; apply_bootanim; apply_features
restart_bootanim_after_bind
```
Assessment: safe order.
- `apply_theme` (173-183) copies theme APKs into `system/product/overlay/` first;
  `apply_features` (360-410) moves only `PuiTheme*`/`PUI*` and
  `NavigationBarModeGestural` — no filename overlap, no clobber.
- `apply_wallpaper` binds the banner and already calls `apply_about_clear`
  (`ctl.sh:273,291`); the explicit second `apply_about_clear` at `ctl.sh:672` is
  **redundant but harmless** (idempotent: disable all, enable one). Optional cleanup
  only.
- `apply_bootanim` runs before `apply_features`; different mount targets. Fine.

**No `need_reboot` false positive on boot.** `need_reboot` is called only by explicit
user actions: `theme` (472), `bootanim frames` (582), `bootanim custom` (607),
`bootanim NAME` (628), `feature` (642). None of the six `apply*` helpers call it.
Additionally `post-fs-data.sh:22` clears `$DATA/reboot_needed` at every boot.
`reboot_needed=1` can therefore only come from a deliberate user command.

---

## 4. `package.sh` config-aware boot seeding on PC — BUILD-SAFE, but inert

`package.sh:9-18` reads `config.bootanim`, validates, and seeds both
`my_product/media/bootanimation/` and `system/my_product/media/bootanimation/`.

Findings:
- **No `/data/adb` reference anywhere in `package.sh`** — it is purely host-side and
  works on a PC. Confirmed `config.bootanim` is **absent** from the module repo, so
  `BOOT_VARIANT` resolves to `oneplus`; `zip` is built normally.
- Verified `cp -af` returns exit 0 as non-root (`starlight`) — so with
  `set -euo pipefail` the guarded `|| true` clauses (`package.sh:16-17`) prevent any
  abort. **It cannot accidentally fail the zip build** for this reason.
- Note `package.sh:20` excludes `config.*` from the zip, so even if a repo
  `config.bootanim` were added it would not ship to the device (fine for a build-time
  default, but it means "config-aware" is build-only).
- Real weakness (not a build failure): validation at `package.sh:13` checks only
  `[ -d ... ]`, **not that the two zips exist**. A config naming an existing-but-empty
  variant dir silently produces empty bootanimation dirs and a broken boot logo.
- Design note (from Batch1 Agent2): the hardcoded `oneplus` default means the shipped
  zip always carries oneplus; runtime is corrected by `ctl.sh apply_bootanim` from
  `config.conf`, so this is not fatal.

**Proposed safe fallback (optional, build-hardening):**
```
BOOT_VARIANT="${1:-${BOOT_VARIANT_ARG:-$(tr -d '[:space:]' < "$HERE/config.bootanim" 2>/dev/null || true)}}"
case "$BOOT_VARIANT" in ''|*[!A-Za-z0-9_-]*) BOOT_VARIANT=oneplus ;; esac
if [ ! -f "$HERE/assets/bootanimation/$BOOT_VARIANT/bootanimation.zip" ] || \
   [ ! -f "$HERE/assets/bootanimation/$BOOT_VARIANT/rbootanimation.zip" ]; then
  BOOT_VARIANT=oneplus
fi
```
No change needed for PC build safety; add the zip-existence check for correctness.

---

## 5. `setprop ctl.restart bootanim` guards — NOT cross-process idempotent (KEY RISK)

Two restart sites:
- `ctl.sh:197-204` `restart_bootanim_after_bind()` — guards: `BOOTANIM_RESTARTED=1`
  (process-local), `BOOT_BIND_OK=1`, `getprop init.svc.bootanim=running`.
- `post-fs-data.sh:78-81` — guards: `BOOT_BIND_OK=1` and bootanim `running`.

**Problem:** `BOOTANIM_RESTARTED` is a plain shell variable. Every
`sh "$MODDIR/ctl.sh" ...` is a **fresh process**, so the guard resets each time.
`service.sh` invokes ctl.sh three times that can restart:

- `service.sh:13` `apply` → `apply_bootanim` (ctl.sh:242) can restart; line 673's
  second call is suppressed **only within that process**.
- `service.sh:15` `apply` → new process → can restart **again**.
- `service.sh:17` `bootanim rebind` → usually "already active" (no restart), but
  `apply_bootanim` at `ctl.sh:565` + restart at `566` fires if Mountify clobbered it.

Combined with `post-fs-data.sh:79`, **up to 3 restarts per boot** are possible. Each
`ctl.restart` replays the animation from frame 0 → visible second/third animation and
boot delay, and it also competes with the `sweet_logo_studio` module's own restart.

**Recommendation: ADJUST (consolidate + cross-process guard).**
1. Make the guard cross-process with a runtime property (cleared by reboot, which is
   exactly the desired scope) in `ctl.sh:197-204`:
```
restart_bootanim_after_bind() {
  [ "$(getprop starlight.bootanim.restarted 2>/dev/null)" = "1" ] && return 0
  [ "${BOOTANIM_RESTARTED:-0}" = "1" ] && return 0
  [ "${BOOT_BIND_OK:-0}" = "1" ] || return 0
  [ "$(getprop init.svc.bootanim 2>/dev/null)" = "running" ] || return 0
  BOOTANIM_RESTARTED=1
  setprop starlight.bootanim.restarted 1
  setprop ctl.restart bootanim
  log_msg "INFO" "Boot animation restarted after successful bind"
}
```
2. **Remove `post-fs-data.sh:78-81` entirely** (or gate it on the same property).
   It runs in the 7–8 s window that overlaps Mountify's snapshot (Batch1 Agent2:
   metamount 7.734–8.625 s) and the competing module, so an early restart is both
   racy and redundant. The authoritative correction point is the late `service.sh`
   rebind.
3. Make `bootanim rebind` always take the one restart opportunity, i.e. move
   `ctl.sh:566` out of the `else` so it runs whether or not a rebind was needed:
```
if [ "$n" = "rebind" ]; then
  if bootanim_bind_active; then
    echo "Bootanimation bind already active"
  else
    echo "Bootanimation bind not active; rebinding"
    apply_bootanim
  fi
  restart_bootanim_after_bind
fi
```
4. Optional: drop the duplicate `sh "$MODDIR/ctl.sh" apply` at `service.sh:15`.
   With (1) it is harmless, but removing it cuts redundant wallpaper/bind work.

Net result: **at most one** `ctl.restart bootanim` per boot, after the file is final.

---

## 6. `service.sh` late rebind vs Mountify — mostly sound, two gaps

`service.sh:16-17` calls `ctl.sh bootanim rebind` after two `apply` runs.
`bootanim_bind_active` (`ctl.sh:185-195`) compares the module-local staged zip with
`/my_product/media/bootanimation/*.zip` via `cmp -s`. Because `apply_bootanim` (233-241)
and `post-fs-data.sh:52-58` both sync the selected zip into the module `system/` tree
(Mountify's overlay source), the normal case is byte-identical → "already active",
so **our rebind does not normally fight Mountify** — good design.

Gaps:
- `apply_bootanim` binds **four** targets (`ctl.sh:219-230`: `/my_product/media/bootanimation`,
  `/product/media`, `/system/product/media`, `/system/media`) but
  `bootanim_bind_active` checks **only `/my_product/media/bootanimation`**
  (`ctl.sh:187`). A clobber on one of the other three is invisible → no repair.
- `bootanim_bind_active` uses `continue` when a staged zip is missing (`ctl.sh:189`),
  so a missing local zip can yield a false "already active".
- Competing owner: `sweet_logo_studio` binds/guards the same `/my_product/media/
  bootanimation/*.zip`. Our `customize.sh` guard only suppresses it if that module
  actually re-reads `state.prop` at runtime; if it caches at boot, last writer wins
  and the two modules can still fight.

**Recommended fixes:**
- Extend `bootanim_bind_active` to iterate all existing targets from the bind loop,
  and `return 1` (not `continue`) when `$d/$z` is missing.
- Verify `sweet_logo_studio` honors `bootanim_active=0` live; otherwise choose a
  single owner rather than relying on the state.prop guard.

---

## 7. `uninstall.sh` / `customize.sh` bootanim_active cleanup — BACKUP IS NEVER RESTORED (KEY BUG)

`customize.sh:37-44` backs up `/data/adb/sweet_logo_studio/state.prop` once to
`state.prop.starlight-bak` and flips `bootanim_active=1` → `0`. This is guarded and
non-destructive to other lines. Good.

`uninstall.sh:13-17` repeats the **same disable logic**:
```
if [ -f "$SLS_STATE" ] && grep -q '^bootanim_active=1$' "$SLS_STATE" ...; then
  [ -f "$SLS_STATE.starlight-bak" ] || cp -af "$SLS_STATE" "$SLS_STATE.starlight-bak" ...
  sed -i 's/^bootanim_active=1$/bootanim_active=0/' "$SLS_STATE" ...
fi
```
**Bug:** by uninstall time `customize.sh` has already set the value to `0`, so the
`grep -q '^bootanim_active=1$'` at `uninstall.sh:14` **never matches**. The restore
branch is dead code. Confirmed by simulation: after customize the file reads
`bootanim_active=0`, the backup exists, the uninstall guard is skipped, and the backup
is never copied back. There is **no restore anywhere else** (grep: only the two
disable blocks reference `starlight-bak`/`bootanim_active`). Net effect: uninstalling
Starlight leaves the other module's boot logo permanently disabled and a stale unused
backup file behind.

**Exact fix — replace `uninstall.sh:13-17` with a surgical restore:**
```
SLS_STATE=/data/adb/sweet_logo_studio/state.prop
if [ -f "$SLS_STATE.starlight-bak" ] && [ -f "$SLS_STATE" ] &&
   grep -q '^bootanim_active=1$' "$SLS_STATE.starlight-bak" 2>/dev/null; then
  sed -i 's/^bootanim_active=0$/bootanim_active=1/' "$SLS_STATE" 2>/dev/null
  rm -f "$SLS_STATE.starlight-bak" 2>/dev/null
fi
```
This restores only the one key, preserves any other user edits to `state.prop`, and
is a no-op when no backup was made. (Wholesale `cp -af bak state.prop` is an
alternative but would overwrite later user changes.)

Minor: `uninstall.sh:9-12` copies oneplus zips into the module's *own* `system/`
tree at uninstall time; the module dir is about to be deleted, so this is dead code
and does not restore the live `/my_product` binds. Harmless; can be dropped. Also
consider explicitly `umount`-ing the bootanimation bind targets on uninstall.

---

## 8. Summary of recommended changes (not applied)

| # | File:line | Severity | Action |
|---|-----------|----------|--------|
| 5 | `ctl.sh:197-204` | HIGH | Add `getprop starlight.bootanim.restarted` cross-process guard + `setprop` marker |
| 5 | `post-fs-data.sh:78-81` | HIGH | Remove early restart (racy with Mountify; late guard is authoritative) |
| 5 | `ctl.sh:566` | MED | Move restart call out of `else` so `rebind` always gets the single opportunity |
| 5 | `service.sh:15` | LOW | Optional: drop duplicate second `apply` |
| 7 | `uninstall.sh:13-17` | HIGH | Replace disable logic with surgical backup restore (current code never restores) |
| 6 | `ctl.sh:185-195` | MED | Check all bind targets; fail when staged zip missing |
| 4 | `package.sh:13` | LOW | Validate zip existence, not just variant directory; allow explicit override |
| 3 | `ctl.sh:672` | LOW | Optional: drop redundant second `apply_about_clear` |
| 7 | `uninstall.sh:9-12` | LOW | Optional: drop dead oneplus re-copy / add bind umount |

No edits were made by this agent. All changes above are proposals for the owning agent.
