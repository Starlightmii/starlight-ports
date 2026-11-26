## State
task: release-showcase video embed + download CTA
status: done
last_verified: sha256sum --ignore-missing -c CHECKSUMS.sha256 -> all OK; relative README refs all exist; no <video> tags left
next_step: none (commit prepared on release-showcase, push pending by owner)

## Log
- 2026-11-06 read README.md / CHECKSUMS.sha256 / assets tree; current page uses inline <video> with repo-relative mp4
- 2026-11-06 websearch GitHub video embed -> inline <video> with repo src blocked by CSP/sanitizer; poster-link to committed mp4 is reliable
- 2026-11-06 created assets/design/download-cta.svg (1200x320) and rendered preview with rsvg-convert -> looks correct
- 2026-11-06 README.md Demo: replaced <video> with [<img poster width=360>](starlight-demo.mp4) + click-to-play caption
- 2026-11-06 README.md Download: added linked download-cta.svg card above the pixeldrain heading
- 2026-11-06 updated assets/design/README.md (new file row) and assets/screen-recording/NOTE.md (poster-link wording)
- 2026-11-06 regenerated CHECKSUMS.sha256 incl. download-cta.svg; full verify OK
