package com.google.common.math;

import kotlin.reflect.w;

/* JADX INFO: loaded from: classes.dex */
enum LongMath$MillerRabinTester {
    SMALL { // from class: com.google.common.math.LongMath$MillerRabinTester.1
        @Override // com.google.common.math.LongMath$MillerRabinTester
        public long mulMod(long j2, long j3, long j4) {
            return (j2 * j3) % j4;
        }

        @Override // com.google.common.math.LongMath$MillerRabinTester
        public long squareMod(long j2, long j3) {
            return (j2 * j2) % j3;
        }
    },
    LARGE { // from class: com.google.common.math.LongMath$MillerRabinTester.2
        public static long a(long j2, long j3) {
            int i9 = 32;
            do {
                int iMin = Math.min(i9, Long.numberOfLeadingZeros(j2));
                j2 = w.F(j2 << iMin, j3);
                i9 -= iMin;
            } while (i9 > 0);
            return j2;
        }

        @Override // com.google.common.math.LongMath$MillerRabinTester
        public long mulMod(long j2, long j3, long j4) {
            long j10 = j2 >>> 32;
            long j11 = j3 >>> 32;
            long j12 = j2 & 4294967295L;
            long j13 = j3 & 4294967295L;
            long jA = (j10 * j13) + a(j10 * j11, j4);
            if (jA < 0) {
                jA = w.F(jA, j4);
            }
            long jA2 = a((j11 * j12) + jA, j4);
            long jF = w.F(j12 * j13, j4);
            long j14 = jA2 + jF;
            return jA2 >= j4 - jF ? j14 - j4 : j14;
        }

        @Override // com.google.common.math.LongMath$MillerRabinTester
        public long squareMod(long j2, long j3) {
            long j4 = j2 >>> 32;
            long j10 = j2 & 4294967295L;
            long jA = a(j4 * j4, j3);
            long jF = j4 * j10 * 2;
            if (jF < 0) {
                jF = w.F(jF, j3);
            }
            long jA2 = a(jA + jF, j3);
            long jF2 = w.F(j10 * j10, j3);
            long j11 = jA2 + jF2;
            return jA2 >= j3 - jF2 ? j11 - j3 : j11;
        }
    };

    LongMath$MillerRabinTester(h hVar) {
    }

    public static boolean test(long j2, long j3) {
        LongMath$MillerRabinTester longMath$MillerRabinTester = j3 <= 3037000499L ? SMALL : LARGE;
        longMath$MillerRabinTester.getClass();
        long j4 = 1;
        long j10 = j3 - 1;
        int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j10);
        long j11 = j10 >> iNumberOfTrailingZeros;
        long j12 = j2 % j3;
        if (j12 == 0) {
            return true;
        }
        long j13 = j11;
        long jSquareMod = j12;
        long jSquareMod2 = 1;
        while (j13 != 0) {
            if ((j13 & j4) != 0) {
                jSquareMod2 = longMath$MillerRabinTester.mulMod(jSquareMod2, jSquareMod, j3);
            }
            jSquareMod = longMath$MillerRabinTester.squareMod(jSquareMod, j3);
            j13 >>= 1;
            j4 = 1;
        }
        if (jSquareMod2 == j4) {
            return true;
        }
        int i9 = 0;
        while (jSquareMod2 != j10) {
            i9++;
            if (i9 == iNumberOfTrailingZeros) {
                return false;
            }
            jSquareMod2 = longMath$MillerRabinTester.squareMod(jSquareMod2, j3);
        }
        return true;
    }

    public abstract long mulMod(long j2, long j3, long j4);

    public abstract long squareMod(long j2, long j3);
}
