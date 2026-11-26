# Kernel Credit Audit — @maxmaxim59

## State
task: kernel-credit-audit
status: done
last_verified: 2026-11-06 — live default branch + raw README + all releases + all refs grepped; credit absent from live content, present only in history commit 7410ed0
next_step: none

## Verdict
ABSENT from live repo (default branch tree, raw README, releases, release assets).
ONLY remaining occurrence: git history commit 7410ed0 (added it) and the diff of
aab3f79 (removed it). GitHub commit list/commit pages still render 7410ed0's
message/diff, which contains "maxmaxim59". That is permanent without history rewrite.

## Log
- default branch: `gh repo view ... --json defaultBranchRef -q .defaultBranchRef.name` -> release-showcase
- remote heads: `git ls-remote --heads origin` -> only refs/heads/release-showcase (aab3f79)
- remote tags: live-lyrics-v1.0 and v1.4-ims both -> 08fbd4e (pre-credit commit)
- `git grep -n maxmaxim59 origin/release-showcase` -> no matches (exit 1)
- `git grep -n @maxmaxim59 origin/release-showcase` -> no matches (exit 1)
- `git grep -nF '| **Kernel** |' origin/release-showcase` -> no matches (exit 1)
- `git grep -ni kernel origin/release-showcase` -> only KernelSU/Magisk references
- `git grep -a maxmaxim59` (binary treated as text) -> no matches
- `git grep -ni maxim` (all files) -> no matches
- tracked files: 7 md, 5 svg, 7 png, 1 mp4, 3 sh, 1 prop, 1 zip? (none carry credit)
- raw README curl release-showcase -> maxmaxim59 grep 0, kernel grep 0
- gh api contents root -> .gitignore, CHECKSUMS.sha256, README.md, assets/, release/
- other README-like files: assets/design/README.md, release/assets/live-lyrics-v1.0/RELEASE-NOTES.md, module/README.md, release/docs/live-lyrics-guide.md -> all clean
- tags grep: live-lyrics-v1.0 -> none; v1.4-ims -> none
- local-only refs main 0be9844 and pi-checkpoints 4bdf1a1 -> no maxmaxim59 (not pushed)
- release live-lyrics-v1.0 body -> no maxmaxim59; has Bridge + Provider-Metrolist + Metrolist credits
- release v1.4-ims body -> no maxmaxim59; only KernelSU references
- downloaded all release assets + unzipped zips + strings APKs -> no maxmaxim59
- search APIs: code=0, issues/PRs=0, commits=1 (7410ed0)
- live repo HTML page -> no maxmaxim59; commits page -> 4 hits; commit 7410ed0 page -> 9 hits
- `git log origin/release-showcase --oneline -6` -> aab3f79, 7410ed0, 08fbd4e, ...
- aab3f79 diff: removed `| **Kernel** | @maxmaxim59 — kernel build & port for sweetin |`
- 7410ed0 diff: added the same line
- `git log --all -S maxmaxim59` -> aab3f79 (removal), 7410ed0 (addition)
