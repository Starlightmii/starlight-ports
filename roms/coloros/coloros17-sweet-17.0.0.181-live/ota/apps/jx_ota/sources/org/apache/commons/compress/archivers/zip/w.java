package org.apache.commons.compress.archivers.zip;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.Calendar;

/* JADX INFO: loaded from: classes2.dex */
public abstract class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f12305a = 0;

    static {
        Calendar calendar = Calendar.getInstance();
        calendar.set(1, ((int) 0) + 1980);
        calendar.set(2, ((int) 1) - 1);
        calendar.set(5, ((int) 33) & 31);
        calendar.set(11, ((int) 1056) & 31);
        calendar.set(12, ((int) 67584) & 63);
        calendar.set(13, ((int) 4325376) & 62);
        calendar.set(14, 0);
        calendar.getTime().getTime();
    }

    public static byte[] a(byte[] bArr) {
        if (bArr != null) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        return null;
    }

    public static BigInteger b(long j2) {
        if (j2 < -2147483648L) {
            throw new IllegalArgumentException("Negative longs < -2^31 not permitted: [" + j2 + "]");
        }
        if (j2 < 0 && j2 >= -2147483648L) {
            int i9 = (int) j2;
            j2 = i9 < 0 ? ((long) i9) + 4294967296L : i9;
        }
        return BigInteger.valueOf(j2);
    }

    public static void c(byte[] bArr) {
        int length = bArr.length - 1;
        for (int i9 = 0; i9 < bArr.length / 2; i9++) {
            byte b4 = bArr[i9];
            int i10 = length - i9;
            bArr[i9] = bArr[i10];
            bArr[i10] = b4;
        }
    }

    public static long d(BigInteger bigInteger) {
        try {
            return bigInteger.longValueExact();
        } catch (ArithmeticException unused) {
            throw new NumberFormatException("The BigInteger cannot fit inside a 64 bit java long: [" + bigInteger + "]");
        }
    }

    public static byte e(int i9) {
        if (i9 > 255 || i9 < 0) {
            throw new IllegalArgumentException(androidx.view.e.h(i9, "Can only convert non-negative integers between [0,255] to byte: [", "]"));
        }
        return i9 < 128 ? (byte) i9 : (byte) (i9 - 256);
    }
}
