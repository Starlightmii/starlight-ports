# State — release-showcase public cleanup

## State
task: release-showcase-public
status: done
last_verified: `git log --oneline -1` -> dc6472f; `git ls-files | wc -l` -> 19 (README, .gitignore, CHECKSUMS, release/LINK, assets/**); `git status --short --branch` -> release-showcase ahead 1
next_step: none (user pushes release-showcase)

## Log
- 2026-11-06 read README.md (322 lines), .gitignore, CHECKSUMS, release/LINK
- 2026-11-06 git log: ef920d4 top commit; branch clean w.r.t. origin before changes
- 2026-11-06 README demo: removed video-frame.svg overlay + glow container -> plain <video controls poster preload="metadata" width="100%"> in max-width:430px div
- 2026-11-06 README download: pixeldrain primary link added, GitHub kept as mirror; removed internal `roms/coloros/build/final/...` artifact path
- 2026-11-06 release/LINK: pixeldrain added, internal artifact path removed
- 2026-11-06 .gitignore: ignored agents/, .opencode/, opencode.json, goal.md, AGENTS.md, PROJECT.md, README.developer.md, docs/, skills/, skill/, tools/, sweet-rom-porting/, Ports/, base-firmware/, roms/, local captures, archives/logs/images
- 2026-11-06 `git rm --cached -r AGENTS.md PROJECT.md README.developer.md base-firmware docs roms skills tools` -> 31 paths untracked, working copies kept
- 2026-11-06 commit dc6472f -> ahead 1
