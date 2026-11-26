# Starlight Integrity (Kaorios) — REMOVED 2026-11-14

**Status:** removed from device and from the PC fix tree.
**Reason:** the module installed cleanly and passed its own self-test, but it
did **not** improve Play Integrity on this ROM. User removed it.

## What it was
A systemless KernelSU module that patched `framework.jar` + `services.jar`
with the Kaorios Toolbox V2.0.4 framework hooks, shipped `libkaoripif.so`,
installed the KaoriosToolbox priv-app, and spoofed boot properties
(`ro.crypto.state=encrypted`, `ro.boot.verifiedbootstate=green`,
`ro.boot.flash.locked=1`, `ro.debuggable=0`, `persist.sys.kaorios=kousei`).

Because KSU Next on this device has **no metamodule**
(`ksud module metamodule` → `Unsupported`), the module mounted its own
overlay over `/system` from `post-fs-data.sh`, re-execing into init's mount
namespace with `nsenter -t 1 -m` so zygote/system_server would see it. A
boot-loop guard unmounted the overlay if the patched jars were not readable.

## Device removal (2026-11-14)
```
pm uninstall --user 0 com.kousei.kaorios        -> Success
pm uninstall com.kaorios.patcher                -> Success
touch /data/adb/modules/starlight_kaorios_integrity/disable
umount /system                                  -> EBUSY (ART holds fds)
umount -l /system                               -> rc=0
rm -rf /data/adb/modules/starlight_kaorios_integrity
rm -rf /data/adb/starlight_integrity
rm -rf /data/local/tmp/old_kaorios_module
rm -rf  profiles / graphicsstats / splash webp / data/user/0 leftovers
rm -f  package_cache: KaoriosToolbox-16--*, com.kaorios.patcher-*
rm -f  /sdcard/Download: v1.0.2 v1.0.4 v1.1.0 v1.1.1 v1.1.2 .zip,
      KaoriosPatcher-V2.0.4.0.apk, kaorios_log_*.txt, module_V2.0.4_*.zip
```

Verified after removal:
- no overlay on `/system`
- `/system/framework/framework.jar` = `c5687ac90b362607e47959f9b7fb0d893e0fe1dcb49c258fa76cbb07ccb19b37`
- `/system/framework/services.jar`  = `f669c8373f10043d674cc3cd7391627de4d6d958fe5ebb8b5dd303ab46e64270`
  (the patched builds were `c21290b2…` / `f363c719…`)
- `KaoriosToolbox` priv-app, `libkaoripif.so` (32+64) and the privapp-perms
  XML are all absent from `/system`
- no `kaorios`/`kousei`/`kaoripif` path anywhere under `/data`, `/system`,
  `/sdcard`; no `kaorios` package; module gone from `/data/adb/modules/`

**A reboot is required** to unload the patched framework classes that the
running system_server already loaded in memory. On next boot `/system` is
stock because the module directory no longer exists.

## PC removal
- deleted `roms/coloros/fixes/starlight-integrity-kaorios/` (259 MB: patched
  jars, KaoriosToolbox.apk, v1.1.2 module zip, official V2.0.4 module zip)
- deleted the original `roms/coloros/logs/2026-11-13-integrity-kaorios.md`
- backup of both: `/home/starlight/tmp/kaorios-removed-2026-11-14.tar.gz`
- `roms/coloros/manifest.yaml` entry updated to `status: removed-unhelpful`

## Retained knowledge — do not redo this the same way
Upstream **Kaorios Toolbox Patcher V2.0.4 fails on ColorOS 17 / API 37**.
From the device log the user saved (`kaorios_log_1794590254809.txt`):

```
java.lang.IllegalStateException: Không tìm file cho
    Landroid/media/MediaRouter2$PackageNameUserHandlePair;
java.lang.IllegalStateException: Không tìm file cho
    Lcom/android/server/policy/SingleKeyGestureDetector$MessageObject;
· prep · 21 file(s) ready, 6 failed
patch SKIP · … (prep failed)                      ×6
ROLLBACK · remove_invoke_custom — failed
Smali.assemble() trả false — có lỗi smali … tmpSize=0B
E/Browser: Build failed → Compile classes3 failed
```

Correction to the earlier record: the upstream tool does **not** fail because
of a `.registers` anchor — that string does not appear in the log at all
(0 hits). The real chain is *class lookup failure → 6 skipped patches →
rollback → its own smali assembler failing*. ColourOS 17 framework
disassembles with `.locals N` + `.param`, which that assembler cannot rebuild.

Our host-side `kaorios_patch.py` (register-directive agnostic, SmaliTool +
SmaliAsm, KaoriosHook injected into a new `classes7.dex`) did patch the jars
correctly — 5/5 hooks verified by re-disassembly — and the module did load and
pass its self-test on the device. **It still did not fix integrity**, so the
approach as a whole was abandoned rather than iterated further.

## If integrity is revisited
Alternatives that were downloaded but **not** installed:
`/sdcard/Download/v47-Integrity-Box-08-11-2026.zip` (Integrity Box v47 by
MeowDump — PlayIntegrityFork + ezme-nodebug, ships the "hide developer
options" feature). Note `tricky_store` is currently **disabled** on the
device; STRONG key attestation needs a working keybox/TEE module.

## Hardware note
`ro.boot.selinux` must **not** be forced to `enforcing` on this ROM — the
port lacks vendor sepolicy allow rules, so system_server restarts and the
device lands in recovery. Any integrity module that sets it must not.
