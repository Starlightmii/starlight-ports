# 2026-10-28 — IMS/VoLTE v1.3: Starlight banner + recovery installer

- **Agent:** opencode
- **Device:** Redmi Note 10 Pro Max (sweetin), ColorOS 17.0.0 port, KSU Next
- **Module:** `sweetin_coloros17_ims_radio_hidl` v1.3
- **Status:** built, installed to `modules_update`, banner recognized by KSU
  Next and confirmed showing by the user; live process still runs the v1.2 bind.
  The user will reboot themselves; recovery-flash test pending.

## User confirmation

The user reported that **incoming calls now work** and the **HD voice icon is
showing** in the status bar. This confirms the v1.2 registration fix on the
incoming-call path. Outgoing VoLTE call setup and SMS over IMS are still
untested.

## What changed in v1.3

The runtime bind logic is unchanged from v1.2. v1.3 is a packaging release:

- adds `banner.png` (864×576 RGB PNG) and `banner=banner.png` in `module.prop`;
  KSU Next exposes it as `"banner": "banner.png"`;
- adds `banner/make-banner.py`, a deterministic generator for the Starlight
  banner;
- adds a TWRP/OrangeFox recovery ZIP that stages the same module into
  `/data/adb/modules_update` and marks the active module for update;
- updates `build.sh` to validate banner geometry/hash, build both ZIPs, and run
  a host smoke test of the recovery installer;
- updates `install.sh` to install the exact v1.3 module ZIP (not the recovery
  ZIP).

The recovery installer does **not** overwrite `/system_ext`. The hybrid APK is
bound only after boot, inside the zygote64 namespace. A direct system write
would reintroduce the v1.0 signature/shared-UID bootloop. Recovery flashing
therefore requires KSU Next to already be installed.

## Banner

- `module/banner.png`: 864×576, RGB, 184,024 bytes, md5
  `31b14edcb8707bb43dae1b1a9c41615b`
- `module.prop`: `banner=banner.png`
- `ksud module list` reports:

```json
{
  "id": "sweetin_coloros17_ims_radio_hidl",
  "version": "v1.3",
  "versionCode": "4",
  "banner": "banner.png",
  "update": "true"
}
```

The active module directory was also given a copy of `banner.png` so the
manager can render the banner before the pending update is promoted at boot.
The user confirmed the Starlight banner is showing in KSU Next and will perform
the reboot themselves.

## Recovery ZIP

`Sweetin-ColorOS17-IMS-Radio-HIDL-recovery-v1.3.zip` contains:

```
META-INF/com/google/android/update-binary
META-INF/com/google/android/updater-script
module.prop
banner.png
post-fs-data.sh
service.sh
files/ims.apk
files/libimsmedia_jni.so
```

The installer:

1. mounts `/data` if needed and requires `/data/adb` (KSU Next);
2. extracts the module to `/tmp/sweetin_ims_module`;
3. validates the module id and required payload files;
4. stages `/data/adb/modules_update/sweetin_coloros17_ims_radio_hidl` with
   root:root ownership and 755/644 modes;
5. copies `module.prop` and `banner.png` into the active module directory and
   touches its `update` marker;
6. prints the staged version and exits without touching `/system_ext`.

Host smoke test (not a recovery boot) staged the module correctly:
`module.prop`, `banner.png`, `service.sh`, `files/ims.apk`, and the active
`update` marker were present; `service.sh` mode was 755 and `ims.apk` mode was
644. The ZIP was not flashed in TWRP/OrangeFox yet.

## Installation state

```text
PID=29917
GLOBAL=6a104aa936179b1b965594e0414ead0d
NS=1297a69a578e522ff0b915b1b7a51152
```

This is expected: v1.3 was installed with `ksud` but the running process still
has the v1.2 bind. The module update becomes active on the next boot. The
original `/system_ext` files remain untouched.

## Artifacts

- `Sweetin-ColorOS17-IMS-Radio-HIDL-v1.3.zip`
  sha256 `88fac6d91979406943c6b3e5c8edadfe20576aef3e015d87afea1c99c8656f2e`
- `Sweetin-ColorOS17-IMS-Radio-HIDL-recovery-v1.3.zip`
  sha256 `2d15eb834ff4d93a78057e86ec0c80114c4b7e6c9133bd5db7a5a4878f76705b`
- `module/banner.png`
  md5 `31b14edcb8707bb43dae1b1a9c41615b`
- `module/files/ims.apk`
  md5 `1297a69a578e522ff0b915b1b7a51152`
  sha256 `772373671019adeea98ade6ad750e743ce918808a6d1bb882d705d1c90b24ceb`
- `module/files/libimsmedia_jni.so`
  md5 `39408902ca9571802101438dda251bb7`
  sha256 `865b6e732ef4e185f0fbf7ce6dda4985d2da73a609a7348ba93602f5abdd1bf2`

## Pending tests

1. Reboot with explicit user approval; confirm v1.3 promotes automatically and
   `service.sh` binds the hybrid APK without a bootloop.
2. Confirm the Starlight banner renders in the KSU Next module list after boot.
3. Test an outgoing VoLTE call and SMS over IMS.
4. Optionally flash the recovery ZIP in TWRP/OrangeFox and confirm the same
   staging/promotion path.
