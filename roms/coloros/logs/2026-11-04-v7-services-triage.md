# V7 fix4 — init services with missing binaries (triage + disposition)

Date: 2026-11-04 (work performed 2026-11-05)
Task: triage the ~17 enabled init services flagged by the V6 bug scan, decide
which are inert / harmless, which are orphaned donor/CN junk, and which are
feature/AI-related; apply only safe disables.

Device state: `dd89fda1` (sweet hardware, MAIN/default ROM, no DSU), adb root
`uid=0`, no `su`, SELinux permissive. The default ROM is **not** the V7 port;
it was used only for read-only inspection plus one transient init-registration
probe (no live file or persisted setting was changed).

Constraints honoured: **no reboot, no flash, no gsi_tool, no live-ROM file
edits, no AI/perf/feature config touched.** Port-tree changes: **none**.
Device-side backup: **not required** (zero files changed).

## TL;DR

- The 17-name V6 list is a **static** audit. Re-checked against the V6 images
  and the V7 trees, **15** have a genuinely absent primary executable, **1**
  is a false positive (`poweroffm64` is present), and **1** is a path mismatch
  (`displayfeature` exists at `/vendor/bin`, rc points `/system/bin`).
- The donor init used by the port (md5 `1d9f373e87fee282c87a8694b1086fff`,
  byte-identical in the live default ROM, the V6 image and the V7 tree)
  **refuses to start a service whose primary exec path is absent** (pre-fork
  check): `ctl.start <name>` fails with `Cannot find '<exec>': No such file or
  directory`, and `init.svc.<name>` is never created. Consequently **none of
  the missing-binary services start, crash, restart-loop or spam** in V6/V7.
- Only `fwcheck` actually runs: its primary exec `/vendor/bin/sh` exists, the
  script `/vendor/bin/fwcheck.sh` does not, so `sh` exits once (oneshot,
  `init.svc.fwcheck=stopped`). One-shot exit, no loop.
- **No service was disabled.** Disabling a service that init never registers
  changes nothing at runtime; the project rule says disable only when a
  service would error/spam. Three feature/perf services are explicitly left
  alone.
- Feature/AI/perf-related entries are documented and untouched.

## Method

1. Grepped the 17 names from the V6 scan across all init dirs of the V7
   sources: `/data/DNA/DNA_V2_FINAL/{vendor,system_ext,odm}/etc/init`,
   `/data/DNA/DNA_V3_MERGED/system/etc/init` (product has no init dir).
2. Confirmed the containing rc files are byte-identical between the mounted V6
   images (`/data/local/tmp/v6ro`) and the V7 trees:

   | rc file | V6 == V7 |
   |---|---|
   | `vendor/etc/init/hw/init.qcom.rc` | yes |
   | `vendor/etc/init/hw/init.target.rc` | yes |
   | `vendor/etc/init/init.sweet.rc` | yes |
   | `vendor/etc/init/minidump.rc` | yes |
   | `vendor/etc/init/android.hardware.drm@1.1-service.wfdhdcp.rc` | yes |
   | `odm/etc/init/vendor.oplus.hardware.charger-V3-service.rc` | yes |
   | `system_ext/etc/init/init.sys.oplus.connectivity.rc` | yes |

3. Checked the primary exec path for every service in both the V6 mounts and
   the V7 trees (`find` over the whole V2_FINAL + V3_MERGED trees, including
   `my_*`). Result: 15 absent, `displayfeature` present only at
   `/vendor/bin/displayfeature`, `poweroffm64` present.
4. Read each service block for class / `oneshot` / `disabled` / explicit
   `start` triggers.
5. Confirmed init's treatment of absent executables on the default ROM's
   donor init (same md5 as V6/V7). This was a **transient control-property
   probe only**; every started probe was returned to `stopped`; no files or
   persisted settings were changed. No further live access was made after the
   no-touch instruction.

## Triage table (17 services)

| # | Service | rc (path:line) | Primary exec | Start trigger / class | V6+V7 binary | Class | Action |
|---|---|---|---|---|---|---|---|
| 1 | `wlschgd` | `odm/etc/init/vendor.oplus.hardware.charger-V3-service.rc:7` | `/odm/bin/hw/wlschgd` | `class main` + `oneshot`; explicit `start` from `on boot` and `on charger` | absent | ORPHANED (OPPO wireless-charge daemon; sweet has no wireless charging) | leave — not registered, no loop |
| 2 | `ufcsd` | `odm/etc/init/vendor.oplus.hardware.charger-V3-service.rc:61` | `/odm/bin/hw/ufcsd` | `class main` + `oneshot`; explicit `start` from `on property:sys.boot_completed=1` and `on charger` | absent | ORPHANED (OPPO UFCS fast-charge daemon) | leave — not registered, no loop |
| 3 | `rusWifiBootCheck` | `system_ext/etc/init/init.sys.oplus.connectivity.rc:116` | `/system_ext/bin/init.sys.oplus.wifi.RusUpgrade.sh` | `class main` + `oneshot`; only `on property:vendor.oplus.wifi.rus.upgrade.ctl=vendor-bootcheck-done` | absent (property never set in tree) | HARMLESS (property-gated off; script missing) | leave |
| 4 | `wfdhdcphalservice` | `vendor/etc/init/android.hardware.drm@1.1-service.wfdhdcp.rc:6` | `/vendor/bin/wfdhdcphalservice` | `class main`, **not** oneshot, not disabled → class start | absent | ORPHANED (QTI WFD/HDCP; binary never shipped) | leave — not registered, no restart loop |
| 5 | `nqnfcinfo` | `vendor/etc/init/hw/init.qcom.rc:442` | `/odm/bin/nqnfcinfo` | `class late_start` + `oneshot` | absent | ORPHANED (NFC info; sweetin has no NFC) | leave — not registered |
| 6 | `ptt_socket_app` | `vendor/etc/init/hw/init.qcom.rc:697` | `/system/vendor/bin/ptt_socket_app` | `class main` + `oneshot` | absent | ORPHANED (QTI push-to-talk; unused) | leave — not registered |
| 7 | `qvop-daemon` | `vendor/etc/init/hw/init.qcom.rc:891` | `/vendor/bin/qvop-daemon` | `class late_start`, not oneshot | absent | ORPHANED (QTI QVOP; not shipped on sweet) | leave — not registered, no restart loop |
| 8 | `qseeproxydaemon` | `vendor/etc/init/hw/init.qcom.rc:1045` | `/system/vendor/bin/qseeproxydaemon` | `class late_start`, not oneshot | absent | ORPHANED (legacy QSEE proxy; not shipped) | leave — not registered |
| 9 | `esepmdaemon` | `vendor/etc/init/hw/init.qcom.rc:1050` | `/system/vendor/bin/esepmdaemon` | `class core`, not oneshot | absent | ORPHANED (NFC eSE power mgr; no NFC) | leave — not registered |
| 10 | `sec_nvm` | `vendor/etc/init/hw/init.target.rc:99` | `/vendor/bin/sec_nvm` | `class core`, not oneshot | absent | ORPHANED (QTI secure-NVM/QFP helper; not shipped) | leave — not registered |
| 11 | `spdaemon` | `vendor/etc/init/hw/init.target.rc:262` | `/vendor/bin/spdaemon` | `class core`, not oneshot | absent | ORPHANED (QTI legacy daemon; not shipped) | leave — not registered |
| 12 | `qfp-daemon` | `vendor/etc/init/hw/init.target.rc:477` | `/vendor/bin/qfp-daemon` | `class late_start`, not oneshot | absent | ORPHANED (QTI fingerprint QFP; sweet uses Goodix/FPC) | leave — not registered |
| 13 | `energy-awareness` | `vendor/etc/init/hw/init.target.rc:482` | `/system/vendor/bin/energy-awareness` | `class main` + `oneshot` | absent | **FEATURE/PERF** (QTI energy-awareness) | **do not touch** |
| 14 | `remosaic_daemon` | `vendor/etc/init/hw/init.target.rc:508` | `/system/vendor/bin/remosaic_daemon` | `class late_start`, not oneshot | absent | **FEATURE (camera remosaic)** | **do not touch** |
| 15 | `displayfeature` | `vendor/etc/init/hw/init.target.rc:526` | `/system/bin/displayfeature` (actual binary: `/vendor/bin/displayfeature`) | `class late_start`, not oneshot; explicit `start` on `init.svc.surfaceflinger=running` | absent at rc path; present at `/vendor/bin/displayfeature` | **FEATURE (display) / path mismatch** | **do not touch**; future feature pass may repoint exec |
| 16 | `poweroffm64` | `vendor/etc/init/minidump.rc:14` | `/vendor/bin/poweroffm64` | `class late_start` + `oneshot`; `on charger` → start | **present (11,664 B)** | HARMLESS / false positive (not missing) | leave |
| 17 | `fwcheck` | `vendor/etc/init/init.sweet.rc:61` | `/system/vendor/bin/sh /vendor/bin/fwcheck.sh` | `class main` + `oneshot` | `sh` present; `fwcheck.sh` absent | HARMLESS (runs `sh` once, exits; no loop) | leave — sweet stock service, not junk |

## Counts

| Classification | Count | Disabled |
|---|---|---|
| HARMLESS (never runs / false positive / one-shot exit) | 3 (`rusWifiBootCheck`, `poweroffm64`, `fwcheck`) | 0 |
| ORPHANED donor/CN leftover (inert; binary never shipped) | 11 (rows 1,2,4–12) | 0 |
| FEATURE/AI/PERF (protected) | 3 (`energy-awareness`, `remosaic_daemon`, `displayfeature`) | 0 |
| **Total** | **17** | **0** |

## Why nothing was disabled

1. **init refuses to start missing-exec services.** On the donor init that the
   port ships (`/system/bin/init`, md5
   `1d9f373e87fee282c87a8694b1086fff` in the live default ROM, V6 image and
   V7 tree), the service is parsed but `Service::Start()` fails the pre-fork
   executable check, so `init.svc.<name>` is never created and no process is
   forked. Exact kernel-log evidence from the probe:

   ```
   init: Control message: Could not ctl.start for 'displayfeature' from
   pid: 14574 (setprop ctl.start displayfeature): Cannot find
   '/system/bin/displayfeature': No such file or directory
   ```

   Services whose exec exists are accepted by the same probe even when
   `disabled`. Therefore the 15 absent-exec entries do not fork, crash,
   restart-loop or log-spam.
2. `fwcheck` does run, but only because its primary exec (`/vendor/bin/sh`)
   exists. It is `oneshot`, exits immediately when the missing script cannot
   be opened, and leaves `init.svc.fwcheck=stopped`. One exit, not a loop. It
   is a sweet stock service, not CN/donor junk.
3. `poweroffm64` is not missing; the V6 scan entry was wrong.
4. `displayfeature` is a display feature with a **path mismatch**, not a
   missing binary. It is protected by the "no feature config" rule; changing
   its exec to `/vendor/bin/displayfeature` should be a separate, tested
   feature change (not this triage).
5. Adding `disabled` would not stop the explicit `start` lines anyway (the
   same trap as `mi_ric.rc`), so any real cleanup would need trigger edits —
   with zero runtime benefit here.

## Not touched / not changed

- No file under `/data/DNA/DNA_V2_FINAL` or `/data/DNA/DNA_V3_MERGED` was
  modified (all rc md5s still match the V6 image).
- No AI/perf/feature config, permission XML, HAL rc, or binary was removed.
- No live-ROM partition/file was edited. The init-registration check used
  transient `ctl.start`/`ctl.stop` probes on the default ROM's donor init and
  all probed services were returned to `stopped`; no persisted settings or
  files changed.
- Out of scope (not services): the V6 scan's missing trigger execs
  `/system/bin/snapshotctl` and `/vendor/bin/init.qti.can.sh`.

## Recommendation for V7

Proceed with the pack unchanged. If a future build wants the static audit to
be clean, delete the dead rc blocks in one dedicated cleanup pass (never in
the final test build); no runtime or size benefit is expected. The only
worthwhile code change is repointing `displayfeature` to
`/vendor/bin/displayfeature`, which is a feature change and needs its own
test.
