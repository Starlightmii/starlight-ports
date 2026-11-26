# V10 live-modification vision and current state — 2026-11-24

Owner decision: there will be **no V11 ROM build**. The current V10 ROM is the product. From now on we modify the **live V10 ROM** on the device, verify changes there, and only later repack this live-modified ROM for release to others. This preserves the working base and avoids restarting the port from scratch.

## Current live state

V10 was installed from OrangeFox GUI using the chunked installer ZIP with SHA-256 `d685c64652c570fd8afd854b427d8ab59cada08e0db26aa7d67625a36f932c9a`. The ROM booted successfully to the launcher. Current live checks show `boot=1`, `system_server=2711`, `com.android.systemui=3260`, launcher process `6366`, and `getenforce=Permissive`. The build identity currently reads `CP2A.260605.016 Starlight build`, reflecting the V8-derived base. Kernel is the Reforge `4.14.357-reforge-gc216b1fe2466` build. KernelSU manager package `me.weishu.kernelsu` is installed and ADB root works through KernelSU (`context=u:r:ksu:s0`). Starlight Lunaris Dolby package `org.lunaris.dolby` is present.

Evidence is stored in `/run/media/starlight/Windows-SSD/v10/logs/v10-live-state-20261124.txt`, `v10-live-crash-buffer-20261124.txt`, and `v10-live-error-excerpt-20261124.txt`.

## SELinux enforcing result

A live enforcing test was attempted. The first run falsely flagged instability because of a shell pattern mistake and was reverted. The corrected 90-second run entered enforcing, kept `system_server` alive, and showed no kernel AVC denials. However, after enforcing was enabled the UI failed: the launcher/SystemUI area collapsed to a wallpaper/black screen and the owner reported the phone was unusable. Live crash logs show repeated SystemUI RenderThread aborts with `Failed to create context, error = EGL_NOT_INITIALIZED`, alongside `org.lunaris.dolby` crashes from `AudioEffect: set/get parameter error` in `DolbyEffectService.onCreate`.

SELinux was immediately reverted with `setenforce 0`. The phone recovered: permissive, boot completed, SystemUI and launcher processes stable, and focus returned to the launcher/music app after wake. Enforcing is therefore **not safe yet** on this live ROM. It remains a target for banking/UPI hygiene, but it must only be re-enabled after the EGL/SystemUI and Dolby audio-effect failures are fixed and a longer live stability test passes.

## Rules for future live work

1. Use the live V10 ROM as the source of truth. Do not build V11 or restart from V9.
2. Use KernelSU/root for live debugging only. Any fix that will be shipped in a future ROM must be baked into images or be a native OS change, not a KSU/LSPosed/Zygisk module.
3. Keep recovery-only flashing. Never use fastboot, never wipe `/data`, and always keep the known-good V10 ZIP and V8 rollback ZIP.
4. Change one thing at a time on the live ROM, verify, then record the change in this log family so the final repack is reproducible.
5. Enforcing stays off until the EGL and Dolby failures are solved. UPI/banking validation comes after a stable enforcing boot.
6. Island/camera cutout idle state is V8-correct; the media-playback expanded-island issue remains a live-capture task because no safe static RRO fix was found.

## Next live tasks

- Stabilize Dolby so `DolbyEffectService` does not crash-loop when audio effects are restored.
- Diagnose the SystemUI `EGL_NOT_INITIALIZED` crash under enforcing and collect a full crash log if it repeats.
- Re-test enforcing only after those fixes, with automatic revert and AVC capture.
- Verify native Quick Share, IMS calls/SMS/USSD, GMS/Play/Gboard, About banner, torch, AOD, camera, charging frames, AI apps, and UPI/banking apps on the live ROM.
- When stable, snapshot the live-modified system into a new image set and repack the same V10 ROM for sharing.

DeepSeek’s detailed fix chronicle is at `roms/coloros/logs/2026-11-24-v10-deepseek-master-fix-report.md` and `/run/media/starlight/Windows-SSD/v10/logs/v10-deepseek-master-fix-report.md`.
