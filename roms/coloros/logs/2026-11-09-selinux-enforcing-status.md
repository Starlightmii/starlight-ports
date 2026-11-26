# SELinux Enforcing - Status & Findings (2026-11-09)

## Status
- NOT solved yet - enforcing incomplete (missing sepolicy allow rules). Device stable in Permissive.
- Policy-completeness problem, NOT a kernel issue.

## Root causes
1. Enforcing reboot (~2min): system_server denied find on vendor.qti.hardware.perf::IPerf + hal_audio_hwservice -> audio deinit -> SIGKILLs -> reboot. Fix: add sepolicy allow rules (2-4 flip cycles).
2. Separate EGL/graphics crash (not SELinux): EGL_NOT_INITIALIZED at 2-17s, even pre-flip.
3. Freeze 30.8s = KSU bootlog 30s timeout, not lockup.
4. zygote mounton abort on unlabeled / - fixed.

## Safety module
- Starlight-CtsProps v2.0: rules post-fs-data, flip at boot_completed, 3-strike self-revert. Currently disabled; phone healthy/permissive.

## Finish enforcing next time
1. Instrumented flip (dmesg -w) -> add denied rule -> repeat until 60s enforcing stable.
2. Verify getenforce=Enforcing + CTS SELinuxHostTest passes.
3. Keep 3-strike self-revert.

## Side note
- Quick Share (working) + CTS props (ro.debuggable=0 etc.) are separate/done.
