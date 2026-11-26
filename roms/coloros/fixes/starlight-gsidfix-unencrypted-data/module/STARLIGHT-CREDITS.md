# Credits and provenance

## Upstream work

- **stelios333** — original `gsid-fix-magisk` project. Concept and implementation of replacing/redirecting `gsid` so DSU can use a loop fallback for unencrypted `/data`. Upstream: <https://github.com/stelios333/gsid-fix-magisk>.
- **Maga-King** — `gsid-fix-android17-hyperos`, the Android 17 / HyperOS adaptation used here (`v17.1-local`). Native `gsid` patch, tmpfs staging, and runtime bind strategy. Upstream: <https://github.com/Maga-King/gsid-fix-android17-hyperos>.
- **OPPO / ColorOS / HyperOS ROM owners** — the original `/system/bin/gsid` executable used as the patch base and the Android platform GSID interfaces.
- **AOSP** — `DynamicSystemService`, `gsid`, `gsi_tool`, `libfiemap`, and the DSU package format.

## Starlight Ports work

- **Starlight Ports** — device validation on `sweetin` (Redmi Note 10 Pro Max), DSU failure diagnosis, boot-time activation verification, Starlight module repack, artifact collection, and documentation (2026-10-29).

Starlight Ports does not claim authorship of the upstream GSID patch, the patched `gsid` executable, or the original module scripts. Those remain the work of their respective authors. The Starlight changes in this folder are packaging, credits, test logs, and the `sweetin` validation report.

## License

The upstream module is distributed under **GPL-2.0**. The original license text is preserved at `module/LICENSE`. Any redistribution of the repack must keep that license and the upstream attribution above.
