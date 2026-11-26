#!/usr/bin/env python3
"""unpack-boot.py - unpack an Android boot/init_boot image (header v0-v2) without external tools.

Usage:
  unpack-boot.py <boot.img> [outdir]
  unpack-boot.py --info <boot.img>

Writes into <outdir> (default: <boot.img>.unpacked/):
  kernel, ramdisk.<comp>, second, recovery_dtbo, dtb, header.json, cmdline.txt

Ramdisk is written in its raw (possibly compressed) form; decompress separately
with lz4/gzip/xz/zstd as reported in header.json.
"""

import hashlib
import json
import os
import struct
import sys

MAGICS = {
    b"\x02\x21\x4c\x18": "lz4",
    b"\x1f\x8b": "gzip",
    b"\xfd7zXZ\x00": "xz",
    b"\x28\xb5\x2f\xfd": "zstd",
}


def sniff_compression(blob):
    """Guess the ramdisk compression format from its leading magic bytes."""
    for magic, name in MAGICS.items():
        if blob.startswith(magic):
            return name
    # Android lz4 legacy format: compressed size (LE) then 0x184C2102.
    if len(blob) > 8 and blob[4:8] == b"\x02\x21\x4c\x18":
        return "lz4-legacy"
    return "raw"


def parse_header(data):
    """Parse the Android boot image header into a dict."""
    if data[:8] != b"ANDROID!":
        raise SystemExit("not an Android boot image (bad ANDROID! magic)")

    fields = struct.unpack("<8s10I", data[:48])
    (_, kernel_size, kernel_addr, ramdisk_size, ramdisk_addr, second_size,
     second_addr, tags_addr, page_size, header_version, os_version) = fields

    header = {
        "header_version": header_version,
        "page_size": page_size,
        "os_version_raw": os_version,
        "kernel_size": kernel_size,
        "kernel_addr": hex(kernel_addr),
        "ramdisk_size": ramdisk_size,
        "ramdisk_addr": hex(ramdisk_addr),
        "second_size": second_size,
        "tags_addr": hex(tags_addr),
        "name": data[48:64].split(b"\x00", 1)[0].decode("utf-8", "replace"),
        "cmdline": data[64:576].split(b"\x00", 1)[0].decode("utf-8", "replace"),
    }

    if header_version >= 1:
        rec_size, rec_off, hdr_size = struct.unpack("<IQI", data[1632:1648])
        header["recovery_dtbo_size"] = rec_size
        header["recovery_dtbo_offset"] = rec_off
        header["header_size"] = hdr_size

    if header_version >= 2 and len(data[1648:1660]) == 12:
        dtb_size, dtb_addr = struct.unpack("<IQ", data[1648:1660])
        header["dtb_size"] = dtb_size
        header["dtb_addr"] = hex(dtb_addr)

    return header


def page_align(value, page):
    """Round a byte count up to a page boundary."""
    return (value + page - 1) // page * page


def extract(data, header):
    """Slice the component blobs out of the image body."""
    page = header["page_size"]
    offset = page  # The header always occupies the first page.
    out = {}

    def take(size):
        nonlocal offset
        if size <= 0:
            return b""
        blob = data[offset:offset + size]
        offset += page_align(size, page)
        return blob

    out["kernel"] = take(header["kernel_size"])
    out["ramdisk"] = take(header["ramdisk_size"])
    out["second"] = take(header.get("second_size", 0))
    out["recovery_dtbo"] = take(header.get("recovery_dtbo_size", 0))
    out["dtb"] = take(header.get("dtb_size", 0))
    return out


def read_file(path):
    """Read a file, converting OS errors into a clean SystemExit."""
    try:
        with open(path, "rb") as handle:
            return handle.read()
    except OSError as exc:
        raise SystemExit(f"cannot read {path}: {exc}") from exc


def write_file(path, blob, mode="wb"):
    """Write bytes or text to a file, converting OS errors into SystemExit."""
    try:
        with open(path, mode) as handle:
            handle.write(blob)
    except OSError as exc:
        raise SystemExit(f"cannot write {path}: {exc}") from exc


def write_outputs(outdir, header, parts):
    """Write all extracted components plus header metadata into outdir."""
    try:
        os.makedirs(outdir, exist_ok=True)
    except OSError as exc:
        raise SystemExit(f"cannot create {outdir}: {exc}") from exc

    written = []
    for key, blob in parts.items():
        if not blob:
            continue
        name = key if key != "ramdisk" else f"ramdisk.{header['compression']}"
        path = os.path.join(outdir, name)
        write_file(path, blob)
        written.append((key, path, len(blob)))

    write_file(
        os.path.join(outdir, "header.json"),
        json.dumps(header, indent=2),
        mode="w",
    )
    write_file(
        os.path.join(outdir, "cmdline.txt"),
        header["cmdline"] + "\n",
        mode="w",
    )
    return written


def main():
    argv = sys.argv[1:]
    info_only = bool(argv) and argv[0] == "--info"
    if info_only:
        argv = argv[1:]
    if not argv:
        print(__doc__, file=sys.stderr)
        return 1

    img = argv[0]
    outdir = argv[1] if len(argv) > 1 else img + ".unpacked"

    data = read_file(img)
    header = parse_header(data)
    parts = extract(data, header)

    header["source"] = img
    header["compression"] = sniff_compression(parts["ramdisk"])
    header["sha256_kernel"] = hashlib.sha256(parts["kernel"]).hexdigest()

    if info_only:
        print(json.dumps(header, indent=2))
        return 0

    written = write_outputs(outdir, header, parts)
    print(json.dumps(header, indent=2))
    print("\nwrote:")
    for key, path, size in written:
        print(f"  {key:14s} {size:>12,} B  {path}")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
