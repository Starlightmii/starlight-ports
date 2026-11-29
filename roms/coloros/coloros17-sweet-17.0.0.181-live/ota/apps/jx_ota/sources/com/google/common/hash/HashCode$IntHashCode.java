package com.google.common.hash;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
final class HashCode$IntHashCode extends j implements Serializable {
    private static final long serialVersionUID = 0;
    final int hash;

    public HashCode$IntHashCode(int i9) {
        this.hash = i9;
    }

    @Override // com.google.common.hash.j
    public byte[] asBytes() {
        int i9 = this.hash;
        return new byte[]{(byte) i9, (byte) (i9 >> 8), (byte) (i9 >> 16), (byte) (i9 >> 24)};
    }

    @Override // com.google.common.hash.j
    public int asInt() {
        return this.hash;
    }

    @Override // com.google.common.hash.j
    public long asLong() {
        throw new IllegalStateException("this HashCode only has 32 bits; cannot create a long");
    }

    @Override // com.google.common.hash.j
    public int bits() {
        return 32;
    }

    @Override // com.google.common.hash.j
    public boolean equalsSameBits(j jVar) {
        return this.hash == jVar.asInt();
    }

    public long padToLong() {
        return ((long) this.hash) & 4294967295L;
    }

    @Override // com.google.common.hash.j
    public void writeBytesToImpl(byte[] bArr, int i9, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            bArr[i9 + i11] = (byte) (this.hash >> (i11 * 8));
        }
    }
}
