package io.protostuff;

import java.io.UTFDataFormatException;
import okio.Utf8;

/* JADX INFO: loaded from: classes2.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f10004a = Boolean.getBoolean("io.protostuff.cesu8_compat");

    public static String a(int i9, byte[] bArr, int i10) throws UTFDataFormatException {
        char[] cArr = new char[i10];
        int i11 = 0;
        int i12 = 0;
        while (i11 < i10) {
            int i13 = bArr[i9 + i11] & 255;
            if (i13 > 127) {
                break;
            }
            cArr[i12] = (char) i13;
            i11++;
            i12++;
        }
        while (i11 < i10) {
            byte b4 = bArr[i9 + i11];
            int i14 = b4 & 255;
            int i15 = i14 >> 4;
            if (i15 <= 7) {
                cArr[i12] = (char) i14;
                i11++;
                i12++;
            } else if (i15 == 12 || i15 == 13) {
                i11 += 2;
                if (i11 > i10) {
                    throw new UTFDataFormatException("Malformed input: Partial character at end");
                }
                byte b6 = bArr[(i9 + i11) - 1];
                if ((b6 & 192) != 128) {
                    throw new UTFDataFormatException(androidx.view.e.f(i11, "Malformed input around byte "));
                }
                cArr[i12] = (char) (((b4 & 31) << 6) | (b6 & Utf8.REPLACEMENT_BYTE));
                i12++;
            } else if (i15 == 14) {
                int i16 = i11 + 3;
                if (i16 > i10) {
                    throw new UTFDataFormatException("Malformed input: Partial character at end");
                }
                int i17 = i9 + i16;
                byte b10 = bArr[i17 - 2];
                byte b11 = bArr[i17 - 1];
                if ((b10 & 192) != 128 || (b11 & 192) != 128) {
                    throw new UTFDataFormatException("Malformed input around byte " + (i11 + 2));
                }
                cArr[i12] = (char) (((b4 & 15) << 12) | ((b10 & Utf8.REPLACEMENT_BYTE) << 6) | (b11 & Utf8.REPLACEMENT_BYTE));
                i12++;
                i11 = i16;
            } else {
                if ((i14 >> 3) != 30) {
                    throw new UTFDataFormatException(androidx.view.e.f(i11, "Malformed input at byte "));
                }
                i11 += 4;
                if (i11 > i10) {
                    throw new UTFDataFormatException("Malformed input: Partial character at end");
                }
                int i18 = i9 + i11;
                int i19 = ((b4 & 7) << 18) | ((bArr[i18 - 3] & Utf8.REPLACEMENT_BYTE) << 12) | ((bArr[i18 - 2] & Utf8.REPLACEMENT_BYTE) << 6) | (bArr[i18 - 1] & Utf8.REPLACEMENT_BYTE);
                int i20 = i12 + 1;
                cArr[i12] = (char) ((i19 >>> 10) + Utf8.HIGH_SURROGATE_HEADER);
                i12 += 2;
                cArr[i20] = (char) ((i19 & 1023) + Utf8.LOG_SURROGATE_HEADER);
            }
        }
        return new String(cArr, 0, i12);
    }
}
