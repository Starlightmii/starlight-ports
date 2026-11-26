# V5 prep — state

## State
task: v5-prep-2026-11-04 (STEP 1 only, resumed)
status: in_progress — V4 images dir emptied; freed space only ~2.5 MB because
        the same V4 payload is still referenced by /data/DNA/v2_work/pack/dsu-v4
        (hardlinked at build time) and copied under /data/gsi/dsu
last_verified: 2026-11-04 16:3x — `ls -la /data/DNA/DNA_V4_MERGED/images/` empty;
        df /data avail 17,426,428 KB -> 17,429,036 KB (+2,608 KB); logs 11 files/1.2M kept
next_step: await approval to delete the duplicate V4 payload
        (/data/DNA/v2_work/pack/dsu-v4/*.img and /data/gsi/dsu/*) — NOT done

## Log
- read the four 2026-11-04 fix logs for context (dolby, cts, camera-ring, about)
- STEP 1: rm -rf /data/DNA/DNA_V4_MERGED/images/* -> rc=0
- images dir now empty (3.5K); logs dir kept (11 files, 1.2M)
- df before 94846944 used / 17426428 avail; after 94844336 used / 17429036 avail
  => only 2,608 KB freed, not 6.0G
- root cause: V4 system.img/system_ext.img were hardlinked into
  /data/DNA/v2_work/pack/dsu-v4 (same inodes); /data/gsi/dsu holds a second copy.
  V3 images hold the shared odm/product/vendor links.
- STOPPED: no fixes applied, no cleanup, no packing, no reboot/flash
