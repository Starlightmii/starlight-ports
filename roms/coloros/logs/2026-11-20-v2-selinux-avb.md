# V2-08 — SELinux / AVB preparation (no packing)

Date: 2026-11-20 · Tree: `/data/DNA/DNA_V2_MERGED` · Device left Enforcing.

## Status
Candidate rules and plans are staged. No policy image was compiled or packed;
`secilc` is not installed on this host, so compile-test is deferred to V2-09.
No boot test was performed (that requires a flashed build).

## Staged files (phone)
| Path | Source | Purpose |
|---|---|---|
| `_glue_system/sepolicy/earlyboot_rules.cil` | V8 earlyboot sepolicy.rule | allow rules for perf/audio HAL, unlabeled root, zygote mounton, fscrypt setattr |
| `_glue_system/sepolicy/README.md` | new | apply/verify instructions |
| `_glue_system/sepolicy/avb-plan.txt` | new | vbmeta flags=3 + cmdline plan |
| `_glue_system/sepolicy/torch.cil` | fixes/torch-native | flashlight sysfs/property label |
| `_glue_system/sepolicy/vendor_property_contexts.add` | fixes/torch-native | torch_prop mapping |

## Verified facts
- Baseline cmdline has **no** `androidboot.selinux=permissive` token.
- `getenforce` is Enforcing on the live device; live ROM untouched.
- `avbtool` is installed; MIUI Global firmware has `boot.img` but no vbmeta files.
- `secilc` is not installed — CIL compile-test must happen before baking policy.

## Known V8 failure set (from `2026-11-09-selinux-enforcing-status.md`)
1. `system_server` denied `find` on `IPerf` + `hal_audio_hwservice` -> audio deinit -> SIGKILL -> reboot.
2. Separate EGL_NOT_INITIALIZED crash (not SELinux).
3. Unlabeled EROFS root inode -> zygote `mounton` abort.
4. `/data/tombstones` + `/data/anr` fscrypt setattr denials -> ~30.8 s freeze.

## V2-09 must do
1. Compile-test the staged CIL; replace any rejected wildcard/attribute.
2. Generate unsigned `vbmeta.img` / `vbmeta_system.img` with flags=3 via `avbtool`.
3. Keep cmdline free of permissive tokens; do not add debug reboot targets to release.
4. Apply `_glue_vendor/vendor/*` and decide torch SystemUI / Settings repack / Kaorios jars.
5. Only then ask the owner before packing super and the final ZIP.

## Blocker
None for V2-08. Compile-test and live enforcing verification are V2-09/V2-11 items.
