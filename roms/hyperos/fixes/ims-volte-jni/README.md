<div align="center">

> **Archived under Starlight Ports for safekeeping.** This is the HyperOS 4
> JNI-only fix; the ColorOS 17 hybrid HIDL fix lives in
> `roms/coloros/fixes/ims-radio-hidl/`.

# ✨ Sweetin IMS VoLTE Fix ✨

### A KernelSU module that resurrects IMS, VoLTE & incoming calls on the HyperOS 4 sweetin port

*Restoring the moonlight to Qualcomm's dark telephony corner — one stale JNI string at a time.*

</div>

---

## 🌙 What is this?

The **HyperOS 4 (Android 15) sweetin port** for the Xiaomi Redmi Note 10 Pro / POCO M5s
(`sweet` / `sweetin`, Snapdragon 732G) ships a mismatched pair of IMS components:

- **`ims.apk`** (`/system_ext/priv-app/ims/`) — the current build, whose Java classes
  live under `com.qualcomm.ims.vt.ImsMedia`
- **`libimsmedia_jni.so`** (`/system_ext/lib64/`) — an older build that still looks up
  JNI classes by their **legacy names**: `com.qualcomm.ims.vt.ImsVtRequestJni` and
  `com.qualcomm.ims.vt.ImsVtCallBackJni`

On every boot, `org.codeaurora.ims` starts, and `System.loadLibrary("imsmedia_jni")`
runs `JNI_OnLoad`, which calls `FindClass("com/qualcomm/ims/vt/ImsVtRequestJni")`.
The class doesn't exist → `JNI_OnLoad` returns `JNI_ERR` → **`UnsatisfiedLinkError`** →
the process dies. Android relaunches it. It dies again. **~28 times a minute, forever.**

Because the IMS daemon never comes up:

- ❌ No IMS registration on LTE → **no VoLTE**
- ❌ **Incoming calls fail** (network tries VoLTE delivery to a dead client; falls back
  to CS or drops)
- ❌ Incoming SMS over IMS (SIP MESSAGE) fails
- ❌ Outgoing calls work only via 2G/3G circuit-switched fallback (so "calls work"
  while the SIM is silently broken on the carrier side)

## 🌟 The fix

No APK change, no kernel change, no carrier files. **9 surgical string edits** in the
`.rodata` section of `libimsmedia_jni.so` — every legacy JNI class name replaced with
the current one (new names are shorter, so edits are exact-length, NUL-padded, and
shift nothing in the ELF):

| Offset | Old → New |
|---|---|
| `0x1a56`, `0x1a7a` | `ImsVtRequestJni` / `ImsVtCallBackJni` → `ImsMedia` (the `JNI_OnLoad` `FindClass` crash itself) |
| `0x113b`, `0x1638`, `0x1900` | `ImsVtRequestJni$STREAM` → `ImsMedia$STREAM` |
| `0x1693` | `(Lcom/.../ImsVtCallBackJni;)V` → `(Lcom/.../ImsMedia;)V` |
| `0xeeb`, `0xf2f`, `0x1b74` | failure-log format strings (kept truthful) |

The library is otherwise **built for this exact API** — all 26 `RegisterNatives`
signatures in the patched lib were cross-checked, name + full JNI signature, against
all 29 native declarations in the shipped APK: **zero mismatches**. (The remaining 3
natives live in `libSurfaceUtil_jni.so`, which is already on current names.)

**Verified on-device:** IMS process uptime 3h+ (was dying every ~2s), IMS PDN
connected with `MMTEL` capability, VoLTE HD icon in the status bar, incoming calls and
SMS restored on Vi India (40460). Works identically for **Jio, Airtel, Vi — any
carrier** — the crash happens in `onCreate()` before any SIM or carrier code runs, so
there is nothing carrier-specific left in this failure path.

## 📦 Install (KernelSU / KernelSU Next)

1. Flash `Sweetin-IMS-VoLTE-Fix-v1.2.zip` in **KernelSU → Modules → Install from storage**
2. Reboot
3. VoLTE icon should appear within a minute of LTE attach

### The Umount-Modules trap

If you keep **"Umount modules"** enabled in KernelSU Next (Play Integrity setups),
magic-mount stays suppressed — the module is stored but never overlays. v1.2 handles
this: `post-fs-data.sh` runs **before any app process forks**, checks the live md5 of
the system lib, and **bind-mounts the patched lib** directly if magic mount didn't
apply. `service.sh` re-checks at `late_boot` as a safety net. Either way, IMS starts
against the patched library with zero crash-loop window.

## 🔁 Recovery install (no KernelSU — TWRP / OrangeFox)

If you don't use KernelSU (Next), flash the recovery zip directly from
TWRP/OrangeFox: **`Sweetin-IMS-VoLTE-Fix-recovery-v1.2.zip`**

- Writes the patched lib directly into `/system_ext` (no overlay, no module)
- Backs up the original as `libimsmedia_jni.so.orig` (first flash only)
- Verifies the md5 of the installed file before declaring success
- Abuses nothing else: plain `cp` into the existing path preserves the inode,
  so permissions / ownership / SELinux context stay stock
- If the filesystem refuses the write (verity active), it aborts cleanly and
  tells you to use the KSU zip instead — your original stays untouched

Requires TWRP or OrangeFox (uses their bundled busybox). Same patched lib
byte-for-byte as the KSU module — pick whichever install path fits your setup.

## 🗂 Repository layout

```
├── Sweetin-IMS-VoLTE-Fix-v1.2.zip             ← KernelSU / KSU Next flash
├── Sweetin-IMS-VoLTE-Fix-recovery-v1.2.zip    ← TWRP / OrangeFox direct flash
├── patch_lib.py                                ← reproducible patcher (assert-based, byte-exact)
├── manifest.yaml                               ← archived fix metadata and hashes
├── module/                                     ← extracted v1.2 module source
├── recovery/                                   ← extracted recovery installer source
├── source/                                     ← HOS4 APK/lib and patched/original libs
├── tools/                                      ← original JNI analysis scripts
├── archive/                                    ← v1.0, v1.1, and root-copy v1.2 zips
└── README.md                                   ← this document
```

## 🔧 Building from source

Grab your device's stock lib first:

```bash
adb pull /system_ext/lib64/libimsmedia_jni.so libimsmedia_jni.so
python3 patch_lib.py          # → libimsmedia_jni-patched.so (70,152 bytes)
```

The patcher self-verifies: every offset must contain the exact expected legacy bytes,
each old string must be unique in the file, the output must be byte-length-identical,
and no legacy name may remain outside harmless log/symbol strings.

## 🌒 Known limits

- **Video calls (VT):** the camera path loads `libimscamera_jni.so`, not audited here.
  If a video call ever crashes IMS, that lib can be patched the same way.
- Slot-1 camping 2G is a separate DSDS RF issue, unrelated to this module.
- Matched to the sweetin HOS4 build's `ims.apk`; a future ROM update that swaps either
  component needs a re-audit (`strings libimsmedia_jni.so | grep ImsVt` should return
  nothing).

---

<div align="center">

*Built under moonlight on a broken IMS stack, for everyone whose Note 10 Pro forgot how to receive calls.*

⭐ **Starlightmii** · September 2026

</div>
