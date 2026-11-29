package com.google.common.hash;

/* JADX INFO: loaded from: classes.dex */
enum BloomFilterStrategies implements BloomFilter.Strategy {
    MURMUR128_MITZ_32 { // from class: com.google.common.hash.BloomFilterStrategies.1
        @Override // com.google.common.hash.BloomFilterStrategies, com.google.common.hash.BloomFilter.Strategy
        public <T> boolean mightContain(T t4, Funnel<? super T> funnel, int i9, h hVar) {
            long jA = hVar.a();
            int i10 = o.f6615a;
            long jAsLong = Murmur3_128HashFunction.MURMUR3_128.hashObject(t4, funnel).asLong();
            int i11 = (int) jAsLong;
            int i12 = (int) (jAsLong >>> 32);
            for (int i13 = 1; i13 <= i9; i13++) {
                int i14 = (i13 * i12) + i11;
                if (i14 < 0) {
                    i14 = ~i14;
                }
                if (!hVar.b(((long) i14) % jA)) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.common.hash.BloomFilterStrategies, com.google.common.hash.BloomFilter.Strategy
        public <T> boolean put(T t4, Funnel<? super T> funnel, int i9, h hVar) {
            long jA = hVar.a();
            int i10 = o.f6615a;
            long jAsLong = Murmur3_128HashFunction.MURMUR3_128.hashObject(t4, funnel).asLong();
            int i11 = (int) jAsLong;
            int i12 = (int) (jAsLong >>> 32);
            boolean zD = false;
            for (int i13 = 1; i13 <= i9; i13++) {
                int i14 = (i13 * i12) + i11;
                if (i14 < 0) {
                    i14 = ~i14;
                }
                zD |= hVar.d(((long) i14) % jA);
            }
            return zD;
        }
    },
    MURMUR128_MITZ_64 { // from class: com.google.common.hash.BloomFilterStrategies.2
        public static long a(byte[] bArr) {
            return hg.c.o(bArr[7], bArr[6], bArr[5], bArr[4], bArr[3], bArr[2], bArr[1], bArr[0]);
        }

        public static long b(byte[] bArr) {
            return hg.c.o(bArr[15], bArr[14], bArr[13], bArr[12], bArr[11], bArr[10], bArr[9], bArr[8]);
        }

        @Override // com.google.common.hash.BloomFilterStrategies, com.google.common.hash.BloomFilter.Strategy
        public <T> boolean mightContain(T t4, Funnel<? super T> funnel, int i9, h hVar) {
            long jA = hVar.a();
            int i10 = o.f6615a;
            byte[] bytesInternal = Murmur3_128HashFunction.MURMUR3_128.hashObject(t4, funnel).getBytesInternal();
            long jA2 = a(bytesInternal);
            long jB = b(bytesInternal);
            for (int i11 = 0; i11 < i9; i11++) {
                if (!hVar.b((Long.MAX_VALUE & jA2) % jA)) {
                    return false;
                }
                jA2 += jB;
            }
            return true;
        }

        @Override // com.google.common.hash.BloomFilterStrategies, com.google.common.hash.BloomFilter.Strategy
        public <T> boolean put(T t4, Funnel<? super T> funnel, int i9, h hVar) {
            long jA = hVar.a();
            int i10 = o.f6615a;
            byte[] bytesInternal = Murmur3_128HashFunction.MURMUR3_128.hashObject(t4, funnel).getBytesInternal();
            long jA2 = a(bytesInternal);
            long jB = b(bytesInternal);
            long j2 = jA2;
            boolean zD = false;
            for (int i11 = 0; i11 < i9; i11++) {
                zD |= hVar.d((Long.MAX_VALUE & j2) % jA);
                j2 += jB;
            }
            return zD;
        }
    };

    BloomFilterStrategies(AnonymousClass1 anonymousClass1) {
    }

    @Override // com.google.common.hash.BloomFilter.Strategy
    public abstract /* synthetic */ boolean mightContain(Object obj, Funnel funnel, int i9, h hVar);

    @Override // com.google.common.hash.BloomFilter.Strategy
    public abstract /* synthetic */ boolean put(Object obj, Funnel funnel, int i9, h hVar);
}
