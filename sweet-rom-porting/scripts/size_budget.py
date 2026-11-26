#!/usr/bin/env python3
"""size_budget.py - will it fit into sweet's super partition?

sweet/sweetin (LineageOS BoardConfig): super = 9,126,805,504 B; group qti_dynamic_partitions max = 9,122,611,200 B.
Every logical partition (vendor, odm, system, ... my_*) must fit in that group together, in whatever
filesystem you pack them with.

Usage:
  python3 size_budget.py --img vendor=vendor.img --img odm=odm.img --tree system=./system --tree product=./product
  python3 size_budget.py --size system=2147483648 --size vendor=1073741824
  options: --fs ext4|erofs (for --tree estimates, default ext4)  --erofs-ratio 0.55  --reserve-mib 64
"""
import argparse
import os
import struct
import sys

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from portlib import SUPER_DEVICE_SIZE, SUPER_GROUP_MAX, human, sniff, tree_size  # noqa: E402


def sparse_raw_size(path):
    with open(path, "rb") as f:
        h = f.read(28)
    if h[:4] != b"\x3a\xff\x26\xed":
        return None
    blk_sz, total_blks = struct.unpack_from("<II", h, 12)
    return blk_sz * total_blks


def round_up(n, m=4096):
    return (n + m - 1) // m * m


def main():
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument("--img", action="append", default=[], help="name=path (raw or sparse image)")
    ap.add_argument("--tree", action="append", default=[], help="name=dir (estimate from extracted files)")
    ap.add_argument("--size", action="append", default=[], help="name=bytes")
    ap.add_argument("--fs", default="ext4", choices=["ext4", "erofs"])
    ap.add_argument("--erofs-ratio", type=float, default=0.55, help="compressed/raw ratio for lz4hc estimates (rough!)")
    ap.add_argument("--reserve-mib", type=int, default=64, help="free headroom kept per tree-estimated ext4 partition")
    ap.add_argument("--group-max", type=int, default=SUPER_GROUP_MAX)
    a = ap.parse_args()

    rows = []
    for s in a.img:
        n, p = s.split("=", 1)
        sz = sparse_raw_size(p) or os.path.getsize(p)
        kind = sniff(p)[0]
        rows.append((n, sz, "image(%s)" % kind))
    for s in a.size:
        n, v = s.split("=", 1)
        rows.append((n, int(v), "given"))
    for s in a.tree:
        n, p = s.split("=", 1)
        raw, files, dirs, links = tree_size(p)
        if a.fs == "ext4":
            inodes = files + dirs + links
            est = int(raw * 1.035) + inodes * 256 + a.reserve_mib * 1024 * 1024
            note = "ext4 estimate (raw %s, %d inodes)" % (human(raw), inodes)
        else:
            est = int(raw * a.erofs_ratio) + 4 * 1024 * 1024
            note = "EROFS estimate @%.2f (raw %s) - cannot be resized later" % (a.erofs_ratio, human(raw))
        rows.append((n, round_up(est), note))

    total = sum(r[1] for r in rows)
    w = max([len(r[0]) for r in rows] + [8])
    print("%-*s %14s  %s" % (w, "partition", "bytes", "source"))
    for n, sz, note in sorted(rows, key=lambda r: -r[1]):
        print("%-*s %14d  %s  [%s]" % (w, n, sz, human(sz), note))
    print("-" * 60)
    print("TOTAL            %14d  %s" % (total, human(total)))
    print("GROUP LIMIT      %14d  %s   (super device = %d)" % (a.group_max, human(a.group_max), SUPER_DEVICE_SIZE))
    delta = a.group_max - total
    if delta >= 0:
        print("RESULT: FITS, headroom %s (%.1f%%)" % (human(delta), 100.0 * delta / a.group_max))
    else:
        print("RESULT: OVER by %s - remove at least that much (apparent size; ext4 needs it freed from the tree)" % human(-delta))
        big = sorted(rows, key=lambda r: -r[1])[:3]
        print("Largest partitions to trim first: %s" % ", ".join("%s (%s)" % (r[0], human(r[1])) for r in big))
        sys.exit(2)


if __name__ == "__main__":
    main()
