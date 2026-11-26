#!/usr/bin/env python3
"""fs_probe.py - identify what a file really is (ext4 / erofs / sparse / super / boot / vbmeta ...).

Why: ROM tools name everything *.img. Booting fails silently when an image is EROFS but the
kernel/recovery cannot mount it, or when a 'super.img' is still sparse. Check before you flash.

Usage:
    python3 fs_probe.py FILE_OR_DIR [...]        # dirs are scanned (non-recursive by default)
    python3 fs_probe.py -r DIR                   # recurse
"""
import argparse
import os
import sys

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from portlib import sniff, human  # noqa: E402

INTEREST = (".img", ".bin", ".zst", ".zstd", ".dat", ".br", ".simg", ".apex", ".capex", ".elf", ".mbn", ".zip")


def main():
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument("paths", nargs="+")
    ap.add_argument("-r", "--recursive", action="store_true")
    ap.add_argument("--all", action="store_true", help="also probe files without a typical image extension")
    a = ap.parse_args()
    rows = []
    for p in a.paths:
        if os.path.isdir(p):
            if a.recursive:
                it = [os.path.join(dp, f) for dp, _, fs in os.walk(p) for f in fs]
            else:
                it = [os.path.join(p, f) for f in sorted(os.listdir(p))]
            for f in it:
                if os.path.isfile(f) and (a.all or f.lower().endswith(INTEREST)):
                    rows.append(f)
        elif os.path.isfile(p):
            rows.append(p)
        else:
            print("not found: %s" % p, file=sys.stderr)
    w = max([len(os.path.basename(r)) for r in rows] + [10])
    for f in rows:
        kind, detail = sniff(f)
        print("%-*s  %10s  %-16s %s" % (w, os.path.basename(f), human(os.path.getsize(f)), kind, detail))
    # advice
    kinds = {sniff(f)[0] for f in rows}
    print()
    if "erofs" in kinds:
        print("NOTE: EROFS present. Needs a kernel built with CONFIG_EROFS_FS *and* a recovery that can mount it")
        print("      (OrangeFox for sweet has a separate '-EROFSCompression' build). If the kernel lacks it, convert to ext4.")
    if "android-sparse" in kinds:
        print("NOTE: sparse image(s) present. Convert with simg2img before lpunpack/mount/sha256 comparisons.")


if __name__ == "__main__":
    main()
