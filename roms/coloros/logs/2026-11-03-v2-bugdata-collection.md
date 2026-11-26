## State
task: 2026-11-03-v2-bugdata-collection
status: in_progress
last_verified: adb -s dd89fda1 shell id -> uid=0(root); uptime 315s; sys.boot_completed empty
next_step: collect dropbox watchdog + crashes

## Log
- 10:32 adb devices -> dd89fda1 device; root shell OK
- 10:32 /proc/uptime -> 315.38 1866.20 (5.2 min, mid-cycle)
- 10:32 getprop sys.boot_completed -> EMPTY (boot never completed)
- 10:32 init.svc.bootanim -> stopped; ro.bootmode -> unknown; ro.boot.reason -> empty
- 10:32 /data/system/dropbox -> 1003 entries
- 10:33 logcat -d -b all -> 6.8MB / 44066 lines saved (logcat_all_103301.txt)
- 10:33 Watchdog: "*** WATCHDOG KILLING SYSTEM PROCESS: Blocked in handler on display thread (android.display) for 69s" at 10:31:13; stack = GameGpuControlPanel.nativeSaveGpuControlPanelProfile -> setGpuCtrlPanelProfileFile:417 -> getPreloadPrivateDataAndSync:393 -> onBootCompleted:237 -> ActivityManagerService.finishBooting:6714
- 10:33 servicemanager: vendor.qti.qspmhal.IQspmhal/default could not be found (lazy AIDL) -> QSPM AIDL wait confirmed
- 10:33 dropbox: 7 system_server_watchdog + 8 pre_watchdog + 104 system_app_crash + 284 tombstones
- 10:33 kill timestamps: 10:12:10 10:14:36 10:15:50 10:16:45 10:17:58 10:18:53 10:21:45 10:22:40 10:24:16 10:24:58 10:27:24 10:30:18 10:31:13 10:32:41 10:33:36
- 10:33 crash distribution: org.lunaris.dolby 78, com.oplus.gesture 14, com.qti.phone 11
- 10:34 sys.boot_completed EMPTY, dev.bootcomplete EMPTY, sys.boot.reason=reboot, system_server pid changed 1891->8274->13258
- 10:34 dumpsys user -> State: BOOTING, Unlock time: <unknown>  <-- user 0 never unlocks
- 10:34 fingerprints: build/vendor/bootimage = Redmi/sweetin/sweetin:17/CP2A.260605.016/Starlight-test ; system/product = qti/qssi/qssi:17/CP2A.260605.016/1791079465795
- 10:34 logcat: E ActivityTaskManager: Build fingerprint is not consistent, warning user
- 10:34 flashlight: global starlight_torch_on=1, starlight_torch_level=500, /sys/class/leds/led:torch_0/brightness=200 (ON), led:switch_2=0
- 10:36 adb dropped -> device full reboot (loop observed live)
- 10:36 device self-rebooted; back at 10:37 (uptime 89s), system_server pid 1919
- 10:37 POST-REBOOT: torch_0=500, torch_1=300, switch_2=1 (torch ON at boot), user0 still BOOTING
- 10:37 mCurrentFocus=Window{... u0 Android System} ty=SYSTEM_ERROR -> "internal problem" dialog captured
- 10:38 screenshot 1080x2400 -> clock left, battery chip CENTRE, no notification icons, empty launcher grid
- 10:38 dumpsys statusbar boot2 -> mIcons= (empty)
- 10:39 SUMMARY.md + 19MB of files saved to /data/DNA/v2_work/bugdata-2026-11-03/

## State
task: 2026-11-03-v2-bugdata-collection
status: done
last_verified: ls -la /data/DNA/v2_work/bugdata-2026-11-03 -> 12 top-level entries + 3 subdirs, 19M; grep 'Blocked in handler' watchdog trace -> "for 69s"
next_step: none (read-only collection complete)

## Findings (one-liners)
- Watchdog: display thread blocked 69s in GameGpuControlPanel.nativeSaveGpuControlPanelProfile (QSPM AIDL missing); kills every 55-175s; device reboot after N kills
- sys.boot_completed NEVER set; user 0 State=BOOTING, Unlock time=<unknown> -> CE apps cannot start -> "only Settings opens"
- SystemUI up (pid 3901) but mIcons empty; nav mode=2 gestural; screenshot shows battery chip centred
- Dolby: 78 crashes, AudioEffect.checkStatus -> "set/get parameter error" (only DAP_offload effect present)
- Torch: starlight_torch_on=1, level=500; sysfs torch_0=500 right after boot
- Fingerprints: build/vendor/bootimage match; ro.system + ro.product = qti/qssi/qssi (MISMATCH) -> SYSTEM_ERROR dialog
