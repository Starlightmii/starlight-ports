#!/usr/bin/env python3
"""lp_from_lpdump.py - turn `lpdump` output of a KNOWN-GOOD super (stock / reference port) into an lpmake command.

Why: the super metadata geometry (metadata size, slot count, group name/size, alignment) must match what
the device's bootloader/init expect. Copy it from a super that boots instead of guessing.

Usage:
  lpdump reference_super.img > ref.lpdump.txt           # (use simg2img first if the image is sparse)
  python3 lp_from_lpdump.py ref.lpdump.txt --images ./packed        # uses packed/<name>.img sizes where present
  python3 lp_from_lpdump.py ref.lpdump.txt --images ./packed --sparse --output super.img
"""
import argparse
import os
import re
import sys

SECTOR = 512


def parse(text):
    d = {"partitions": [], "groups": [], "devices": []}
    cur = None
    mode = None
    for raw in text.splitlines():
        line = raw.strip()
        m = re.match(r"Metadata max size:\s*(\d+)", line)
        if m:
            d["metadata_max"] = int(m.group(1))
        m = re.match(r"Metadata slot count:\s*(\d+)", line)
        if m:
            d["slots"] = int(m.group(1))
        m = re.match(r"Metadata version:\s*([\d.]+)", line)
        if m:
            d["version"] = m.group(1)
        m = re.match(r"Header flags:\s*(.*)", line)
        if m:
            d["header_flags"] = m.group(1)
        if line.startswith("Partition table:"):
            mode = "part"
            continue
        if line.startswith("Super partition layout"):
            mode = "layout"
            continue
        if line.startswith("Block device table:"):
            mode = "dev"
            continue
        if line.startswith("Group table:"):
            mode = "group"
            continue
        if mode == "part":
            m = re.match(r"Name:\s*(\S+)", line)
            if m:
                cur = {"name": m.group(1), "sectors": 0, "group": None, "attrs": "none"}
                d["partitions"].append(cur)
                continue
            if cur is not None:
                m = re.match(r"Group:\s*(\S+)", line)
                if m:
                    cur["group"] = m.group(1)
                m = re.match(r"Attributes:\s*(.*)", line)
                if m:
                    cur["attrs"] = m.group(1).strip() or "none"
                m = re.match(r"(\d+)\s*\.\.\s*(\d+)\s+linear", line)
                if m:
                    cur["sectors"] += int(m.group(2)) - int(m.group(1)) + 1
        elif mode == "dev":
            m = re.match(r"Partition name:\s*(\S+)", line)
            if m:
                cur = {"name": m.group(1)}
                d["devices"].append(cur)
            m = re.match(r"Size:\s*(\d+)", line)
            if m and d["devices"]:
                d["devices"][-1]["size"] = int(m.group(1))
            m = re.match(r"First sector:\s*(\d+)", line)
            if m and d["devices"]:
                d["devices"][-1]["first_sector"] = int(m.group(1))
        elif mode == "group":
            m = re.match(r"Name:\s*(\S+)", line)
            if m:
                cur = {"name": m.group(1)}
                d["groups"].append(cur)
            m = re.match(r"Maximum size:\s*(\d+)", line)
            if m and d["groups"]:
                d["groups"][-1]["max"] = int(m.group(1))
    return d


def main():
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument("lpdump")
    ap.add_argument("--images", help="folder with <partition>.img to take sizes from")
    ap.add_argument("--sparse", action="store_true")
    ap.add_argument("--output", default="super.img")
    a = ap.parse_args()
    d = parse(open(a.lpdump, errors="replace").read())
    if not d["partitions"]:
        print("could not parse any partitions - is this lpdump output?", file=sys.stderr)
        sys.exit(1)
    dev = d["devices"][0] if d["devices"] else {"name": "super", "size": 9126805504}
    print("# parsed: metadata v%s, max size %s, slots %s, header flags %s" % (
        d.get("version"), d.get("metadata_max"), d.get("slots"), d.get("header_flags")))
    print("# devices: %s" % dev)
    print("# groups : %s" % d["groups"])
    pairs = [("--metadata-size", str(d.get("metadata_max", 65536))),
             ("--metadata-slots", str(d.get("slots", 2))),
             ("--device-size", str(dev.get("size", 9126805504))),
             ("--super-name", dev.get("name", "super"))]
    for g in d["groups"]:
        if g["name"] != "default":
            pairs.append(("--group", "%s:%d" % (g["name"], g.get("max", 0))))
    total = 0
    imgs = []
    for p in d["partitions"]:
        size = p["sectors"] * SECTOR
        img = None
        if a.images:
            c = os.path.join(a.images, p["name"] + ".img")
            if os.path.exists(c):
                img = c
                size = os.path.getsize(c)
        total += size
        attrs = "readonly" if "readonly" in p["attrs"] else "none"
        pairs.append(("--partition", "%s:%s:%d:%s" % (p["name"], attrs, size, p["group"] or "default")))
        if img:
            imgs.append(("--image", "%s=%s" % (p["name"], img)))
        elif a.images:
            print("# WARNING: no %s.img in %s - partition will be created EMPTY" % (p["name"], a.images))
    pairs += imgs
    if a.sparse:
        pairs.append(("--sparse", ""))
    pairs.append(("--output", a.output))
    print("# total partition bytes: %d (group limit %s)" % (total, [g.get("max") for g in d["groups"] if g["name"] != "default"]))
    print("lpmake \\")
    print(" \\\n".join("  %s %s" % (o, v) if v else "  %s" % o for o, v in pairs))


if __name__ == "__main__":
    main()
