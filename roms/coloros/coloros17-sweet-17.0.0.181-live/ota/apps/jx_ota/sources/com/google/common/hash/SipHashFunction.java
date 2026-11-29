package com.google.common.hash;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
final class SipHashFunction extends b implements Serializable {
    static final k SIP_HASH_24 = new SipHashFunction(2, 4, 506097522914230528L, 1084818905618843912L);
    private static final long serialVersionUID = 0;
    private final int c;
    private final int d;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final long f6589k0;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    private final long f6590k1;

    public SipHashFunction(int i9, int i10, long j2, long j3) {
        com.google.common.base.y.e("The number of SipRound iterations (c=%s) during Compression must be positive.", i9, i9 > 0);
        com.google.common.base.y.e("The number of SipRound iterations (d=%s) during Finalization must be positive.", i10, i10 > 0);
        this.c = i9;
        this.d = i10;
        this.f6589k0 = j2;
        this.f6590k1 = j3;
    }

    public int bits() {
        return 64;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SipHashFunction)) {
            return false;
        }
        SipHashFunction sipHashFunction = (SipHashFunction) obj;
        return this.c == sipHashFunction.c && this.d == sipHashFunction.d && this.f6589k0 == sipHashFunction.f6589k0 && this.f6590k1 == sipHashFunction.f6590k1;
    }

    public int hashCode() {
        return (int) ((((long) ((SipHashFunction.class.hashCode() ^ this.c) ^ this.d)) ^ this.f6589k0) ^ this.f6590k1);
    }

    @Override // com.google.common.hash.k
    public l newHasher() {
        return new b0(this.c, this.d, this.f6589k0, this.f6590k1);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Hashing.sipHash");
        sb2.append(this.c);
        sb2.append("");
        sb2.append(this.d);
        sb2.append("(");
        sb2.append(this.f6589k0);
        sb2.append(", ");
        return androidx.view.e.n(sb2, this.f6590k1, ")");
    }
}
