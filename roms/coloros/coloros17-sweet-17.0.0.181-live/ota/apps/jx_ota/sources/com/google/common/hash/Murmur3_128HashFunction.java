package com.google.common.hash;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
final class Murmur3_128HashFunction extends b implements Serializable {
    private static final long serialVersionUID = 0;
    private final int seed;
    static final k MURMUR3_128 = new Murmur3_128HashFunction(0);
    static final k GOOD_FAST_HASH_128 = new Murmur3_128HashFunction(o.f6615a);

    public Murmur3_128HashFunction(int i9) {
        this.seed = i9;
    }

    public int bits() {
        return 128;
    }

    public boolean equals(Object obj) {
        return (obj instanceof Murmur3_128HashFunction) && this.seed == ((Murmur3_128HashFunction) obj).seed;
    }

    public int hashCode() {
        return this.seed ^ Murmur3_128HashFunction.class.hashCode();
    }

    @Override // com.google.common.hash.k
    public l newHasher() {
        int i9 = this.seed;
        y yVar = new y(16);
        long j2 = i9;
        yVar.f6620l = j2;
        yVar.f6621m = j2;
        yVar.f6622n = 0;
        return yVar;
    }

    public String toString() {
        return dc.a.h(new StringBuilder("Hashing.murmur3_128("), this.seed, ")");
    }
}
