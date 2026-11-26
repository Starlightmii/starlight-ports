#!/usr/bin/env python3
"""needed_check.py - find vendor binaries/libs whose DT_NEEDED libraries cannot be found.

This is the offline equivalent of the DNA 'Search vendor dependencies (objdump)' plugin, but it
actually resolves the names. A vendor HAL whose NEEDED library is missing dies with
'CANNOT LINK EXECUTABLE' at start; if it is a boot-critical HAL (graphics, keymaster, servicemanager
helpers) the whole boot stalls or init aborts (panic/fastboot).

Lenient mode (default): a library counts as present if the file exists in ANY searched directory.
Strict mode (--apex-libs DIR given): vendor code may only resolve against vendor/odm libs, the given
VNDK/LL-NDK directories and the built-in bionic set (this mimics linker namespace rules much better).

Usage:
  python3 needed_check.py --vendor V [--odm O] [--system SYSROOT] [--system-ext SE] [--product P]
                          [--apex-libs DIR_WITH_vndk_lib64] [--only-hw] [--json]
"""
import argparse
import json
import os
import sys

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from portlib import elf_needed  # noqa: E402

BIONIC = {"libc.so", "libm.so", "libdl.so", "ld-android.so", "libdl_android.so", "libc++.so"}  # libc++ is LL/VNDK-SP too
LLNDK = {"liblog.so", "libnativewindow.so", "libvndksupport.so", "libandroid_net.so", "libvulkan.so", "libEGL.so",
         "libGLESv1_CM.so", "libGLESv2.so", "libGLESv3.so", "libsync.so", "libmediandk.so", "libneuralnetworks.so",
         "libRS.so", "libOpenCL.so", "libclang_rt.ubsan_standalone-aarch64-android.so", "libbinder_ndk.so",
         "libcgrouprc.so"}


def libdirs(root):
    out = []
    if root:
        for sub in ("lib64", "lib", "lib64/hw", "lib/hw", "lib64/egl", "lib/egl", "lib64/vndk", "lib/vndk"):
            p = os.path.join(root, sub)
            if os.path.isdir(p):
                out.append(p)
    return out


def index_names(dirs):
    names = set()
    for d in dirs:
        try:
            names.update(os.listdir(d))
        except OSError:
            pass
    return names


def main():
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument("--vendor", required=True)
    ap.add_argument("--odm"), ap.add_argument("--system"), ap.add_argument("--system-ext", dest="system_ext")
    ap.add_argument("--product")
    ap.add_argument("--apex-libs", action="append", default=[], help="dir(s) holding unpacked VNDK/runtime lib64 (strict mode)")
    ap.add_argument("--only-hw", action="store_true", help="only bin/hw and lib*/hw")
    ap.add_argument("--json", action="store_true")
    a = ap.parse_args()

    strict = bool(a.apex_libs)
    vdirs = libdirs(a.vendor) + libdirs(a.odm)
    extra = list(a.apex_libs)
    sysdirs = libdirs(a.system) + libdirs(a.system_ext) + libdirs(a.product)
    have = index_names(vdirs + extra)
    if not strict:
        have |= index_names(sysdirs)
    have |= BIONIC
    if strict:
        have |= {x for x in LLNDK}

    targets = []
    subs = ["bin/hw", "lib64/hw", "lib/hw"] if a.only_hw else ["bin", "bin/hw", "lib64", "lib", "lib64/hw", "lib/hw", "lib64/egl", "lib/egl"]
    for sub in subs:
        p = os.path.join(a.vendor, sub)
        if os.path.isdir(p):
            for f in sorted(os.listdir(p)):
                fp = os.path.join(p, f)
                if os.path.isfile(fp) and not os.path.islink(fp):
                    targets.append(fp)
    problems = {}
    scanned = 0
    for fp in targets:
        need = elf_needed(fp)
        if need is None:
            continue
        scanned += 1
        miss = [n for n in need if n not in have]
        if miss:
            problems[os.path.relpath(fp, a.vendor)] = miss
    bylib = {}
    for f, miss in problems.items():
        for m in miss:
            bylib.setdefault(m, []).append(f)
    if a.json:
        print(json.dumps({"scanned": scanned, "strict": strict, "missing_by_lib": bylib}, indent=2))
        return
    print("scanned %d ELF files (%s mode)" % (scanned, "STRICT" if strict else "lenient"))
    if not bylib:
        print("OK: every DT_NEEDED name resolved")
        return
    print("MISSING libraries (%d distinct):" % len(bylib))
    for lib, users in sorted(bylib.items(), key=lambda kv: -len(kv[1])):
        print("  %-40s needed by %d file(s), e.g. %s" % (lib, len(users), ", ".join(users[:3])))
    print("\nFix: copy the library from the base ROM that works (VNDK APEX / vendor / system), or add the right VNDK APEX.")
    sys.exit(2)


if __name__ == "__main__":
    main()
