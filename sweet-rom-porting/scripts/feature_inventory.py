#!/usr/bin/env python3
"""feature_inventory.py - list what user-visible / AI / unique features a donor ROM contains and make the OWNER decide.

Why: ColorOS/OxygenOS/realme UI/HyperOS ship dozens of features (OPLUS camera, AI gallery tools, voice assistant,
cross-device sharing, game center, wallets, themes...). Many cannot work on sweet because they need the donor's
vendor-side HALs, kernel hooks, NPU or China-region cloud. Some can be replaced (e.g. a GCam port instead of the OPLUS
camera). The agent must NOT silently remove or convert any of them: it writes FEATURE_DECISIONS.md with every found
feature set to ASK, shows it to the owner, and only acts on rows the owner has answered.

Usage:
  python3 feature_inventory.py --root /data/DNA/DNA_COS17 --out /data/DNA/DNA_COS17/FEATURE_DECISIONS.md
  (re-running keeps the owner's earlier answers and only adds new ASK rows)
Decision column values: KEEP | REMOVE | REPLACE:<what> | CONVERT:<how> | ADD:<what> | SKIP   (ASK = undecided)
"""
import argparse
import datetime
import os
import re
import sys

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from portlib import (classify_app, decision_word, human, load_catalog, load_decisions,  # noqa: E402
                     parse_rc_services, tree_size, walk_files)

APP_DIRS = {"app", "priv-app", "del-app", "del-app-pre", "preinstall", "preinstall-app"}
FEAT = re.compile(r'<(?:oplus-|oppo-)?feature\b[^>]*\bname="([^"]+)"', re.I)


def scan_apps(root):
    out = []
    for dp, dns, fns in os.walk(root, followlinks=False):
        if os.path.basename(dp) in APP_DIRS:
            for n in sorted(os.listdir(dp)):
                p = os.path.join(dp, n)
                if os.path.islink(p):
                    continue
                if os.path.isdir(p):
                    out.append((n, tree_size(p)[0], os.path.relpath(p, root)))
                elif n.lower().endswith(".apk"):
                    out.append((n[:-4], os.path.getsize(p), os.path.relpath(p, root)))
            dns[:] = []
    return out


def scan_features(root):
    names = {}
    for p in walk_files(root, (".xml",)):
        rp = p.replace(os.sep, "/")
        if not any(k in rp for k in ("/etc/permissions/", "/etc/extension/", "/etc/sysconfig/")):
            continue
        try:
            text = open(p, encoding="utf-8", errors="replace").read()
        except OSError:
            continue
        text = re.sub(r"<!--.*?-->", "", text, flags=re.S)       # already-disabled features do not count
        for m in FEAT.finditer(text):
            names.setdefault(m.group(1), os.path.relpath(p, root))
    return names


def scan_services(root):
    out = []
    for p in walk_files(root, (".rc",)):
        for s in parse_rc_services(p):
            out.append((s["name"], s["exe"], s["critical"], os.path.relpath(p, root)))
    return out


def main():
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument("--root", required=True)
    ap.add_argument("--catalog")
    ap.add_argument("--out", required=True)
    ap.add_argument("--top-unknown", type=int, default=40)
    a = ap.parse_args()

    cat = load_catalog(a.catalog)
    old = load_decisions(a.out) if os.path.exists(a.out) else {}
    apps = scan_apps(a.root)
    feats = scan_features(a.root)
    svcs = scan_services(a.root)

    hits = {}
    unknown = []
    for name, size, rel in apps:
        ft = classify_app(name, cat)
        if ft is None or ft["id"] == "unknown-apps":
            unknown.append((name, size, rel))
        else:
            hits.setdefault(ft["id"], {"apps": [], "features": [], "services": []})["apps"].append((name, size, rel))
    for fname, rel in feats.items():
        for ft in cat["features"]:
            if any(rx.search(fname) for rx in ft["_features"]):
                hits.setdefault(ft["id"], {"apps": [], "features": [], "services": []})["features"].append((fname, rel))
                break
    for sname, exe, crit, rel in svcs:
        for ft in cat["features"]:
            if any(rx.search(exe) or rx.search(sname) for rx in ft["_services"]):
                hits.setdefault(ft["id"], {"apps": [], "features": [], "services": []})["services"].append((sname, exe, crit))
                break

    rows = []
    for ft in cat["features"]:
        fid = ft["id"]
        if fid == "unknown-apps":
            continue
        if fid not in hits and fid not in old:
            continue
        h = hits.get(fid, {"apps": [], "features": [], "services": []})
        total = sum(s for _, s, _ in h["apps"])
        found = []
        if h["apps"]:
            found.append("apps: " + ", ".join("%s (%s)" % (n, human(s)) for n, s, _ in sorted(h["apps"], key=lambda x: -x[1])[:6]) +
                         (" +%d more" % (len(h["apps"]) - 6) if len(h["apps"]) > 6 else "") + " = %s" % human(total))
        if h["features"]:
            found.append("feature flags: %d (e.g. %s)" % (len(h["features"]), ", ".join(n for n, _ in h["features"][:3])))
        if h["services"]:
            found.append("init services: %d%s" % (len(h["services"]), " (%d critical)" % sum(1 for x in h["services"] if x[2]) if any(x[2] for x in h["services"]) else ""))
        dec = old.get(fid) or ft.get("default", "ASK")
        rows.append((fid, ft, "; ".join(found) or "(no hits in this tree - kept from earlier answers)", dec))

    lines = []
    lines.append("# FEATURE_DECISIONS.md")
    lines.append("")
    lines.append("Generated %s from `%s`. **The owner decides; the agent only acts on answered rows.**" %
                 (datetime.date.today().isoformat(), a.root))
    lines.append("")
    lines.append("Legend (last column): `ASK` undecided (nothing is touched) - `KEEP` - `REMOVE` - `REPLACE:<what>` - `CONVERT:<how>` - `ADD:<what>` - `SKIP`.")
    lines.append("Outlook = engineering guess for a Redmi Note 10 Pro (SM7150, Xiaomi vendor, 4G, no NPU): likely / partial / unlikely.")
    lines.append("")
    lines.append("| id | feature | found in this ROM | outlook on sweet | why / needs | options | DECISION |")
    lines.append("|---|---|---|---|---|---|---|")
    for fid, ft, found, dec in rows:
        needs = ft.get("why", "")
        if ft.get("needs"):
            needs += " Needs: " + "; ".join(ft["needs"]) + "."
        opts = " / ".join(ft.get("options", []))
        cells = [fid, ft["title"], found, ft.get("sweet_outlook", ""), needs, opts, dec]
        lines.append("| " + " | ".join(c.replace("|", "/").replace("\n", " ") for c in cells) + " |")
    udec = old.get("unknown-apps") or "KEEP"
    lines.append("| unknown-apps | Apps not matched by any feature above (%d apps, %s) | see list below | n/a | Never removed unless the owner approves a drop list | KEEP / REMOVE only the apps in an owner-approved drop list | %s |" %
                 (len(unknown), human(sum(s for _, s, _ in unknown)), udec))
    lines.append("")
    lines.append("## Largest unmatched apps (information only; not a decision list)")
    lines.append("")
    for n, s, rel in sorted(unknown, key=lambda x: -x[1])[:a.top_unknown]:
        lines.append("- %s (%s) - %s" % (n, human(s), rel))
    lines.append("")
    lines.append("## How the agent must ask")
    lines.append("")
    lines.append("1. Group by what the owner cares about (camera, AI features, connectivity, gaming, payments/CN services, themes), AI features and camera first.")
    lines.append("2. For each: one plain sentence (what it is), one sentence (will it work on sweet and why), the options, and your recommendation. Do not decide for the owner.")
    lines.append("3. Write the answer into the DECISION column (keep the table format). Leave ASK where unanswered; the tools refuse to change anything while any ASK row remains.")
    open(a.out, "w", encoding="utf-8").write("\n".join(lines) + "\n")
    pend = [r[0] for r in rows if decision_word(r[3]) not in ("KEEP", "REMOVE", "REPLACE", "CONVERT", "ADD", "SKIP")]
    print("wrote %s: %d feature rows (%d undecided), %d unmatched apps (%s)" % (a.out, len(rows), len(pend), len(unknown), human(sum(s for _, s, _ in unknown))))
    if pend:
        print("UNDECIDED: " + ", ".join(pend))
        print("Next: show the owner the table and ask. Nothing may be debloated/converted until these are answered.")


if __name__ == "__main__":
    main()
