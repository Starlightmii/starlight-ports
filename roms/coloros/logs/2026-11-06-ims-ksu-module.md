# 2026-11-06 — IMS/VoLTE KSU module build + install

## State
task: ims-ksu-module
status: done (installed, reboot pending)
last_verified: `ksud module list` -> `sweetin_coloros17_ims_radio_hidl` enabled v1.4; `md5sum` of staged payload matches build; `ksud module install` -> "Module installed successfully!"
next_step: reboot when approved, then verify `/data/adb/sweetin_coloros17_ims_hidl.log` and IMS registration

## Log
- 2026-11-06 read module source (module.prop, post-fs-data.sh, service.sh, build.sh, install.sh, recovery update-binary, README)
- 2026-11-06 confirmed payload md5: ims.apk `1297a69a578e522ff0b915b1b7a51152`, libimsmedia_jni.so `39408902ca9571802101438dda251bb7`
- 2026-11-06 device dd89fda1: uid=0, boot_completed=1, com.qti.phone pid=5349, zygote64 pid=899, no prior IMS module installed
- 2026-11-06 edited `build.sh`: added `Sweetin-ColorOS17-IMS-Radio-HIDL-KSU-<version>.zip` output (copy of the module zip + root-module.prop/system-overlay assertions)
- 2026-11-06 `./build.sh` -> built `Sweetin-ColorOS17-IMS-Radio-HIDL-KSU-v1.4.zip`, sha256 `1a8fa2fb571de3999241f1153f336912c78207d6dc3b6adb384d733bbbe0ded0`, 1099279 bytes
- 2026-11-06 pushed zip to `/sdcard/` and `/data/local/tmp/` (device md5 `1348f22158bd74165bbe2e93bba63c18`)
- 2026-11-06 `ksud module install /data/local/tmp/...zip` -> Module installed successfully (staged in `/data/adb/modules_update/sweetin_coloros17_ims_radio_hidl`)
- 2026-11-06 fixed staged script modes to 755 (ksud extracted 644); `sh -n` both scripts -> ok
- 2026-11-06 `ksud module list` -> module present, `enabled: true`, `version: v1.4`, `versionCode: 5`, banner present

## Module identity
| Field | Value |
|---|---|
| id | `sweetin_coloros17_ims_radio_hidl` |
| name | Sweetin ColorOS 17 IMS/VoLTE Fix |
| version | v1.4 (versionCode 5) |
| author | starlight |
| banner | `banner.png` (Starlight) |

## What it does
Hybrid HIDL-capable IMS module. It does **not** replace `/system_ext` (v1.0
bootlooped via signature/shared-UID). At boot, after `sys.boot_completed=1`,
`service.sh`:

1. selects the zygote that parented `com.qti.phone` (v1.4 multi-zygote fix),
2. stages `ims.apk` + patched `libimsmedia_jni.so` in
   `/data/local/tmp/sweetin_ims_hidl` (mode 644 so UID 10103 can read them),
3. bind-mounts both inside that zygote's mount namespace,
4. verifies md5 through the namespace, rolling back on failure,
5. restarts `com.qti.phone` so it loads the HIDL fallback (`ImsRadioHidl`).

`post-fs-data.sh` only logs; it deliberately does no pre-boot replacement.

## Zip contents (KSU/Magisk module format)
```
module.prop                 (id/name/version/author/description/banner)
post-fs-data.sh             (log only)
service.sh                  (runtime bind + restart, 755)
banner.png                  (864x576 PNG)
files/ims.apk               (hybrid APK, 2617938 B, 644)
files/libimsmedia_jni.so    (patched JNI lib, 70152 B, 644)
```
No `META-INF/` and no `system/`; KSU installs it directly.

## Artifacts
| Item | Path |
|---|---|
| PC zip | `roms/coloros/fixes/ims-radio-hidl/Sweetin-ColorOS17-IMS-Radio-HIDL-KSU-v1.4.zip` |
| PC sha256 | `1a8fa2fb571de3999241f1153f336912c78207d6dc3b6adb384d733bbbe0ded0` |
| Device copy 1 | `/sdcard/Sweetin-ColorOS17-IMS-Radio-HIDL-KSU-v1.4.zip` |
| Device copy 2 | `/data/local/tmp/Sweetin-ColorOS17-IMS-Radio-HIDL-KSU-v1.4.zip` |
| Device md5 | `1348f22158bd74165bbe2e93bba63c18` |
| Staged module | `/data/adb/modules_update/sweetin_coloros17_ims_radio_hidl/` |
| Active marker | `/data/adb/modules/sweetin_coloros17_ims_radio_hidl/{module.prop,update}` |
| Runtime log | `/data/adb/sweetin_coloros17_ims_hidl.log` (created after reboot) |

## How it was flashed
```sh
adb -s dd89fda1 push Sweetin-ColorOS17-IMS-Radio-HIDL-KSU-v1.4.zip /sdcard/
adb -s dd89fda1 push Sweetin-ColorOS17-IMS-Radio-HIDL-KSU-v1.4.zip /data/local/tmp/
adb -s dd89fda1 shell '/data/adb/ksud module install /data/local/tmp/Sweetin-ColorOS17-IMS-Radio-HIDL-KSU-v1.4.zip'
```
`ksud` = KernelSU Next 3.4.0 (uapi 4). Output ended with
`- Module installed successfully!`. No app UI needed.

## Reboot
**Reboot is required.** `ksud module install` only stages the module in
`/data/adb/modules_update` and marks
`/data/adb/modules/sweetin_coloros17_ims_radio_hidl/update`; KernelSU promotes
it and runs `post-fs-data.sh` / `service.sh` on the next boot. No reboot was
performed.

No-reboot alternative (only if approved): run the staged script now; it binds
into the live zygote namespace and restarts `com.qti.phone`:
```sh
adb -s dd89fda1 shell 'sh /data/adb/modules_update/sweetin_coloros17_ims_radio_hidl/service.sh'
adb -s dd89fda1 shell 'cat /data/adb/sweetin_coloros17_ims_hidl.log'
```

## Post-reboot verification
```sh
adb -s dd89fda1 shell 'cat /data/adb/sweetin_coloros17_ims_hidl.log'
adb -s dd89fda1 shell 'P=$(pidof com.qti.phone); Z=$(awk "/^PPid:/ {print \$2}" /proc/$P/status); nsenter -t $Z -m -- md5sum /system_ext/priv-app/ims/ims.apk'
adb -s dd89fda1 shell 'dumpsys phone' | sed -n '/ImsResolver/,/ImsService/p'
adb -s dd89fda1 shell 'logcat -d -b all' | grep -iE 'ImsRadioHidl|VOLTE ims registered|onRegistered|imsRegistered=true|AndroidRuntime' | tail -120
```
Expected: global APK md5 `6a104aa936179b1b965594e0414ead0d`, namespace APK md5
`1297a69a578e522ff0b915b1b7a51152`, `imsRadioV10..V16 available`, both subs
`VOLTE ims registered`. Runtime log should contain
`bound hybrid APK + patched lib in zygote namespace`.

## Rollback
Disable/remove the module in KernelSU Next and reboot (needs approval), or:
```sh
adb -s dd89fda1 shell '/data/adb/ksud module uninstall sweetin_coloros17_ims_radio_hidl'
```
Bind mounts are ephemeral; `/system_ext` originals are untouched.
