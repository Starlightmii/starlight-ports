# V2-01 — sources, donor metadata, baseline, backup

## State
task: V2-01
status: done
last_verified: 2026-11-19 — sha256sum of 6 sources; unzip -p donor metadata (android_version=17, ota-type=AB, CPH2747_17.0.1.201(EX01)); adb root donor tree all 11 dirs present; baseline 30 files; adb pull backup 14 files; sha256sum -c SHA256SUMS.txt all 13 OK; ruby YAML parse of manifest.yaml OK (26 keys)
next_step: none (V2-02 not started)

## Log
- 23:41 stat 6 sources -> all present
- 23:42 sha256sum background -> 6 hashes in /tmp/opencode/v2-01/hashes.txt
- 23:43 unzip -p payload_properties.txt / metadata -> CPH2747_17.0.1.201(EX01), patch 2026-11-01, AB
- 23:44 adb donor tree -> system, system_ext, product, odm, vendor, my_*, config, init_boot all YES; 16G; my_manifest identity OK; odm says CPH2745_11_A.01
- 23:45 baseline_capture.sh MODE=adb -> baseline-lunaris-aosp-20261119-234532 (30 files, 0 empty)
- 23:45 backup_partitions.sh /sdcard/sweet-backup-v2 -> 13 imgs + SHA256SUMS (1.3G)
- 23:53 adb pull -> /run/media/.../StarlightPorts-backup/v2/sweet-backup-v2 (14 files, 1489503210 bytes)
- 23:55 sha256sum -c -> 13/13 OK
- 23:58 wrote roms/coloros/logs/2026-11-19-v2-sources.md
- 23:59 appended v2_sources block to roms/coloros/manifest.yaml (YAML re-parsed OK)
- finding: ColorOS-17-Starlight-V8.zip (10.8 MB) truncated, no EOCD — not a usable ZIP; left untouched
