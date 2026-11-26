import struct, subprocess
from capstone import *
data = open('libimsmedia_jni.so','rb').read()
out = subprocess.run(['readelf','-rW','libimsmedia_jni.so'],capture_output=True,text=True).stdout
got = {}
for line in out.splitlines():
    parts = line.split()
    if len(parts)>=5 and 'JUMP' in line:
        addr=int(parts[0],16); name=parts[4].split('@')[0]
        got[addr]=name
md = Cs(CS_ARCH_ARM64, CS_MODE_LITTLE_ENDIAN); md.detail=True
def plt_target(plt):
    insns = list(md.disasm(data[plt:plt+16], plt))
    page=None
    for i in insns:
        if i.mnemonic=='adrp':
            page = i.operands[1].imm
        if i.mnemonic=='ldr' and 'x17' in i.op_str and page is not None:
            # op_str: "x17, [x16, #0x2b8]"
            off=int(i.op_str.split('#')[-1].rstrip(']'),16)
            slot=page+off
            return slot, got.get(slot,'?')
    return None,'?'
for p in (0x8628,0x8640,0x8658):
    s,n = plt_target(p)
    print("PLT %#x -> GOT %#x = %s" % (p,s,n))
