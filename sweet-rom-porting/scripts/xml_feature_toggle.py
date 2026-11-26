#!/usr/bin/env python3
"""xml_feature_toggle.py - comment out (disable) or restore <feature .../> declarations in permission XMLs.

OPLUS ROMs declare hardware/software capabilities in files such as
  my_product/etc/permissions/*.xml, my_product/etc/extension/*.xml, my_product/etc/permissions/com.oplus.android.features.xml,
  com.oppo.features_allnet_android.xml ...
A feature that the hardware cannot back (optical fingerprint, curved display, 5G, alert slider, LM vibrator,
ADFR...) makes system apps expect nodes/HALs that do not exist on sweet.

The owner's notes call this "uncomment"; what is meant is WRAP IN <!-- -->  (= comment out = disable).

OWNER GATE: --apply needs --decisions FEATURE_DECISIONS.md with no undecided (ASK) rows - turning features off is a conversion.

Plan file: one regex per line matched against the feature's name attribute (re.search). '#' = comment.
  Usage: python3 xml_feature_toggle.py --dir my_product/etc --plan assets/feature_disable_plan.txt          # dry run
         python3 xml_feature_toggle.py --dir my_product/etc --plan PLAN --apply
         python3 xml_feature_toggle.py --dir my_product/etc --plan PLAN --restore --apply   # undo
"""
import argparse
import os
import re
import shutil
import sys

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from portlib import require_decisions  # noqa: E402

FEAT = re.compile(r'<(?:oplus-|oppo-)?feature\b[^>]*\bname="([^"]+)"[^>]*?/?>', re.I)
MARK = "port-disabled"


def comment_spans(text):
    return [(m.start(), m.end()) for m in re.finditer(r"<!--.*?-->", text, re.S)]


def inside(spans, pos):
    return any(s <= pos < e for s, e in spans)


def main():
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument("--dir", required=True)
    ap.add_argument("--plan", required=True)
    ap.add_argument("--apply", action="store_true")
    ap.add_argument("--restore", action="store_true")
    ap.add_argument("--decisions", help="FEATURE_DECISIONS.md with the owner's answers (required for --apply, not for --restore)")
    a = ap.parse_args()
    if a.apply and not a.restore:
        require_decisions(a.decisions, "xml_feature_toggle --apply")
    pats = [re.compile(l.strip()) for l in open(a.plan) if l.strip() and not l.startswith("#")]
    total = 0
    for dp, _, fns in os.walk(a.dir):
        for fn in fns:
            if not fn.endswith(".xml"):
                continue
            p = os.path.join(dp, fn)
            try:
                text = open(p, encoding="utf-8", errors="replace").read()
            except OSError:
                continue
            if a.restore:
                new = re.sub(r"<!-- %s (.*?) -->" % MARK, r"\1", text, flags=re.S)
                n = len(re.findall(r"<!-- %s " % MARK, text))
            else:
                spans = comment_spans(text)
                edits = []
                for m in FEAT.finditer(text):
                    if inside(spans, m.start()):
                        continue
                    if any(r.search(m.group(1)) for r in pats):
                        edits.append(m)
                n = len(edits)
                new = text
                for m in reversed(edits):
                    new = new[:m.start()] + "<!-- %s %s -->" % (MARK, m.group(0)) + new[m.end():]
            if n:
                print("%s : %d feature(s) %s" % (os.path.relpath(p, a.dir), n, "restored" if a.restore else "to disable"))
                if not a.restore:
                    for m in edits:
                        print("     ", m.group(1))
                total += n
                if a.apply:
                    shutil.copyfile(p, p + ".bak")
                    open(p, "w", encoding="utf-8", newline="\n").write(new)
    print("total: %d%s" % (total, "" if a.apply else "  (dry run; add --apply; .bak files are written next to edited XMLs - delete them before packing)"))


if __name__ == "__main__":
    main()
