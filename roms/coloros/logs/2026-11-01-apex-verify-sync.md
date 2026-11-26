# 2026-11-01 — Live APEX verify + sync (wifi + location)

## State
task: apex-verify-sync
status: done
last_verified: `sha256sum /system/apex/com.android.wifi.apex /data/DNA/DNA_V2_FINAL/system/system/apex/com.android.wifi.apex`
  -> both `e6d84cb57c68cf9d297234399adf7b8bdb406192ebe28adc6fdc548138c5319a`, tree file 18469514 B, -rw-r--r-- root:root,
  label `u:object_r:system_file:s0`.
next_step: none. (Optional follow-up: decide whether to sync the 6 remaining same-key/different-content apex —
  art, mediaprovider, permission, tethering, uprobestats, virt — before packing system.img.)

## Device / tree
- Device dd89fda1, ColorOS 17 `PLQ110_17.0.0.100(SP01CN01)`, adb shell root (u:r:su:s0).
- Tree = `/data/DNA/DNA_V2_FINAL` **on the device** (not host).
- Live `/apex/apex-info-list.xml`: com.android.wifi isActive=true, isFactory=true,
  modulePath `/system/apex/com.android.wifi.apex`, versionCode 370399999. `/data/apex/active` empty
  -> no staged APEX update; the on-disk live file is authoritative.

## APEX inventory (live)
- /system/apex: 35 files, 348,584 KB total.
- /system_ext/apex: 3 (compos, hardware.biometrics.fingerprint.virtual, vndk.v30) — all hash-identical to tree.
- /product/apex: 1 (com.google.android.gmssystem.prodvic.apex) — hash-identical to tree.
- **No location APEX exists anywhere** (`find / -xdev -iname '*location*.apex'` = empty; apex-info-list has no
  location module). Location is delivered as priv-app APK `/system_ext/priv-app/com.qualcomm.location/`.

## Wi-Fi APEX
| | size | sha256 |
|---|---|---|
| live `/system/apex/com.android.wifi.apex` | 18469514 | e6d84cb57c68cf9d297234399adf7b8bdb406192ebe28adc6fdc548138c5319a |
| tree BEFORE | 10551296 | e808bce9c1ac06ab878ad4983efad3d2881a01c684ddf109573e698d80b3cedc |
| tree AFTER | 18469514 | e6d84cb57c68cf9d297234399adf7b8bdb406192ebe28adc6fdc548138c5319a |

- Payload: live `apex_payload.img` 18,288,640 B vs stale 10,354,688 B.
- **Signing key differed**: apex_pubkey sha256 live `50ec3fc2…` vs stale `fa3163d5…`
  -> the old tree copy was NOT from this ColorOS ROM; sync was necessary, not cosmetic.
- Stale copy preserved: `/data/DNA/v2_work/apex_stale_2026-11-01/com.android.wifi.apex.tree-stale`
  (10551296 B, sha256 e808bce9…).

## Location
- Location APEX: **N/A — does not exist on this ROM.** Nothing to sync.
- Closest artifact `com.qualcomm.location.apk` (790942 B) already identical live vs tree:
  sha256 `10d60e6421cb0e17753fe08ad173980068976e709b8ee4072101ccfb0e8dc943`.
- Its `oat/arm64/*.vdex` identical; `.odex` same size (17240) different hash (dexopt artifact, not a source file).

## Other live-vs-tree /system/apex differences (NOT synced — reported only)
| module | live size | tree size | pubkey |
|---|---|---|---|
| com.android.art | 37433344 | 37433344 | same |
| com.android.mediaprovider | 34975744 | 34975744 | same |
| com.android.permission | 15618048 | 15622144 | same |
| com.android.tethering | 23793664 | 23797760 | same |
| com.android.uprobestats | 2740224 | 2740224 | same |
| com.android.virt | 65265664 | 65265664 | same |
All same signing key as live -> same ROM family, different build content (not foreign). Signature will still verify;
they are a version-skew risk, not a boot-blocker. All other 28 /system/apex files hash-identical.

## Tree footprint
- `du -sk /data/DNA/DNA_V2_FINAL` = **10358511** KB (system 1497730, system_ext 1751005, product 164476).
- Free on /data: 12 G.

## Log
- 20:5x adb devices -> dd89fda1 device; root; ColorOS 17 PLQ110_17.0.0.100(SP01CN01)
- 20:5x ls /system/apex,/system_ext/apex,/product/apex -> 35/3/1 files, sizes captured
- 20:5x find / -xdev -iname '*location*.apex' -> empty
- 20:5x cat /apex/apex-info-list.xml -> wifi active from /system/apex, /data/apex/active empty
- 20:5x sha256sum all live + tree apex -> 7 mismatches in /system/apex, 0 in system_ext/product
- 20:43 cp stale tree wifi -> /data/DNA/v2_work/apex_stale_2026-11-01/ (backup, sha e808bce9…)
- 20:44 cp /system/apex/com.android.wifi.apex -> tree, chmod 0644, chown root:root, chcon system_file, mv -f, sync
- 20:45 sha256sum both -> identical e6d84cb5…; stat -> 18469514 -rw-r--r-- root:root; ls -Z -> system_file
- 20:46 compare com.qualcomm.location apk/odex/vdex live vs tree -> apk+vdex identical
- 20:47 du -sk tree -> 10358511 KB
- 20:48 apex_pubkey comparison -> wifi key sets differ (justifies sync); other 6 mismatches key-identical
- No reboot, no flash, no /data wipe.
