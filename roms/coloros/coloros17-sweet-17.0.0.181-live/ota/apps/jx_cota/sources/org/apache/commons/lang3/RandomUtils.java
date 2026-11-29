package org.apache.commons.lang3;

import java.util.concurrent.ThreadLocalRandom;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class RandomUtils {
    public static boolean nextBoolean() {
        return random().nextBoolean();
    }

    public static byte[] nextBytes(int i7) {
        Validate.isTrue(i7 >= 0, "Count cannot be negative.", new Object[0]);
        byte[] bArr = new byte[i7];
        random().nextBytes(bArr);
        return bArr;
    }

    public static double nextDouble() {
        return nextDouble(0.0d, Double.MAX_VALUE);
    }

    public static float nextFloat() {
        return nextFloat(0.0f, Float.MAX_VALUE);
    }

    public static int nextInt() {
        return nextInt(0, Integer.MAX_VALUE);
    }

    public static long nextLong() {
        return nextLong(Long.MAX_VALUE);
    }

    private static ThreadLocalRandom random() {
        return ThreadLocalRandom.current();
    }

    public static double nextDouble(double d, double d2) {
        Validate.isTrue(d2 >= d, "Start value must be smaller or equal to end value.", new Object[0]);
        Validate.isTrue(d >= 0.0d, "Both range values must be non-negative.", new Object[0]);
        if (d == d2) {
            return d;
        }
        return (random().nextDouble() * (d2 - d)) + d;
    }

    public static float nextFloat(float f2, float f10) {
        Validate.isTrue(f10 >= f2, "Start value must be smaller or equal to end value.", new Object[0]);
        Validate.isTrue(f2 >= 0.0f, "Both range values must be non-negative.", new Object[0]);
        if (f2 == f10) {
            return f2;
        }
        return (random().nextFloat() * (f10 - f2)) + f2;
    }

    public static int nextInt(int i7, int i10) {
        Validate.isTrue(i10 >= i7, "Start value must be smaller or equal to end value.", new Object[0]);
        Validate.isTrue(i7 >= 0, "Both range values must be non-negative.", new Object[0]);
        return i7 == i10 ? i7 : random().nextInt(i10 - i7) + i7;
    }

    private static long nextLong(long j) {
        long jNextLong;
        long j3;
        do {
            jNextLong = random().nextLong() >>> 1;
            j3 = jNextLong % j;
        } while ((j - 1) + (jNextLong - j3) < 0);
        return j3;
    }

    public static long nextLong(long j, long j3) {
        Validate.isTrue(j3 >= j, "Start value must be smaller or equal to end value.", new Object[0]);
        Validate.isTrue(j >= 0, "Both range values must be non-negative.", new Object[0]);
        return j == j3 ? j : j + nextLong(j3 - j);
    }
}
