package com.oplus.systemui.plugins.r8;

import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random$Default;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.ij, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0266ij {
    public static final Random$Default b = new Random$Default(0);
    public static final AbstractC0525s c;

    static {
        Integer num = Xc.a;
        c = (num == null || num.intValue() >= 34) ? new C0321ki() : new C0564ta();
    }

    public abstract int a(int i);

    public abstract int b();

    public abstract int c(int i);

    public int d() {
        int iB;
        int i;
        do {
            iB = b() >>> 1;
            i = iB % 3;
        } while ((iB - i) + 2 < 0);
        return i;
    }

    public abstract long e();

    public long f(long j, long j2) {
        long jE;
        long j3;
        long jA;
        int iB;
        if (j2 <= j) {
            Long from = Long.valueOf(j);
            Long until = Long.valueOf(j2);
            Intrinsics.checkNotNullParameter(from, "from");
            Intrinsics.checkNotNullParameter(until, "until");
            throw new IllegalArgumentException(("Random range is empty: [" + from + ", " + until + ").").toString());
        }
        long j4 = j2 - j;
        if (j4 > 0) {
            if (((-j4) & j4) == j4) {
                int i = (int) j4;
                int i2 = (int) (j4 >>> 32);
                if (i != 0) {
                    iB = a(31 - Integer.numberOfLeadingZeros(i));
                } else if (i2 == 1) {
                    iB = b();
                } else {
                    jA = (((long) a(31 - Integer.numberOfLeadingZeros(i2))) << 32) + (((long) b()) & 4294967295L);
                }
                jA = ((long) iB) & 4294967295L;
            } else {
                do {
                    jE = e() >>> 1;
                    j3 = jE % j4;
                } while ((j4 - 1) + (jE - j3) < 0);
                jA = j3;
            }
            return j + jA;
        }
        while (true) {
            long jE2 = e();
            if (j <= jE2 && jE2 < j2) {
                return jE2;
            }
        }
    }
}
