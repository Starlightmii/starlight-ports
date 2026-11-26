# FixVideos (TASK-011)

Fixes video playback in Telegram, Instagram, X and other Media3/ExoPlayer apps
on the ColorOS 17 / sweetin port.

## What the donor zip does

`My Collected data/FixVideos_X_Tg_Ig.zip` is a recovery-flashable HOS4-port
patch by MaxMaxim59 ("DRM & HotSpot Patch Fix HOS 4 Beta 1"). It ships a full
`vendor/etc/media_codecs*.xml` set plus `vendor/build.prop`, and its
`updater-script` simply mounts and overwrites `/vendor`. There are no scripts
or property writes beyond that.

Diffing the zip against our tree shows exactly 8 XML files changed, and every
change is the same: the legacy OMX qcom hardware decoder blocks are wrapped in
XML comments:

- `OMX.qcom.video.decoder.avc`
- `OMX.qcom.video.decoder.avc.secure`
- `OMX.qcom.video.decoder.mpeg2.secure`
- `OMX.qcom.video.decoder.vp9.secure`
- `OMX.qcom.video.decoder.hevc.secure`

The `media_codecs_performance_v{1,2}.xml` files only comment out the AVC block.
The other 11 media XMLs in the zip are byte-identical to our tree, and the zip's
`vendor/build.prop` is **not** applied (goal.md Q6/TASK-011 explicitly says
codec XMLs only).

## Why that fixes playback

The port keeps the sweet MIUI 14 / Android 13 vendor media stack under a
ColorOS 17 system. The vendor XMLs still advertise the old OMX qcom hardware
decoders, and the framework ranks them ahead of the software decoders. Their
OMX sessions are not compatible with the newer system media codec service in
this port, so `MediaCodec` init fails or renders corrupt/frozen frames while
audio keeps playing — exactly what Telegram/Instagram/X show.

Removing the OMX qcom declarations leaves the included
`media_codecs_google_video.xml` software path (`OMX.google.h264.decoder`, etc.)
as the working decoder. The secure variants are removed by the donor patch as
well; DRM/secure playback was already unreliable on this port and is not part
of the TASK-011 acceptance criteria.

## Applied files

All under `/data/DNA/DNA_V2_FINAL/vendor/etc/`, mode `0644 root:root`, packed
label `u:object_r:vendor_configs_file:s0` (already present in
`config/vendor_fs_config` and `config/vendor_file_contexts`; no config edits):

| file | before | after |
|---|---:|---:|
| media_codecs.xml | 22236 | 22281 |
| media_codecs_vendor.xml | 21096 | 21141 |
| media_codecs_v1.xml | 20110 | 20155 |
| media_codecs_v2.xml | 19586 | 19631 |
| media_codecs_system_default.xml | 24315 | 24360 |
| media_codecs_performance_v1.xml | 12797 | 12806 |
| media_codecs_performance_v2.xml | 12970 | 12979 |
| media_codecs_vendor_v1.xml | 24778 | 24823 |

Backups: `backup/` in this folder and
`/data/DNA/v2_work/fixvideos-backup-2026-11-02/vendor/etc/` on device.

## Verification done

- `xmllint --noout` on all 8 replacement and applied files: OK.
- 0 active OMX qcom AVC decoder declarations; 1 commented block per file.
- 0 active secure OMX decoder declarations in the five primary XMLs.
- Device SHA-256 equals the zip SHA-256 for all 8 files.
- Software fallback remains: `OMX.google.h264.decoder` and
  `<Include href="media_codecs_google_video.xml" />` still present.
- `du -sk /data/DNA/DNA_V2_FINAL` = 10370778 KiB (unchanged).

## Not done (requires boot)

Runtime check — play a video in Telegram and Instagram — waits for the first
boot of the rebuilt images. Do not reboot/flash as part of this task.

Rollback: `sh revert.sh` (device root shell).
