#!/usr/bin/env python3
"""portlib - shared helpers for the sweet-rom-porting skill.

Pure standard library so it runs on a PC, in Termux (python3) and in proot.
Nothing in here writes to a device or modifies a ROM tree; the helpers only read.
"""
import os
import re
import struct
import zipfile

# ----------------------------------------------------------------------------
# Constants for sweet / sweetin (verified against LineageOS device tree
# BoardConfig.mk for sweet, branch lineage-21)
# ----------------------------------------------------------------------------
SUPER_DEVICE_SIZE = 9126805504          # BOARD_SUPER_PARTITION_SIZE
SUPER_GROUP_MAX = 9122611200            # BOARD_QTI_DYNAMIC_PARTITIONS_SIZE (super - 4 MiB)
BOOT_PART_SIZE = 134217728              # 128 MiB
DTBO_PART_SIZE = 33554432               # 32 MiB
DYNAMIC_GROUP = "qti_dynamic_partitions"

LOGICAL_PARTS = ["system", "system_ext", "product", "vendor", "odm", "mi_ext",
                 "my_bigball", "my_carrier", "my_company", "my_engineering",
                 "my_heytap", "my_manifest", "my_preload", "my_product",
                 "my_region", "my_stock", "my_version", "odm_dlkm", "vendor_dlkm",
                 "system_dlkm"]

# ----------------------------------------------------------------------------
# Image / blob type detection
# ----------------------------------------------------------------------------

def sniff(path, max_read=8192):
    """Return (kind, detail) for a file by magic bytes. Reads at most max_read bytes
    from the head plus the last 64 bytes (for the AVB footer)."""
    try:
        size = os.path.getsize(path)
        with open(path, "rb") as f:
            head = f.read(max_read)
            tail = b""
            if size > 64:
                f.seek(size - 64)
                tail = f.read(64)
    except OSError as e:
        return ("error", str(e))
    return sniff_bytes(head, tail, size)


def sniff_bytes(head, tail=b"", size=None):
    def u32(off, be=False):
        if len(head) < off + 4:
            return None
        return struct.unpack_from(">I" if be else "<I", head, off)[0]

    if head[:4] == b"\x3a\xff\x26\xed":
        return ("android-sparse", "run img2simg/simg2img (simg2img <in> <out> converts to raw)")
    if head[:8] == b"ANDROID!":
        ver = u32(40)
        return ("boot-image", "header_version=%s" % ver)
    if head[:8] == b"VNDRBOOT":
        return ("vendor-boot-image", "")
    if head[:4] == b"AVB0":
        flags = u32(120, be=True)
        return ("vbmeta", "flags=%s (1=verification off, 2=verity off, 3=both)" % flags)
    if head[:4] == b"CrAU":
        return ("payload.bin", "OTA payload (use payload-dumper-go / DNA unpack payload)")
    if len(head) >= 4100 and struct.unpack_from("<I", head, 4096)[0] == 0x616C4467:
        return ("lp-geometry", "super partition image (raw) - use lpdump/lpunpack")
    if len(head) >= 1028 and struct.unpack_from("<I", head, 1024)[0] == 0xE0F5E1E2:
        return ("erofs", "read-only compressed fs; needs kernel+recovery with EROFS")
    if len(head) >= 1082 and struct.unpack_from("<H", head, 1080)[0] == 0xEF53:
        return ("ext4", "mountable on any sweet kernel/recovery")
    if len(head) >= 1028 and struct.unpack_from("<I", head, 1024)[0] == 0xF2F52010:
        return ("f2fs", "")
    if head[:4] == b"\x28\xb5\x2f\xfd":
        return ("zstd", "unzstd / DNA 'Unpack zstd'")
    if head[:2] == b"\x1f\x8b":
        return ("gzip", "")
    if head[:6] == b"\xfd7zXZ\x00":
        return ("xz", "")
    if head[:4] == b"\x04\x22\x4d\x18":
        return ("lz4-frame", "")
    if head[:4] == b"PK\x03\x04":
        return ("zip", "")
    if head[:4] == bytes.fromhex("d7b7ab1e"):
        return ("dtbo", "Android DT table (mkdtimg dump)")
    if head[:4] == bytes.fromhex("d00dfeed"):
        return ("dtb", "")
    if head[:6] in (b"070701", b"070702"):
        return ("cpio-newc", "")
    if head[:4] == b"\x7fELF":
        return ("elf", "")
    if tail[:4] == b"AVBf":
        return ("raw+avb-footer", "image with AVB hash footer")
    if head[:7] == b"BROTLI" or head[:4] == b"\xce\xb2\xcf\x81":
        return ("brotli?", "")
    return ("unknown", "")


# ----------------------------------------------------------------------------
# build.prop
# ----------------------------------------------------------------------------
PROP_RE = re.compile(r"^\s*([A-Za-z0-9_.\-\[\]]+)\s*=\s*(.*?)\s*$")


def read_props(path):
    """Parse a build.prop style file. Returns dict (last assignment wins) and list of
    import targets. Missing file -> ({}, [])."""
    props, imports = {}, []
    try:
        with open(path, "r", encoding="utf-8", errors="replace") as f:
            for line in f:
                s = line.strip()
                if not s or s.startswith("#"):
                    continue
                if s.startswith("import "):
                    imports.append(s[7:].strip())
                    continue
                m = PROP_RE.match(s)
                if m:
                    props[m.group(1)] = m.group(2)
    except OSError:
        pass
    return props, imports


def find_first(paths):
    for p in paths:
        if p and os.path.exists(p):
            return p
    return None


# ----------------------------------------------------------------------------
# Tree helpers
# ----------------------------------------------------------------------------

def detect_system_layout(sysdir):
    """Decide whether an extracted system partition is system-as-root (SAR) or not.

    SAR   : image root is '/'. Real /system content lives in <root>/system/ (bin/init,
            build.prop, apex...). my_* directories, once merged, sit next to system/.
    NONSAR: image root is the /system content itself (bin/, etc/, build.prop at root).
    """
    sub = os.path.join(sysdir, "system")
    sar = os.path.isdir(sub) and (os.path.exists(os.path.join(sub, "build.prop")) or
                                  os.path.exists(os.path.join(sub, "bin", "init")) or
                                  os.path.isdir(os.path.join(sub, "etc")))
    nonsar = os.path.exists(os.path.join(sysdir, "build.prop")) or \
        os.path.exists(os.path.join(sysdir, "bin", "init"))
    if sar and not nonsar:
        return "SAR"
    if nonsar and not sar:
        return "NONSAR"
    if sar and nonsar:
        return "AMBIGUOUS"
    return "UNKNOWN"


def system_real_root(sysdir):
    """Return the directory that corresponds to /system on a running device."""
    lay = detect_system_layout(sysdir)
    if lay == "SAR":
        return os.path.join(sysdir, "system")
    return sysdir


def walk_files(root, suffixes=None, maxdepth=None):
    root = os.path.abspath(root)
    base_depth = root.count(os.sep)
    for dp, dns, fns in os.walk(root, followlinks=False):
        if maxdepth is not None and dp.count(os.sep) - base_depth >= maxdepth:
            dns[:] = []
        for fn in fns:
            if suffixes and not fn.endswith(suffixes):
                continue
            yield os.path.join(dp, fn)


def tree_size(root):
    """Return (apparent_bytes, file_count, dir_count, link_count). Symlinks are not followed."""
    total = files = dirs = links = 0
    for dp, dns, fns in os.walk(root, followlinks=False):
        dirs += len(dns)
        for fn in fns:
            p = os.path.join(dp, fn)
            try:
                if os.path.islink(p):
                    links += 1
                    continue
                total += os.lstat(p).st_size
                files += 1
            except OSError:
                pass
    return total, files, dirs, links


def human(n):
    n = float(n)
    for unit in ("B", "KiB", "MiB", "GiB", "TiB"):
        if abs(n) < 1024.0 or unit == "TiB":
            return ("%d %s" % (n, unit)) if unit == "B" else ("%.2f %s" % (n, unit))
        n /= 1024.0


# ----------------------------------------------------------------------------
# APEX
# ----------------------------------------------------------------------------

def _read_varint(buf, i):
    shift = 0
    val = 0
    while i < len(buf):
        b = buf[i]
        i += 1
        val |= (b & 0x7F) << shift
        if not (b & 0x80):
            return val, i
        shift += 7
    raise ValueError("truncated varint")


def parse_apex_manifest_pb(buf):
    """Tiny protobuf reader for apex_manifest.pb: field 1 = name (string), 2 = version."""
    out = {"name": None, "version": None}
    i = 0
    try:
        while i < len(buf):
            tag, i = _read_varint(buf, i)
            field, wt = tag >> 3, tag & 7
            if wt == 0:
                v, i = _read_varint(buf, i)
                if field == 2:
                    out["version"] = v
            elif wt == 2:
                ln, i = _read_varint(buf, i)
                data = buf[i:i + ln]
                i += ln
                if field == 1:
                    out["name"] = data.decode("utf-8", "replace")
            elif wt == 1:
                i += 8
            elif wt == 5:
                i += 4
            else:
                break
    except ValueError:
        pass
    return out


def apex_info(path):
    """Inspect a .apex / .capex without extracting the whole payload."""
    info = {"path": path, "size": os.path.getsize(path), "ok": False}
    try:
        z = zipfile.ZipFile(path)
    except Exception as e:  # not a zip
        info["error"] = "not a zip: %s" % e
        return info
    names = z.namelist()
    info["entries"] = names
    if "original_apex" in names:
        info["compressed_capex"] = True
    if "apex_manifest.pb" in names:
        info.update(parse_apex_manifest_pb(z.read("apex_manifest.pb")))
    elif "apex_manifest.json" in names:
        import json
        try:
            j = json.loads(z.read("apex_manifest.json"))
            info["name"] = j.get("name")
            info["version"] = j.get("version")
        except Exception:
            pass
    if "apex_payload.img" in names:
        with z.open("apex_payload.img") as f:
            head = f.read(4096)
        kind, _ = sniff_bytes(head)
        info["payload_fs"] = kind
    info["ok"] = True
    return info


# ----------------------------------------------------------------------------
# ELF DT_NEEDED reader (so we do not depend on readelf/objdump on the phone)
# ----------------------------------------------------------------------------

def elf_needed(path):
    """Return list of DT_NEEDED library names for an ELF file, or None if not ELF."""
    try:
        with open(path, "rb") as f:
            ident = f.read(16)
            if ident[:4] != b"\x7fELF":
                return None
            is64 = ident[4] == 2
            le = ident[5] == 1
            end = "<" if le else ">"
            f.seek(0)
            data = f.read()
    except OSError:
        return None
    try:
        if is64:
            e_phoff = struct.unpack_from(end + "Q", data, 32)[0]
            e_phentsize, e_phnum = struct.unpack_from(end + "HH", data, 54)
        else:
            e_phoff = struct.unpack_from(end + "I", data, 28)[0]
            e_phentsize, e_phnum = struct.unpack_from(end + "HH", data, 42)
        loads, dyn = [], None
        for i in range(e_phnum):
            off = e_phoff + i * e_phentsize
            if is64:
                p_type, p_flags, p_offset, p_vaddr, p_paddr, p_filesz, p_memsz, p_align = \
                    struct.unpack_from(end + "IIQQQQQQ", data, off)
            else:
                p_type, p_offset, p_vaddr, p_paddr, p_filesz, p_memsz, p_flags, p_align = \
                    struct.unpack_from(end + "IIIIIIII", data, off)
            if p_type == 1:
                loads.append((p_vaddr, p_offset, p_filesz))
            elif p_type == 2:
                dyn = (p_offset, p_filesz)
        if dyn is None:
            return []

        def v2o(va):
            for vaddr, offs, fsz in loads:
                if vaddr <= va < vaddr + max(fsz, 1):
                    return va - vaddr + offs
            return None

        needed_offs, strtab = [], None
        ent = 16 if is64 else 8
        fmt = end + ("qQ" if is64 else "iI")
        for i in range(dyn[1] // ent):
            tag, val = struct.unpack_from(fmt, data, dyn[0] + i * ent)
            if tag == 0:
                break
            if tag == 1:
                needed_offs.append(val)
            elif tag == 5:
                strtab = val
        if strtab is None:
            return []
        so = v2o(strtab)
        if so is None:
            return []
        names = []
        for o in needed_offs:
            s = data.index(b"\x00", so + o)
            names.append(data[so + o:s].decode("utf-8", "replace"))
        return names
    except Exception:
        return None


# ----------------------------------------------------------------------------
# init .rc service parser (enough to find critical services and their binaries)
# ----------------------------------------------------------------------------

def parse_rc_services(path):
    """Yield dicts: name, exe, options(list of option lines), critical(bool), disabled(bool),
    cls(str or None), src(path)."""
    try:
        with open(path, "r", encoding="utf-8", errors="replace") as f:
            lines = [ln.rstrip("\n") for ln in f]
    except OSError:
        return
    cur = None
    for raw in lines:
        s = raw.strip()
        if not s or s.startswith("#"):
            continue
        if s.startswith("service "):
            if cur:
                yield cur
            parts = s.split()
            if len(parts) >= 3:
                cur = {"name": parts[1], "exe": parts[2], "args": parts[3:], "options": [],
                       "critical": False, "disabled": False, "cls": None, "src": path}
            else:
                cur = None
            continue
        if s.startswith(("on ", "import ")):
            if cur:
                yield cur
            cur = None
            continue
        if cur is not None:
            cur["options"].append(s)
            tok = s.split()
            if tok[0] == "critical":
                cur["critical"] = True
            elif tok[0] == "disabled":
                cur["disabled"] = True
            elif tok[0] == "class" and len(tok) > 1:
                cur["cls"] = tok[1]
    if cur:
        yield cur


def grep_tree(root, pattern, suffixes=None, max_hits=200, binary_ok=False):
    """Return list of (path, lineno, line) for text files matching regex pattern."""
    rx = re.compile(pattern)
    hits = []
    for p in walk_files(root, suffixes):
        try:
            if os.path.islink(p) or os.path.getsize(p) > 8 * 1024 * 1024:
                continue
            with open(p, "rb") as f:
                blob = f.read()
            if b"\x00" in blob[:4096] and not binary_ok:
                continue
            for n, line in enumerate(blob.decode("utf-8", "replace").splitlines(), 1):
                if rx.search(line):
                    hits.append((p, n, line.strip()[:240]))
                    if len(hits) >= max_hits:
                        return hits
        except OSError:
            continue
    return hits


class Report:
    """Collects PASS/INFO/WARN/FAIL lines and prints a compact report."""
    ORDER = {"FAIL": 0, "WARN": 1, "INFO": 2, "PASS": 3}

    def __init__(self):
        self.items = []

    def add(self, level, topic, msg, fix=None):
        self.items.append((level, topic, msg, fix))

    def counts(self):
        c = {"FAIL": 0, "WARN": 0, "INFO": 0, "PASS": 0}
        for lvl, *_ in self.items:
            c[lvl] += 1
        return c

    def render(self, markdown=False):
        out = []
        for lvl, topic, msg, fix in sorted(self.items, key=lambda x: (self.ORDER[x[0]],)):
            line = "[%s] %s: %s" % (lvl, topic, msg)
            out.append(line)
            if fix:
                out.append("       fix: %s" % fix)
        c = self.counts()
        out.append("")
        out.append("SUMMARY  FAIL=%d  WARN=%d  INFO=%d  PASS=%d" % (c["FAIL"], c["WARN"], c["INFO"], c["PASS"]))
        return "\n".join(out)

    def to_json(self):
        import json
        return json.dumps([{"level": l, "topic": t, "message": m, "fix": f} for l, t, m, f in self.items],
                          indent=2)


# ----------------------------------------------------------------------------
# Feature catalog + owner decisions (the "feature gate")
# ----------------------------------------------------------------------------
import json as _json

DECISION_WORDS = {"KEEP", "REMOVE", "REPLACE", "CONVERT", "ADD", "SKIP"}


def default_catalog_path():
    return os.path.join(os.path.dirname(os.path.abspath(__file__)), "..", "assets", "feature_catalog.json")


def load_catalog(path=None):
    path = path or default_catalog_path()
    with open(path, encoding="utf-8") as f:
        cat = _json.load(f)
    for ft in cat["features"]:
        m = ft.get("match", {})
        ft["_apps"] = [re.compile(x, re.I) for x in m.get("apps", [])]
        ft["_features"] = [re.compile(x, re.I) for x in m.get("features", [])]
        ft["_services"] = [re.compile(x, re.I) for x in m.get("services", [])]
    return cat


def classify_app(name, catalog):
    """Return the catalog feature dict whose app patterns match this app folder name, or None."""
    base = name[:-4] if name.lower().endswith(".apk") else name
    for ft in catalog["features"]:
        for rx in ft.get("_apps", []):
            if rx.search(base):
                return ft
    return None


def load_decisions(path):
    """Parse FEATURE_DECISIONS.md: rows of the table whose LAST header cell is DECISION -> {id: decision_text}.
    Other tables/lists in the file are ignored; a markdown heading ends the decision table."""
    d = {}
    in_dec = False
    with open(path, encoding="utf-8", errors="replace") as f:
        for line in f:
            s = line.strip()
            if s.startswith("#"):
                in_dec = False
                continue
            if not s.startswith("|"):
                continue
            cells = [c.strip() for c in s.strip("|").split("|")]
            if cells and cells[-1].strip("`* ").lower() == "decision":
                in_dec = True
                continue
            if not in_dec:
                continue
            if set(s.replace("|", "").strip()) <= set("-: "):
                continue
            if len(cells) < 2:
                continue
            fid = cells[0].strip("`* ")
            if fid:
                d[fid] = cells[-1].strip("`* ")
    return d


def decision_word(text):
    t = (text or "").strip()
    if not t:
        return ""
    return re.split(r"[\s:]", t, 1)[0].upper()


def pending_decisions(d):
    return [k for k, v in d.items() if decision_word(v) not in DECISION_WORDS]


def require_decisions(path, action):
    """Refuse (exit 3) unless the owner's decisions file exists and has no undecided (ASK) rows."""
    import sys as _sys
    if not path or not os.path.exists(path):
        print("REFUSED: '%s' changes user-visible features and needs the owner's decisions first." % action)
        print("  1) python3 scripts/feature_inventory.py --root <project> --out FEATURE_DECISIONS.md")
        print("  2) show the table to the owner, ask per feature (keep / remove / replace / convert), write the answers into the last column")
        print("  3) re-run with --decisions FEATURE_DECISIONS.md")
        _sys.exit(3)
    d = load_decisions(path)
    pend = pending_decisions(d)
    if pend:
        print("REFUSED: %d feature(s) still undecided in %s: %s" % (len(pend), path, ", ".join(pend)))
        print("  Ask the owner about them (default if unanswered: leave everything untouched).")
        _sys.exit(3)
    return d
