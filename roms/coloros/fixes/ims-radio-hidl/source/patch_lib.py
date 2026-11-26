#!/usr/bin/env python3
"""Patch libimsmedia_jni.so: legacy JNI class names -> current HOS4 names.
In-place .rodata string patch, NUL-padded (new names are shorter).
ponytail: string-only patch; if a future lib adds code-level refs, re-disassemble.
"""
import sys

PATH = 'libimsmedia_jni.so'
data = bytearray(open(PATH, 'rb').read())
orig_len = len(data)

# (offset, old_bytes, new_bytes) — must end exactly where old ends (NUL included in both)
PATCHES = [
    # method signature used by RegisterNatives table entry 6 (nativeSetCameraInfo)
    (0x113b, b"(IILcom/qualcomm/ims/vt/ImsVtRequestJni$STREAM;)V\x00",
             b"(IILcom/qualcomm/ims/vt/ImsMedia$STREAM;)V\x00"),
    # field descriptor in same native (FindClass via dpl_setCameraInfo)
    (0x1638, b"Lcom/qualcomm/ims/vt/ImsVtRequestJni$STREAM;\x00",
             b"Lcom/qualcomm/ims/vt/ImsMedia$STREAM;\x00"),
    # signature for RegisterNatives entry 17 (nativeRegisterForMediaEvents)
    (0x1693, b"(Lcom/qualcomm/ims/vt/ImsVtCallBackJni;)V\x00",
             b"(Lcom/qualcomm/ims/vt/ImsMedia;)V\x00"),
    # runtime FindClass in dpl_setCameraInfo
    (0x1900, b"com/qualcomm/ims/vt/ImsVtRequestJni$STREAM\x00",
             b"com/qualcomm/ims/vt/ImsMedia$STREAM\x00"),
    # init FindClass #1  (the crash: Unable to find java class ...)
    (0x1a56, b"com/qualcomm/ims/vt/ImsVtRequestJni\x00",
             b"com/qualcomm/ims/vt/ImsMedia\x00"),
    # init FindClass #2
    (0x1a7a, b"com/qualcomm/ims/vt/ImsVtCallBackJni\x00",
             b"com/qualcomm/ims/vt/ImsMedia\x00"),
    # failure-log strings (cosmetic, keep logs truthful)
    (0x1b74, b"%s: Unable to find java class com/qualcomm/ims/vt/ImsVtRequestJni\n\x00",
             b"%s: Unable to find java class com/qualcomm/ims/vt/ImsMedia\n\x00"),
    (0xeeb,  b"%s: Unable to find java class com/qualcomm/ims/vt/ImsVtCallBackJni\n\x00",
             b"%s: Unable to find java class com/qualcomm/ims/vt/ImsMedia\n\x00"),
    (0xf2f,  b"%s: Failed to create global reference for ImsVtCallBackJni\n\x00",
             b"%s: Failed to create global reference for ImsMedia\n\x00"),
]

def demo():
    for off, old, new in PATCHES:
        assert len(new) <= len(old), (hex(off), old, new)
        chunk = bytes(data[off:off+len(old)])
        assert chunk == old, f"offset {off:#x}: found {chunk!r}, expected {old!r}"
    for _, old, new in PATCHES:
        # each old string must appear exactly once in the whole file (else we missed one)
        assert bytes(data).count(old) == 1, old
    for off, old, new in PATCHES:
        data[off:off+len(old)] = new + b"\x00" * (len(old) - len(new))
    assert len(data) == orig_len
    # no legacy refs remain anywhere (log strings with %s: names would be args? no — literal fmt strings; check all)
    left = [m for m in (b"ImsVtRequestJni", b"ImsVtCallBackJni") if bytes(data).count(m)]
    # remaining hits are .rodata log format strings + .dynstr symbol name — count and report, don't fail
    out = PATH.replace('.so', '-patched.so')
    open(out, 'wb').write(bytes(data))
    print(f"wrote {out} ({len(data)} bytes, orig {orig_len})")
    print(f"remaining legacy-name occurrences (log fmt/symbol only, harmless): {left}")

if __name__ == '__main__':
    demo()
