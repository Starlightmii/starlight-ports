package com.google.common.hash;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
final class HashCode$LongHashCode extends j implements Serializable {
    private static final long serialVersionUID = 0;
    final long hash;

    public HashCode$LongHashCode(long j2) {
        this.hash = j2;
    }

    @Override // com.google.common.hash.j
    public byte[] asBytes() {
        long j2 = this.hash;
        return new byte[]{(byte) j2, (byte) (j2 >> 8), (byte) (j2 >> 16), (byte) (j2 >> 24), (byte) (j2 >> 32), (byte) (j2 >> 40), (byte) (j2 >> 48), (byte) (j2 >> 56)};
    }

    @Override // com.google.common.hash.j
    public int asInt() {
        return (int) this.hash;
    }

    @Override // com.google.common.hash.j
    public long asLong() {
        return this.hash;
    }

    @Override // com.google.common.hash.j
    public int bits() {
        return 64;
    }

    @Override // com.google.common.hash.j
    public boolean equalsSameBits(j jVar) {
        return this.hash == jVar.asLong();
    }

    public long padToLong() {
        return this.hash;
    }

    @Override // com.google.common.hash.j
    public void writeBytesToImpl(byte[] bArr, int i9, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            bArr[i9 + i11] = (byte) (this.hash >> (i11 * 8));
        }
    }
}
