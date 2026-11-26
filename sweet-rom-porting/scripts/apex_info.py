#!/usr/bin/env python3
"""apex_info.py - show name/version/payload-filesystem of .apex/.capex files.

Why: VNDK APEXes must (a) exist for the vendor's ro.vndk.version, (b) use a payload the kernel can
mount (ext4 is safe on sweet's 4.14 kernel), (c) be owned root:root mode 0644 with the right SELinux label.

Usage:
    python3 apex_info.py path/to/apex_dir_or_file [...]
"""
import os
import sys

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from portlib import apex_info, human  # noqa: E402


def main():
    if len(sys.argv) < 2:
        print(__doc__)
        sys.exit(1)
    files = []
    for p in sys.argv[1:]:
        if os.path.isdir(p):
            for dp, _, fs in os.walk(p):
                files += [os.path.join(dp, f) for f in fs if f.endswith((".apex", ".capex"))]
        else:
            files.append(p)
    for f in sorted(files):
        i = apex_info(f)
        mode = ""
        try:
            mode = oct(os.stat(f).st_mode & 0o7777)
        except OSError:
            pass
        print("%-48s %10s name=%-34s ver=%-4s payload=%-8s mode=%s %s" % (
            os.path.basename(f), human(i.get("size", 0)), i.get("name"), i.get("version"),
            i.get("payload_fs"), mode, "(CAPEX: compressed, needs /data to decompress)" if i.get("compressed_capex") else ""))
        if i.get("payload_fs") == "erofs":
            print("    WARNING: EROFS payload - kernel needs EROFS support or apexd-bootstrap fails (init fatal -> fastboot)")
        if not i.get("ok"):
            print("    ERROR:", i.get("error"))


if __name__ == "__main__":
    main()
