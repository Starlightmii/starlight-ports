#!/usr/bin/env python3
"""find_donor_strings.py - locate donor-device identifiers (model code, marketing name, SoC name, banner)
inside a ROM tree so you can rebrand About-phone pages, props and overlays for sweet/sweetin.

Searches: text files (props, xml, rc, json) line by line, and inside APKs (resources.arsc, manifest and
res/*.xml) for both UTF-8 and UTF-16LE encodings. It only REPORTS; edit with MT Manager / ARSC editor / sed.

Usage:
  python3 find_donor_strings.py --root /data/DNA/DNA_COS17 --term PLQ110 --term "Find X9 Ultra" --term "Snapdragon 8 Elite"
  python3 find_donor_strings.py --root ... --term PLQ110 --no-apk
"""
import argparse
import os
import sys
import zipfile

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from portlib import walk_files  # noqa: E402

TEXT_EXT = (".prop", ".xml", ".rc", ".json", ".txt", ".conf", ".cfg", ".sh", ".cil", ".ini", ".properties", "")


def main():
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument("--root", required=True)
    ap.add_argument("--term", action="append", required=True)
    ap.add_argument("--no-apk", action="store_true")
    ap.add_argument("--max", type=int, default=200)
    a = ap.parse_args()
    terms = [t for t in a.term]
    enc = {t: (t.encode("utf-8"), t.encode("utf-16-le")) for t in terms}
    hits = 0
    for p in walk_files(a.root):
        if hits >= a.max:
            print("... stopped at %d hits (--max)" % hits)
            break
        try:
            if os.path.islink(p):
                continue
            ext = os.path.splitext(p)[1].lower()
            if ext in (".apk", ".jar", ".apex"):
                if a.no_apk or ext == ".apex":
                    continue
                try:
                    z = zipfile.ZipFile(p)
                except zipfile.BadZipFile:
                    continue
                for n in z.namelist():
                    if n == "resources.arsc" or n == "AndroidManifest.xml" or (n.startswith("res/") and n.endswith(".xml")):
                        blob = z.read(n)
                        for t, (u8, u16) in enc.items():
                            if u8 in blob or u16 in blob:
                                print("APK  %s :: %s  ->  %r" % (os.path.relpath(p, a.root), n, t))
                                hits += 1
                continue
            if ext not in TEXT_EXT or os.path.getsize(p) > 4 * 1024 * 1024:
                continue
            with open(p, "rb") as f:
                blob = f.read()
            if b"\x00" in blob[:2048]:
                continue
            for t in terms:
                if t.encode() in blob:
                    for n, line in enumerate(blob.decode("utf-8", "replace").splitlines(), 1):
                        if t in line:
                            print("TEXT %s:%d  %s" % (os.path.relpath(p, a.root), n, line.strip()[:200]))
                            hits += 1
                            if hits >= a.max:
                                break
        except OSError:
            continue
    print("\n%d hit(s)." % hits)


if __name__ == "__main__":
    main()
