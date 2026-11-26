# 2026-11-24 — V10 installer fix (BusyBox applet dispatch)

TASK: fix OrangeFox `ERROR: 1` at `[3/8] Hash manifest` for
`/data/media/0/ColorOS-17-Starlight-V10.zip`. Detail: `/run/media/starlight/Windows-SSD/v10/logs/v10-installer-fix.md`.

## State
status: done — ZIP rebuilt and pushed, NOT flashed
last_verified: `adb shell sha256sum /data/media/0/ColorOS-17-Starlight-V10.zip` ->
f5b63d5a9fd870ac785ba6c1a51a3a1d65ef284182f1f1496e888f0290e3a705 (== host)
next_step: manual install from OrangeFox; no agent flash

## Root cause
`tools/update-binary` staged BusyBox as `/tmp/starlight-v10-busybox` and called
`"$BB" <applet>`. BusyBox resolves applets from the argv[0] basename, so every
applet exited 127 `applet not found`: `wc` gave an empty manifest count, `awk`
made `images/cust.img.zst` look companion-less (`! compressed entry has no
companion raw hash`), and `sha256sum`/`dd`/`cut` would have failed next.

## Fix
- `BB=/tmp/busybox` (correct basename) + applet symlinks in
  `/tmp/starlight-v10-applets` (awk cut dd sha256sum sync wc).
- `[2/8]` self-test: hashes a fixed one-line file and requires
  `652cac22acfea1191e50b5cdab3902c780782f7f70b23fd4a81187bae94afa96`; falls back
  to a symlink shim, otherwise aborts before any write.
- `ZSTD=/tmp/zstd`; header comment documents the rule.
- Unchanged: 8 steps, dual compressed/raw hash checks, no read/wipe/reboot.

## Artifacts
- Patched installer: `tools/update-binary` sha256 `82dae75e472e98ca25a51ca3a5643c20da8f9c8c66485372abe2c7b5bbec3819`
  (identical inside the ZIP).
- Rebuilt ZIP on host and device, 6,694,423,462 bytes, sha256
  `f5b63d5a9fd870ac785ba6c1a51a3a1d65ef284182f1f1496e888f0290e3a705`.
- `zip -T` OK; 18 entries; raw `images/cust.img` and `images/super.img` absent;
  `images/cust.img.zst` (475387947) and `images/super.img.zst` (6197015876)
  present; in-ZIP `SHA256SUMS` untouched (6b5e7b77…).
