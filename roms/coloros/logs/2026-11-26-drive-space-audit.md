# Drive space audit — 2026-11-26 (read-only)

User observation: before starting Starlight Ports work, ~60 GB was free; now all drives are nearly full. This audit inventories where space is currently used. **Nothing was deleted.**

## Current free space

| Drive | Size | Used | Free |
|---|---|---|---|
| `/` (Arch root, `/dev/sda3`) | 195G | 177G | **8.4G** |
| Windows SSD (`nvme0n1p3`, BitLocker/NTFS) | 475G | 473G | **2.6G** |
| Data Storage (`sda2`, NTFS) | 266G | 265G | **1.3G** |
| `/tmp` (tmpfs) | 12G | 327M | 12G |
| `/dev/sdb1` "TINY11 2311" (28.6G NTFS) | — | — | unmounted, untouched |

## Arch root (`/home/starlight` = 106G)

| Path | Size | Note |
|---|---|---|
| `Projects/` | 25G | Starlight Ports 17G: base zip 9.9G + V8 zip 5.4G + fixes/logs |
| `opencode-rollback-backup-2026-11-03/` | 24G | `data-opencode-v2/opencode.db` alone is **23G** (dated 2026-11-03, pre-dates current work) |
| `Downloads/` | 11G | full OTA zip 7.9G |
| `.local/` | 9.8G | tooling |
| `.git/` | 7.1G | home-level git objects |
| `.omniroute/` | 4.0G | |
| `Pictures/` | 3.7G | personal data |
| `.rustup/`, `.config/`, `.npm-global/`, `.pi/`, `.npm/`, `.cache/` | ~2–3G each | tooling caches |

Starlight Ports-specific footprint on root: ~28G (17G project + 7.9G OTA in Downloads + small reports). Earlier cleanup freed `build-v2/` 6.8G and `/tmp/opencode` 6.8G (root free went 2.3G -> 9.0G).

## Windows SSD (473G used)

| Path | Size | Note |
|---|---|---|
| `Users/panka` | 198G | `Downloads` 121G, `AppData` 47G |
| `Users/panka/Downloads/Sweet Backup` | 72G | includes 36G `Hybrid-HyperEU-OS1...` images |
| `Users/panka/Downloads/Compressed` | 33G | 20G llama GGUF model |
| `v10/` | 73G | `work` 48G (`pack` 34G, `merge` 14G), `base` 13G — V10 port workspace (mtime 2026-11-24) |
| `v2super/` | 6.9G | old V2 (2026-11-22) |
| `v10-images/` | 6.1G | |
| `Program Files` / `(x86)` | 45G / 19G | installed apps |
| `ProgramData` | 44G | Topaz models 23G |
| `Windows` | 28G | OS |
| `pagefile.sys` | 25G | Windows pagefile |
| **`.Trash-1000/files`** | **13G** | **V9 leftovers: `ColorOS17-Starlight-V9.zip` 6.6G, `v9super.img.zst` 5.9G, `v9cust.img.zst` 516M** |

## Data Storage (265G used)

Top: `Videos` 50G, `after effects` 46G, `StarlightPorts-backup` 36G (incl. `SEP.tar` 9.0G, `DNA_DNA_WORKING_COS_17_SEP` 9.0G, `ports` 9.8G), `MOONLIGHT V2` 25G, `documents` 25G (GPT-SoVITS 23G), `Models` 20G (one 20G GGUF), `gamn` 20G, `opencode-v8super` 14G (`super.img` 8.5G), `windows 10` 5.8G, `DRIVER` 4.4G, MIUI zip 3.8G.

## Interpretation

- The ~60G "missing" free space is mostly **large pre-existing user data and build workspaces** on the Windows drives (121G Downloads, 73G `v10`, 50G Videos, 46G After Effects, 25G MOONLIGHT, 20G models, etc.), not the current Starlight Ports project alone.
- Starlight Ports consumed ~28G on root (base + V8 + OTA zip), while freeing ~13G in the earlier cleanup.
- Safe, clearly-identified reclaim candidates (need user approval before deletion):
  1. Windows Trash V9 files — **13G** (already discarded; matches the V9-removal request).
  2. `opencode-rollback-backup-2026-11-03/opencode.db` — **23G** (old rollback DB, pre-dates current work).
  3. Windows `v2super/` — 6.9G (superseded V2).
  4. Data Storage `StarlightPorts-backup/` — 36G (old backups; verify before deleting).
- Do **not** touch: `Sweet Backup`, `Videos`, models, `pagefile.sys`, firmware zips, base/V8/V10 keep-items, Windows `Users` data.

## Approved deletion performed (same day)

Deleted exactly these four files after user approval:
- `Windows-SSD/.Trash-1000/files/ColorOS17-Starlight-V9.zip` (7,003,181,511 B)
- `Windows-SSD/.Trash-1000/files/v9super.img.zst` (6,292,137,948 B)
- `Windows-SSD/.Trash-1000/files/v9cust.img.zst` (540,401,851 B)
- `/home/starlight/opencode-rollback-backup-2026-11-03/data-opencode-v2/opencode.db` (24,338,350,080 B)

Result: root free **8.4G -> 32G**; Windows SSD free **2.6G -> 16G**; Windows Trash now empty. No other files touched.

## Failed OnePlus 15 / V2 port — build artifacts removed (user-approved, build-artifacts-only scope)

Deleted:
- `Windows-SSD/v2super/` — 6.9G (system/vendor/system_ext/product/odm/newsuper images)
- `Windows-SSD/v10/donor-v2/` — 5.3G
- `Windows-SSD/v10/tmp-dnaapks/DNA_V2_FINAL/` — 5.7G
- `Data Storage/StarlightPorts-backup/v2-prepack/` — 5.2G (`system.tar.zst`, `rest.tar.zst`)
- `Data Storage/StarlightPorts-backup/ports/DNA_V2_FINAL.tar.zst` — 5.0G
- Project: `backup-v2-prepack/` (empty), `roms/coloros/build/v2/`, and the two duplicate OnePlus 15 session transcript dumps (`Portcoloros17fromoneplusphone.md`, `new coloros 17 port from oneplus 15 opencode -s ses_….md`) — ~1 MB

Kept per chosen scope: all V2-named log reports in `roms/coloros/logs/`, `goal-v2.md`, and the `roms/coloros/build/v3-offline/` metadata.

Result: Windows SSD free **16G -> 34G**, Data Storage free **1.3G -> 12G**, root **31G**. ~28G reclaimed from the failed V2 port.

## Second trash sweep (fresh, read-only, nothing deleted)

### Safe build/staging candidates (~32G)
| Path | Size | Reason |
|---|---:|---|
| `Data Storage/opencode-v8super/` | ~14G | Superseded V8 `super.img` + `super.img.zst`; V8 ZIP retained separately; hash differs from active V10 `out/super.img` |
| `Windows-SSD/v10/work/pack/zip-stage/` | ~6.3G | 17 `super.N.zst` chunks already folded into final `ColorOS-17-Starlight-V10.zip`; keep `out/` and the zip |
| `Windows-SSD/v10-images/v8-raw/` | ~6.1G | Superseded V8 partition images; only a symlink points here |
| `Windows-SSD/v10/work/pack/legacy/super.img.zst` | ~5.8G | Pre-rev5 single-chunk super, superseded by final 17-chunk zip |

### Home/root candidates (~2.4G confident)
- `.omniroute/db_backups/…_pre-migration.sqlite` 1.15G — migration safety copy, system-managed, confirm before deleting.
- `opencode-rollback-backup-2026-11-03/` 506M — dated v2 rollback snapshot (remaining after the 23G DB was deleted).
- `.local/bin/opencode-1.19.5.bak` and `opencode.v1.19.5.bak-2026-11-09` 204M each — byte-identical duplicates, superseded by active 1.19.6.
- `opencode-v1` 204M and `t030/` 220M — superseded binary / VNDK extraction, uncertain if still used as porting input.
- Downloads `(1)` copies of `Zygisk Next-v1.5.2` and `LSPosed-v2.2.1` (~12M), `.omniroute.bak` 2.4M, stale `.bak`/corrupt history files.

### Small/low-risk trash
Windows `$Recycle.Bin` 28M, Data Storage `$RECYCLE.BIN` 20K, `found.000` 924K, `cos17-work/` 1.3M, stale `.Trash-1000` metadata 211B.

### Risky / do not touch yet
- `Data Storage/miui_SWEETGlobal_V14.0.9.0…zip` 3.8G — verified exact duplicate of the copy in `Sweet Backup`, but firmware-ZIP keep-policy applies; needs explicit waiver.
- `Windows-SSD/v9build.ext4` — `stat` returns Input/output error (bad sector); size unverifiable, check disk health first.

### Approved cleanup of the four safe build/staging candidates (same day)
Deleted exactly:
- `Data Storage/opencode-v8super/` (~14G)
- `Windows-SSD/v10/work/pack/zip-stage/` (~6.3G)
- `Windows-SSD/v10-images/v8-raw/` (~6.1G)
- `Windows-SSD/v10/work/pack/legacy/super.img.zst` (~5.8G)

Result: Windows SSD free **34G -> 52G**, Data Storage free **12G -> 25G**, root **32G**. ~32G reclaimed.

Keep-items verified after deletion:
- `Windows-SSD/v10/work/pack/ColorOS-17-Starlight-V10.zip` — 6.3G, present
- `roms/coloros/build/final/ColorOS-17-Starlight-V8.zip` — 5.7G, present
- `Downloads/ColorOS17-sweet-v176-20261124.zip` — 8.5G, present
- Base/firmware zips and OPPO bases untouched.

No files were deleted in the survey itself; the deletions above were explicitly approved.
