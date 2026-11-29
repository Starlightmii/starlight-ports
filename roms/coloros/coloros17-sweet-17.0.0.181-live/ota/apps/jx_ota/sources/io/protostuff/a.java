package io.protostuff;

import okio.Utf8;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f9988a = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f9989b = new byte[256];

    static {
        for (int i9 = 0; i9 < 256; i9++) {
            f9989b[i9] = -1;
        }
        for (byte b4 = 0; b4 < 64; b4 = (byte) (b4 + 1)) {
            f9989b[f9988a[b4]] = b4;
        }
        f9989b[61] = 0;
    }

    public static void a(byte[] bArr, int i9, byte[] bArr2, int i10, int i11) {
        byte[] bArr3;
        int i12 = i10 % 3;
        int i13 = (i10 - i12) + i9;
        while (true) {
            bArr3 = f9988a;
            if (i9 >= i13) {
                break;
            }
            byte b4 = bArr[i9];
            int i14 = i9 + 2;
            byte b6 = bArr[i9 + 1];
            i9 += 3;
            byte b10 = bArr[i14];
            bArr2[i11] = bArr3[(b4 >>> 2) & 63];
            bArr2[i11 + 1] = bArr3[((b4 << 4) & 63) | ((b6 >>> 4) & 15)];
            int i15 = i11 + 3;
            bArr2[i11 + 2] = bArr3[((b6 << 2) & 63) | ((b10 >>> 6) & 3)];
            i11 += 4;
            bArr2[i15] = bArr3[b10 & Utf8.REPLACEMENT_BYTE];
        }
        if (i12 != 0) {
            if (i12 == 1) {
                byte b11 = bArr[i9];
                bArr2[i11] = bArr3[(b11 >>> 2) & 63];
                bArr2[i11 + 1] = bArr3[(b11 << 4) & 63];
                bArr2[i11 + 2] = 61;
                bArr2[i11 + 3] = 61;
                return;
            }
            if (i12 != 2) {
                throw new IllegalStateException("should not happen");
            }
            int i16 = i9 + 1;
            byte b12 = bArr[i9];
            byte b13 = bArr[i16];
            bArr2[i11] = bArr3[(b12 >>> 2) & 63];
            bArr2[i11 + 1] = bArr3[((b12 << 4) & 63) | ((b13 >>> 4) & 15)];
            bArr2[i11 + 2] = bArr3[(b13 << 2) & 63];
            bArr2[i11 + 3] = 61;
        }
    }
}
