#!/usr/bin/env python3
"""compare_trees.py - diff two extracted ROMs (reference port vs yours, stock vs HOS4, Axion vs port...).

The point of "comparing firmware and other developers' ports" is to find the SMALL set of differences that
make one boot and the other not. Run the facets one at a time; read the output, change one thing, test.

Facets:
  props  : every build.prop/default.prop/*.prop key that exists only on one side or differs
  files  : file lists (only-in-A / only-in-B) grouped by top directory
  apex   : apex names, versions, payload filesystem
  rc     : init services (name, exe, critical) only-in / changed
  vintf  : HAL name+version declared in manifests
  all    : everything above

Usage:
  python3 compare_trees.py --a DIR_A --b DIR_B --what props [--ignore REGEX] [--limit 80]
  python3 compare_trees.py --a ref/system --b ours/system --what files --glob 'etc/selinux/*'
"""
import argparse
import fnmatch
import os
import re
import sys
import xml.etree.ElementTree as ET

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from portlib import apex_info, parse_rc_services, read_props, walk_files  # noqa: E402

NOISE = re.compile(r"(fingerprint|\.date|date\.utc|build\.id|incremental|description|display\.id|\.host|\.user|"
                   r"\.tags|security_patch|build\.time|ro\.build\.version\.incremental)", re.I)


def collect_props(root):
    props = {}
    for p in walk_files(root):
        b = os.path.basename(p)
        if b in ("build.prop", "default.prop", "prop.default") or b.endswith(".prop"):
            kv, _ = read_props(p)
            rel = os.path.relpath(p, root)
            for k, v in kv.items():
                props.setdefault(k, (v, rel))
    return props


def facet_props(a, b, ignore, limit):
    pa, pb = collect_props(a), collect_props(b)
    ign = re.compile(ignore) if ignore else None
    only_a = sorted(k for k in pa if k not in pb)
    only_b = sorted(k for k in pb if k not in pa)
    diff = sorted(k for k in pa if k in pb and pa[k][0] != pb[k][0] and not NOISE.search(k))
    def keep(k):
        return not (ign and ign.search(k))
    print("== props: A=%d keys, B=%d keys" % (len(pa), len(pb)))
    print("-- changed value (%d):" % len([k for k in diff if keep(k)]))
    for k in [k for k in diff if keep(k)][:limit]:
        print("   %-52s A=%s   B=%s" % (k, pa[k][0][:48], pb[k][0][:48]))
    print("-- only in A (%d):" % len([k for k in only_a if keep(k)]))
    for k in [k for k in only_a if keep(k)][:limit]:
        print("   %-52s %s   [%s]" % (k, pa[k][0][:48], pa[k][1]))
    print("-- only in B (%d):" % len([k for k in only_b if keep(k)]))
    for k in [k for k in only_b if keep(k)][:limit]:
        print("   %-52s %s   [%s]" % (k, pb[k][0][:48], pb[k][1]))


def list_rel(root, glob):
    out = set()
    for dp, dns, fns in os.walk(root, followlinks=False):
        for n in fns + [d for d in dns if os.path.islink(os.path.join(dp, d))]:
            rel = os.path.relpath(os.path.join(dp, n), root)
            if not glob or fnmatch.fnmatch(rel, glob):
                out.add(rel)
    return out


def facet_files(a, b, glob, limit):
    fa, fb = list_rel(a, glob), list_rel(b, glob)
    print("== files: A=%d B=%d common=%d" % (len(fa), len(fb), len(fa & fb)))
    for label, s in (("only in A", sorted(fa - fb)), ("only in B", sorted(fb - fa))):
        by = {}
        for r in s:
            by.setdefault("/".join(r.split("/")[:2]), []).append(r)
        print("-- %s (%d), by top dirs:" % (label, len(s)))
        for k, v in sorted(by.items(), key=lambda kv: -len(kv[1]))[:20]:
            print("   %5d  %s   e.g. %s" % (len(v), k, v[0]))
        for r in s[:limit]:
            print("      ", r)


def apexes(root):
    d = {}
    for p in walk_files(root, (".apex", ".capex")):
        i = apex_info(p)
        d[i.get("name") or os.path.basename(p)] = (i.get("version"), i.get("payload_fs"), os.path.relpath(p, root))
    return d


def facet_apex(a, b):
    xa, xb = apexes(a), apexes(b)
    print("== apex: A=%d B=%d" % (len(xa), len(xb)))
    for n in sorted(set(xa) | set(xb)):
        if n not in xb:
            print("   only A: %-44s %s" % (n, xa[n]))
        elif n not in xa:
            print("   only B: %-44s %s" % (n, xb[n]))
        elif xa[n][:2] != xb[n][:2]:
            print("   differ: %-44s A=%s B=%s" % (n, xa[n][:2], xb[n][:2]))


def services(root):
    d = {}
    for p in walk_files(root, (".rc",)):
        for s in parse_rc_services(p):
            d[s["name"]] = (s["exe"], s["critical"], s["disabled"])
    return d


def facet_rc(a, b, limit):
    sa, sb = services(a), services(b)
    print("== init services: A=%d B=%d" % (len(sa), len(sb)))
    oa = sorted(set(sa) - set(sb))
    ob = sorted(set(sb) - set(sa))
    print("-- only A (%d): %s" % (len(oa), ", ".join("%s%s" % (n, "*" if sa[n][1] else "") for n in oa[:limit])))
    print("-- only B (%d): %s" % (len(ob), ", ".join("%s%s" % (n, "*" if sb[n][1] else "") for n in ob[:limit])))
    print("   (* = critical)")
    for n in sorted(set(sa) & set(sb)):
        if sa[n] != sb[n]:
            print("   changed %-30s A=%s B=%s" % (n, sa[n], sb[n]))


def hals(root):
    out = set()
    for p in walk_files(root, (".xml",)):
        if "vintf" not in p:
            continue
        try:
            r = ET.parse(p).getroot()
        except ET.ParseError:
            continue
        if r.tag != "manifest":
            continue
        for h in r.findall("hal"):
            n = (h.findtext("name") or h.findtext("n") or "?")
            fmt = h.get("format", "?")
            vers = [v.text for v in h.findall("version")] or [h.findtext("version")]
            for v in vers:
                out.add("%s %s %s" % (fmt, n, v))
    return out


def facet_vintf(a, b, limit):
    ha, hb = hals(a), hals(b)
    print("== vintf HALs: A=%d B=%d" % (len(ha), len(hb)))
    for label, s in (("only A", sorted(ha - hb)), ("only B", sorted(hb - ha))):
        print("-- %s (%d)" % (label, len(s)))
        for x in s[:limit]:
            print("   ", x)


def main():
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument("--a", required=True), ap.add_argument("--b", required=True)
    ap.add_argument("--what", default="all", choices=["props", "files", "apex", "rc", "vintf", "all"])
    ap.add_argument("--ignore"), ap.add_argument("--glob")
    ap.add_argument("--limit", type=int, default=60)
    x = ap.parse_args()
    if x.what in ("props", "all"):
        facet_props(x.a, x.b, x.ignore, x.limit)
    if x.what in ("files", "all"):
        facet_files(x.a, x.b, x.glob, x.limit)
    if x.what in ("apex", "all"):
        facet_apex(x.a, x.b)
    if x.what in ("rc", "all"):
        facet_rc(x.a, x.b, x.limit)
    if x.what in ("vintf", "all"):
        facet_vintf(x.a, x.b, x.limit)


if __name__ == "__main__":
    main()
