#!/usr/bin/env python3
"""facts_matrix.py - merge several facts_bundle JSON files into one markdown comparison table.

  python3 facts_matrix.py stock.json hos4.json axion.json reference.json ours.json > matrix.md
Cells that differ across columns are marked with '*' in the first column, so the interesting rows jump out.
"""
import json
import sys


def flat(d, prefix=""):
    out = {}
    for k, v in d.items():
        key = prefix + k
        if k in ("path", "source", "label"):
            continue
        if isinstance(v, dict):
            out.update(flat(v, key + "."))
        elif isinstance(v, list):
            out[key] = "; ".join(str(x) for x in v)[:160]
        else:
            out[key] = "" if v is None else str(v)
    return out


def main():
    if len(sys.argv) < 3:
        print(__doc__)
        sys.exit(1)
    docs = [json.load(open(p)) for p in sys.argv[1:]]
    cols = [d.get("label", "?") for d in docs]
    fl = [flat(d) for d in docs]
    keys = sorted(set().union(*[set(x) for x in fl]))
    print("| fact | " + " | ".join(cols) + " |")
    print("|---|" + "---|" * len(cols))
    for k in keys:
        vals = [x.get(k, "") for x in fl]
        mark = "*" if len(set(vals)) > 1 else ""
        print("| %s%s | %s |" % (mark, k, " | ".join(v.replace("|", "/") for v in vals)))


if __name__ == "__main__":
    main()
