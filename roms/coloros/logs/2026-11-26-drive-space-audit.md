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
