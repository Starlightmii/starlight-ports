from capstone import *
from capstone.arm64 import *
data = open('libimsmedia_jni.so','rb').read()
md = Cs(CS_ARCH_ARM64, CS_MODE_LITTLE_ENDIAN); md.detail=True
ins = list(md.disasm(data[0x4000:0x8700], 0x4000))
funcs = []
start = None
for i in ins:
    if i.mnemonic == 'paciasp': start = i.address
    if i.mnemonic == 'ret' and start is not None:
        funcs.append((start, i.address)); start = None
JNI = {0x28:'FindClass',0x48:'Throw',0x50:'ThrowNew',0x58:'ExceptionOccurred',0x60:'ExceptionDescribe',
0x68:'ExceptionClear',0x88:'NewGlobalRef',0x90:'DeleteGlobalRef',0x98:'DeleteLocalRef',
0xc0:'NewObject',0x108:'GetMethodID',0x480:'NewStringUTF',0x488:'GetStringUTFChars',
0x558:'ReleaseStringUTFChars',0x5a0:'GetArrayLength',0x5c0:'GetPrimitiveArrayCritical',
0x5d8:'GetStringCritical',0x5e0:'GetByteArrayElements',0x600:'GetByteArrayRegion',
0x618:'NewByteArray',0x620:'SetByteArrayRegion',0x6b8:'RegisterNatives'}
print(f"{len(funcs)} thunks with string refs:")
for fs,fe in funcs:
    vtoff=None; strings_hit=[]
    adrp={}
    for i in md.disasm(data[fs:fe+4], fs):
        if i.mnemonic=='adrp': adrp[i.operands[0].reg]=i.operands[1].imm
        elif i.mnemonic=='add' and len(i.operands)==3 and i.operands[1].type==ARM64_OP_REG and i.operands[2].type==ARM64_OP_IMM:
            base=i.operands[1].reg; imm=i.operands[2].imm
            if base in adrp:
                a=adrp[base]+imm
                if 0xb20<=a<0x1d00 and data[a:a+1]!=b'\x00':
                    end=data.find(b'\x00',a); strings_hit.append(data[a:end].decode('utf8','replace')[:60])
        elif i.mnemonic=='ldr' and 'x19, [x8, #' in i.op_str:
            vtoff=int(i.op_str.split('#')[1].rstrip(']'),16)
    if vtoff is not None and strings_hit:
        print(f"{fs:#x} vt={vtoff:#x} {JNI.get(vtoff,'?'):22s} {strings_hit[:8]}")
