# Batch 4 / Agent A — backend bug fixes (2026-11-27)

Module: `roms/coloros/fixes/starlight-colorui-unified/`
Scope honored: edited only owned scripts (`ctl.sh`, `post-fs-data.sh`, `service.sh`, `package.sh`,
`customize.sh`, `uninstall.sh`). No webroot, rro/build.sh, assets, manifest/README edits.
No reboot, install, zip rebuild or device command. Prior logs read first: batch1 agent1/2/3,
batch2 agentA/B/C, batch3 agentA/B/C (especially `batch3-agentA-backend-verify.md`), plus
`2026-11-27-bootanim-bind-clobber.md`.

Actual edits: `ctl.sh`, `post-fs-data.sh`, `package.sh`, `uninstall.sh`.
Unchanged after review: `service.sh` (late rebind guard already correct), `customize.sh`
(one-time backup + disable logic already correct).

---

## 1. Cross-process bootanim restart guard (fix #1)

Problem (batch3 §5): `BOOTANIM_RESTARTED` is process-local; `service.sh` starts three fresh
`ctl.sh` processes plus `post-fs-data.sh`, allowing up to 3 `ctl.restart bootanim` per boot.

Changes:
- `ctl.sh:12` — added `BOOT_BIND_TARGETS`, shared by the bind loop and the active check.
- `ctl.sh:201-210` — `restart_bootanim_after_bind()` now checks
  `getprop starlight.bootanim.restarted = 1` first, keeps the process-local guard,
  requires `BOOT_BIND_OK=1` **and** `getprop init.svc.bootanim = running`, then sets
  `setprop starlight.bootanim.restarted 1` before `setprop ctl.restart bootanim`.
  The property is runtime-only and cleared at boot, so scope is exactly one restart per boot.
- `post-fs-data.sh:23` — `setprop starlight.bootanim.restarted 0` at every boot (belt-and-suspenders).
- `post-fs-data.sh:44-78` — removed the early guarded restart block entirely (racy with
  Mountify's 7–8 s snapshot; batch3 recommendation). Removed the now-unused `BOOT_BIND_OK`
  init/assignment; the retry loop still `break`s on a successful bind (`post-fs-data.sh:70`).
- `ctl.sh:562-571` — `bootanim rebind` now **always** calls `restart_bootanim_after_bind`
  outside the if/else. When `bootanim_bind_active` reports the live files already correct,
  `BOOT_BIND_OK=1` is set so the single restart opportunity is still taken; if rebind ran,
  `apply_bootanim` sets the flag from real bind success.
- All other restart call sites (`ctl.sh` apply at 676, `frames` ~585, `custom` ~610,
  `bootanim NAME` ~631, and `apply_bootanim` ~248) remain, but the property collapses them
  to at most one actual restart per boot.

## 2. `uninstall.sh` backup restore (fix #2)

Problem (batch3 §7): `customize.sh:39-44` flips `bootanim_active=1` → `0`, so the
`grep '^bootanim_active=1$'` in uninstall never matched and the backup was never restored.

- `uninstall.sh:13-21` — replaced the dead disable logic with a surgical restore: when
  `state.prop.starlight-bak` exists, `state.prop` exists, and the backup contains
  `bootanim_active=1`, change only a `bootanim_active=0` line back to `1`, then remove the
  backup. Other keys are untouched; no-op when no backup was made. Idempotent across
  repeated uninstall runs.

## 3. Redundant `apply_about_clear` (fix #3)

- Verified `apply_wallpaper()` calls `apply_about_clear` in **both** branches
  (`ctl.sh:275` off, `ctl.sh:293` normal). The task's mention of `apply_hold` is not accurate —
  `apply_hold` does not call it (checked `ctl.sh:251-274`).
- To keep removal safe on the no-source path, `ctl.sh:281` now calls `apply_about_clear`
  before `return 1` when neither the configured asset nor `$DATA/wallpaper.mp4` exists.
  `post-fs-data.sh:88-96` seeds `$DATA/wallpaper.mp4` at boot, so this path is rare.
- `ctl.sh:676` (`apply` case) now reads:
  `apply_theme; apply_wallpaper; apply_hold; apply_bootanim; apply_features`, followed by the
  single guarded restart. No overlay state is lost.

## 4. All bind targets checked (fix #4)

- `ctl.sh:186-199` — `bootanim_bind_active()` iterates **both** zips over all four targets
  (`BOOT_BIND_TARGETS`: `/my_product/media/bootanimation`, `/product/media`,
  `/system/product/media`, `/system/media`); missing target paths are skipped with `continue`,
  but a missing staged zip now returns 1 instead of silently reporting "active".
  `apply_bootanim()` (`ctl.sh:225`) uses the same list, so check and bind cannot drift.

## 5. `package.sh` zip validation (fix #5)

- `package.sh:9-12` — guard `tr` on an existing `config.bootanim` (removes spurious stderr
  when the file is absent, as it is in this repo).
- `package.sh:16-19` — validate that the chosen variant actually has **both** zips, not just
  the directory; otherwise fall back to `oneplus`.
- `package.sh:28-31` — after `zip`, fail with
  `ERROR: expected output zip was not created or is empty: <path>` (exit 1) instead of
  relying on `stat` under `set -e`.

---

## Verification

`sh -n` (host `sh`) on all six scripts — all PASS; `bash -n package.sh` — PASS:

```
ctl.sh OK          post-fs-data.sh OK     service.sh OK
package.sh OK      customize.sh OK        uninstall.sh OK
```

Behavioral simulations (off-device, extracted real functions/blocks):

1. **Restart guard** — two separate `sh` processes with stubbed `getprop`/`setprop` and a
   shared property file, `BOOT_BIND_OK=1`, bootanim running: first process set the marker and
   issued one restart; second process returned immediately. Restart count across processes
   = **1** (was up to 3).
2. **Uninstall restore** — state `other=keep / bootanim_active=0 / last=1` plus a backup with
   `bootanim_active=1`: after two runs the state read `other=keep / bootanim_active=1 /
   last=1` and the backup was removed; second run was a no-op. Idempotent, other keys preserved.
3. **package.sh failure** — stub `zip` that creates nothing: exit 1 with exactly
   `ERROR: expected output zip was not created or is empty: .../Starlight-ColorUI-Unified-TEST.zip`
   and no unrelated stderr.

## Notes / out of scope

- The release zip is still stale (all prior batches). Repackaging remains a separate owner's
  step; no zip was built here.
- Competing `sweet_logo_studio` ownership of `/my_product/media/bootanimation/*.zip` is
  unchanged; its `state.prop` guard is now correctly restored on uninstall.
- No device state, packages, installs, reboots or flash operations were performed.
