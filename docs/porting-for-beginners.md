# Porting ColorOS to sweet/sweetin — Beginner Guide (donor choice + getting started)

> For a newcomer: **can I port a new ColorOS ROM to the Redmi Note 10 Pro Max
> (sweet/sweetin)?** Yes — this repo now has everything you need. This guide tells you
> (1) which donor to use, (2) the one decision that breaks most attempts, and (3) where
> every resource lives.

---

## 0. The 30-second answer

- **Device:** Xiaomi Redmi Note 10 Pro Max — `sweet` / `sweetin`, SoC **SM7150**
  (Snapdragon 732G), arm64 (64-bit capable), kernel 4.14.
- **Donor:** pick a **ColorOS/OPPO/OnePlus 17 (Android 17) build**. Best results come
  from a donor that is **64-bit-only (zygote64)** OR **dual-ABI**, and that you can
  "glue" onto sweet's Xiaomi vendor.
- **The #1 trap:** the **ABI (32 vs 64-bit) mismatch** between donor system and sweet's
  vendor. Read `donor-abi/README.md` first.
- **The live reference:** a working `CPH2573_17.0.0.181(EX01)` build is already captured
  in `roms/coloros/coloros17-sweet-17.0.0.181-live/` — use it as "what a working port ships".

---

## 1. Which donor to use

### Best options (in order)
1. **A ColorOS/OPPO 17 build that is 64-bit-only** (like the live `CPH2573` OnePlus 12).
   - This is the proven path: the live ROM we collected is exactly this (64-bit system on
     sweet's dual-ABI vendor).
   - Requires the **32-bit-vs-64-bit glue** (see `donor-abi/`).
2. **A dual-ABI ColorOS 17 build** — even smoother, but must ship BOTH 32- and 64-bit
   system libs + `init.zygote64_32.rc`.
3. **OnePlus 12 / 15-family ColorOS 17 builds** — the live ROM is OnePlus-12-family
   (`CPH2573`); the earlier OnePlus 15 donor (`CPH2747`) also works but is 64-bit-only.

### Avoid
- **Donors far off Android 17** — the Treble glue (SELinux mapping, VNDK, VINTF) gets
  much harder.
- **MTK donors** — the recipe notes are Xiaomi/Qualcomm-oriented.

> Full evidence & ABI analysis: `roms/coloros/coloros17-sweet-17.0.0.181-live/donor-abi/README.md`

---

## 2. What you need (the "kit")

| Item | Where |
|------|-------|
| Port recipe (step-by-step) | `sweet-rom-porting/references/02-oplus-port-recipe.md` |
| Treble glue (the 7 contracts) | `sweet-rom-porting/references/03-treble-glue.md` |
| Layout / boot / kernel | `sweet-rom-porting/references/04-layout-boot-kernel.md` |
| Tooling (PC/Termux/DNA/DSU) | `sweet-rom-porting/references/05-methods-and-tooling.md` |
| Diagnosing failures | `sweet-rom-porting/references/06-triage-and-logging.md` |
| Compare to other ports | `sweet-rom-porting/references/07-forensics-and-comparison.md` |
| Size/packing/super/zip | `sweet-rom-porting/references/09-size-and-packing.md` |
| Feature "ask owner first" gate | `sweet-rom-porting/references/12-feature-inventory-and-owner-decisions.md` |
| **Full issue ledger (every failure)** | `docs/porting-guide-and-issue-ledger.md` |
| **Live-ROM reference (working build)** | `roms/coloros/coloros17-sweet-17.0.0.181-live/` |

---

## 3. The known failure list (read before you start)

Every boot/crash/fix we hit is catalogued in
`docs/porting-guide-and-issue-ledger.md`. The recurring ones:

1. **SAR vs non-SAR boot mismatch** → fastboot in ~5 s.
2. **Missing SELinux mapping / VNDK APEX** → panic / `CANNOT LINK`.
3. **EROFS unsupported** (sweet's 4.14 kernel) → use ext4 or `lz4 legacy-compress`.
4. **Zygote 32/64 mismatch** → missing `init.zygote64_32.rc`.
5. **VINTF "Internal problem"** → add sepolicy-version + drop vendor-ndk 30.
6. **Crash-loop services** (`mi_ric_run`, `vendor.atfwd`) → comment/disable start triggers.
7. **Cutout/screenhole** → set `ro.oplus.display.screenhole.positon` (misspelled key).
8. **Density** → `ro.sf.lcd_density=440`.

---

## 4. The live-ROM reference (the "answer key")

`roms/coloros/coloros17-sweet-17.0.0.181-live/` is a working `CPH2573_17.0.0.181(EX01)`
build captured from the device. It tells you exactly what a working port ships:

- **Vendor/boot chain** — `vendor-boot/` (boot.img, dtbo, vbmeta, firmware-boot, vendor config/drivers)
- **Framework** — `framework/`, `framework/more/`, `system_ext-framework/`
- **Apps** — `apps/oplus/` (57) + `apps/google/` (33)
- **Configs** — `system/`, `system_ext/`, `product/`, `my_product/`, `my_stock/`, `odm/`, `permissions/`, `vintf/`, `selinux/`
- **Kernel** — `kernel/`, `inventory/`
- **Specialized** — `integrity/`, `ota/`, `cutout-dynisland/`, `perf-optimization/`, `donor-abi/`

---

## 5. First run recipe (for a beginner)

```
1. Donor:  a 64-bit-only ColorOS 17 build (OnePlus 12/15 family).
2. Unpack payload.bin -> system/system_ext/product/my_*/odm.  (dont use donor vendor/boot/vbmeta)
3. Glue onto sweet vendor:  SELinux mapping + VNDK APEX + VINTF + remove first_api_level=34.
4. Boot layout:  separate my_* logical partitions OR merge; match fstab (see live fstab.default).
5. Kernel:  use 4.14.357 VantomKernel (or a sweet-compatible kernel).
6. Cutout/density:  screenhole.positon + 440 + display overlay.
7. Test:  DSU first, then OrangeFox.
8. Compare against the live-ROM reference for any divergence.
```

---

## 6. Final message

**Yes — a new ColorOS build can be ported.** The repo has:
- A proven recipe (`02`…`12`)
- A complete issue ledger (`docs/porting-guide-and-issue-ledger.md`)
- A working live-ROM reference (`.../coloros17-sweet-17.0.0.181-live/`)
- The donor-ABI pitfall documented (`donor-abi/README.md`)

Start with the donor type in §1, read the ledger in §3, and use the live-ROM reference as
your answer key. If a fix isn't obvious, the collection has the original working files to copy.
