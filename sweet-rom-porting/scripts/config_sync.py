#!/usr/bin/env python3
"""config_sync.py - keep fs_config / file_contexts in step with the files you added or deleted.

Why this matters (the #1 silent killer of on-phone porting): ROM kitchens (DNA, MIO-KITCHEN, ...) pack an
image from a folder PLUS two side files - <part>_fs_config (owner/group/mode) and <part>_file_contexts
(SELinux label). A file you add with MT Manager is NOT in those files, so it is packed with a default
owner/mode and a default (often wrong) label. Wrong label on an APEX, a HAL or an init rc = denied = boot stall.

Format assumed (matches DNA's merge plugin):
  fs_config   : "<part>/<relpath> <uid> <gid> <0mode>"            e.g. "system/system/apex/x.apex 0 0 0644"
  file_contexts: "/<part>/<relpath> <selinux-label>"               e.g. "/system/system/apex/x.apex u:object_r:system_file:s0"
Check the first lines of YOUR config files and use --fs-prefix / --ctx-prefix if they differ.

Usage:
  python3 config_sync.py --tree DNA/system --part system --fs-config DNA/config/system_fs_config \
                         --contexts DNA/config/system_file_contexts            # report only
  ... add --apply to append missing entries (a .bak copy is written first), --prune to list stale entries
"""
import argparse
import os
import shutil
import sys

DEFAULT_CTX = "u:object_r:system_file:s0"


def load_cfg(path):
    entries = {}
    order = []
    if path and os.path.exists(path):
        with open(path, errors="replace") as f:
            for line in f:
                s = line.rstrip("\n")
                if not s.strip():
                    continue
                key = s.split()[0]
                entries[key] = s
                order.append(key)
    return entries, order


def guess_mode(rel, is_dir, is_exec):
    parts = rel.split("/")
    if is_dir:
        return (0, 0, 0o755)
    if "bin" in parts or "xbin" in parts:
        return (0, 2000, 0o755)
    if is_exec:
        return (0, 0, 0o755)
    return (0, 0, 0o644)


def main():
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument("--tree", required=True)
    ap.add_argument("--part", required=True, help="partition name used as path prefix, e.g. system, product, my_product")
    ap.add_argument("--fs-config", required=True)
    ap.add_argument("--contexts", required=True)
    ap.add_argument("--fs-prefix", help="override fs_config prefix (default '<part>')")
    ap.add_argument("--ctx-prefix", help="override contexts prefix (default '/<part>')")
    ap.add_argument("--default-ctx", default=DEFAULT_CTX)
    ap.add_argument("--apply", action="store_true")
    ap.add_argument("--prune", action="store_true", help="also report entries whose file no longer exists")
    a = ap.parse_args()

    fsp = a.fs_prefix if a.fs_prefix is not None else a.part
    cxp = a.ctx_prefix if a.ctx_prefix is not None else "/" + a.part
    fs, fs_order = load_cfg(a.fs_config)
    cx, cx_order = load_cfg(a.contexts)
    present_fs, present_cx = set(), set()
    new_fs, new_cx = [], []

    def ctx_for(rel):
        # inherit the label of the closest labelled parent directory
        parts = rel.split("/")
        for i in range(len(parts) - 1, 0, -1):
            key = cxp + "/" + "/".join(parts[:i])
            if key in cx:
                return cx[key].split(None, 1)[1].strip()
        return a.default_ctx

    for dp, dns, fns in os.walk(a.tree, followlinks=False):
        rel_dir = os.path.relpath(dp, a.tree)
        for name in dns + fns:
            full = os.path.join(dp, name)
            rel = name if rel_dir == "." else rel_dir + "/" + name
            is_dir = os.path.isdir(full) and not os.path.islink(full)
            is_exec = os.access(full, os.X_OK) and not is_dir
            fkey = (fsp + "/" + rel) if fsp else rel
            ckey = cxp + "/" + rel
            present_fs.add(fkey)
            present_cx.add(ckey)
            if fkey not in fs:
                uid, gid, mode = guess_mode(rel, is_dir, is_exec)
                new_fs.append("%s %d %d %04o" % (fkey, uid, gid, mode))
            if ckey not in cx:
                new_cx.append("%s %s" % (ckey, ctx_for(rel)))

    stale_fs = [k for k in fs_order if k not in present_fs and k.startswith(fsp + "/")] if a.prune else []
    stale_cx = [k for k in cx_order if k not in present_cx and k.startswith(cxp + "/") and "(" not in k and "?" not in k] if a.prune else []

    print("tree entries: %d | fs_config known: %d | contexts known: %d" % (len(present_fs), len(fs), len(cx)))
    print("MISSING in fs_config : %d" % len(new_fs))
    for l in new_fs[:25]:
        print("   +", l)
    print("MISSING in contexts  : %d" % len(new_cx))
    for l in new_cx[:25]:
        print("   +", l)
    if a.prune:
        print("STALE fs_config entries: %d  STALE context entries: %d" % (len(stale_fs), len(stale_cx)))
    if len(new_fs) > 25 or len(new_cx) > 25:
        print("   (only first 25 shown)")
    if a.apply and (new_fs or new_cx):
        for p, lines in ((a.fs_config, new_fs), (a.contexts, new_cx)):
            if lines:
                shutil.copyfile(p, p + ".bak")
                with open(p, "a") as f:
                    if os.path.getsize(p) and not open(p, "rb").read().endswith(b"\n"):
                        f.write("\n")
                    f.write("\n".join(lines) + "\n")
        print("applied. backups: *.bak")
    elif new_fs or new_cx:
        print("dry run: re-run with --apply to append (review labels first: APEX/HAL/init files may need specific labels)")
        sys.exit(2)


if __name__ == "__main__":
    main()
