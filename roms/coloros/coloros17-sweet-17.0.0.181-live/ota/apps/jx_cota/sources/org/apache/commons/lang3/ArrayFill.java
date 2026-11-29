package org.apache.commons.lang3;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class ArrayFill {
    private ArrayFill() {
    }

    public static byte[] fill(byte[] bArr, byte b10) {
        Arrays.fill(bArr, b10);
        return bArr;
    }

    public static char[] fill(char[] cArr, char c5) {
        Arrays.fill(cArr, c5);
        return cArr;
    }

    public static double[] fill(double[] dArr, double d) {
        Arrays.fill(dArr, d);
        return dArr;
    }

    public static float[] fill(float[] fArr, float f2) {
        Arrays.fill(fArr, f2);
        return fArr;
    }

    public static int[] fill(int[] iArr, int i7) {
        Arrays.fill(iArr, i7);
        return iArr;
    }

    public static long[] fill(long[] jArr, long j) {
        Arrays.fill(jArr, j);
        return jArr;
    }

    public static short[] fill(short[] sArr, short s9) {
        Arrays.fill(sArr, s9);
        return sArr;
    }

    public static <T> T[] fill(T[] tArr, T t9) {
        Arrays.fill(tArr, t9);
        return tArr;
    }
}
