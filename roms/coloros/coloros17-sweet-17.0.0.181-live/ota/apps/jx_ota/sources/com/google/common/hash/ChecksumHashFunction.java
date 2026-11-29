package com.google.common.hash;

import java.io.Serializable;
import java.util.zip.Checksum;

/* JADX INFO: loaded from: classes.dex */
final class ChecksumHashFunction extends b implements Serializable {
    private static final long serialVersionUID = 0;
    private final int bits;
    private final p checksumSupplier;
    private final String toString;

    public ChecksumHashFunction(p pVar, int i9, String str) {
        pVar.getClass();
        this.checksumSupplier = pVar;
        com.google.common.base.y.e("bits (%s) must be either 32 or 64", i9, i9 == 32 || i9 == 64);
        this.bits = i9;
        str.getClass();
        this.toString = str;
    }

    public int bits() {
        return this.bits;
    }

    @Override // com.google.common.hash.k
    public l newHasher() {
        return new i(this, (Checksum) this.checksumSupplier.get());
    }

    public String toString() {
        return this.toString;
    }
}
