# 2026-11-01 — Sync remaining 6 differing APEX (live -> tree)

## State
task: apex-sync-remaining
status: done
last_verified: re-hashed all 35 tree apex after sync -> `join live.txt tree_after.txt` diff_count=0,
  name-set identical; every tree apex is 0644 root:root u:object_r:system_file:s0; no *.new leftovers.
next_step: none (all 35 /system/apex files now byte-identical live==tree)

## Device / tree
- Device dd89fda1, root (u:r:su:s0), ColorOS 17 PLQ110_17.0.0.100(SP01CN01). No reboot/flash.
- Live `/system/apex/` -> tree `/data/DNA/DNA_V2_FINAL/system/system/apex/` (both on device).
- `du -sk /data/DNA/DNA_V2_FINAL` before = 10358511 KB; /data free 12G.

## Baseline (host /tmp/opencode/apex/live.txt, tree_before.txt)
| apex | live size | live sha256 | tree size | tree sha256 |
|---|---|---|---|---|
| com.android.art | 37433344 | afa9634f17619a94c9c5dd7ee22a43ddc35409019bc526ae45e1b82baaba6c74 | 37433344 | d9939723986b64c643c7ba555bb79a64a69ef544daf12bd11cb152ddb7774af9 |
| com.android.mediaprovider | 34975744 | 4076fa79bfc0eff1034f884dc41c752748a60337b2683d8f3e0d87920df33d6f | 34975744 | 9a8128ee84888d6c9d4c3fe6f786c808c24ba0cac5b413634e36f4b47b370b2d |
| com.android.permission | 15618048 | 3e1e9c6c83160912acefbfd54454efa81986a9b252820da96c81958ca6f09b5e | 15622144 | 3c597bbff02cd115c845119cce0d51001755e4a12683965e9b12d1cd10e32525 |
| com.android.tethering | 23793664 | 77936d6d671011929ffa768e60fdbb1825e156911375590f972be8d44954ad05 | 23797760 | 360ca104373fd3e121d081ad9a37df7b0418de5563ba26930b095654d54257de |
| com.android.uprobestats | 2740224 | 0e9e2b1777325494f98785d5dc6481dd808483ce8963573b12c052ec76f83f60 | 2740224 | 109ad6a4edd004d6a87ac145b4b9523240f2f73f150beff74140a712c853efd8 |
| com.android.virt | 65265664 | 1c9e0654a7babfc0776226a330e0f76840034b5d404d51ee756b96313b18b402 | 65265664 | f27f206ad4521a8fe01fa1d058673157987892eaa20312d6125111521674fcfd |

## Log
- 21:0x adb devices -> dd89fda1 device; id=root
- 21:0x full sha256 sweep live+tree (35 each) -> exactly the 6 expected diffs

## Results (after sync)
| apex | live size/sha256 | tree BEFORE | tree AFTER |
|---|---|---|---|
| art | 37433344 / afa9634f…6c74 | 37433344 / d9939723…4af9 | 37433344 / afa9634f…6c74 OK |
| mediaprovider | 34975744 / 4076fa79…3d6f | 34975744 / 9a8128ee…0b2d | 34975744 / 4076fa79…3d6f OK |
| permission | 15618048 / 3e1e9c6c…9b5e | 15622144 / 3c597bbf…2525 | 15618048 / 3e1e9c6c…9b5e OK |
| tethering | 23793664 / 77936d6d…ad05 | 23797760 / 360ca104…57de | 23793664 / 77936d6d…ad05 OK |
| uprobestats | 2740224 / 0e9e2b17…3f60 | 2740224 / 109ad6a4…efd8 | 2740224 / 0e9e2b17…3f60 OK |
| virt | 65265664 / 1c9e0654…b402 | 65265664 / f27f206a…fcfd | 65265664 / 1c9e0654…b402 OK |

- Full live-vs-tree `/system/apex` diff: **0** (35/35 identical, same names).
- Tree apex dir total 349144 KB; `du -sk /data/DNA/DNA_V2_FINAL` = **10358503** KB (was 10358511).
- All 35 tree apex: 0644 root:root, label u:object_r:system_file:s0, no temp/new files left.

## Log (cont.)
- 20:54 stale tree copies of the 6 -> /data/DNA/v2_work/apex_stale_2026-11-01/tree-before/ (175804 KB)
- 20:56 art: cp -> .new, chmod 644, chown root:root, chcon system_file (rc=0), mv -f, sync -> sha afa9634f… match
- 20:57 remaining 5 same procedure -> all sha match live
- 21:00 full re-hash of tree 35 -> diff_count=0; no name-set drift; mode/label sweep clean
- 21:01 du -sk tree -> 10358503 KB; /data free 11G. No reboot, no flash, no /data wipe.
