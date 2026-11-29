package com.allawn.cryptography.util;

import androidx.view.e;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes.dex */
public class PackUtil {
    private static final String EMPTY_STRING = "";
    private static final long M32L = 4294967295L;

    public static String concat(String str, String... strArr) {
        StringBuilder sb2 = new StringBuilder();
        for (String str2 : strArr) {
            if (str2 != null) {
                sb2.append(str2);
                sb2.append(str);
            }
        }
        if (sb2.length() == 0) {
            return null;
        }
        sb2.delete(sb2.length() - str.length(), sb2.length());
        return new String(sb2);
    }

    public static String concatWithoutSeparator(String... strArr) {
        return concat("", strArr);
    }

    public static BigInteger fromUnsignedByteArray(byte[] bArr, int i9, int i10) {
        if (i9 != 0 || i10 != bArr.length) {
            byte[] bArr2 = new byte[i10];
            System.arraycopy(bArr, i9, bArr2, 0, i10);
            bArr = bArr2;
        }
        return new BigInteger(1, bArr);
    }

    public static void i2osp(int i9, int i10, byte[] bArr, int i11) {
        if (i9 >= Math.pow(256.0d, i10)) {
            throw new IllegalArgumentException(e.f(i9, "Integer too large : "));
        }
        if (bArr.length - i11 < i10) {
            StringBuilder sbR = e.r(i10, "Insufficient output space. outLen = ", ", out.length ");
            sbR.append(bArr.length);
            sbR.append(", outOff = ");
            sbR.append(i11);
            throw new IllegalArgumentException(sbR.toString());
        }
        int i12 = (i11 + i10) - 1;
        for (int i13 = 0; i13 < i10; i13++) {
            bArr[i12 - i13] = (byte) (i9 >>> (i13 * 8));
        }
    }

    public static void intToLittleEndian(int i9, byte[] bArr, int i10) {
        bArr[i10] = (byte) i9;
        bArr[i10 + 1] = (byte) (i9 >>> 8);
        bArr[i10 + 2] = (byte) (i9 >>> 16);
        bArr[i10 + 3] = (byte) (i9 >>> 24);
    }

    public static long intToLong(int i9) {
        return ((long) i9) & M32L;
    }

    public static void intsToLittleEndian(int[] iArr, byte[] bArr, int i9) {
        for (int i10 : iArr) {
            intToLittleEndian(i10, bArr, i9);
            i9 += 4;
        }
    }

    public static int littleEndianToInt(byte[] bArr, int i9) {
        return ((bArr[i9 + 3] & 255) << 24) | (bArr[i9] & 255) | ((bArr[i9 + 1] & 255) << 8) | ((bArr[i9 + 2] & 255) << 16);
    }

    public static void littleEndianToInts(byte[] bArr, int i9, int[] iArr) {
        for (int i10 = 0; i10 < iArr.length; i10++) {
            iArr[i10] = littleEndianToInt(bArr, i9);
            i9 += 4;
        }
    }

    public static long littleEndianToLong(byte[] bArr, int i9) {
        return ((((long) littleEndianToInt(bArr, i9 + 4)) & M32L) << 32) | (((long) littleEndianToInt(bArr, i9)) & M32L);
    }

    public static void littleEndianToLongs(byte[] bArr, int i9, long[] jArr) {
        for (int i10 = 0; i10 < jArr.length; i10++) {
            jArr[i10] = littleEndianToLong(bArr, i9);
            i9 += 8;
        }
    }

    public static void longToLittleEndian(long[] jArr, byte[] bArr, int i9) {
        for (long j2 : jArr) {
            longToLittleEndian(j2, bArr, i9);
            i9 += 8;
        }
    }

    public static byte[] toUnsignedByteArray(BigInteger bigInteger) {
        byte[] byteArray = bigInteger.toByteArray();
        int iBitLength = (bigInteger.bitLength() + 7) / 8;
        if (byteArray.length == iBitLength) {
            return byteArray;
        }
        byte[] bArr = new byte[iBitLength];
        int length = byteArray.length - iBitLength;
        int iMax = Math.max(length, 0);
        int iMax2 = Math.max(-length, 0);
        if (length <= 0) {
            iBitLength = byteArray.length;
        }
        System.arraycopy(byteArray, iMax, bArr, iMax2, iBitLength);
        return bArr;
    }

    public static int[] littleEndianToInts(byte[] bArr) {
        int length = bArr.length / 4;
        int[] iArr = new int[length];
        byte[] bArr2 = new byte[4];
        for (int i9 = 0; i9 < length; i9++) {
            System.arraycopy(bArr, i9 * 4, bArr2, 0, 4);
            iArr[i9] = littleEndianToInt(bArr2, 0);
        }
        return iArr;
    }

    public static void longToLittleEndian(long j2, byte[] bArr, int i9) {
        intToLittleEndian((int) (M32L & j2), bArr, i9);
        intToLittleEndian((int) (j2 >>> 32), bArr, i9 + 4);
    }
}
