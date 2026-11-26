# V10 direct live session — Play Store, debloat, Global apps (2026-11-24)

No subagents were used for this task.

## Play Store
- Extracted real donor Play Store from `DNA_V2_FINAL.tar.zst`.
- Installed successfully: `adb install -r .../PlayStore.apk`.
- Live package: `com.android.vending` at `/data/app/.../base.apk`.
- Version: `53.3.21-24` (code `85332100`). System stub `22.7.54-23` remains in `/my_product`.
- Launch smoke test: `monkey -p com.android.vending 1` returned 0; process `10669` appeared.

## Debloat verification
Disabled via `pm disable-user --user 0` and still disabled:
- `com.coloros.systemclone` — clone phone
- `com.coloros.operationManual` — help & feedback
- `com.oplus.consumerIRApp` — IR remote
- `com.oplus.remotecontrol` — remote control

`net.oneplus.forums` (community) was already disabled earlier.

Restore commands:
- `pm enable --user 0 <package>`

## Requested APKs from Downloads
Previously installed and still present:
- Game Assistant `com.oplus.games` 11.0.4
- Photos `com.coloros.gallery3d` 17.24.84
- Agent Framework `com.oplus.matrix` 17.510.20
- Mind Pilot `com.oplus.aiassistant` 17.5.18

## Global ROM apps
- Android Auto stub `com.google.android.projection.gearhead` is installed and enabled.
- Global donor inventory found **379/392 useful apps already installed**.
- Only genuine missing useful app: `AppBooster` (`com.oplus.appbooster`).
- AppBooster install failed exactly with `INSTALL_PARSE_FAILED_BAD_SHARED_USER_ID`: it is a platform-signed `system_ext/priv-app` joining `android.uid.system`. It cannot be installed as a normal user app without baking into the ROM image. No KSU/system push was used.
- GMS policy sidecar is a GmsCore split, not useful standalone; skipped.
- CN-only plugins, Sogou IME, RROs, and device HAL apps were not added.

No flash, reboot, fastboot, wipe, or KSU module was used.
