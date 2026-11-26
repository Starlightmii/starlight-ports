# 2026-11-06 — README demo video refresh

## State
task: release-showcase demo video refresh
status: done
last_verified: ffprobe assets/screen-recording/starlight-demo.mp4 -> duration 22.000000 s, size 2,155,949 B, 720x1600 h264 30 fps + aac; sha256sum --ignore-missing -c CHECKSUMS.sha256 -> all OK; git status -sb -> release-showcase ahead 1
next_step: none — ready for the operator to push origin/release-showcase

## Log
- 00:52 ffprobe source Record_2026-11-05-23-29-09...mp4 -> 79.98 s, 720x1600, h264 7.96 Mbps + aac, 80,831,694 bytes (only source used)
- 00:53 sampled 0-80 s contact sheets -> selected 0:00-0:22 (app drawer, search, Settings, About STARLIGHT banner, version)
- 00:55 ffmpeg test CRF 26 preset slow -> 720x1600 30fps, 22 s, 2.16 MB
- 00:56 wrote assets/design/video-frame.svg (720x1600 transparent cut-out frame + play pill)
- 00:57 extracted poster frame at 0:09, composited frame + play badge -> assets/screen-recording/poster.png (720x1600, 554,581 B)
- 00:57 encoded final -> assets/screen-recording/starlight-demo.mp4 (22 s, 2,155,949 B)
- 00:58 updated assets/screen-recording/NOTE.md and assets/design/README.md
- 00:58 updated README.md Demo section: responsive <video> container + SVG overlay, removed old 20 s poster link
- 00:59 regenerated CHECKSUMS.sha256 -> 16 entries, all verify OK
- 01:00 verified all README asset refs resolve
- 01:02 commit ef920d4a06232f2292056cd86ae6c4c083a94339 on release-showcase (7 files, no internal logs/skills)
- 01:03 git status -sb -> ahead 1 of origin/release-showcase; push intentionally not run
