package com.google.common.hash;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
final class HashCode$BytesHashCode extends j implements Serializable {
    private static final long serialVersionUID = 0;
    final byte[] bytes;

    public HashCode$BytesHashCode(byte[] bArr) {
        bArr.getClass();
        this.bytes = bArr;
    }

    @Override // com.google.common.hash.j
    public byte[] asBytes() {
        return (byte[]) this.bytes.clone();
    }

    @Override // com.google.common.hash.j
    public int asInt() {
        byte[] bArr = this.bytes;
        com.google.common.base.y.o("HashCode#asInt() requires >= 4 bytes (it only has %s bytes).", bArr.length, bArr.length >= 4);
        byte[] bArr2 = this.bytes;
        return ((bArr2[3] & 255) << 24) | (bArr2[0] & 255) | ((bArr2[1] & 255) << 8) | ((bArr2[2] & 255) << 16);
    }

    @Override // com.google.common.hash.j
    public long asLong() {
        byte[] bArr = this.bytes;
        com.google.common.base.y.o("HashCode#asLong() requires >= 8 bytes (it only has %s bytes).", bArr.length, bArr.length >= 8);
        return padToLong();
    }

    @Override // com.google.common.hash.j
    public int bits() {
        return this.bytes.length * 8;
    }

    @Override // com.google.common.hash.j
    public boolean equalsSameBits(j jVar) {
        if (this.bytes.length != jVar.getBytesInternal().length) {
            return false;
        }
        boolean z10 = true;
        int i9 = 0;
        while (true) {
            byte[] bArr = this.bytes;
            if (i9 >= bArr.length) {
                return z10;
            }
            z10 &= bArr[i9] == jVar.getBytesInternal()[i9];
            i9++;
        }
    }

    @Override // com.google.common.hash.j
    public byte[] getBytesInternal() {
        return this.bytes;
    }

    public long padToLong() {
        long j2 = this.bytes[0] & 255;
        for (int i9 = 1; i9 < Math.min(this.bytes.length, 8); i9++) {
            j2 |= (((long) this.bytes[i9]) & 255) << (i9 * 8);
        }
        return j2;
    }

    @Override // com.google.common.hash.j
    public void writeBytesToImpl(byte[] bArr, int i9, int i10) {
        System.arraycopy(this.bytes, 0, bArr, i9, i10);
    }
}
