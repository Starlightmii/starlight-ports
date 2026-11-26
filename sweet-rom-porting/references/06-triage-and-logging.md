# 06 - Triage and logging

Tags: [V] public source, [I] inference, [U] owner. Rule of the house: **a symptom is a question, not an answer.** Write the question in `PORT_STATE.md`, run the cheapest discriminating check, then change one thing.

## 1. Boot chain and where each failure lands
```
power -> PBL/XBL -> ABL (Xiaomi bootloader: unlocked/orange) -> kernel + dtb + ramdisk (boot.img header v2)
  -> first-stage init (mount dynamic partitions from fstab; AVB) -> [fail: LOG(FATAL) -> init aborts]
  -> second-stage init (SELinux policy, properties, APEX bootstrap, services) -> [fail: same abort; critical service loop: same]
  (abort on a USER-build init = kernel panic "Attempted to kill init"; on a development init = reboot to the fatal target; either can end on Xiaomi's fastboot screen)
  -> zygote/system_server + SurfaceFlinger + bootanim -> sys.boot_completed -> launcher
```
- Reboot-to-bootloader on init fatal is AOSP's default **for development builds** and is overridable with `androidboot.init_fatal_reboot_target`; user-build init panics instead [V: reboot_utils.cpp incl. its comment; I: compile guard].
- The owner's earlier ColorOS attempts: every one ended in fastboot -> compatible with first-stage mount/exec failure, policy load failure, apex bootstrap failure, or a critical service loop; **not** compatible with "bootloader rejected the image" unless the bootloader screen shows an explicit AVB/corrupt message [I].

## 2. Symptom table
| # | Symptom | Question to ask | Cheapest check | Typical fix |
|---|---|---|---|---|
| 1 | Reboot -> fastboot within ~5 s, no animation | Did first-stage init mount the right things and find `/system/bin/init`? | `bootimg_info.py boot.img --cat fstab`; `audit_tree.py` layout line; layout of the image (`debugfs -R "ls /"`) | match boot/fstab to the layout (R1); use the reference boot |
| 2 | Same, but layout matches | Policy / apex / critical service? | `audit_tree.py` FAILs; pstore `console-ramoops*` (look for "Attempted to kill init"/"InitFatalReboot"); DSU run; optional debug-cmdline experiment | add mapping `.cil`, VNDK APEX, remove donor-HAL services |
| 3 | Bootloader screen shows "corrupt"/"verification failed" | AVB | vbmeta flags (3), boot padded to 128 MiB, `avbtool info_image` | disable verity/verification; correct padding; drop stale AVB footer |
| 4 | Mi logo, black screen, device off/reboot loop | kernel panic / dtbo mismatch | pstore `console-ramoops`; compare dtbo with reference | use the reference's dtbo+kernel together |
| 5 | Boot animation forever | zygote/system_server crash | adb logcat -b all (DSU/debug build) | missing VNDK, props, Wi-Fi APEX conflict, missing priv-app |
| 6 | Boots to setup, reboots | location/Wi-Fi module | `audit_tree.py` wifi warn; `ls priv-app | grep qualcomm` | notes step 7 (only if missing) |
| 7 | UI ok, no Wi-Fi/BT/RIL | vendor HAL mismatch / firmware version | `getprop | grep init.svc` (stopped services), logcat | firmware matches vendor (MIXM 14.0.9.0) ; copy missing libs |
| 8 | `/data` fails to mount / "Format data" prompt | FBE/metadata encryption mismatch after switching ROM | recovery shows decrypt failure | owner-approved format of /data (never silently) |
| 9 | Installer ERROR 1 | zip format | log lines before ERROR | mirror reference META-INF, include metadata files |
| 10 | Recovery: "mount ... Invalid argument" | EROFS in non-EROFS recovery | `fs_probe.py` | EROFSCompression OrangeFox |
| 11 | Audio/cam/fingerprint wrong | donor features/props | `xml_feature_toggle.py`, camera sensor check, baseline | `10-polish` |

## 3. Making failures talk
1. **Debug cmdline experiment** (optional, R6): `python3 scripts/bootimg_info.py boot.img --add-cmdline "androidboot.init_fatal_reboot_target=recovery" --out boot_dbg.img`, flash for one test. It only changes behaviour if the init build installs the fatal-reboot handler (development builds) [V: source comment]; if the phone still ends in fastboot, the handler is absent - move on to pstore/DSU. `androidboot.init_fatal_panic=true` is the same story (needs the handler; then forces a kernel crash with a stack for pstore). On some Qualcomm phones a kernel crash can enter a crash-dump mode instead of rebooting [I].
2. **pstore/ramoops** from recovery or host ROM:
   ```
   ls -l /sys/fs/pstore; cat /sys/fs/pstore/console-ramoops* 2>/dev/null | tail -200
   ls -l /proc/last_kmsg; zcat /proc/config.gz | grep -E "PSTORE|RAMOOPS"
   ```
   Empty right after a failure on a phone where pstore is configured means the reset path cleared it - do not conclude "no panic".
3. **ADB in a bootloop** (debug build of your own image): in `system/system/etc/prop.default` (the file init loads for `ro.debuggable`; not `build.prop`, because `ro.*` is set-once) set `ro.debuggable=1`, `ro.adb.secure=0`, and make sure `persist.sys.usb.config` includes adb. Remove before release [I - verify the file exists in your tree; `ro.adb.secure=0` needs ro.debuggable=1 to be honoured].
4. **DSU + logcat**: enable developer options once in the DSU system, then `adb logcat -b all -d > logcat.txt`, `adb shell dmesg > dmesg.txt` [U/I]. The owner's DNA plugin `Log_Catcher_adb` runs `adb logcat` and `su -c cat /proc/kmsg` [F: script].
5. **Baselines of working ROMs**: `scripts/baseline_capture.sh <label>` on stock/HOS4/Axion/the reference port. Diff with `compare_trees.py` or plain `diff -ru`.
6. **Recovery logs**: OrangeFox `/tmp/recovery.log` (Advanced -> Copy log). It documents the *flash*, not the *boot*.
7. **Never read recovery `dmesg` as the failed boot's log** (it is recovery's own boot) - the earlier handoff's `hwservicemanager`/keymaster lines were OrangeFox's own.

## 4. Strings worth grepping (meaning, confidence)
| string (case-insensitive substring) | meaning |
|---|---|
| `Failed to mount required partitions early` | first-stage mount failed (fstab names, dm-linear, AVB, filesystem support) [I] |
| `execv("/system/bin/init")` / `/system/bin/init` not found | wrong layout / missing second-stage init [I] |
| `selinux` + `cil` / `mapping` / `precompiled` | policy assembly problem; check mapping files and `plat_sepolicy_vers.txt` [I] |
| `critical process` ... `exited` | critical service restart limit reached -> fatal abort [V] |
| `InitFatalReboot: signal` / `Trigger crash` | init's own fatal handler ran (development init) [V] |
| `Kernel panic - not syncing: Attempted to kill init` | init (PID 1) died on a user build: look at the lines just above it in `console-ramoops` [V: Linux] |
| `CANNOT LINK EXECUTABLE`, `library "..." not found` | missing VNDK/system lib for a vendor binary [V: Bionic linker] |
| `apexd`, `apex_payload`, `Failed to mount`, `bootstrap` | APEX mount (EROFS payload, missing VNDK APEX, perms) [I] |
| `avc: denied` flood | policy/labels (check `config_sync.py`, mapping) - noisy on ports; look for the first denial of a boot-critical domain |
| `servicemanager` / `hwservicemanager` death | HIDL/AIDL binder service manager missing or crashing |
| `vold`, `fscrypt`, `keymaster`/`keymint` | encryption/keystore: HAL version mismatch or old /data |

## 5. What to ask the owner (in this order, one per message)
1. "What does the screen show for the first 5 seconds, and does it end in fastboot (bunny/FASTBOOT text) or recovery?"
2. "Which exact files did you flash, in which recovery (name/version)?" (hashes if possible)
3. "Paste `python3 scripts/audit_tree.py ...` output" (copy-box command provided).
4. "After the failure, boot recovery and paste `ls -l /sys/fs/pstore` and the last 100 lines of `console-ramoops*`."
