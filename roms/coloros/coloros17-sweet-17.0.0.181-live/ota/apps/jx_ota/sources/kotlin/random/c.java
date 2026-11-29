package kotlin.random;

import androidx.view.e;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {
    public static final Random$Default Default = new Random$Default(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f10934a;

    static {
        Integer num = qf.a.f12677a;
        f10934a = (num == null || num.intValue() >= 34) ? new uf.a() : new b();
    }

    public static /* synthetic */ byte[] nextBytes$default(c cVar, byte[] bArr, int i9, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: nextBytes");
        }
        if ((i11 & 2) != 0) {
            i9 = 0;
        }
        if ((i11 & 4) != 0) {
            i10 = bArr.length;
        }
        return cVar.nextBytes(bArr, i9, i10);
    }

    public abstract int nextBits(int i9);

    public boolean nextBoolean() {
        return nextBits(1) != 0;
    }

    public byte[] nextBytes(byte[] array, int i9, int i10) {
        j.g(array, "array");
        if (i9 < 0 || i9 > array.length || i10 < 0 || i10 > array.length) {
            throw new IllegalArgumentException(dc.a.g(e.t("fromIndex (", i9, ") or toIndex (", i10, ") are out of range: 0.."), array.length, '.').toString());
        }
        if (i9 > i10) {
            throw new IllegalArgumentException(("fromIndex (" + i9 + ") must be not greater than toIndex (" + i10 + ").").toString());
        }
        int i11 = (i10 - i9) / 4;
        for (int i12 = 0; i12 < i11; i12++) {
            int iNextInt = nextInt();
            array[i9] = (byte) iNextInt;
            array[i9 + 1] = (byte) (iNextInt >>> 8);
            array[i9 + 2] = (byte) (iNextInt >>> 16);
            array[i9 + 3] = (byte) (iNextInt >>> 24);
            i9 += 4;
        }
        int i13 = i10 - i9;
        int iNextBits = nextBits(i13 * 8);
        for (int i14 = 0; i14 < i13; i14++) {
            array[i9 + i14] = (byte) (iNextBits >>> (i14 * 8));
        }
        return array;
    }

    public double nextDouble() {
        return ((((long) nextBits(26)) << 27) + ((long) nextBits(27))) / 9.007199254740992E15d;
    }

    public float nextFloat() {
        return nextBits(24) / 1.6777216E7f;
    }

    public abstract int nextInt();

    public int nextInt(int i9) {
        return nextInt(0, i9);
    }

    public long nextLong() {
        return (((long) nextInt()) << 32) + ((long) nextInt());
    }

    public double nextDouble(double d) {
        return nextDouble(0.0d, d);
    }

    public int nextInt(int i9, int i10) {
        int iNextInt;
        int i11;
        int iNextBits;
        if (i10 <= i9) {
            throw new IllegalArgumentException(a8.e.f(Integer.valueOf(i9), Integer.valueOf(i10)).toString());
        }
        int i12 = i10 - i9;
        if (i12 > 0 || i12 == Integer.MIN_VALUE) {
            if (((-i12) & i12) == i12) {
                iNextBits = nextBits(31 - Integer.numberOfLeadingZeros(i12));
            } else {
                do {
                    iNextInt = nextInt() >>> 1;
                    i11 = iNextInt % i12;
                } while ((i12 - 1) + (iNextInt - i11) < 0);
                iNextBits = i11;
            }
            return i9 + iNextBits;
        }
        while (true) {
            int iNextInt2 = nextInt();
            if (i9 <= iNextInt2 && iNextInt2 < i10) {
                return iNextInt2;
            }
        }
    }

    public long nextLong(long j2) {
        return nextLong(0L, j2);
    }

    public double nextDouble(double d, double d10) {
        double dNextDouble;
        if (d10 > d) {
            double d11 = d10 - d;
            if (Double.isInfinite(d11) && !Double.isInfinite(d) && !Double.isNaN(d) && !Double.isInfinite(d10) && !Double.isNaN(d10)) {
                double d12 = 2;
                double dNextDouble2 = ((d10 / d12) - (d / d12)) * nextDouble();
                dNextDouble = d + dNextDouble2 + dNextDouble2;
            } else {
                dNextDouble = d + (nextDouble() * d11);
            }
            return dNextDouble >= d10 ? Math.nextAfter(d10, Double.NEGATIVE_INFINITY) : dNextDouble;
        }
        throw new IllegalArgumentException(a8.e.f(Double.valueOf(d), Double.valueOf(d10)).toString());
    }

    public long nextLong(long j2, long j3) {
        long jNextLong;
        long j4;
        long jNextBits;
        int iNextInt;
        if (j3 <= j2) {
            throw new IllegalArgumentException(a8.e.f(Long.valueOf(j2), Long.valueOf(j3)).toString());
        }
        long j10 = j3 - j2;
        if (j10 > 0) {
            if (((-j10) & j10) == j10) {
                int i9 = (int) j10;
                int i10 = (int) (j10 >>> 32);
                if (i9 != 0) {
                    iNextInt = nextBits(31 - Integer.numberOfLeadingZeros(i9));
                } else if (i10 == 1) {
                    iNextInt = nextInt();
                } else {
                    jNextBits = (((long) nextBits(31 - Integer.numberOfLeadingZeros(i10))) << 32) + (((long) nextInt()) & 4294967295L);
                }
                jNextBits = ((long) iNextInt) & 4294967295L;
            } else {
                do {
                    jNextLong = nextLong() >>> 1;
                    j4 = jNextLong % j10;
                } while ((j10 - 1) + (jNextLong - j4) < 0);
                jNextBits = j4;
            }
            return j2 + jNextBits;
        }
        while (true) {
            long jNextLong2 = nextLong();
            if (j2 <= jNextLong2 && jNextLong2 < j3) {
                return jNextLong2;
            }
        }
    }

    public byte[] nextBytes(byte[] array) {
        j.g(array, "array");
        return nextBytes(array, 0, array.length);
    }

    public byte[] nextBytes(int i9) {
        return nextBytes(new byte[i9]);
    }
}
