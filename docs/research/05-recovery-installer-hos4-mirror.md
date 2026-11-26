# Report — Option A recovery installer mirroring HOS4

Task: `TASK-20261024T024555Z-option-a-build-recovery-installer-mirroring-hos4`
Agent: OpenCode
Date: 2026-10-24
Status: installer tree built; awaiting Pi integration with Option A images.

## Result

Installer tree created at:

`roms/coloros/merged/optA/installer/`

```text
installer/
├── META-INF/
│   ├── com/
│   │   ├── android/
│   │   │   ├── metadata
│   │   │   ├── metadata.pb
│   │   │   └── otacert
│   │   └── google/
│   │       └── android/
│   │           ├── update-binary
│   │           └── updater-script
└── images/                    # populated by the Option A package build
```

The four HOS4 bootstrapping files are byte-identical to the HOS4 reference ZIP:

| File | SHA-256 | Match |
|---|---|---|
| `META-INF/com/android/metadata` | `c0c17ced86616dfcfcc36f5a6f081118f9dc8dcc80944b86ff8b66364d907a34` | `cmp` OK |
| `META-INF/com/android/metadata.pb` | `09580356f0fd3f846e6affa2fd732b21e229e4ff6885911bee354e06d124cc8f` | `cmp` OK |
| `META-INF/com/android/otacert` | `a4384ba815b9499a5ce349b4e33c1755278873fe2eac150a068823f526e6dbde` | `cmp` OK |
| `META-INF/com/google/android/update-binary` | `9655ab24cba6669cf192667f62c7cc3310349057d47945b1453a6d41d54d8fd9` | `cmp` OK |

`update-binary` is the same 1,207,256-byte ARM64 ELF used by HOS4.

## Updater script

`META-INF/com/google/android/updater-script` is 850 B. It preserves HOS4's
command order and primitives:

1. `ui_print` device/name lines
2. `show_progress(0.200000, 10)` + `package_extract_file` → `dtbo`
3. `show_progress(0.100000, 2)` + `package_extract_file` → `boot`
4. `show_progress(0.100000, 0)` + `package_unsparse_file` → `cust`
5. `show_progress(0.600000, 0)` + `package_extract_file` → `super`
6. `set_progress(1.000000)`
7. `run_program("/sbin/sh", "-c", "rm -f /data/cache/command")`

The only differences from HOS4's 821 B script are the human-readable
`ui_print` strings. The diff is limited to lines 2, 3, 6, and 10; every
partition command is unchanged. HOS4 also removes `/data/cache/command`; that
line is retained exactly.

No fastboot command, no `-w`, no data wipe, and no device-model assert.

## Previous `ERROR: 1`: actual cause

The task message attributed the previous failure to missing HOS4 metadata files.
The OrangeFox log itself names a different cause:

```text
line 30 col 7: unknown function "sync"
1 parse errors
Updater process ended with ERROR: 1
```

HOS4's updater script contains no `sync`. The Candidate C script had `sync` at
line 30. HOS4's updater binary does not implement that function, so the whole
script failed to parse before any partition was written.

Missing `metadata`/`metadata.pb`/`otacert` may still be required for structural
parity with HOS4 (and they are now present), but they were **not** what the
parser reported. The new script contains no `sync` or any other function absent
from HOS4's working script, so the same parse error cannot recur.

If the earlier zip also omitted the metadata files, that is a separate packaging
gap fixed here, not the parse-error cause.

## Super image type

The installer currently expects **raw** `images/super.img`, matching HOS4:

```text
package_extract_file("images/super.img", "/dev/block/bootdevice/by-name/super");
```

This is correct for HOS4's 9,126,805,504-byte raw super and any raw Option A
super. `images/cust.img` remains sparse and uses `package_unsparse_file`, exactly
as HOS4 does (confirmed: HOS4 `cust.img` is Android sparse v1.0, 262,144
4096-byte output blocks).

If the Option A builder produces a **sparse** `super.img`, replace only the super
line with:

```text
package_unsparse_file("images/super.img", "/dev/block/bootdevice/by-name/super");
```

A ready copy is saved at
`agents/results/TASK-20261024T024555Z-option-a-build-recovery-installer-mirroring-hos4/updater-script.sparse`.

## Verification performed

- All four copied files pass byte-for-byte `cmp` against the HOS4 reference.
- Installer META-INF file names match HOS4's META-INF tree exactly.
- `updater-script` has the same command sequence as HOS4; diff shows only label
  text changes.
- No `sync` token in the new script.
- `images/` directory exists but is intentionally empty; the packaging step must
  add `boot.img`, `dtbo.img`, `cust.img`, and `super.img`.
- A temporary structural ZIP with placeholder images produced the same entry set
  as HOS4: `META-INF/...` plus `images/{boot,dtbo,cust,super}.img`; `unzip -t`
  passed.
- HOS4 reference ZIP was read only; nothing from it was modified or flashed.

## Remaining integration requirements

1. Populate `installer/images/` with the Option A `boot.img`, `dtbo.img`,
   `cust.img`, and `super.img`.
2. Keep the HOS4 `META-INF` files in the ZIP root exactly as laid out here.
3. If `super.img` is sparse, swap in the sparse updater-script before zipping.
4. Recovery test remains device-side; no fastboot and no data wipe.
