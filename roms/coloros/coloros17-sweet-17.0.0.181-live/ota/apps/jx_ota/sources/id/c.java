package id;

import com.allawn.cryptography.util.cbor.CborTagType;
import okio.Segment;
import okio.Utf8;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final byte[] f9948g = {13, 10};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final byte[] f9949h = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final byte[] f9950i = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, 62, -1, Utf8.REPLACEMENT_BYTE, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, Utf8.REPLACEMENT_BYTE, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9952b;
    public final byte[] c;
    public final byte[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f9953e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f9954f;

    public c(int i9, byte[] bArr) {
        int length = bArr.length;
        this.f9951a = (i9 <= 0 || length <= 0) ? 0 : (i9 / 4) * 4;
        this.f9952b = length;
        for (byte b4 : bArr) {
            if (61 != b4) {
                if (b4 >= 0) {
                    byte[] bArr2 = f9950i;
                    if (b4 >= 123 || bArr2[b4] == -1) {
                    }
                }
            }
            throw new IllegalArgumentException(dc.a.u("lineSeparator must not contain base64 characters: [", new String(bArr), "]"));
        }
        if (i9 > 0) {
            this.f9954f = bArr.length + 4;
            byte[] bArr3 = new byte[bArr.length];
            this.d = bArr3;
            System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        } else {
            this.f9954f = 4;
            this.d = null;
        }
        this.f9953e = this.f9954f - 1;
        this.c = f9949h;
    }

    public static String c(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            c cVar = new c(0, f9948g);
            long length = ((long) ((bArr.length + 2) / 3)) * ((long) 4);
            int i9 = cVar.f9951a;
            if (i9 > 0) {
                long j2 = i9;
                length += (((length + j2) - 1) / j2) * ((long) cVar.f9952b);
            }
            if (length > CborTagType.MAX_VALUE) {
                throw new IllegalArgumentException("Input array too big, the output array would be bigger (" + length + ") than the specified maximum size of 2147483647");
            }
            if (bArr.length != 0) {
                b bVar = new b();
                cVar.b(bArr, bArr.length, bVar);
                cVar.b(bArr, -1, bVar);
                int i10 = bVar.c - bVar.d;
                byte[] bArr2 = new byte[i10];
                e(bArr2, i10, bVar);
                bArr = bArr2;
            }
        }
        return new String(bArr);
    }

    public static byte[] d(int i9, b bVar) {
        byte[] bArr = bVar.f9944b;
        if (bArr != null && bArr.length >= bVar.c + i9) {
            return bArr;
        }
        if (bArr == null) {
            bVar.f9944b = new byte[Segment.SIZE];
            bVar.c = 0;
            bVar.d = 0;
        } else {
            byte[] bArr2 = new byte[bArr.length * 2];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            bVar.f9944b = bArr2;
        }
        return bVar.f9944b;
    }

    public static void e(byte[] bArr, int i9, b bVar) {
        if (bVar.f9944b != null) {
            int iMin = Math.min(bVar.c - bVar.d, i9);
            System.arraycopy(bVar.f9944b, bVar.d, bArr, 0, iMin);
            int i10 = bVar.d + iMin;
            bVar.d = i10;
            if (i10 >= bVar.c) {
                bVar.f9944b = null;
            }
        }
    }

    public final void a(byte[] bArr, int i9, b bVar) {
        int i10;
        byte b4;
        if (bVar.f9945e) {
            return;
        }
        if (i9 < 0) {
            bVar.f9945e = true;
        }
        int i11 = 0;
        int i12 = 0;
        while (true) {
            i10 = this.f9953e;
            if (i11 >= i9) {
                break;
            }
            byte[] bArrD = d(i10, bVar);
            int i13 = i12 + 1;
            byte b6 = bArr[i12];
            if (b6 == 61) {
                bVar.f9945e = true;
                break;
            }
            if (b6 >= 0 && b6 < 123 && (b4 = f9950i[b6]) >= 0) {
                int i14 = (bVar.f9947g + 1) % 4;
                bVar.f9947g = i14;
                int i15 = (bVar.f9943a << 6) + b4;
                bVar.f9943a = i15;
                if (i14 == 0) {
                    int i16 = bVar.c;
                    int i17 = i16 + 1;
                    bVar.c = i17;
                    bArrD[i16] = (byte) ((i15 >> 16) & 255);
                    int i18 = i16 + 2;
                    bVar.c = i18;
                    bArrD[i17] = (byte) ((i15 >> 8) & 255);
                    bVar.c = i16 + 3;
                    bArrD[i18] = (byte) (i15 & 255);
                }
            }
            i11++;
            i12 = i13;
        }
        if (!bVar.f9945e || bVar.f9947g == 0) {
            return;
        }
        byte[] bArrD2 = d(i10, bVar);
        int i19 = bVar.f9947g;
        if (i19 != 1) {
            if (i19 == 2) {
                int i20 = bVar.f9943a >> 4;
                bVar.f9943a = i20;
                int i21 = bVar.c;
                bVar.c = i21 + 1;
                bArrD2[i21] = (byte) (i20 & 255);
                return;
            }
            if (i19 != 3) {
                throw new IllegalStateException("Impossible modulus " + bVar.f9947g);
            }
            int i22 = bVar.f9943a;
            int i23 = i22 >> 2;
            bVar.f9943a = i23;
            int i24 = bVar.c;
            int i25 = i24 + 1;
            bVar.c = i25;
            bArrD2[i24] = (byte) ((i22 >> 10) & 255);
            bVar.c = i24 + 2;
            bArrD2[i25] = (byte) (i23 & 255);
        }
    }

    public final void b(byte[] bArr, int i9, b bVar) {
        if (bVar.f9945e) {
            return;
        }
        int i10 = this.f9954f;
        byte[] bArr2 = this.c;
        int i11 = this.f9951a;
        byte[] bArr3 = this.d;
        if (i9 >= 0) {
            int i12 = 0;
            int i13 = 0;
            while (i12 < i9) {
                byte[] bArrD = d(i10, bVar);
                int i14 = (bVar.f9947g + 1) % 3;
                bVar.f9947g = i14;
                int i15 = i13 + 1;
                int i16 = bArr[i13];
                if (i16 < 0) {
                    i16 += 256;
                }
                int i17 = (bVar.f9943a << 8) + i16;
                bVar.f9943a = i17;
                if (i14 == 0) {
                    int i18 = bVar.c;
                    int i19 = i18 + 1;
                    bVar.c = i19;
                    bArrD[i18] = bArr2[(i17 >> 18) & 63];
                    int i20 = i18 + 2;
                    bVar.c = i20;
                    bArrD[i19] = bArr2[(i17 >> 12) & 63];
                    int i21 = i18 + 3;
                    bVar.c = i21;
                    bArrD[i20] = bArr2[(i17 >> 6) & 63];
                    int i22 = i18 + 4;
                    bVar.c = i22;
                    bArrD[i21] = bArr2[i17 & 63];
                    int i23 = bVar.f9946f + 4;
                    bVar.f9946f = i23;
                    if (i11 > 0 && i11 <= i23) {
                        System.arraycopy(bArr3, 0, bArrD, i22, bArr3.length);
                        bVar.c += bArr3.length;
                        bVar.f9946f = 0;
                    }
                }
                i12++;
                i13 = i15;
            }
            return;
        }
        bVar.f9945e = true;
        if (bVar.f9947g == 0 && i11 == 0) {
            return;
        }
        byte[] bArrD2 = d(i10, bVar);
        int i24 = bVar.c;
        int i25 = bVar.f9947g;
        if (i25 != 0) {
            byte[] bArr4 = f9949h;
            if (i25 == 1) {
                int i26 = i24 + 1;
                bVar.c = i26;
                int i27 = bVar.f9943a;
                bArrD2[i24] = bArr2[(i27 >> 2) & 63];
                int i28 = i24 + 2;
                bVar.c = i28;
                bArrD2[i26] = bArr2[(i27 << 4) & 63];
                if (bArr2 == bArr4) {
                    int i29 = i24 + 3;
                    bVar.c = i29;
                    bArrD2[i28] = 61;
                    bVar.c = i24 + 4;
                    bArrD2[i29] = 61;
                }
            } else {
                if (i25 != 2) {
                    throw new IllegalStateException("Impossible modulus " + bVar.f9947g);
                }
                int i30 = i24 + 1;
                bVar.c = i30;
                int i31 = bVar.f9943a;
                bArrD2[i24] = bArr2[(i31 >> 10) & 63];
                int i32 = i24 + 2;
                bVar.c = i32;
                bArrD2[i30] = bArr2[(i31 >> 4) & 63];
                int i33 = i24 + 3;
                bVar.c = i33;
                bArrD2[i32] = bArr2[(i31 << 2) & 63];
                if (bArr2 == bArr4) {
                    bVar.c = i24 + 4;
                    bArrD2[i33] = 61;
                }
            }
        }
        int i34 = bVar.f9946f;
        int i35 = bVar.c;
        int i36 = (i35 - i24) + i34;
        bVar.f9946f = i36;
        if (i11 <= 0 || i36 <= 0) {
            return;
        }
        System.arraycopy(bArr3, 0, bArrD2, i35, bArr3.length);
        bVar.c += bArr3.length;
    }
}
