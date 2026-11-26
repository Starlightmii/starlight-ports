import struct
from capstone import *
data = open('libimsmedia_jni.so','rb').read()
md = Cs(CS_ARCH_ARM64, CS_MODE_LITTLE_ENDIAN); md.detail=True

def cstr(off):
    end = data.find(b'\x00', off)
    return data[off:end].decode('utf-8','replace')

def dis(start, end, label):
    print("--- %s [%#x-%#x] ---" % (label,start,end))
    last_adr = {}
    for i in md.disasm(data[start:end], start):
        note=""
        if i.mnemonic in ('adrp','adr'):
            last_adr[i.operands[0].reg] = i.operands[1].imm
        # annotate string loads: ldr xN, [xM, #off] after adrp
        op=i.op_str
        if i.mnemonic=='ldr' and ('[' in op) and '#' in op:
            try:
                base=op.split('[')[1].split(',')[0].strip()
                off=int(op.split('#')[1].rstrip(']'),16)
                if base in last_adr:
                    addr=last_adr[base]+off
                    if 0xb20 <= addr < 0x10000 and data[addr:addr+1] != b'\x00':
                        note = '  ; "%s"' % cstr(addr)[:60]
            except Exception: pass
        if i.mnemonic=='bl':
            note += '   <== call'
        print("%#06x  %-8s %s%s" % (i.address, i.mnemonic, op, note))

dis(0x5744, 0x5c80, "register_ims_media(env)")

