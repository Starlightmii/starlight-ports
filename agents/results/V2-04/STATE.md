# V2-04 — New vendor glue audit

Task: `/home/starlight/Projects/Starlight Ports/goal-v2.md` §16 V2-04. Read-only on device.
V2-05 **not** started. goal-v2.md / FEATURE_DECISIONS.md untouched.

## State
task: V2-04
status: done
last_verified:
- new vendor (loop,ro): `plat_sepolicy_vers.txt` = `30.0`; `default.prop` `ro.vndk.version=30`;
  `build.prop` `first_api_level=30`, `ro.apex.updatable=true`; manifest `target-level="5"`;
  no `/vendor/apex`.
- 5 mapping files staged; sha256 == V8 system/system_ext/product images == backup DNA tree.
  `sha256sum -c /tmp/opencode/v2-04/glue/SHA256SUMS.txt` -> all 8 OK.
- APEX `af0c5575…b97b`: `unzip -t` OK, payload CRC `0x288ef4e2`, `e2fsck -fn` clean,
  242 lib64 sonames; host t030 == backup tree == v8_system_ext.img == staged.
- `audit_tree.py` (representative tree) -> exit 0, `FAIL=0 WARN=9 INFO=51 PASS=6`.
- VINTF V8 fix md5s: device `38b3923a…1b14`, vendor cm `f18c0c85…1fe7`; raw new-vendor cm
  `f580558d…` == V4 pre-edit.
- V8 ODM: donor 113 init files / 22 OPLUS services -> V8 8 init files (6 OPLUS + 2 QTI).
- new vendor `atfwd@2.0.policy` md5 `b40cf400…` == V8 trimmed (no gettid/setpriority) -> keep
  V8 `disabled` fix.
- device left `Enforcing`; `mount | grep mnt_v2_04` empty; no reboot, no live write.
next_step: none. Hand off to V2-05 (Pi) with the report; do not start it.

## Log
- 2026-11-20 re-mounted new vendor + V8 images read-only; hashed glue; unmounted; enforced.
- 2026-11-20 staged `/tmp/opencode/v2-04/glue/{mapping,apex,vintf}` + SHA256SUMS.txt.
- 2026-11-20 re-ran audit -> 0 FAIL; wrote report.
- Report: `roms/coloros/logs/2026-11-19-v2-vendor-glue.md`
  (363 lines: facts, glue hashes, audit, 7 contracts, first_api edit, VINTF plan, OPLUS/mi_ric/atfwd).
