#!/usr/bin/env python3
"""facts_bundle.py - collect the porting-relevant facts of ONE ROM into a JSON file, so many ROMs can be compared in a table.

Two inputs:
  --tree  : an extracted ROM folder set (DNA project: system/, system_ext/, product/, vendor/, odm/, my_*)
  --baseline : a folder produced by baseline_capture.sh from a BOOTED phone (stock, HOS4, Axion, reference port, your port)

Then:   python3 facts_matrix.py stock.json hos4.json axion.json reference.json ours.json > matrix.md

Usage:
  python3 facts_bundle.py --label reference --tree /data/DNA/REF  --out reference.json
  python3 facts_bundle.py --label axion --baseline baseline-axion-20261029-101500 --out axion.json
"""
import argparse
import json
import os
import re
import sys
import xml.etree.ElementTree as ET

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from portlib import (apex_info, detect_system_layout, parse_rc_services, read_props, sniff,  # noqa: E402
                     system_real_root, tree_size, walk_files)

KEYS = ["ro.build.fingerprint", "ro.build.version.release", "ro.build.version.sdk", "ro.product.model", "ro.product.device",
        "ro.product.name", "ro.product.first_api_level", "ro.board.first_api_level", "ro.vndk.version", "ro.apex.updatable",
        "ro.vendor.build.version.sdk", "ro.vendor.build.fingerprint", "ro.build.version.oplusrom", "ro.hardware", "ro.boot.hardware",
        "ro.sf.lcd_density", "ro.debuggable", "ro.adb.secure"]


def from_tree(root_proj, vendor_dir=None):
    f = {"source": "tree", "path": root_proj}
    sysd = os.path.join(root_proj, "system")
    if not os.path.isdir(sysd):
        sysd = root_proj
    f["layout"] = detect_system_layout(sysd)
    sysroot = system_real_root(sysd)
    props = {}
    cands = [("system", os.path.join(sysroot, "build.prop"))]
    for p in ("system_ext", "product", "vendor", "odm"):
        cands.append((p, os.path.join(root_proj, p, "build.prop")))
        cands.append((p, os.path.join(root_proj, p, "etc", "build.prop")))
    mys = sorted(n for n in os.listdir(root_proj) if n.startswith("my_") and os.path.isdir(os.path.join(root_proj, n)))
    merged = sorted(n for n in os.listdir(sysd) if n.startswith("my_") and os.path.isdir(os.path.join(sysd, n)))
    for n in mys:
        cands.append((n, os.path.join(root_proj, n, "build.prop")))
    for n in merged:
        cands.append((n, os.path.join(sysd, n, "build.prop")))
    for origin, p in cands:
        kv, _ = read_props(p)
        for k in KEYS:
            if k in kv:
                props.setdefault(k, []).append("%s=%s" % (origin, kv[k]))
    f["props"] = props
    f["my_partitions"] = {"separate": mys, "merged_into_system": merged}
    vend = vendor_dir or os.path.join(root_proj, "vendor")
    pv = os.path.join(vend, "etc", "selinux", "plat_sepolicy_vers.txt")
    f["plat_sepolicy_vers"] = open(pv).read().split()[0] if os.path.exists(pv) else None
    maps = []
    for base in (sysroot, os.path.join(root_proj, "system_ext"), os.path.join(root_proj, "product")):
        mp = os.path.join(base, "etc", "selinux", "mapping")
        if os.path.isdir(mp):
            maps.append({os.path.relpath(base, root_proj): sorted(x for x in os.listdir(mp) if x.endswith(".cil"))})
    f["sepolicy_mapping"] = maps
    apexes = []
    for p in walk_files(root_proj, (".apex", ".capex")):
        i = apex_info(p)
        apexes.append("%s v%s %s" % (i.get("name"), i.get("version"), i.get("payload_fs")))
    f["apex"] = sorted(set(apexes))
    vm = os.path.join(vend, "etc", "vintf", "manifest.xml")
    if os.path.exists(vm):
        try:
            r = ET.parse(vm).getroot()
            f["vendor_target_level"] = r.get("target-level")
            f["vendor_hals"] = len(r.findall("hal"))
        except ET.ParseError:
            pass
    svc = []
    for p in walk_files(root_proj, (".rc",)):
        svc.extend(parse_rc_services(p))
    f["services"] = {"total": len(svc), "critical": sorted({s["name"] for s in svc if s["critical"]})[:60]}
    f["sizes"] = {}
    for n in ["system", "system_ext", "product", "vendor", "odm"] + mys:
        d = os.path.join(root_proj, n)
        if os.path.isdir(d):
            f["sizes"][n] = tree_size(d)[0]
    f["has_hwservicemanager"] = os.path.lexists(os.path.join(sysroot, "bin", "hwservicemanager"))
    return f


def read_getprop(path):
    d = {}
    try:
        for line in open(path, errors="replace"):
            m = re.match(r"\[(.*?)\]: \[(.*?)\]", line.strip())
            if m:
                d[m.group(1)] = m.group(2)
    except OSError:
        pass
    return d


def from_baseline(b):
    f = {"source": "baseline", "path": b}
    gp = read_getprop(os.path.join(b, "getprop.txt"))
    f["props"] = {k: [gp[k]] for k in KEYS if k in gp}
    cm = open(os.path.join(b, "cmdline.txt"), errors="replace").read() if os.path.exists(os.path.join(b, "cmdline.txt")) else ""
    f["cmdline"] = cm.strip().splitlines()[0] if cm.strip() else ""
    f["cmdline_init_tokens"] = [t for t in f["cmdline"].split() if t.startswith(("androidboot.init", "androidboot.selinux", "androidboot.veritymode", "androidboot.fstab", "skip_initramfs", "root="))]
    ver = os.path.join(b, "version.txt")
    f["kernel"] = open(ver, errors="replace").read().splitlines()[0] if os.path.exists(ver) else None
    cfg = os.path.join(b, "kernel_config.txt")
    feats = {}
    if os.path.exists(cfg):
        for line in open(cfg, errors="replace"):
            m = re.match(r"CONFIG_(\w+)=(\w+)", line.strip())
            if m and re.search(r"EROFS|F2FS|BPF|PSI|VERITY|FUSE|OVERLAY|PSTORE|RAMOOPS", m.group(1)):
                feats[m.group(1)] = m.group(2)
    f["kernel_features"] = feats
    mt = os.path.join(b, "mounts.txt")
    mounts = {}
    if os.path.exists(mt):
        for line in open(mt, errors="replace"):
            p = line.split()
            if len(p) >= 3 and p[1] in ("/", "/system", "/vendor", "/odm", "/product", "/system_ext", "/my_product", "/my_stock", "/data"):
                mounts[p[1]] = "%s %s" % (p[2], p[0])
    f["mounts"] = mounts
    sp = os.path.join(b, "plat_sepolicy_vers.txt")
    f["plat_sepolicy_vers"] = open(sp).read().split()[0] if os.path.exists(sp) and open(sp).read().strip() else None
    ap = os.path.join(b, "apex_dirs.txt")
    f["apex"] = sorted(set(re.findall(r"(com\.[\w.]+\.(?:apex|capex))", open(ap, errors="replace").read()))) if os.path.exists(ap) else []
    vm = os.path.join(b, "vendor_vintf_manifest.xml")
    if os.path.exists(vm):
        try:
            r = ET.parse(vm).getroot()
            f["vendor_target_level"] = r.get("target-level")
            f["vendor_hals"] = len(r.findall("hal"))
        except ET.ParseError:
            pass
    fs = os.path.join(b, "fstab_files.txt")
    if os.path.exists(fs):
        lines = [l.strip() for l in open(fs, errors="replace") if re.match(r"^\s*(system|my_\w+|vendor|odm|product|system_ext)\s", l)]
        f["fstab_logical_lines"] = lines[:20]
    return f


def main():
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument("--label", required=True)
    ap.add_argument("--tree"), ap.add_argument("--baseline"), ap.add_argument("--vendor")
    ap.add_argument("--out")
    a = ap.parse_args()
    if not (a.tree or a.baseline):
        ap.error("need --tree or --baseline")
    f = from_tree(a.tree, a.vendor) if a.tree else from_baseline(a.baseline)
    f["label"] = a.label
    txt = json.dumps(f, indent=2, sort_keys=True)
    if a.out:
        open(a.out, "w").write(txt)
        print("wrote", a.out)
    else:
        print(txt)


if __name__ == "__main__":
    main()
