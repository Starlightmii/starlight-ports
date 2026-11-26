#!/usr/bin/env python3
"""bootimg_info.py - read an Android boot image (header v0-v4), show cmdline, list ramdisk files, patch cmdline.

Why: (1) the reference port's boot.img tells you HOW it expects system to be mounted (fstab inside the
ramdisk) - system at '/' (system-as-root) or '/system'; (2) kernel cmdline tokens read by AOSP init's fatal path
(reboot_utils.cpp). They only matter on init builds that install the fatal-reboot signal handler (development builds):
  androidboot.init_fatal_reboot_target=recovery   -> init failures land in recovery (adb works!) instead of bootloader/panic
  androidboot.init_fatal_panic=true               -> init failure writes 'c' to sysrq (kernel crash with stack for pstore)
  androidboot.selinux=permissive                  -> honoured only by userdebug/eng init builds
On a user-build init (ColorOS/HOS4/Axion) these tokens are expected to change nothing: test, do not assume.

Usage:
  python3 bootimg_info.py boot.img                         # header + cmdline
  python3 bootimg_info.py boot.img --ls                    # also list ramdisk files (gzip ramdisks; lz4/zstd need CLI)
  python3 bootimg_info.py boot.img --cat fstab             # print ramdisk files whose name contains 'fstab'
  python3 bootimg_info.py boot.img --extract OUTDIR        # write kernel/ramdisk/dtb for inspection
  python3 bootimg_info.py boot.img --add-cmdline "androidboot.init_fatal_reboot_target=recovery" --out boot_dbg.img
"""
import argparse
import gzip
import io
import os
import struct
import subprocess
import sys

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from portlib import sniff_bytes  # noqa: E402


def cstr(b):
    return b.split(b"\x00", 1)[0].decode("utf-8", "replace")


def parse(buf):
    if buf[:8] != b"ANDROID!":
        raise SystemExit("not an Android boot image (no ANDROID! magic)")
    ver = struct.unpack_from("<I", buf, 40)[0]
    h = {"version": ver}
    if ver <= 2:
        (h["kernel_size"], h["kernel_addr"], h["ramdisk_size"], h["ramdisk_addr"], h["second_size"],
         h["second_addr"], h["tags_addr"], h["page_size"]) = struct.unpack_from("<8I", buf, 8)
        h["os_version"] = struct.unpack_from("<I", buf, 44)[0]
        h["name"] = cstr(buf[48:64])
        h["cmdline"] = cstr(buf[64:576])
        h["extra_cmdline"] = cstr(buf[608:1632])
        h["cmdline_off"], h["cmdline_max"] = 64, 512
        h["extra_off"], h["extra_max"] = 608, 1024
        h["recovery_dtbo_size"] = h["dtb_size"] = 0
        if ver >= 1:
            h["recovery_dtbo_size"] = struct.unpack_from("<I", buf, 1632)[0]
            h["header_size"] = struct.unpack_from("<I", buf, 1644)[0]
        if ver >= 2:
            h["dtb_size"] = struct.unpack_from("<I", buf, 1648)[0]
        ps = h["page_size"]
        n = lambda sz: (sz + ps - 1) // ps * ps
        off = ps
        h["kernel_off"] = off
        off += n(h["kernel_size"])
        h["ramdisk_off"] = off
        off += n(h["ramdisk_size"])
        h["second_off"] = off
        off += n(h["second_size"])
        if ver >= 1:
            h["rdtbo_off"] = off
            off += n(h["recovery_dtbo_size"])
        if ver >= 2:
            h["dtb_off"] = off
            off += n(h["dtb_size"])
    else:
        h["kernel_size"], h["ramdisk_size"], h["os_version"], h["header_size"] = struct.unpack_from("<4I", buf, 8)
        h["page_size"] = 4096
        h["cmdline"] = cstr(buf[44:44 + 1536])
        h["extra_cmdline"] = ""
        h["cmdline_off"], h["cmdline_max"] = 44, 1536
        h["extra_off"], h["extra_max"] = 0, 0
        ps = 4096
        n = lambda sz: (sz + ps - 1) // ps * ps
        h["kernel_off"] = ps
        h["ramdisk_off"] = ps + n(h["kernel_size"])
        if ver == 4:
            h["signature_size"] = struct.unpack_from("<I", buf, 1580)[0]
    return h


def os_version_str(v):
    if not v:
        return "0"
    a, b, c = (v >> 25) & 0x7F, (v >> 18) & 0x7F, (v >> 11) & 0x7F
    y, m = ((v >> 4) & 0x7F) + 2000, v & 0xF
    return "%d.%d.%d patch %d-%02d" % (a, b, c, y, m)


def cpio_list(data):
    out, i = {}, 0
    while i + 110 <= len(data):
        if data[i:i + 6] not in (b"070701", b"070702"):
            break
        f = lambda k: int(data[i + 6 + 8 * k:i + 14 + 8 * k], 16)
        mode, filesize, namesize = f(1), f(6), f(11)
        name = data[i + 110:i + 110 + namesize - 1].decode("utf-8", "replace")
        start = (i + 110 + namesize + 3) & ~3
        body = data[start:start + filesize]
        if name == "TRAILER!!!":
            break
        out[name] = (mode, body)
        i = (start + filesize + 3) & ~3
    return out


def decompress(rd):
    kind, _ = sniff_bytes(rd[:64])
    if kind == "gzip":
        return gzip.decompress(rd)
    cmd = {"lz4-frame": ["lz4", "-dc"], "zstd": ["zstd", "-dc"], "xz": ["xz", "-dc"]}.get(kind)
    if kind == "cpio-newc":
        return rd
    if cmd:
        try:
            return subprocess.run(cmd, input=rd, stdout=subprocess.PIPE, check=True).stdout
        except (OSError, subprocess.CalledProcessError) as e:
            raise SystemExit("need CLI '%s' to read this ramdisk (%s)" % (cmd[0], e))
    raise SystemExit("unknown ramdisk compression: %s" % kind)


def main():
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument("img")
    ap.add_argument("--ls", action="store_true")
    ap.add_argument("--cat", metavar="SUBSTR")
    ap.add_argument("--extract", metavar="DIR")
    ap.add_argument("--add-cmdline", metavar="ARGS")
    ap.add_argument("--out")
    a = ap.parse_args()
    buf = open(a.img, "rb").read()
    h = parse(buf)
    print("header_version : %d" % h["version"])
    print("os_version     : %s" % os_version_str(h["os_version"]))
    print("page_size      : %d" % h["page_size"])
    print("kernel         : %d bytes @ %#x" % (h["kernel_size"], h["kernel_off"]))
    print("ramdisk        : %d bytes @ %#x" % (h["ramdisk_size"], h["ramdisk_off"]))
    if h["version"] == 2:
        print("dtb            : %d bytes @ %#x" % (h["dtb_size"], h["dtb_off"]))
    if h["version"] >= 1 and h["version"] <= 2 and h["recovery_dtbo_size"]:
        print("recovery_dtbo  : %d bytes" % h["recovery_dtbo_size"])
    print("cmdline        : %s" % h["cmdline"])
    if h["extra_cmdline"]:
        print("extra_cmdline  : %s" % h["extra_cmdline"])
    print("size on disk   : %d bytes (partition limit 134217728)" % len(buf))
    if buf[-64:-60] == b"AVBf":
        print("AVB footer     : present (hash footer at end of image)")
    rd = buf[h["ramdisk_off"]:h["ramdisk_off"] + h["ramdisk_size"]]
    print("ramdisk format : %s" % sniff_bytes(rd[:64])[0])
    full = h["cmdline"] + " " + h.get("extra_cmdline", "")
    for k, why in (("androidboot.init_fatal_reboot_target", "fatal target, dev-build init only (default bootloader)"),
                   ("androidboot.selinux", "SELinux mode token (user-build init ignores permissive)"),
                   ("skip_initramfs", "system-as-root style boot"), ("root=", "kernel root device")):
        print("  %-38s %s" % (k, "PRESENT" if k in full else "absent  (%s)" % why))

    if a.extract:
        os.makedirs(a.extract, exist_ok=True)
        open(os.path.join(a.extract, "kernel"), "wb").write(buf[h["kernel_off"]:h["kernel_off"] + h["kernel_size"]])
        open(os.path.join(a.extract, "ramdisk.cpio.cmp"), "wb").write(rd)
        if h["version"] == 2 and h["dtb_size"]:
            open(os.path.join(a.extract, "dtb"), "wb").write(buf[h["dtb_off"]:h["dtb_off"] + h["dtb_size"]])
        print("extracted to", a.extract)
    if a.ls or a.cat:
        files = cpio_list(decompress(rd))
        if a.ls:
            for n, (mode, body) in sorted(files.items()):
                print("  %06o %8d %s" % (mode, len(body), n))
        if a.cat:
            for n, (mode, body) in sorted(files.items()):
                if a.cat in n and (mode & 0o170000) == 0o100000:
                    print("\n===== %s =====" % n)
                    print(body.decode("utf-8", "replace"))
    if a.add_cmdline:
        if not a.out:
            raise SystemExit("--add-cmdline needs --out FILE (the original is never modified)")
        add = a.add_cmdline.strip()
        cur = h["cmdline"]
        new = (cur + " " + add).strip()
        b = bytearray(buf)
        if len(new.encode()) < h["cmdline_max"]:
            b[h["cmdline_off"]:h["cmdline_off"] + h["cmdline_max"]] = new.encode().ljust(h["cmdline_max"], b"\x00")
        elif h["extra_max"] and len((h.get("extra_cmdline", "") + " " + add).strip().encode()) < h["extra_max"]:
            e = (h.get("extra_cmdline", "") + " " + add).strip()
            b[h["extra_off"]:h["extra_off"] + h["extra_max"]] = e.encode().ljust(h["extra_max"], b"\x00")
        else:
            raise SystemExit("cmdline field full")
        open(a.out, "wb").write(bytes(b))
        print("wrote %s (cmdline field patched in place; sizes/offsets unchanged)." % a.out)
        print("NOTE: if the image carries an AVB footer/vbmeta hash, verification must be off (vbmeta flags 3) or the bootloader may refuse it.")


if __name__ == "__main__":
    main()
