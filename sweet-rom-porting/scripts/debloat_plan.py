#!/usr/bin/env python3
"""debloat_plan.py - size-first, OWNER-GATED, reversible debloating for OPLUS (ColorOS/OxygenOS/realme UI) trees.

THE GATE: nothing is removed unless the owner has answered the matching row of FEATURE_DECISIONS.md
(create it with feature_inventory.py and ask the owner). Dry run always works and shows what each candidate is,
which feature it belongs to, and why it is (not) eligible. --apply refuses unless --decisions is given and has no
undecided (ASK) rows. Apps are MOVED into <root>/_debloated/ (reversible), never deleted.

Eligibility of a candidate app folder:
  * matches a catalog feature whose decision is REMOVE or REPLACE:*  -> eligible
  * matches a feature decided KEEP / CONVERT / ADD / SKIP            -> kept (reason shown)
  * matches a 'core' feature or the built-in safelist                -> never touched
  * matches nothing (unmapped)                                       -> eligible only if row 'unknown-apps' = REMOVE and the app is in your drop list

Usage:
  python3 debloat_plan.py --root /data/DNA/DNA_COS17 --use-builtin-list --decisions FEATURE_DECISIONS.md            # dry run
  python3 debloat_plan.py --root ... --drop-file my_list.txt --decisions FEATURE_DECISIONS.md --apply
"""
import argparse
import os
import shutil
import sys

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from portlib import (classify_app, decision_word, human, load_catalog, load_decisions,  # noqa: E402
                     require_decisions, tree_size)

APP_DIRS = ["app", "priv-app", "del-app", "del-app-pre", "preinstall", "opex"]
# Candidate list taken from the owner's Oplus-debloater.sh (TenSei) - candidates only, the OWNER decides.
BUILTIN = """VideoGallery OCar Browser dmp Health BeaconLink HeyCast Music SceneMode CodeBook CarLink Gamecenter Portrait SecurePay
Instant OPPOStore Shortcuts FamilyGuard Pictorial GlobalSearch TasWallet BlackListApp ChildrenSpace LinktoWindow OplusEmail
BrowserVideo KeKeMarket FloatAssistant OplusGames BackupAndRestore OppoCompass2 NumberRecognition InstantService
SoftsimRedteaRoaming ShareScreen PhoneNOAreaInquireProvider KekePay HeyTapSpeechAssist OPCommunity OPSynerg YMSpeechService
OplusQuickGame KeKeAppDetail OplusDocumentsReader KeKeThemeSpace UPTsmService FinShellWallet SOSHelper OplusSecurityKeyboard
KeKeOplusThemeStore-CN OplusOperationManual""".split()
# Never touch these (substring match, case-insensitive). Extend rather than shrink.
SAFE = ["systemui", "settings", "framework-res", "telecom", "teleservice", "phone", "mediaprovider", "packageinstaller",
        "permissioncontroller", "bluetooth", "nfc", "contacts", "calendarprovider", "downloadprovider", "externalstorage",
        "inputdevices", "keychain", "networkstack", "webview", "trichrome", "gmscore", "phonesky", "googleservicesframework",
        "launcher", "wallpaper", "documentsui", "shell", "cellbroadcast", "ims", "carrier", "sim", "location", "wifi",
        "overlay", "sharedstorage", "ondevice", "captiveportal", "cts", "bootanimation", "oplussystem", "oppoframework"]


def scan(root):
    rows = []
    for dp, dns, fns in os.walk(root):
        base = os.path.basename(dp)
        if base in APP_DIRS and "_debloated" not in dp:
            for d in sorted(os.listdir(dp)):
                p = os.path.join(dp, d)
                if os.path.isdir(p) and not os.path.islink(p):
                    sz, _, _, _ = tree_size(p)
                    rows.append((sz, p))
            dns[:] = []
    return sorted(rows, reverse=True)


def main():
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument("--root", required=True)
    ap.add_argument("--top", type=int, default=30)
    ap.add_argument("--drop-file", help="text file, one app folder name per line")
    ap.add_argument("--use-builtin-list", action="store_true")
    ap.add_argument("--decisions", help="FEATURE_DECISIONS.md with the owner's answers")
    ap.add_argument("--catalog")
    ap.add_argument("--apply", action="store_true")
    a = ap.parse_args()

    cat = load_catalog(a.catalog)
    dec = {}
    if a.decisions and os.path.exists(a.decisions):
        dec = load_decisions(a.decisions)
    if a.apply:
        dec = require_decisions(a.decisions, "debloat --apply")

    drop = set()
    if a.drop_file:
        drop |= {l.strip() for l in open(a.drop_file) if l.strip() and not l.startswith("#")}
    if a.use_builtin_list:
        drop |= set(BUILTIN)
    rows = scan(a.root)
    if not rows:
        print("no app folders found under", a.root)
        return
    print("app folders found: %d, total %s" % (len(rows), human(sum(r[0] for r in rows))))
    print("\nLargest app folders (D = in your drop list, S = safelisted/core):")
    for sz, p in rows[:a.top]:
        name = os.path.basename(p)
        mark = "S" if any(s in name.lower() for s in SAFE) else ("D" if name in drop else " ")
        ft = classify_app(name, cat)
        print("  %9s  [%s]  %-44s %s" % (human(sz), mark, os.path.relpath(p, a.root), ("-> " + ft["id"]) if ft else "-> (unmapped)"))

    plan, kept = [], []
    for sz, p in rows:
        name = os.path.basename(p)
        if name not in drop:
            continue
        if any(s in name.lower() for s in SAFE):
            kept.append((name, "safelisted core app"))
            continue
        ft = classify_app(name, cat)
        if ft is None or ft["id"] == "unknown-apps":
            w = decision_word(dec.get("unknown-apps", ""))
            if w == "REMOVE":
                plan.append((sz, p, "unmapped app; owner approved removing apps from the drop list"))
            else:
                kept.append((name, "unmapped app; row 'unknown-apps' is %s (needs REMOVE)" % (w or "undecided")))
            continue
        if ft.get("category") == "core":
            kept.append((name, "core app"))
            continue
        w = decision_word(dec.get(ft["id"], ""))
        if w in ("REMOVE", "REPLACE"):
            plan.append((sz, p, "owner decided %s for %s" % (dec[ft["id"]], ft["id"])))
        else:
            kept.append((name, "feature '%s' is %s (needs REMOVE or REPLACE)" % (ft["id"], dec.get(ft["id"], "undecided") or "undecided")))
    print("\nPlan: %d folders, would free %s" % (len(plan), human(sum(s for s, _, _ in plan))))
    for sz, p, why in plan:
        print("   remove %-40s %9s  (%s)" % (os.path.basename(p), human(sz), why))
    if kept:
        print("\nNOT removed (%d):" % len(kept))
        for n, why in kept[:60]:
            print("   keep   %-40s %s" % (n, why))
    if not a.decisions:
        print("\nNo --decisions file: create it with feature_inventory.py and ASK THE OWNER before any --apply.")
    if a.apply and plan:
        dest = os.path.join(a.root, "_debloated")
        os.makedirs(dest, exist_ok=True)
        for sz, p, why in plan:
            t = os.path.join(dest, os.path.relpath(p, a.root).replace(os.sep, "__"))
            shutil.move(p, t)
            print("moved", os.path.relpath(p, a.root))
        print("moved %d folders to %s (move them back, or delete that folder when sure). "
              "DELETE _debloated before packing and run config_sync.py --prune." % (len(plan), dest))
    elif plan and not a.apply:
        print("\n(dry run) add --apply (needs --decisions with every row answered)")


if __name__ == "__main__":
    main()
