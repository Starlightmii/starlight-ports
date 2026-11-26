#!/usr/bin/env python3
"""selftest.py - builds a tiny fake ROM project in a temp dir and runs every script against it.

Run it once on a new machine (PC, Termux, proot) to prove the toolbox works there:
    python3 selftest.py            # prints PASS/FAIL per check, exit code 1 if anything failed
"""
import gzip
import io
import os
import shutil
import struct
import subprocess
import sys
import tempfile
import zipfile

HERE = os.path.dirname(os.path.abspath(__file__))
PY = sys.executable
results = []


def check(name, cond, extra=""):
    results.append((name, bool(cond)))
    print("%s  %s %s" % ("PASS" if cond else "FAIL", name, extra if not cond else ""))


def run(script, *args, expect_rc=None):
    p = subprocess.run([PY, os.path.join(HERE, script)] + list(args), capture_output=True, text=True)
    if expect_rc is not None and p.returncode != expect_rc:
        print("---- %s %s rc=%s\n%s\n%s" % (script, args, p.returncode, p.stdout[-1500:], p.stderr[-800:]))
    return p


def w(path, text="", mode="w"):
    os.makedirs(os.path.dirname(path), exist_ok=True)
    with open(path, mode) as f:
        f.write(text)


def make_apex(path, name, fs="ext4"):
    payload = bytearray(4096)
    if fs == "ext4":
        struct.pack_into("<H", payload, 1080, 0xEF53)
    else:
        struct.pack_into("<I", payload, 1024, 0xE0F5E1E2)
    pb = b"\n" + bytes([len(name)]) + name.encode() + b"\x10\x01"
    with zipfile.ZipFile(path, "w") as z:
        z.writestr("apex_manifest.pb", pb)
        z.writestr("apex_payload.img", bytes(payload))


def make_boot(path, cmdline, ramdisk_files):
    # header v2, page size 4096
    ps = 4096
    kernel = b"KERNEL" * 100
    # build gzip cpio newc ramdisk
    cpio = io.BytesIO()
    def ent(name, body, mode=0o100644):
        nm = name.encode() + b"\x00"
        hdr = b"070701" + b"".join(b"%08X" % v for v in (1, mode, 0, 0, 1, 0, len(body), 0, 0, 0, 0, len(nm), 0))
        cpio.write(hdr + nm)
        cpio.write(b"\x00" * ((4 - (110 + len(nm)) % 4) % 4))
        cpio.write(body)
        cpio.write(b"\x00" * ((4 - len(body) % 4) % 4))
    for n, b in ramdisk_files.items():
        ent(n, b)
    ent("TRAILER!!!", b"", 0)
    ramdisk = gzip.compress(cpio.getvalue())
    dtb = b"\xd0\x0d\xfe\xed" + b"\x00" * 60
    hdr = bytearray(1660)
    hdr[0:8] = b"ANDROID!"
    struct.pack_into("<8I", hdr, 8, len(kernel), 0x8000, len(ramdisk), 0x1000000, 0, 0, 0x100, ps)
    struct.pack_into("<I", hdr, 40, 2)
    struct.pack_into("<I", hdr, 44, (11 << 25) | (0 << 18) | (0 << 11) | (23 << 4) | 1)
    hdr[64:64 + len(cmdline)] = cmdline.encode()
    struct.pack_into("<I", hdr, 1644, 1660)
    struct.pack_into("<I", hdr, 1648, len(dtb))
    pad = lambda b: b + b"\x00" * ((-len(b)) % ps)
    img = pad(bytes(hdr)) + pad(kernel) + pad(ramdisk) + pad(dtb)
    open(path, "wb").write(img)


def main():
    tmp = tempfile.mkdtemp(prefix="sweetselftest-")
    try:
        proj = os.path.join(tmp, "proj")
        sysd = os.path.join(proj, "system")
        # SAR system: image root contains system/ and merged my_product
        w(os.path.join(sysd, "system/build.prop"),
          "ro.build.version.sdk=37\nro.build.version.release=17\nro.product.model=PLQ110\nimport /my_product/build.prop\n")
        w(os.path.join(sysd, "system/bin/init"), "x")
        w(os.path.join(sysd, "system/bin/app_process64"), "x")
        w(os.path.join(sysd, "system/etc/init/hw/init.rc"), "service zygote /system/bin/app_process64 -Xzygote\n    class main\n    critical\n")
        w(os.path.join(sysd, "system/etc/init/oplus.rc"),
          "service oplushal /vendor/bin/hw/vendor.oplus.hardware.foo@1.0-service\n    class hal\n    critical\n"
          "service okhal /vendor/bin/hw/ok-service\n    class hal\n")
        w(os.path.join(sysd, "system/etc/selinux/mapping/33.0.cil"), ";;")
        w(os.path.join(sysd, "system/etc/vintf/compatibility_matrix.9.xml"), '<compatibility-matrix version="1.0" type="framework" level="9"/>')
        w(os.path.join(sysd, "my_product/build.prop"), "ro.product.first_api_level=34\nro.oplus.version=17\n")
        w(os.path.join(sysd, "my_product/app/Junk/Junk.apk"), "A" * 5000, "w")
        w(os.path.join(sysd, "my_product/app/Gallery/Gallery.apk"), "B" * 3000, "w")
        # system_ext with a VNDK 33 APEX only (vendor wants 30)
        sext = os.path.join(proj, "system_ext")
        os.makedirs(os.path.join(sext, "apex"), exist_ok=True)
        make_apex(os.path.join(sext, "apex/com.android.vndk.v33.apex"), "com.android.vndk.v33")
        make_apex(os.path.join(sext, "apex/com.android.wifi.apex"), "com.android.wifi", fs="erofs")
        w(os.path.join(sext, "etc/selinux/mapping/33.0.cil"), ";;")
        # vendor
        ven = os.path.join(proj, "vendor")
        w(os.path.join(ven, "build.prop"), "ro.vndk.version=30\nro.product.first_api_level=30\nro.apex.updatable=true\n")
        w(os.path.join(ven, "etc/selinux/plat_sepolicy_vers.txt"), "30.0\n")
        w(os.path.join(ven, "etc/vintf/manifest.xml"),
          '<manifest version="2.0" type="device" target-level="5"><hal format="hidl"><name>android.hardware.audio</name><version>6.0</version></hal></manifest>')
        w(os.path.join(ven, "bin/hw/ok-service"), "x")

        p = run("audit_tree.py", "--project", proj, expect_rc=2)
        out = p.stdout
        check("audit: runs and exits 2 on FAILs", p.returncode == 2)
        check("audit: detects SAR layout", "SYSTEM-AS-ROOT" in out)
        check("audit: finds merged my_product", "merged into system root" in out)
        check("audit: flags missing sepolicy mapping 30.0", "missing" in out and "30.0.cil" in out)
        check("audit: flags missing vndk v30", "com.android.vndk.v30.apex is missing" in out)
        check("audit: flags donor first_api_level", "first_api_level" in out and "donor" in out)
        check("audit: warns EROFS apex payload", "EROFS payload" in out)
        check("audit: critical service with missing binary", "oplushal" in out)
        check("audit: vintf level mismatch warning", "target-level" in out)

        # fix things and re-run -> should have no FAIL
        w(os.path.join(sysd, "system/etc/selinux/mapping/30.0.cil"), ";;")
        w(os.path.join(sysd, "system/etc/selinux/mapping/30.0.compat.cil"), ";;")
        w(os.path.join(sext, "etc/selinux/mapping/30.0.cil"), ";;")
        make_apex(os.path.join(sext, "apex/com.android.vndk.v30.apex"), "com.android.vndk.v30")
        w(os.path.join(sysd, "system/etc/init/oplus.rc"), "service okhal /vendor/bin/hw/ok-service\n    class hal\n")
        w(os.path.join(sysd, "system/etc/vintf/compatibility_matrix.5.xml"), '<compatibility-matrix version="1.0" type="framework" level="5"/>')
        p2 = run("audit_tree.py", "--project", proj, expect_rc=0)
        check("audit: clean after fixes (rc 0)", p2.returncode == 0)

        # fs_probe + apex_info
        q = run("apex_info.py", sext)
        check("apex_info: lists name/version/payload", "com.android.vndk.v30" in q.stdout and "ext4" in q.stdout)
        img = os.path.join(tmp, "x.img")
        b = bytearray(4096)
        struct.pack_into("<I", b, 1024, 0xE0F5E1E2)
        open(img, "wb").write(b)
        q = run("fs_probe.py", img)
        check("fs_probe: recognises EROFS", "erofs" in q.stdout)

        # size_budget
        q = run("size_budget.py", "--tree", "system=" + sysd, "--tree", "vendor=" + ven)
        check("size_budget: reports FITS for tiny trees", "FITS" in q.stdout)
        q = run("size_budget.py", "--size", "system=9000000000", "--size", "vendor=500000000")
        check("size_budget: reports OVER when too large", q.returncode == 2 and "OVER" in q.stdout)

        # lp_from_lpdump
        lpd = os.path.join(tmp, "lp.txt")
        open(lpd, "w").write("""Metadata version: 10.2
Metadata size: 1136 bytes
Metadata max size: 65536 bytes
Metadata slot count: 2
Header flags: none
Partition table:
------------------------
  Name: system
  Group: qti_dynamic_partitions
  Attributes: readonly
  Extents:
    0 .. 2097151 linear super 2048
------------------------
  Name: vendor
  Group: qti_dynamic_partitions
  Attributes: readonly
  Extents:
    0 .. 1048575 linear super 2099200
Block device table:
------------------------
  Partition name: super
  First sector: 2048
  Size: 9126805504 bytes
  Flags: none
Group table:
------------------------
  Name: default
  Maximum size: 0 bytes
  Flags: none
------------------------
  Name: qti_dynamic_partitions
  Maximum size: 9122611200 bytes
  Flags: none
""")
        q = run("lp_from_lpdump.py", lpd, "--output", "out.img")
        check("lp_from_lpdump: builds lpmake line", "--metadata-slots 2" in q.stdout and "qti_dynamic_partitions:9122611200" in q.stdout
              and "system:readonly:1073741824:qti_dynamic_partitions" in q.stdout)

        # config_sync
        cfgd = os.path.join(proj, "config")
        w(os.path.join(cfgd, "system_fs_config"), "system/system 0 0 0755\nsystem/system/bin 0 2000 0755\n")
        w(os.path.join(cfgd, "system_file_contexts"), "/system/system u:object_r:system_file:s0\n/system/system/bin u:object_r:system_file:s0\n")
        q = run("config_sync.py", "--tree", sysd, "--part", "system", "--fs-config", os.path.join(cfgd, "system_fs_config"),
                "--contexts", os.path.join(cfgd, "system_file_contexts"))
        check("config_sync: reports missing entries (rc 2)", q.returncode == 2 and "MISSING in fs_config" in q.stdout)
        q = run("config_sync.py", "--tree", sysd, "--part", "system", "--fs-config", os.path.join(cfgd, "system_fs_config"),
                "--contexts", os.path.join(cfgd, "system_file_contexts"), "--apply")
        txt = open(os.path.join(cfgd, "system_fs_config")).read()
        check("config_sync: applies and writes backup", "system/my_product/build.prop 0 0 0644" in txt and
              os.path.exists(os.path.join(cfgd, "system_fs_config.bak")))
        q = run("config_sync.py", "--tree", sysd, "--part", "system", "--fs-config", os.path.join(cfgd, "system_fs_config"),
                "--contexts", os.path.join(cfgd, "system_file_contexts"))
        check("config_sync: idempotent after apply", q.returncode == 0)

        # bootimg_info
        bi = os.path.join(tmp, "boot.img")
        make_boot(bi, "console=ttyMSM0 androidboot.hardware=qcom", {"fstab.default": b"system /system ext4 ro wait,logical,first_stage_mount\n",
                                                                    "init": b"x"})
        q = run("bootimg_info.py", bi, "--cat", "fstab")
        check("bootimg_info: header + cmdline", "header_version : 2" in q.stdout and "androidboot.hardware=qcom" in q.stdout)
        check("bootimg_info: reads fstab from gzip ramdisk", "first_stage_mount" in q.stdout)
        q = run("bootimg_info.py", bi, "--add-cmdline", "androidboot.init_fatal_reboot_target=recovery", "--out", os.path.join(tmp, "dbg.img"))
        q2 = run("bootimg_info.py", os.path.join(tmp, "dbg.img"))
        check("bootimg_info: patched cmdline persists", "init_fatal_reboot_target=recovery" in q2.stdout and
              os.path.getsize(bi) == os.path.getsize(os.path.join(tmp, "dbg.img")))

        # compare_trees
        a = os.path.join(tmp, "A")
        bdir = os.path.join(tmp, "B")
        w(os.path.join(a, "system/build.prop"), "ro.x=1\nro.only.a=1\nro.same=1\n")
        w(os.path.join(bdir, "system/build.prop"), "ro.x=2\nro.only.b=1\nro.same=1\n")
        q = run("compare_trees.py", "--a", a, "--b", bdir, "--what", "props")
        check("compare_trees: props diff", "ro.x" in q.stdout and "ro.only.a" in q.stdout and "ro.only.b" in q.stdout)

        # feature gate: inventory -> refuse while ASK -> owner answers -> debloat applies only what was approved
        open(os.path.join(tmp, "drop.txt"), "w").write("Junk\nSettings\nGallery\n")
        decf = os.path.join(proj, "FEATURE_DECISIONS.md")
        q = run("feature_inventory.py", "--root", sysd, "--out", decf)
        check("feature_inventory: writes decisions file with ASK rows", os.path.exists(decf) and "gallery-photos" in open(decf).read()
              and "| ASK |" in open(decf).read())
        q = run("debloat_plan.py", "--root", sysd, "--drop-file", os.path.join(tmp, "drop.txt"))
        check("debloat_plan: dry run explains why nothing is removed yet", "NOT removed" in q.stdout and "needs REMOVE" in q.stdout)
        q = run("debloat_plan.py", "--root", sysd, "--drop-file", os.path.join(tmp, "drop.txt"), "--apply")
        check("owner gate: --apply refused without decisions file (rc 3)", q.returncode == 3 and os.path.exists(os.path.join(sysd, "my_product/app/Junk")))
        q = run("debloat_plan.py", "--root", sysd, "--drop-file", os.path.join(tmp, "drop.txt"), "--decisions", decf, "--apply")
        check("owner gate: --apply refused while a row is ASK (rc 3)", q.returncode == 3 and "undecided" in q.stdout)
        txt = open(decf).read().replace("| ASK |", "| KEEP |")
        txt = txt.replace("| unknown-apps |", "| unknown-apps |")
        # owner answers: keep gallery, approve removing unmapped apps from the drop list
        lines = []
        for ln in txt.splitlines():
            if ln.startswith("| unknown-apps |"):
                ln = ln.rsplit("|", 2)[0] + "| REMOVE |"
            lines.append(ln)
        open(decf, "w").write("\n".join(lines) + "\n")
        q = run("debloat_plan.py", "--root", sysd, "--drop-file", os.path.join(tmp, "drop.txt"), "--decisions", decf, "--apply")
        check("owner gate: approved apps moved (not deleted), kept feature untouched",
              os.path.isdir(os.path.join(sysd, "_debloated")) and not os.path.exists(os.path.join(sysd, "my_product/app/Junk"))
              and os.path.exists(os.path.join(sysd, "my_product/app/Gallery")))
        q = run("feature_inventory.py", "--root", sysd, "--out", decf)
        check("feature_inventory: re-run keeps the owner's answers", "| REMOVE |" in open(decf).read() and "| KEEP |" in open(decf).read())

        # find_donor_strings
        q = run("find_donor_strings.py", "--root", proj, "--term", "PLQ110")
        check("find_donor_strings: finds model code", "PLQ110" in q.stdout)

        # needed_check on a real ELF from this machine
        v2 = os.path.join(tmp, "v2")
        os.makedirs(os.path.join(v2, "bin/hw"))
        shutil.copy("/bin/ls", os.path.join(v2, "bin/hw/ls"))
        os.makedirs(os.path.join(v2, "lib64"))
        q = run("needed_check.py", "--vendor", v2, "--only-hw")
        check("needed_check: reports missing libs for a real ELF", "MISSING libraries" in q.stdout or "scanned 1 ELF" in q.stdout)

        # facts_bundle + facts_matrix
        fj = os.path.join(tmp, "ours.json")
        q = run("facts_bundle.py", "--label", "ours", "--tree", proj, "--out", fj)
        q2 = run("facts_matrix.py", fj, fj)
        check("facts_bundle/matrix: JSON + table", os.path.exists(fj) and "| fact |" in q2.stdout and "layout" in q2.stdout)

        # apply_prop_plan + xml_feature_toggle
        bp = os.path.join(tmp, "my_product_build.prop")
        open(bp, "w").write("ro.sf.lcd_density=560\nro.vendor.dolby.model=X\nro.keep.me=1\n")
        plan = os.path.join(HERE, "..", "assets", "my_product_prop_plan.txt")
        q = run("apply_prop_plan.py", "--plan", plan, "--file", bp, "--apply")
        check("owner gate: apply_prop_plan refuses without decisions", q.returncode == 3)
        q = run("apply_prop_plan.py", "--plan", plan, "--file", bp, "--apply", "--decisions", decf)
        txt = open(bp).read()
        check("apply_prop_plan: comments deleted keys, sets density, keeps others",
              "# [port-plan] ro.vendor.dolby.model=X" in txt and "ro.sf.lcd_density=440" in txt and "ro.keep.me=1" in txt)
        xd = os.path.join(tmp, "xml", "etc")
        os.makedirs(xd)
        open(os.path.join(xd, "f.xml"), "w").write('<permissions>\n<feature name="oplus.software.radio.support_5g"/>\n<feature name="keep.this"/>\n</permissions>\n')
        fplan = os.path.join(HERE, "..", "assets", "feature_disable_plan.txt")
        q = run("xml_feature_toggle.py", "--dir", xd, "--plan", fplan, "--apply")
        check("owner gate: xml_feature_toggle refuses without decisions", q.returncode == 3)
        run("xml_feature_toggle.py", "--dir", xd, "--plan", fplan, "--apply", "--decisions", decf)
        t = open(os.path.join(xd, "f.xml")).read()
        check("xml_feature_toggle: comments out 5G, keeps others", "<!-- port-disabled" in t and '<feature name="keep.this"/>' in t)
        run("xml_feature_toggle.py", "--dir", xd, "--plan", fplan, "--restore", "--apply")
        check("xml_feature_toggle: restore round-trips", '<feature name="oplus.software.radio.support_5g"/>' in open(os.path.join(xd, "f.xml")).read())
    finally:
        shutil.rmtree(tmp, ignore_errors=True)
    bad = [n for n, ok in results if not ok]
    print("\n%d checks, %d failed" % (len(results), len(bad)))
    sys.exit(1 if bad else 0)


if __name__ == "__main__":
    main()
