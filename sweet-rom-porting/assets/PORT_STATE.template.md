# PORT_STATE.md  (one per project folder; the agent reads it first and updates it last)

## Identity
- Device: sweet/sweetin   model: ______   sensor variant (64MP/108MP): ______   firmware now on phone: ______
- Goal: ColorOS ___ from donor ______ ; deliverable: ______ (recovery zip / images / DSU zip)
- Owner constraints: no fastboot flashing for the deliverable; reference zips are read-only; ask before wiping /data

## Sources (record sha256 or MD5 for each)
| role | file | size | hash | notes |
|---|---|---|---|---|
| donor payload | | | | |
| reference port | | | | |
| base firmware | | | | |
| kernel/boot | | | | |

## Layout decisions
- system layout: SAR / non-SAR   (evidence: ______)
- my_* handling: merged into system / separate logical partitions   (evidence: ______)
- filesystem: ext4 / erofs   (evidence: kernel config ______ ; recovery ______)
- boot.img source: ______   fstab 'system' line: ______

## Change log (one line per change; newest first)
| date | change | file(s) | tool | result |
|---|---|---|---|---|

## Boot attempts (ONE change per attempt)
| # | image set (hashes) | method (DSU / recovery) | what happened | log location |
|---|---|---|---|---|

## Open questions
- 
