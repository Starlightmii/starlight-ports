#!/usr/bin/env python3
"""audit_tree.py - static pre-flight audit of extracted ROM partition folders (no device needed).

Run it BEFORE packing/flashing. It checks the things that, in practice, make a ported ROM fall
through to fastboot or hang before the boot animation on sweet/sweetin:

  1. system layout (system-as-root vs not) and where my_* partitions live
  2. build.prop facts (first_api_level, vndk version, sdk levels, oplus markers)
  3. Treble glue: vendor plat_sepolicy_vers -> sepolicy mapping files, VNDK APEX for ro.vndk.version
  4. APEX inventory (payload filesystem, duplicates/conflicts)
  5. VINTF: vendor manifest target-level vs framework compatibility matrices
  6. init services: critical services whose binary is missing (crash loop => init aborts => panic/fastboot)
  7. rough size budget for the dynamic-partition group

Usage examples
  python3 audit_tree.py --project /data/DNA/DNA_COS17 --vendor /data/DNA/DNA_STOCK/vendor --odm /data/DNA/DNA_STOCK/odm
  python3 audit_tree.py --system S --system-ext SE --product P --vendor V --odm O --my MP --my MS
  python3 audit_tree.py --project P --json > audit.json

Exit code: 0 = no FAIL, 2 = at least one FAIL.
"""
import argparse
import os
import re
import sys
import xml.etree.ElementTree as ET

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from portlib import (Report, apex_info, detect_system_layout, find_first, human,  # noqa: E402
                     parse_rc_services, read_props, system_real_root, tree_size,
                     SUPER_GROUP_MAX, walk_files)

KEY_PROPS = [
    "ro.build.version.sdk", "ro.build.version.release", "ro.build.version.sdk_full",
    "ro.product.first_api_level", "ro.board.first_api_level", "ro.board.api_level",
    "ro.vendor.api_level", "ro.vndk.version", "ro.vendor.build.version.sdk",
    "ro.vendor.build.fingerprint", "ro.build.fingerprint", "ro.apex.updatable",
    "ro.product.device", "ro.product.model", "ro.product.name", "ro.product.marketname",
    "ro.build.version.oplusrom", "ro.oplus.version.my_product",
    "ro.product.vendor.device", "ro.boot.hardware", "ro.hardware",
]


def discover(a):
    d = {"system": a.system, "system_ext": a.system_ext, "product": a.product,
         "vendor": a.vendor, "odm": a.odm, "config": None, "my": {}}
    if a.project:
        for name in ("system", "system_ext", "product", "vendor", "odm", "config"):
            p = os.path.join(a.project, name)
            if os.path.isdir(p) and not d.get(name):
                d[name] = p
        for n in sorted(os.listdir(a.project)):
            if n.startswith("my_") and os.path.isdir(os.path.join(a.project, n)):
                d["my"][n] = os.path.join(a.project, n)
    for p in a.my or []:
        d["my"][os.path.basename(p.rstrip("/"))] = p
    return d


def gather_props(d, sysroot):
    sources = []
    if sysroot:
        sources.append(("system", os.path.join(sysroot, "build.prop")))
        sources.append(("system(default)", os.path.join(sysroot, "default.prop")))
    for n, rel in (("system_ext", "build.prop"), ("product", "build.prop"), ("vendor", "build.prop"),
                   ("vendor", "default.prop"), ("odm", os.path.join("etc", "build.prop")),
                   ("odm", "build.prop")):
        if d.get(n):
            sources.append((n, os.path.join(d[n], rel)))
    for n, p in d["my"].items():
        sources.append((n, os.path.join(p, "build.prop")))
    # merged my_* (inside the system image root)
    return sources


def main():
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument("--project", help="DNA/kitchen project folder that contains system/, product/, ...")
    ap.add_argument("--system"), ap.add_argument("--system-ext", dest="system_ext")
    ap.add_argument("--product"), ap.add_argument("--vendor"), ap.add_argument("--odm")
    ap.add_argument("--my", action="append", help="a my_* partition folder (repeatable)")
    ap.add_argument("--json", action="store_true")
    ap.add_argument("--max-services", type=int, default=40)
    a = ap.parse_args()

    d = discover(a)
    R = Report()
    if not d["system"]:
        print("need --project or --system", file=sys.stderr)
        sys.exit(1)

    # ------------------------------------------------------------------ 1 layout
    layout = detect_system_layout(d["system"])
    sysroot = system_real_root(d["system"])
    if layout == "SAR":
        R.add("INFO", "layout", "system image is SYSTEM-AS-ROOT (image root = '/'; real /system = %s)" %
              os.path.relpath(sysroot, d["system"]))
        R.add("WARN", "layout",
              "boot.img/ramdisk fstab must mount 'system' at '/' (first_stage_mount) for this layout. A boot image built for a "
              "non-SAR system (fstab 'system /system') makes first-stage init look for /system/bin/init, fail, and reboot to "
              "bootloader = instant fastboot.",
              "use the reference port's boot.img/ramdisk, or inspect its fstab (see references/04-layout-boot-fstab.md)")
    elif layout == "NONSAR":
        R.add("INFO", "layout", "system image is NON-SAR (image root = /system content). fstab line 'system /system ...'")
    elif layout == "AMBIGUOUS":
        R.add("WARN", "layout", "system folder has both root-level files and a system/ subfolder - extraction may be nested twice")
    else:
        R.add("FAIL", "layout", "cannot recognise system layout under %s (no build.prop/bin/init found)" % d["system"])

    merged = [n for n in os.listdir(d["system"]) if n.startswith("my_") and os.path.isdir(os.path.join(d["system"], n))] \
        if os.path.isdir(d["system"]) else []
    for n in merged:
        d["my"].setdefault(n, os.path.join(d["system"], n))
    if merged:
        R.add("INFO", "my_*", "merged into system root: %s" % ", ".join(sorted(merged)))
    if d["my"] and not merged:
        R.add("INFO", "my_*", "separate my_* folders (need separate logical partitions + fstab, or run the merge step): %s" %
              ", ".join(sorted(d["my"])))
    if d["my"]:
        sysprop = os.path.join(sysroot, "build.prop")
        _, imports = read_props(sysprop)
        imp_names = {os.path.basename(os.path.dirname(i)) for i in imports if i.startswith("/my_")}
        for n in sorted(d["my"]):
            if merged and n in merged and n not in imp_names:
                R.add("WARN", "my_*", "%s merged but system build.prop has no 'import /%s/build.prop' line" % (n, n),
                      "append: import /%s/build.prop  to %s" % (n, os.path.relpath(sysprop, d["system"])))
        for i in imports:
            if i.startswith("/my_"):
                tgt = os.path.basename(os.path.dirname(i))
                if tgt not in d["my"]:
                    R.add("FAIL", "my_*", "build.prop imports %s but that partition folder is missing" % i)

    # ------------------------------------------------------------------ 2 props
    sources = gather_props(d, sysroot)
    allprops = {}
    for origin, path in sources:
        props, _ = read_props(path)
        for k, v in props.items():
            allprops.setdefault(k, []).append((origin, v, path))
    shown = 0
    for k in KEY_PROPS:
        if k in allprops:
            vals = "; ".join("%s=%s" % (o, v) for o, v, _ in allprops[k])
            R.add("INFO", "prop", "%s -> %s" % (k, vals))
            shown += 1
    if not shown:
        R.add("WARN", "prop", "no key props found (wrong folders? SAR build.prop is in system/system/)")

    fal = allprops.get("ro.product.first_api_level", [])
    for origin, v, path in fal:
        try:
            if int(v) >= 33 and origin not in ("vendor", "odm"):
                R.add("WARN", "first_api_level",
                      "%s defines ro.product.first_api_level=%s (donor value). Old vendors (launch SDK 30) should govern this.",
                      "remove the line from %s (user's research notes: my_manifest/build.prop) and keep the vendor's value" %
                      os.path.relpath(path, d["system"] if path.startswith(d["system"]) else os.path.dirname(path)))
        except ValueError:
            pass

    # ------------------------------------------------------------------ 3 treble glue
    vendor = d.get("vendor")
    vers = None
    if vendor:
        vp = os.path.join(vendor, "etc", "selinux", "plat_sepolicy_vers.txt")
        if os.path.exists(vp):
            vers = open(vp, errors="replace").read().strip().splitlines()[0].strip()
            R.add("INFO", "sepolicy", "vendor plat_sepolicy_vers.txt = %s" % vers)
        else:
            R.add("FAIL", "sepolicy", "vendor/etc/selinux/plat_sepolicy_vers.txt missing - init cannot load split policy",
                  "copy vendor/etc/selinux/* from the working base vendor")
        vprops, _ = read_props(os.path.join(vendor, "build.prop"))
        vndk = vprops.get("ro.vndk.version") or None
        if not vndk:
            for k in ("ro.vendor.build.version.sdk",):
                if vprops.get(k):
                    vndk = vprops[k]
        if vndk:
            R.add("INFO", "vndk", "vendor VNDK/SDK level inferred = %s" % vndk)
    else:
        R.add("INFO", "vendor", "vendor tree not provided - skipping sepolicy/VNDK/VINTF cross-checks (pass --vendor)")

    # mapping files
    if vers:
        need = []
        need.append(os.path.join(sysroot, "etc", "selinux", "mapping", vers + ".cil"))
        if d.get("system_ext"):
            need.append(os.path.join(d["system_ext"], "etc", "selinux", "mapping", vers + ".cil"))
        if d.get("product"):
            need.append(os.path.join(d["product"], "etc", "selinux", "mapping", vers + ".cil"))
        for p in need:
            if os.path.exists(p):
                R.add("PASS", "sepolicy-mapping", "found %s" % os.path.relpath(p, os.path.dirname(d["system"])))
            else:
                R.add("FAIL", "sepolicy-mapping",
                      "missing %s - split-policy load for a %s vendor will most likely fail => init fatal => panic/fastboot" %
                      (os.path.relpath(p, os.path.dirname(d["system"])), vers),
                      "add the %s mapping .cil files (user asset vndk30.zip has 30.0 for system/system_ext/product)" % vers)
        mp = os.path.join(sysroot, "etc", "selinux", "mapping")
        if os.path.isdir(mp):
            have = sorted(f for f in os.listdir(mp) if f.endswith(".cil") and "compat" not in f)
            R.add("INFO", "sepolicy-mapping", "system mapping files present: %s" % ", ".join(have))
        compat = os.path.join(mp, vers + ".compat.cil")
        if not os.path.exists(compat):
            R.add("WARN", "sepolicy-mapping", "no %s.compat.cil in system mapping (needed for older vendors)" % vers)

    # ------------------------------------------------------------------ 4 apex
    apex_dirs = []
    for base in (sysroot, d.get("system_ext"), d.get("product"), vendor, d["system"]):
        if base:
            p = os.path.join(base, "apex")
            if os.path.isdir(p) and p not in apex_dirs:
                apex_dirs.append(p)
    apexes = []
    for ad in apex_dirs:
        for f in sorted(os.listdir(ad)):
            if f.endswith((".apex", ".capex")):
                apexes.append((ad, f))
    vndk_present = {}
    wifi = []
    for ad, f in apexes:
        i = apex_info(os.path.join(ad, f))
        nm = i.get("name") or f
        if nm.startswith("com.android.vndk.v"):
            vndk_present[nm.rsplit(".v", 1)[1]] = os.path.join(ad, f)
        if "wifi" in nm:
            wifi.append((nm, os.path.join(ad, f)))
        if i.get("payload_fs") == "erofs":
            R.add("WARN", "apex", "%s has an EROFS payload - needs kernel EROFS support at apexd-bootstrap" % f)
        if i.get("compressed_capex"):
            R.add("INFO", "apex", "%s is a compressed .capex (decompressed to /data/apex by apexd; /data must work)" % f)
        try:
            mode = os.stat(os.path.join(ad, f)).st_mode & 0o7777
            if mode not in (0o644, 0o444) and os.name != "nt":
                R.add("INFO", "apex-perm", "%s mode is %s on this filesystem (device needs root:root 0644 via fs_config)" % (f, oct(mode)))
        except OSError:
            pass
    if apexes:
        R.add("INFO", "apex", "%d apex files in %s" % (len(apexes), ", ".join(os.path.relpath(x, os.path.dirname(d["system"])) for x in apex_dirs)))
    if vndk_present:
        R.add("INFO", "vndk-apex", "VNDK APEX versions present: %s" % ", ".join(sorted(vndk_present)))
    if vendor and vers:
        want = vers.split(".")[0]
        vv = None
        vprops, _ = read_props(os.path.join(vendor, "build.prop"))
        vv = vprops.get("ro.vndk.version") or want
        if vv in vndk_present:
            R.add("PASS", "vndk-apex", "com.android.vndk.v%s present for vendor (ro.vndk.version=%s)" % (vv, vv))
        else:
            R.add("FAIL", "vndk-apex",
                  "vendor needs VNDK v%s but com.android.vndk.v%s.apex is missing from system/system_ext apex dirs" % (vv, vv),
                  "copy it from a working base (user asset apex.zip) into system_ext/apex, root:root 0644")
        extra = sorted(set(vndk_present) - {vv})
        if extra:
            R.add("INFO", "vndk-apex", "extra VNDK APEXes (%s) cost space; research notes delete them once v%s is verified" %
                  (", ".join("v" + e for e in extra), vv))
    names = [n for n, _ in wifi]
    if any(n.startswith("com.google.android.wifi") for n in names) and any(n == "com.android.wifi" for n in names):
        R.add("WARN", "wifi-apex", "both com.android.wifi and com.google.android.wifi* APEX present: conflicting Wi-Fi modules",
              "keep exactly one (research notes: copy com.android.wifi.apex, delete com.google.android.wifi_compressed.apex)")

    # ------------------------------------------------------------------ 5 VINTF
    target = None
    if vendor:
        vm = find_first([os.path.join(vendor, "etc", "vintf", "manifest.xml")])
        if vm:
            try:
                root = ET.parse(vm).getroot()
                target = root.get("target-level")
                nh = len(root.findall("hal"))
                R.add("INFO", "vintf", "vendor manifest: target-level=%s, %d <hal> entries" % (target, nh))
            except ET.ParseError as e:
                R.add("WARN", "vintf", "vendor manifest does not parse: %s" % e)
        else:
            R.add("WARN", "vintf", "vendor/etc/vintf/manifest.xml not found")
    # HIDL HALs in the old vendor need hwservicemanager from the *system* side
    if vendor and vm:
        try:
            hidl = [h for h in ET.parse(vm).getroot().findall("hal") if h.get("format") == "hidl"]
        except ET.ParseError:
            hidl = []
        if hidl:
            hwsm = [os.path.join(sysroot, "bin", "hwservicemanager"), os.path.join(d["system"], "bin", "hwservicemanager")]
            if any(os.path.lexists(x) for x in hwsm):
                R.add("PASS", "hidl", "hwservicemanager present for the vendor's %d HIDL HALs" % len(hidl))
            else:
                R.add("WARN", "hidl", "vendor declares %d HIDL HALs but system has no bin/hwservicemanager - they cannot register" % len(hidl),
                      "copy hwservicemanager (+ its .rc and libs) from a ROM that boots on this vendor, or verify the reference port ships it")
    fcm_levels = set()
    for base in (sysroot, d.get("system_ext"), d.get("product")):
        if not base:
            continue
        vd = os.path.join(base, "etc", "vintf")
        if os.path.isdir(vd):
            for f in os.listdir(vd):
                if f.startswith("compatibility_matrix") and f.endswith(".xml"):
                    try:
                        r = ET.parse(os.path.join(vd, f)).getroot()
                        lv = r.get("level")
                        if lv:
                            fcm_levels.add(lv)
                    except ET.ParseError:
                        pass
    if fcm_levels:
        R.add("INFO", "vintf", "framework compatibility-matrix levels shipped: %s" % ", ".join(sorted(fcm_levels, key=lambda x: int(x) if x.isdigit() else 0)))
        if target and target not in fcm_levels:
            R.add("WARN", "vintf",
                  "vendor target-level %s has no matching framework matrix (levels: %s). Expect VINTF/HAL registration problems." %
                  (target, ", ".join(sorted(fcm_levels))),
                  "compare with the working reference port's system/etc/vintf and system_ext/etc/vintf")

    # ------------------------------------------------------------------ 6 init services
    trees = {"/system/": sysroot, "/system_ext/": d.get("system_ext"), "/product/": d.get("product"),
             "/vendor/": vendor, "/odm/": d.get("odm")}
    for n, p in d["my"].items():
        trees["/%s/" % n] = p
    rc_dirs = []
    for base in (sysroot, d.get("system_ext"), d.get("product"), vendor, d.get("odm")):
        if base:
            for sub in ("etc/init", "etc/init/hw"):
                p = os.path.join(base, sub)
                if os.path.isdir(p):
                    rc_dirs.append(p)
    for p in d["my"].values():
        q = os.path.join(p, "etc", "init")
        if os.path.isdir(q):
            rc_dirs.append(q)
    services = []
    for rd in rc_dirs:
        for f in sorted(os.listdir(rd)):
            if f.endswith(".rc"):
                services.extend(parse_rc_services(os.path.join(rd, f)))
    crit = [s for s in services if s["critical"]]
    R.add("INFO", "init", "%d services parsed, %d marked critical" % (len(services), len(crit)))
    missing_crit, missing_other = [], []
    for s in services:
        exe = s["exe"]
        base = None
        for pref, root in trees.items():
            if exe.startswith(pref) and root:
                base = (pref, root)
                break
        if not base:
            continue
        rel = exe[len(base[0]):]
        if not os.path.lexists(os.path.join(base[1], rel)):
            (missing_crit if s["critical"] else missing_other).append(s)
    for s in missing_crit[:a.max_services]:
        R.add("FAIL", "init-critical", "critical service '%s' -> %s does not exist (%s). Crash loop => init aborts (panic/fastboot)." %
              (s["name"], s["exe"], os.path.basename(s["src"])),
              "ship the binary, delete the service block, or drop 'critical'")
    nondisabled = [s for s in missing_other if not s["disabled"]]
    if nondisabled:
        sample = ", ".join("%s(%s)" % (s["name"], os.path.basename(s["exe"])) for s in nondisabled[:a.max_services])
        R.add("WARN", "init-services", "%d non-critical services point at missing binaries (harmless log spam unless a boot-critical class waits on them): %s" %
              (len(nondisabled), sample))
    oplus_hw = [s for s in services if re.search(r"vendor\.oplus|oplus\.hardware|vendor\.oppo", s["exe"])]
    if oplus_hw:
        R.add("INFO", "init-oplus", "%d services reference OPLUS vendor HAL binaries (donor SoC); they cannot run on sweet's vendor: %s" %
              (len(oplus_hw), ", ".join(s["name"] for s in oplus_hw[:12])),
              "disable them (add 'disabled' / remove block) unless sweet's vendor provides the binary")

    # ------------------------------------------------------------------ 7 size
    parts = {"system": d["system"], "system_ext": d.get("system_ext"), "product": d.get("product"),
             "vendor": vendor, "odm": d.get("odm")}
    for n, p in d["my"].items():
        if n not in merged:
            parts[n] = p
    total = 0
    lines = []
    for n, p in parts.items():
        if p and os.path.isdir(p):
            b, fcount, _, _ = tree_size(p)
            total += b
            lines.append("%s=%s" % (n, human(b)))
    est = int(total * 1.04)
    if lines:
        R.add("INFO", "size", "apparent tree sizes: %s | total %s, ~%s as ext4 (+4%%) vs group max %s" %
              (", ".join(lines), human(total), human(est), human(SUPER_GROUP_MAX)))
        if est > SUPER_GROUP_MAX:
            R.add("FAIL", "size", "estimated ext4 total exceeds the dynamic group limit by %s" % human(est - SUPER_GROUP_MAX),
                  "debloat (scripts/debloat_plan.py), drop my_stock apps, or use compressed EROFS if the kernel supports it")
        else:
            R.add("PASS", "size", "estimated ext4 total fits the dynamic group (headroom %s)" % human(SUPER_GROUP_MAX - est))

    # owner-decision gate reminder
    dec_candidates = [os.path.join(a.project, "FEATURE_DECISIONS.md")] if a.project else []
    if not any(os.path.exists(x) for x in dec_candidates):
        R.add("INFO", "owner-gate", "no FEATURE_DECISIONS.md next to the project: before debloating or disabling features run "
              "scripts/feature_inventory.py and ASK the owner what to keep / remove / replace (camera, AI features, connectivity...)")
    else:
        from portlib import load_decisions, pending_decisions
        pend = pending_decisions(load_decisions(dec_candidates[0]))
        R.add("WARN" if pend else "PASS", "owner-gate", "FEATURE_DECISIONS.md: %s" % (("%d undecided: %s" % (len(pend), ", ".join(pend))) if pend else "all rows answered"))

    print(R.to_json() if a.json else R.render())
    sys.exit(2 if R.counts()["FAIL"] else 0)


if __name__ == "__main__":
    main()
