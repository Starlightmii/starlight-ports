package org.apache.commons.compress.archivers.cpio;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class CpioUtil {
    public static long byteArray2long(byte[] bArr, boolean z10) {
        if (bArr.length % 2 != 0) {
            throw new UnsupportedOperationException();
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        if (!z10) {
            for (int i7 = 0; i7 < bArrCopyOf.length; i7 += 2) {
                byte b10 = bArrCopyOf[i7];
                int i10 = i7 + 1;
                bArrCopyOf[i7] = bArrCopyOf[i10];
                bArrCopyOf[i10] = b10;
            }
        }
        long j = bArrCopyOf[0] & 255;
        for (int i11 = 1; i11 < bArrCopyOf.length; i11++) {
            j = (j << 8) | ((long) (bArrCopyOf[i11] & 255));
        }
        return j;
    }

    public static long fileType(long j) {
        return j & 61440;
    }

    public static byte[] long2byteArray(long j, int i7, boolean z10) {
        byte[] bArr = new byte[i7];
        if (i7 % 2 != 0 || i7 < 2) {
            throw new UnsupportedOperationException();
        }
        for (int i10 = i7 - 1; i10 >= 0; i10--) {
            bArr[i10] = (byte) (255 & j);
            j >>= 8;
        }
        if (!z10) {
            for (int i11 = 0; i11 < i7; i11 += 2) {
                byte b10 = bArr[i11];
                int i12 = i11 + 1;
                bArr[i11] = bArr[i12];
                bArr[i12] = b10;
            }
        }
        return bArr;
    }
}
