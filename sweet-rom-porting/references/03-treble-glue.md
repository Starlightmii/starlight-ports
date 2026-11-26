# 03 - Treble glue: what a new system needs from an old vendor

Goal: make an Android 17 ColorOS system (SDK 37) run on sweet's vendor (Android 11-era vendor interface, VNDK 30) without init giving up.
Tags: [V] public source, [F] first-hand file check, [U] owner/community, [I] inference.

## 1. The seven contracts between system and vendor
| # | Contract | Where it lives | If broken |
|---|---|---|---|
| 1 | **SELinux version map**: vendor says which platform policy it was built against; system must ship a mapping for it | `vendor/etc/selinux/plat_sepolicy_vers.txt`; `system/etc/selinux/mapping/<ver>.cil` (+ `<ver>.compat.cil`), same under `system_ext` and `product` | init cannot assemble the split policy -> fatal -> panic/fastboot [V: init selinux.cpp reads `plat_sepolicy_vers.txt`; I: fatality] |
| 2 | **VNDK**: vendor libs link against a frozen set of system libs shipped as an APEX | `system_ext/apex/com.android.vndk.v<N>.apex` where N = vendor `ro.vndk.version` | HALs die with `CANNOT LINK EXECUTABLE`; no graphics/keymaster -> stall or critical-service loop |
| 3 | **VINTF**: vendor manifest vs framework compatibility matrices | `vendor/etc/vintf/manifest.xml` (`target-level`), `system*/etc/vintf/compatibility_matrix*.xml` (`level`) | HAL registration failures; OTA/GSI checks; often only warnings at boot [V: FCM docs; I] |
| 4 | **Launch API level** | `ro.product.first_api_level`, `ro.board.first_api_level`, `ro.vendor.api_level` | donor 34 on a vendor of 30 flips launch-dependent requirements [U + I] |
| 5 | **HIDL service manager** for the vendor's HIDL HALs | `system/bin/hwservicemanager` | vendor HIDL HALs cannot register if it is absent [I] |
| 6 | **APEX set** that the vendor/system expects (wifi, runtime, etc.) | `system/apex`, `system_ext/apex` | apexd-bootstrap or Wi-Fi failures [U] |
| 7 | **Kernel features** the new userspace needs (BPF, cgroup, PSI, EROFS) | kernel config | silent HAL/service failures; see `04` |

## 2. SELinux mapping
- How it works [V: AOSP init/selinux.cpp + source.android.com SELinux build docs]: init reads the vendor's platform version from `/vendor/etc/selinux/plat_sepolicy_vers.txt` and combines platform CIL (system) + the mapping file for that version + vendor/odm CIL; a precompiled policy is used only if hashes match.
- The owner's `vndk30.zip` [F] contains: `system/system/etc/selinux/mapping/30.0.cil` and `30.0.compat.cil`, `system/system_ext/etc/selinux/mapping/30.0.cil` and `30.0.compat.cil`, `system/product/etc/selinux/mapping/30.0.cil` - i.e. paths for a *merged* tree. Map them: `system/system/...` -> `<real /system>/etc/selinux/mapping/`, `system/system_ext/...` -> `DNA/system_ext/etc/selinux/mapping/`, `system/product/...` -> `DNA/product/etc/selinux/mapping/`.
- It also contains an `8250/` folder (`manifest.xml` target-level 5 and a keymaster 4.1 rc) from an **SM8250** (Snapdragon 865) device [F]. **Do not copy that into sweet**; it is only an example of what a vendor with level-5 HALs looks like.
- Labels: mapping files are plain `system_file`; give them the same context as their siblings (`config_sync.py` inherits from the parent directory).
- Check: `audit_tree.py --vendor` prints PASS/FAIL per mapping file.

## 3. VNDK APEX
- The owner's `apex.zip` [F] holds `com.android.vndk.v30.apex` (109 MiB), `v31` (40 MiB), `v32` (40 MiB), `v33` (45 MiB); manifests name/version 1 each; **payload filesystem ext4** in all four (good for a kernel without EROFS) [F: scripts/apex_info.py].
- Choose v**N** = vendor `ro.vndk.version` (fallback: the major of `plat_sepolicy_vers.txt`). For sweet's old vendor the notes and the community use **v30** [U]. Read it from the base vendor `build.prop`; do not assume.
- Source for APEXes: the owner's `apex.zip`, or pull from a ROM that boots on the same vendor: `adb pull /system_ext/apex/com.android.vndk.v30.apex` from a running Axion/Lineage (if present) [I].
- Permissions: owner root(0) group root(0) mode 0644; label `u:object_r:system_file:s0` [U + I]. In `fs_config`: `system_ext/apex/com.android.vndk.v30.apex 0 0 0644`.
- Strict linking test: unpack the APEX payload (`debugfs -R "rdump / dir" payload.img`, extract `apex_payload.img` from the zip first) and run `needed_check.py --vendor V --apex-libs dir/lib64` to emulate the linker namespace rules.
- Do not keep every VNDK version "just in case" unless you have headroom; but delete extras only after the audit proves v30 is correct.

## 4. VINTF
- The vendor manifest has `target-level` (FCM level: 5 = Android 11, 6 = 12, 7 = 13, 8 = 14, ...) [V: FCM docs]. A framework image ships matrices for the levels it still supports; `audit_tree.py` prints both lists.
- A target-level absent from the framework's matrices is a WARN, not automatically a boot blocker: VINTF is checked at OTA/CTS/`vintf` tooling and by `hwservicemanager`/`servicemanager` declarations more than by init [I].
- To compare HAL sets between a working ROM and yours: `compare_trees.py --what vintf`.
- Never "fix" VINTF by deleting `vendor/etc/vintf` entries; fix by providing the missing system side or by matching what the reference port does.

## 5. Props that matter
| prop | where | rule |
|---|---|---|
| `ro.product.first_api_level` | donor my_manifest/build.prop (34) | remove donor definitions; vendor's value must govern [U] |
| `ro.vndk.version` | vendor/build.prop | read it; pick matching APEX |
| `ro.apex.updatable` | vendor/build.prop (tutorial: true->false) [U] | **copy the reference port's vendor value**; tutorial authors were themselves unsure; ro.* props are set-once so load order decides which file wins [I] |
| `ro.product.device/model/name/marketname` | system, system_ext, product, my_product, odm | decide the About-page identity once (see `10`) |
| `ro.sf.lcd_density` | my_product/build.prop | 440 for sweet [V] |
| `persist.sys.oplus.anim_level` | my_product | 2 (keep) |

## 6. Services and init
- A service marked `critical` that exits repeatedly makes init set a fatal reboot target and abort (`critical [window=<minutes>] [target=<reboot target>]`) [V: OmniROM/AOSP service parser commit]; on a user-build init the abort is a kernel panic, on a development init a reboot to the target. Therefore **donor services that start OPLUS-vendor HAL binaries** (`/vendor/bin/hw/vendor.oplus.*`) are lethal if marked critical: `audit_tree.py` lists them.
- Fix: delete the service block, add `disabled`, or provide the binary. Do not remove the donor's platform services (zygote, servicemanager...).
- The owner's DNA plugin set has `Log_Catcher_adb` (adb logcat + `cat /proc/kmsg`), `objdump` (vendor library dependencies), `patch_selinux` (adds `androidboot.selinux=permissive` to boot cmdline via magiskboot), `del_vbmeta`, `dtbo_patch`, `boot_patch` - see `08`.
- `androidboot.selinux=permissive` is honoured only by userdebug/eng `init` builds; a user-build ColorOS init ignores it [V: init source: permissive only with ALLOW_PERMISSIVE_SELINUX; I for ColorOS]. Do not rely on it to mask policy problems.

## 7. Keymaster / keystore line seen in the handoff
`init: Control message: Could not find 'android.hardware.keymaster@4.0::IKeymasterDevice/default' for ctl.interface_start` came from a recovery log (OrangeFox runs its own keymaster/hwservicemanager for decryption). It says nothing about the ColorOS boot. Baseline a *working* ROM (`baseline_capture.sh`) before treating any HAL line as a clue.

## 8. Decision: fake vs fix
- If the donor needs a HAL the vendor lacks (e.g. OPLUS-specific `vendor.oplus.hardware.*`, `android.hardware.security.keymint` AIDL while the vendor only has keymaster 4.x): prefer **compat shims already present in the donor** (check `system/lib64` for `libkeymint`/`km_compat`), then ask the reference port how it handled it, only then write init/rc hacks.
- Each fake must be listed in `PORT_STATE.md` with its removal condition.
