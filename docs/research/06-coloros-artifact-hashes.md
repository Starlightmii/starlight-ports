# Verify Current ColorOS Artifact Hashes

**Task:** `TASK-20261023T170102Z-verify-current-coloros-artifact-hashes`
**Agent:** opencode
**Date:** 2026-10-23

## Command

```bash
cd roms/coloros/build/ColorOS17.0.0-sweetin-20261023
sha256sum -c SHA256SUMS
```

## Result

All seven entries passed: `README.txt`, `flash.sh`, `boot.img`, `dtbo.img`, `super.img`, `vbmeta.img`, `vbmeta_system.img`.

## Notes

- The checksum file lives in `roms/coloros/build/ColorOS17.0.0-sweetin-20261023/`, not directly in `build/`.
- The flashable ZIP was not covered by this `SHA256SUMS`; only the unpacked artifacts were checked.
- The `build/` copies are hardlinks for most images; no files were modified.
