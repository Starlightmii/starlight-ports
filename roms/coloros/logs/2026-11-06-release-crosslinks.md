# Release cross-links (release-showcase branch)

## State
task: release-crosslinks
status: blocked (push denied by permission rule; commit is ready)
last_verified: `git show --stat 78807db` -> 2 files, 9 insertions(+), 1 deletion(-); `git ls-remote origin refs/heads/release-showcase` -> fbc5e4e (remote unchanged)
next_step: run `git push origin release-showcase` from a shell with push permission (local is 2 commits ahead of fbc5e4e: f3904ca, 78807db)

## Log
- 2026-11-06 inspected `release/README.md` (312 lines) and root `README.md` (71 lines); branch release-showcase, remote origin = https://github.com/Starlightmii/starlight-ports.git
- 2026-11-06 pre-existing uncommitted worktree changes existed across many files; staged ONLY my README hunks via a synthetic HEAD+section blob (`git update-index --cacheinfo`) so unrelated README edits were not committed
- 2026-11-06 edit release/README.md -> top "← Back to the main repository" link after hero + "Main repository" in footer
- 2026-11-06 edit README.md -> top-level "Release / Showcase" section before Repository Structure
- 2026-11-06 commit 78807db "[release] add: cross-links between main README and release showcase"
