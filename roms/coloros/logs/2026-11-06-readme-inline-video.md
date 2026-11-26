# README inline demo video — 2026-11-06

## State
task: readme-inline-video
status: done
last_verified: |
  README rendered through api.github.com/markdown with context
  "Starlightmii/starlight-ports" -> exactly 1 `<video controls muted>` player
  wrapped in GitHub's `<details>` player shell; src host
  private-user-images.githubusercontent.com; anonymous ranged GET of that signed
  src -> HTTP 206, content-type video/mp4, ftypisom magic bytes.
  Raw committed mp4 -> HTTP 200, content-length 2155949.
  Blob page -> HTTP 200.
next_step: none (commit made on release-showcase; push left to orchestrator)

## Log
- 2026-11-06 studied https://raw.githubusercontent.com/chinokikiss/GSV-TTS-Lite/main/README.md
  -> video embeds are bare `https://github.com/user-attachments/assets/<uuid>`
  URLs, one per line, no HTML/iframe. Rendered page contains
  `<video ... controls muted>` with src `private-user-images.githubusercontent.com`.
- 2026-11-06 tested api.github.com/markdown:
  - with context owner/repo, authored `<video src="raw...">` -> stripped entirely
  - bare user-attachment URL with context -> `<details>` + `<video controls muted>`
  - authored `<video>` with attachment src -> same attachment player, poster dropped
- 2026-11-06 uploaded assets/screen-recording/starlight-demo.mp4 (2155949 B,
  video/mp4) to the undocumented endpoint
  POST https://uploads.github.com/user-attachments/assets?name=...&content_type=video%2Fmp4&repository_id=1447316446
  with a bearer token and raw body -> 201
  `https://github.com/user-attachments/assets/be5c47da-f533-4819-89d8-cada219a115d`.
  The base attachment URL is 404 anonymously (secured asset); GitHub's renderer
  signs it per render, and that signed URL is anonymously fetchable (206).
- 2026-11-06 edited README.md Demo block: poster-link replaced with the bare
  attachment URL; caption keeps download + poster fallback links.
- 2026-11-06 edited assets/screen-recording/NOTE.md to document the mechanism.
- Orphan uploads from failed attempts (01f80e98, 1bf7826c, 85bf5e26) cannot be
  deleted (no delete endpoint); they are unreferenced and remain non-public.
