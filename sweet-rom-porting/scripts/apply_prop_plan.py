#!/usr/bin/env python3
"""apply_prop_plan.py - turn a human edit plan into reproducible build.prop edits (dry-run by default).

Plan file format (one rule per line, '#' comments):
    DELETE  <regex>                 comment-out every property whose KEY matches the regex
    SET     <exact.key>  <value>    set (or append) a property
    KEEP    <regex>                 protect matching keys from DELETE rules (evaluated first)
Keys are matched with re.search, case-sensitive, anchored by you (use ^ and $). Matching is regex on purpose:
hand-written notes contain typos ('presist.', 'ture', 'desity') - the REAL file is the source of truth.

OWNER GATE: --apply needs --decisions FEATURE_DECISIONS.md with no undecided (ASK) rows (props change user-visible behaviour).

Why comment-out instead of delete: reversible, diff-able, and 'ro.*' duplicates cannot silently reappear.

Usage:
  python3 apply_prop_plan.py --plan assets/my_product_prop_plan.txt --file my_product/build.prop            # dry run
  python3 apply_prop_plan.py --plan PLAN --file F1 --file F2 --apply                                      # writes F.bak first
"""
import argparse
import os
import re
import shutil
import sys

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from portlib import require_decisions  # noqa: E402


def load_plan(path):
    rules = []
    for n, line in enumerate(open(path, encoding="utf-8", errors="replace"), 1):
        s = line.strip()
        if not s or s.startswith("#"):
            continue
        parts = s.split(None, 2)
        act = parts[0].upper()
        if act in ("DELETE", "KEEP") and len(parts) >= 2:
            rules.append((act, parts[1], None))
        elif act == "SET" and len(parts) == 3:
            rules.append((act, parts[1], parts[2]))
        else:
            print("plan line %d ignored: %s" % (n, s), file=sys.stderr)
    return rules


def main():
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument("--plan", required=True)
    ap.add_argument("--file", action="append", required=True)
    ap.add_argument("--apply", action="store_true")
    ap.add_argument("--decisions", help="FEATURE_DECISIONS.md with the owner's answers (required for --apply)")
    a = ap.parse_args()
    if a.apply:
        require_decisions(a.decisions, "apply_prop_plan --apply")
    rules = load_plan(a.plan)
    keeps = [re.compile(r[1]) for r in rules if r[0] == "KEEP"]
    dels = [(re.compile(r[1]), r[1]) for r in rules if r[0] == "DELETE"]
    sets = [(r[1], r[2]) for r in rules if r[0] == "SET"]
    total = 0
    for fpath in a.file:
        if not os.path.exists(fpath):
            print("missing file:", fpath)
            continue
        raw = open(fpath, encoding="utf-8", errors="replace").read()
        out, changes = [], []
        seen_set = set()
        for line in raw.splitlines():
            s = line.strip()
            m = re.match(r"^([A-Za-z0-9_.\-\[\]]+)\s*=(.*)$", s)
            if m and not s.startswith("#"):
                key = m.group(1)
                done = False
                for k, v in sets:
                    if key == k:
                        new = "%s=%s" % (k, v)
                        if s != new:
                            changes.append(("SET", s, new))
                            out.append(new)
                        else:
                            out.append(line)
                        seen_set.add(k)
                        done = True
                        break
                if done:
                    continue
                if not any(k.search(key) for k in keeps):
                    hit = next((pat for rx, pat in dels if rx.search(key)), None)
                    if hit:
                        changes.append(("COMMENT", s, "#" + s))
                        out.append("# [port-plan] " + s)
                        continue
            out.append(line)
        for k, v in sets:
            if k not in seen_set:
                changes.append(("ADD", "", "%s=%s" % (k, v)))
                out.append("%s=%s" % (k, v))
        print("== %s : %d change(s)" % (fpath, len(changes)))
        for kind, old, new in changes:
            print("   %-7s %s%s" % (kind, old[:70], ("  ->  " + new[:70]) if kind != "COMMENT" else ""))
        total += len(changes)
        if a.apply and changes:
            shutil.copyfile(fpath, fpath + ".bak")
            with open(fpath, "w", encoding="utf-8", newline="\n") as f:
                f.write("\n".join(out) + "\n")
            print("   written (backup %s.bak)" % fpath)
    if not a.apply and total:
        print("\n(dry run) re-run with --apply. Always keep the .bak and re-run audit_tree.py afterwards.")


if __name__ == "__main__":
    main()
