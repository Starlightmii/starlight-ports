# Move polished release README to repo root

## State
task: release-root-readme
status: blocked (local commit done; push denied by tool policy)
last_verified: `git status -sb` -> `release-showcase...origin/release-showcase [ahead 1]`; `git show --stat HEAD` -> 19 files, root README replaced, assets moved
next_step: run `git push origin release-showcase` manually (policy denies `git push*`)

## Log
- 2026-11-06 initial scan: release/ holds README.md, LINK, CHECKSUMS.sha256, assets/{design,screenshots,screen-recording}; all tracked.
- 2026-11-06 working tree is dirty with unrelated agent work; stage only README/assets/release files.
- 2026-11-06 `git mv release/assets assets` -> 14 files renamed.
- 2026-11-06 old internal README preserved as README.developer.md; polished release README copied to root README.md and path/copy adapted.
- 2026-11-06 root CHECKSUMS.sha256 regenerated; `sha256sum --ignore-missing -c CHECKSUMS.sha256` -> all OK (14 assets).
- 2026-11-06 all 11 local image/video refs + CHECKSUMS link resolve; no stale `release/` paths in README.
- 2026-11-06 commit 4e19911 on release-showcase; `git push` blocked by tool policy (deny git push*).

