# MIUI Camera Starlight Debug Logger

Injected diagnostics for the MIUI/Leica Camera 6.1 ColorOS 17 port.

## Current artifact

`MiuiCamera-6.1-compat15-vc1502307081-signed.apk` (installed on `dd89fda1`)

- versionName `6.1.000360.0`
- versionCode `1502307081`
- `classes7.dex` contains `com.starlight.camera.debug.CameraDiagnostics`
- Settings: **General → Starlight Debug → Starlight debug logs**
- Dialog is dark, refreshes every 3 seconds, and supports Self-test, Export, Clear, Copy, Share, Close.
- File log: `/storage/emulated/0/Android/data/com.android.camera/files/logs/starlight-camera.log`
- Existing MIUI `FileLogger` is forced on and also collected.
- Heartbeat written every 60 seconds.
- Credits: Starlight Ports.

## Silent install

ColorOS live-installer prompts are bypassed with:

```sh
adb push <signed.apk> /data/local/tmp/miuicamera-silent.apk
adb shell 'su -c "pm install -r -d -g --user 0 /data/local/tmp/miuicamera-silent.apk"'
adb shell rm -f /data/local/tmp/miuicamera-silent.apk
```

Do not use `adb install` on this device; it triggers the live installer.

## Testing API

```sh
adb shell am broadcast -a com.starlight.camera.DEBUG --es cmd selftest
adb shell am broadcast -a com.starlight.camera.DEBUG --es cmd export
adb shell am broadcast -a com.starlight.camera.DEBUG --es cmd clear
adb shell am broadcast -a com.starlight.camera.DEBUG --es cmd log --es msg "checkpoint"
```

Exports go to `Download/StarlightCamera/`.

## Capture fix (compat15)

`com.android.camera.b$b.l` had an inverted null guard that skipped
post-processing for every non-null result. It is now `if-nez p1`; see
`../miuicamera-capture-npe/`.

## Files

- `src/com/starlight/camera/debug/CameraDiagnostics.java`
- `classes7.dex`
- `manifest.yaml`
