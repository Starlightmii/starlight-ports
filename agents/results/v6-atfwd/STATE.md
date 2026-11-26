# V6 atfwd crash-loop state

## State
task: v6-atfwd
status: done
last_verified: |
  adb dd89fda1 (uid=0) root. Root cause confirmed on live V5:
  `ATFWD-daemon: libminijail: blocked syscall: gettid` -> `Service 'vendor.atfwd' received SIGSYS`.
  Diff donor vs V2FINAL atfwd@2.0.policy: port removed `gettid: 1` + `setpriority: 1`, narrowed `prctl`.
  Edit: added `disabled` to `service vendor.atfwd` in
  /data/DNA/DNA_V2_FINAL/vendor/etc/init/hw/init.qcom.rc (line 896 block).
  Verified: diff vs backup = only the intended hunk; policy md5 unchanged
  (b40cf4008ed1ce4c71d460b01cee01e3); binary still present 37888 B.
next_step: none (V6 build picks up disabled service; no reboot/flash performed)

## Log
- 2026-11-04 host /data/DNA absent -> tree on device; adb dd89fda1 works as uid=0
- 2026-11-04 V5/V6 vendor source = /data/DNA/DNA_V2_FINAL/vendor (v5-pack.md:23)
- 2026-11-04 service = vendor.atfwd /vendor/bin/ATFWD-daemon (init.qcom.rc:896), class late_start, no `critical`
- 2026-11-04 live logcat: blocked syscall gettid -> SIGSYS, ~5s restart; only atfwd loops
- 2026-11-04 1000 dropbox files = forked init service-launch children aborting (RunService)
- 2026-11-04 donor policy HAS gettid:1,setpriority:1,prctl:1; V2FINAL policy (2026-10-31) dropped them
- 2026-11-04 decided: optional daemon (telephony works without it; HAL libs+VINTF missing in V2FINAL) -> disable
- 2026-11-04 backup /data/DNA/v2_work/v6-atfwd-backup-2026-11-04/ (rc + policy), md5 rc 11b4b747...
- 2026-11-04 edited rc: +4 comment lines + `disabled`; new md5 0608a8bf...
- 2026-11-04 log written roms/coloros/logs/2026-11-04-v6-atfwd-fix.md
