# STATE — v5-task4-camera

## State
task: v5-task4-camera (apply camera-cutout-mask RRO fix to V5 system tree)
status: done
last_verified: apply.sh --apply rc=0; V3+V2 targets sha256 d29444ff...; idmap2 create+dump rc=0; ./verify.sh OK
next_step: none for this task (repack is a separate task; exclude *.bak-2026-11-04)

## Log
- 2026-11-04 read roms/coloros/logs/2026-11-04-camera-ring-overlay-fix.md and fixes/camera-cutout-mask/apply.sh
- 2026-11-04 /data/DNA lives on device (host has no /data/DNA); trees: V3_MERGED/system/my_product/overlay, V2_FINAL/my_product/overlay; V4_MERGED has only images+logs
- 2026-11-04 device sh = mksh, supports `set -euo pipefail`, install/cp/cmp/sha256sum present; no bash
- 2026-11-04 both targets pristine 9fe0d573
- 2026-11-04 backups -> /data/DNA/v2_work/v5-fix-backups-2026-11-04/camera/ (2 apks + SHA256SUMS + README.md), both 9fe0d573
- 2026-11-04 pushed apply.sh+patched apk to /data/local/tmp/camera-cutout-mask; dry run rc=0 (2 "would replace")
- 2026-11-04 apply.sh --apply rc=0; replaced both targets, in-tree .bak-2026-11-04 created
- 2026-11-04 sha256 both targets = d29444ff...; chcon u:object_r:vendor_overlay_file:s0 on both
- 2026-11-04 idmap2 create --ignore-overlayable rc=0; dump maps oplus_rc_cutout 0x0c0802e4 -> 0x7f010002
- 2026-11-04 repo ./verify.sh -> signature CN=Starlight Overlay, zipalign OK, arsc/manifest/corners identical, alpha bbox None, verify OK
- 2026-11-04 manifest.yaml status -> built-verified-tree-applied; wrote logs/2026-11-04-v5-task4-camera-applied.md
- 2026-11-04 no reboot, no flash, no gsi_tool, no live file edited
