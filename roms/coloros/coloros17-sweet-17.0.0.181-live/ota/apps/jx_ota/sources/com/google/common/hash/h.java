package com.google.common.hash;

import java.math.RoundingMode;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicLongArray f6609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f6610b;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:27:0x0068  */
    public h(long j2) {
        com.google.common.base.y.f("data length is zero!", j2 > 0);
        RoundingMode roundingMode = RoundingMode.CEILING;
        roundingMode.getClass();
        long j3 = j2 / 64;
        long j4 = j2 - (64 * j3);
        if (j4 != 0) {
            int i9 = ((int) ((j2 ^ 64) >> 63)) | 1;
            switch (com.google.common.math.h.f6648a[roundingMode.ordinal()]) {
                case 1:
                    if (j4 != 0) {
                        throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
                    }
                    break;
                case 2:
                    break;
                case 3:
                    if (i9 < 0) {
                        j3 += (long) i9;
                    }
                    break;
                case 4:
                    j3 += (long) i9;
                    break;
                case 5:
                    if (i9 > 0) {
                        j3 += (long) i9;
                    }
                    break;
                case 6:
                case 7:
                case 8:
                    long jAbs = Math.abs(j4);
                    long jAbs2 = jAbs - (Math.abs(64L) - jAbs);
                    if (jAbs2 != 0 ? jAbs2 > 0 : !(roundingMode != RoundingMode.HALF_UP && (roundingMode != RoundingMode.HALF_EVEN || (1 & j3) == 0))) {
                        j3 += (long) i9;
                    }
                    break;
                default:
                    throw new AssertionError();
            }
        }
        int i10 = (int) j3;
        com.google.common.base.y.h(((long) i10) == j3, "Out of range: %s", j3);
        this.f6609a = new AtomicLongArray(i10);
        this.f6610b = (s) v.f6616a.get();
    }

    public static long[] e(AtomicLongArray atomicLongArray) {
        int length = atomicLongArray.length();
        long[] jArr = new long[length];
        for (int i9 = 0; i9 < length; i9++) {
            jArr[i9] = atomicLongArray.get(i9);
        }
        return jArr;
    }

    public final long a() {
        return ((long) this.f6609a.length()) * 64;
    }

    public final boolean b(long j2) {
        return ((1 << ((int) j2)) & this.f6609a.get((int) (j2 >>> 6))) != 0;
    }

    public final void c(int i9, long j2) {
        long j3;
        long j4;
        do {
            j3 = this.f6609a.get(i9);
            j4 = j3 | j2;
            if (j3 == j4) {
                return;
            }
        } while (!this.f6609a.compareAndSet(i9, j3, j4));
        this.f6610b.add(Long.bitCount(j4) - Long.bitCount(j3));
    }

    public final boolean d(long j2) {
        long j3;
        long j4;
        if (b(j2)) {
            return false;
        }
        int i9 = (int) (j2 >>> 6);
        long j10 = 1 << ((int) j2);
        do {
            j3 = this.f6609a.get(i9);
            j4 = j3 | j10;
            if (j3 == j4) {
                return false;
            }
        } while (!this.f6609a.compareAndSet(i9, j3, j4));
        this.f6610b.increment();
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            return Arrays.equals(e(this.f6609a), e(((h) obj).f6609a));
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(e(this.f6609a));
    }

    public h(long[] jArr) {
        com.google.common.base.y.f("data length is zero!", jArr.length > 0);
        this.f6609a = new AtomicLongArray(jArr);
        this.f6610b = (s) v.f6616a.get();
        long jBitCount = 0;
        for (long j2 : jArr) {
            jBitCount += (long) Long.bitCount(j2);
        }
        this.f6610b.add(jBitCount);
    }
}
