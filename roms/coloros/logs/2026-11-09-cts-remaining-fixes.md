# CTS remaining fixes — 2026-11-09

## State
task: cts-remaining-fixes (ro.adb.secure + SELinux enforcing)
status: in_progress
last_verified: 2026-11-09 12:50 — device dd89fda1 booted, permissive, uptime ~700s,
  ro.adb.secure=0; starlight_selinux_enforcing module disabled on device
  (/data/adb/modules/starlight_selinux_enforcing/disable + /data/adb/starlight_enforce/disable).
next_step: empirically test `resetprop ro.adb.secure 1` persistence on the settled
  permissive boot, then choose the persistent no-hang mechanism (stub engineer
  service vs patched oplus-services.jar).

## Findings so far
- OplusEngineerServiceUtils.isRootVersion() = !SystemProperties.getBoolean("ro.adb.secure", false)
  (confirmed in /home/starlight/tmp/bootloop/jadx-utils/.../OplusEngineerServiceUtils.java).
- OplusEngineerFwService.onBootPhase(480), when isRootVersion()==false, calls
  ServiceManager.waitForService("vendor.oplus.hardware.engineer.IEngineer/default") -> blocks.
- SELinux: previous live flip 12:34:35 killed services after system_server was denied
  `find` on vendor_hal_perf_hwservice (and hal_audio_hwservice). Current sepolicy.rule
  has the audio one but NOT system_server -> vendor_hal_perf_hwservice.
- Watch 12:26-12:28 enforcing window: system_server restarted several times
  (pid changed), SystemUI absent; many permissive=0 denials.
