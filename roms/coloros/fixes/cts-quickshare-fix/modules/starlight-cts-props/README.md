# Starlight CTS Props (KSU module) — v1.4

Boot-time props for the release CTS profile, plus the deferred
`ro.adb.secure=1` that does not re-open the OPPO engineer-HAL bootloop.

- `post-fs-data.sh` applies the safe props with `resetprop` and logs to
  `/data/adb/starlight_cts_props/apply.log`.
- `service.sh` re-asserts them and starts the engineer stub.
- `boot-completed.sh` verifies the stub, then sets `ro.adb.secure=1`.

## Why `ro.adb.secure` is special

`OplusEngineerServiceUtils.isRootVersion()` is
`!SystemProperties.getBoolean("ro.adb.secure", false)`.

When it is **false** (i.e. `ro.adb.secure=1`),
`OplusEngineerFwService.onBootPhase(480)` calls

```java
ServiceManager.waitForService("vendor.oplus.hardware.engineer.IEngineer/default")
```

That OPPO engineer HAL does not exist in this sweetin port, so
`waitForService()` never returns and system_server wedges. On a normal boot
phase 480 runs long before `sys.boot_completed=1`, so setting the property
after boot is safe for *that* boot — but a later system_server restart would
hang again.

## The fix: a stub engineer service

`engstub.jar` (source: `engstub-src/`) is a tiny `app_process` program that
registers a harmless binder under exactly
`vendor.oplus.hardware.engineer.IEngineer/default` and serves transactions by
joining `com.android.internal.os.BinderInternal.joinThreadPool()`. Its
`onTransact` returns "no exception" + an empty result, so
`readEngineerData(100005)` yields no back-cover colour id and the framework
ignores it.

`start-engstub.sh` is idempotent: it checks `service list`, removes only stale
`com.starlight.engstub.EngStub` processes, derives `BOOTCLASSPATH` from
zygote/system_server, and starts the stub detached. It runs from `service.sh`
(framework still permissive, before boot_completed) and is retried from
`boot-completed.sh`.

`boot-completed.sh` only sets `ro.adb.secure=1` after the stub is listed;
otherwise it leaves the property at 0 and logs an error. That makes a restart
hang impossible even if the stub fails to start.

## Result

- `getprop ro.adb.secure` = `1` without the OPPO-logo hang.
- `OplusEngineerFwService` finds the stub and logs a caught/no-op result instead
  of blocking.
- Survives system_server restarts because the stub process is independent of
  zygote (reparented to init) and is re-registered on every boot.

Install with `ksud module install Starlight-CtsProps-v1.4.zip` (root) or the
KernelSU app, then reboot.
