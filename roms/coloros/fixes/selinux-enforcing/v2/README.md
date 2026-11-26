# V2 SELinux enforcement plan

Status: **candidate policy compiled and installed in the V9 tree 2026-11-23**,
but not boot-tested and not packed. Stock precompiled policies are backed up.

## 2026-11-23 compile result

`secilc 3.11` compiled the V9 split policy plus the candidate rules with:

```sh
secilc -m -M true -G -N -c 35 -f /dev/null -o precompiled_sepolicy \
  plat_sepolicy.cil system_ext_sepolicy.cil product_sepolicy.cil \
  vendor_sepolicy.cil plat_pub_versioned.cil \
  earlyboot_rules.cil avc_denials.cil port_runtime_rules.cil
```

Output: 1.67 MB, sha256 `ad166e517a1c498473f910c623e0406c741e4fcf887593483c4ed567104c1263`,
staged at `/mnt/v9build/v9-policy/precompiled_sepolicy` and installed in both
`vendor/etc/selinux` and `odm/etc/selinux`; stock backups are in
`/mnt/v9build/v9-originals/selinux/`.

Key findings:

- Adding `plat_pub_versioned.cil` resolves the previous `device_30_0`
  `typeattributeset` failure at `vendor_sepolicy.cil:260`.
- Binary policy version must be **35**, not 30. `checkpolicy -b -M -V` on the
  stock vendor/ODM precompiled images reports `35 (compatibility range 35-15)`.
  The `_30_0` types are vendor API 30, unrelated to the binary policy version.
- `-G` is required to expand generated attributes; `-N` skips neverallow,
  because the port adds vendor rules the strict AOSP build rejects.
- `vendor_sensors_qti` from the logs is not a declared type; the rule was
  dropped (`hal_sensors_default` already has diag access).
- ODM has only a precompiled policy (1.13 MB), no `odm_sepolicy.cil`; Android
  prefers ODM over vendor, so replacing only the vendor copy would not take
  effect. `checkpolicy -b -M -C` can decompile it, but that ODM policy lacks
  `generate_runtime_prop` and is stale relative to the V9 system_ext CILs;
  merging it needs type-level reconciliation.

## Known V8 failures (evidence)
- system_server denied `find` on `vendor.qti.hardware.perf::IPerf` and
  `hal_audio_hwservice` -> audio deinit -> SIGKILL -> reboot at ~2 min.
- separate EGL_NOT_INITIALIZED crash, not SELinux.
- unlabeled root inode (dm-2 EROFS) caused zygote `mounton` abort.
- /data/tombstones and /data/anr fscrypt setattr denials froze boot at ~30.8 s.

## Staged files
- `earlyboot_rules.cil` — 26 allowed rules, including system_server
  `vendor_hal_perf_hwservice` + `hal_audio_hwservice`.
- `avc_denials.cil` — 25 vendor/HAL/rild rules deduplicated from V8/V2 logs.
- `port_runtime_rules.cil` — 8 predicted init-domain rules for torchd, IMS
  bind staging and kaorihelper execution (not seen in logs).
- `compile-policy.sh` — reproducible compile; `--help` supported.
- Compiled candidate: `/mnt/v9build/v9-policy/precompiled_sepolicy`.

## Apply rule (V2-09)
1. Compile with `compile-policy.sh /mnt/v9build/v9 /mnt/v9build/v9-policy/precompiled_sepolicy`.
2. Both vendor and ODM precompiled policies were replaced with the candidate;
   ODM-only rules were dropped. Test permissive boot first.
3. Remove `androidboot.selinux=permissive` only after permissive validation.
4. Keep 3-strike self-revert ONLY as a runtime safety net during V2-11, never shipped.

## Verification after first flash
- `getenforce` -> Enforcing
- 60 s stable, no audio deinit, no system_server restart
- `dmesg | grep avc` and `logcat -b all | grep avc` captured
- CTS SELinuxHostTest (if available)
