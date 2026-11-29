package io.protostuff;

import com.allawn.cryptography.util.cbor.CborTagType;
import com.oppo.obus.common.report.core.entity.v32.Message;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class s implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f10243a = {9, 99, 999, 9999, 99999, 999999, 9999999, 99999999, 999999999, CborTagType.MAX_VALUE};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final char[] f10244b = {'0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '1', '1', '1', '1', '1', '1', '1', '1', '1', '1', '2', '2', '2', '2', '2', '2', '2', '2', '2', '2', '3', '3', '3', '3', '3', '3', '3', '3', '3', '3', '4', '4', '4', '4', '4', '4', '4', '4', '4', '4', '5', '5', '5', '5', '5', '5', '5', '5', '5', '5', '6', '6', '6', '6', '6', '6', '6', '6', '6', '6', '7', '7', '7', '7', '7', '7', '7', '7', '7', '7', '8', '8', '8', '8', '8', '8', '8', '8', '8', '8', '9', '9', '9', '9', '9', '9', '9', '9', '9', '9'};
    public static final char[] c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9'};
    public static final char[] d = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f10245e = {45, 50, 49, 52, 55, 52, 56, 51, 54, 52, 56};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f10246f = {45, 57, 50, 50, 51, 51, 55, 50, 48, 51, 54, 56, 53, 52, 55, 55, 53, 56, 48, 56};

    public s(q qVar) {
    }

    public static void c(v vVar, h hVar) {
        while (hVar.c - hVar.f9999b <= 0) {
            hVar = hVar.d;
            if (hVar == null) {
                return;
            }
        }
        vVar.getClass();
        throw null;
    }

    public static void e(int i9, int i10, byte[] bArr, int i11) {
        int i12;
        int i13 = i10 + i11;
        if (i9 < 0) {
            i9 = -i9;
            i12 = 45;
        } else {
            i12 = 0;
        }
        while (i9 >= 65536) {
            int i14 = i9 / 100;
            int i15 = i9 - (((i14 << 6) + (i14 << 5)) + (i14 << 2));
            bArr[i13 - 1] = (byte) c[i15];
            i13 -= 2;
            bArr[i13] = (byte) f10244b[i15];
            i9 = i14;
        }
        while (true) {
            int i16 = (52429 * i9) >>> 19;
            int i17 = i13 - 1;
            bArr[i17] = (byte) d[i9 - ((i16 << 3) + (i16 << 1))];
            if (i16 == 0) {
                break;
            }
            i9 = i16;
            i13 = i17;
        }
        if (i12 != 0) {
            bArr[i13 - 2] = (byte) i12;
        }
    }

    public static void g(long j2, byte[] bArr, int i9, int i10) {
        int i11;
        char[] cArr;
        char[] cArr2;
        int i12 = i9 + i10;
        if (j2 < 0) {
            j2 = -j2;
            i11 = 45;
        } else {
            i11 = 0;
        }
        while (true) {
            cArr = f10244b;
            cArr2 = c;
            if (j2 <= 2147483647L) {
                break;
            }
            long j3 = j2 / 100;
            int i13 = (int) (j2 - (((j3 << 6) + (j3 << 5)) + (j3 << 2)));
            bArr[i12 - 1] = (byte) cArr2[i13];
            i12 -= 2;
            bArr[i12] = (byte) cArr[i13];
            j2 = j3;
        }
        int i14 = (int) j2;
        while (i14 >= 65536) {
            int i15 = i14 / 100;
            int i16 = i14 - (((i15 << 6) + (i15 << 5)) + (i15 << 2));
            bArr[i12 - 1] = (byte) cArr2[i16];
            i12 -= 2;
            bArr[i12] = (byte) cArr[i16];
            i14 = i15;
        }
        while (true) {
            int i17 = (52429 * i14) >>> 19;
            int i18 = i12 - 1;
            bArr[i18] = (byte) d[i14 - ((i17 << 3) + (i17 << 1))];
            if (i17 == 0) {
                break;
            }
            i14 = i17;
            i12 = i18;
        }
        if (i11 != 0) {
            bArr[i12 - 2] = (byte) i11;
        }
    }

    public static int h(int i9) {
        int i10 = 0;
        while (i9 > f10243a[i10]) {
            i10++;
        }
        return i10 + 1;
    }

    public static int i(long j2) {
        long j3 = 10;
        for (int i9 = 1; i9 < 19; i9++) {
            if (j2 < j3) {
                return i9;
            }
            j3 *= 10;
        }
        return 19;
    }

    public static byte[] j(Message message, q qVar, h hVar) {
        if (hVar.f9999b != hVar.c) {
            throw new IllegalArgumentException("Buffer previously used and had not been reset.");
        }
        p pVar = new p(hVar);
        try {
            qVar.f(pVar, message);
            byte[] bArr = new byte[pVar.f10248b];
            int i9 = 0;
            do {
                int i10 = hVar.c;
                int i11 = hVar.f9999b;
                int i12 = i10 - i11;
                if (i12 > 0) {
                    System.arraycopy(hVar.f9998a, i11, bArr, i9, i12);
                    i9 += i12;
                }
                hVar = hVar.d;
            } while (hVar != null);
            return bArr;
        } catch (IOException e3) {
            throw new RuntimeException("Serializing to a byte array threw an IOException (should never happen).", e3);
        }
    }

    public static h k(CharSequence charSequence, v vVar, h hVar) {
        int length = charSequence.length();
        if (length == 0) {
            return hVar;
        }
        byte[] bArr = hVar.f9998a;
        int i9 = hVar.c;
        int length2 = bArr.length;
        vVar.f10248b += length;
        int i10 = 0;
        if (i9 + length > length2) {
            int i11 = 0;
            while (i11 < length) {
                if (i9 == length2) {
                    hVar.c = i9;
                    byte[] bArr2 = new byte[512];
                    hVar = new h(bArr2, hVar);
                    length2 = 512;
                    bArr = bArr2;
                    i9 = 0;
                }
                bArr[i9] = (byte) charSequence.charAt(i11);
                i11++;
                i9++;
            }
        } else {
            while (i10 < length) {
                bArr[i9] = (byte) charSequence.charAt(i10);
                i10++;
                i9++;
            }
        }
        hVar.c = i9;
        return hVar;
    }

    public static h l(CharSequence charSequence, v vVar, h hVar) {
        int length = charSequence.length();
        if (length == 0) {
            return hVar;
        }
        int i9 = hVar.c;
        byte[] bArr = hVar.f9998a;
        int length2 = bArr.length;
        vVar.f10248b += length;
        int i10 = 0;
        if (i9 + length <= length2) {
            while (i10 < length) {
                bArr[i9] = (byte) charSequence.charAt(i10);
                i10++;
                i9++;
            }
            hVar.c = i9;
            return hVar;
        }
        int i11 = length2 - i9;
        while (true) {
            int i12 = i11 - 1;
            if (i11 <= 0) {
                throw null;
            }
            bArr[i9] = (byte) charSequence.charAt(i10);
            i11 = i12;
            i9++;
            i10++;
        }
    }

    public static void m(byte[] bArr, int i9, int i10, boolean z10) {
        if (z10) {
            bArr[i10] = (byte) i9;
            bArr[i10 + 1] = (byte) ((i9 >>> 8) & 255);
        } else {
            bArr[i10] = (byte) ((i9 >>> 8) & 255);
            bArr[i10 + 1] = (byte) i9;
        }
    }

    public static void n(int i9, byte[] bArr, int i10) {
        bArr[i10] = (byte) ((i9 >>> 24) & 255);
        bArr[i10 + 1] = (byte) ((i9 >>> 16) & 255);
        bArr[i10 + 2] = (byte) ((i9 >>> 8) & 255);
        bArr[i10 + 3] = (byte) (i9 & 255);
    }

    public static void o(int i9, byte[] bArr, int i10) {
        bArr[i10] = (byte) (i9 & 255);
        bArr[i10 + 1] = (byte) ((i9 >>> 8) & 255);
        bArr[i10 + 2] = (byte) ((i9 >>> 16) & 255);
        bArr[i10 + 3] = (byte) ((i9 >>> 24) & 255);
    }

    public static void p(long j2, byte[] bArr, int i9) {
        bArr[i9] = (byte) (j2 >>> 56);
        bArr[i9 + 1] = (byte) (j2 >>> 48);
        bArr[i9 + 2] = (byte) (j2 >>> 40);
        bArr[i9 + 3] = (byte) (j2 >>> 32);
        bArr[i9 + 4] = (byte) (j2 >>> 24);
        bArr[i9 + 5] = (byte) (j2 >>> 16);
        bArr[i9 + 6] = (byte) (j2 >>> 8);
        bArr[i9 + 7] = (byte) j2;
    }

    public static void q(long j2, byte[] bArr, int i9) {
        bArr[i9] = (byte) j2;
        bArr[i9 + 1] = (byte) (j2 >>> 8);
        bArr[i9 + 2] = (byte) (j2 >>> 16);
        bArr[i9 + 3] = (byte) (j2 >>> 24);
        bArr[i9 + 4] = (byte) (j2 >>> 32);
        bArr[i9 + 5] = (byte) (j2 >>> 40);
        bArr[i9 + 6] = (byte) (j2 >>> 48);
        bArr[i9 + 7] = (byte) (j2 >>> 56);
    }

    public static h r(CharSequence charSequence, int i9, int i10, byte[] bArr, int i11, int i12, v vVar, h hVar) {
        while (true) {
            char c4 = 0;
            while (i9 != i10 && i11 != i12) {
                int i13 = i9 + 1;
                char cCharAt = charSequence.charAt(i9);
                if (cCharAt >= 128) {
                    c4 = cCharAt;
                    i9 = i13;
                    break;
                }
                bArr[i11] = (byte) cCharAt;
                i11++;
                c4 = cCharAt;
                i9 = i13;
            }
            if (i9 == i10 && c4 < 128) {
                vVar.f10248b = (i11 - hVar.c) + vVar.f10248b;
                hVar.c = i11;
                return hVar;
            }
            int length = 512;
            if (i11 == i12) {
                vVar.f10248b = (i11 - hVar.c) + vVar.f10248b;
                hVar.c = i11;
                h hVar2 = hVar.d;
                if (hVar2 == null) {
                    bArr = new byte[512];
                    hVar = new h(bArr, hVar);
                    i11 = 0;
                } else {
                    i11 = hVar2.f9999b;
                    hVar2.c = i11;
                    byte[] bArr2 = hVar2.f9998a;
                    hVar = hVar2;
                    bArr = bArr2;
                    i12 = bArr2.length;
                }
            } else if (c4 < 2048) {
                if (i11 == i12) {
                    vVar.f10248b = (i11 - hVar.c) + vVar.f10248b;
                    hVar.c = i11;
                    h hVar3 = hVar.d;
                    if (hVar3 == null) {
                        bArr = new byte[512];
                        hVar = new h(bArr, hVar);
                        i11 = 0;
                        i12 = 512;
                    } else {
                        i11 = hVar3.f9999b;
                        hVar3.c = i11;
                        byte[] bArr3 = hVar3.f9998a;
                        hVar = hVar3;
                        bArr = bArr3;
                        i12 = bArr3.length;
                    }
                }
                int i14 = i11 + 1;
                bArr[i11] = (byte) (((c4 >> 6) & 31) | 192);
                if (i14 == i12) {
                    vVar.f10248b = (i14 - hVar.c) + vVar.f10248b;
                    hVar.c = i14;
                    h hVar4 = hVar.d;
                    if (hVar4 == null) {
                        bArr = new byte[512];
                        hVar = new h(bArr, hVar);
                        i14 = 0;
                    } else {
                        i14 = hVar4.f9999b;
                        hVar4.c = i14;
                        byte[] bArr4 = hVar4.f9998a;
                        length = bArr4.length;
                        hVar = hVar4;
                        bArr = bArr4;
                    }
                } else {
                    length = i12;
                }
                i11 = i14 + 1;
                bArr[i14] = (byte) ((c4 & '?') | 128);
            } else if (Character.isHighSurrogate(c4) && i9 < i10 && Character.isLowSurrogate(charSequence.charAt(i9))) {
                if (i11 == i12) {
                    vVar.f10248b = (i11 - hVar.c) + vVar.f10248b;
                    hVar.c = i11;
                    h hVar5 = hVar.d;
                    if (hVar5 == null) {
                        bArr = new byte[512];
                        hVar = new h(bArr, hVar);
                        i11 = 0;
                        i12 = 512;
                    } else {
                        i11 = hVar5.f9999b;
                        hVar5.c = i11;
                        byte[] bArr5 = hVar5.f9998a;
                        hVar = hVar5;
                        bArr = bArr5;
                        i12 = bArr5.length;
                    }
                }
                int codePoint = Character.toCodePoint(c4, charSequence.charAt(i9));
                int i15 = i11 + 1;
                bArr[i11] = (byte) (((codePoint >> 18) & 7) | 240);
                if (i15 == i12) {
                    vVar.f10248b = (i15 - hVar.c) + vVar.f10248b;
                    hVar.c = i15;
                    h hVar6 = hVar.d;
                    if (hVar6 == null) {
                        bArr = new byte[512];
                        hVar = new h(bArr, hVar);
                        i15 = 0;
                        i12 = 512;
                    } else {
                        i15 = hVar6.f9999b;
                        hVar6.c = i15;
                        byte[] bArr6 = hVar6.f9998a;
                        i12 = bArr6.length;
                        hVar = hVar6;
                        bArr = bArr6;
                    }
                }
                int i16 = i15 + 1;
                bArr[i15] = (byte) (((codePoint >> 12) & 63) | 128);
                if (i16 == i12) {
                    vVar.f10248b = (i16 - hVar.c) + vVar.f10248b;
                    hVar.c = i16;
                    h hVar7 = hVar.d;
                    if (hVar7 == null) {
                        bArr = new byte[512];
                        hVar = new h(bArr, hVar);
                        i16 = 0;
                        i12 = 512;
                    } else {
                        i16 = hVar7.f9999b;
                        hVar7.c = i16;
                        byte[] bArr7 = hVar7.f9998a;
                        hVar = hVar7;
                        bArr = bArr7;
                        i12 = bArr7.length;
                    }
                }
                int i17 = i16 + 1;
                bArr[i16] = (byte) (((codePoint >> 6) & 63) | 128);
                if (i17 == i12) {
                    vVar.f10248b = (i17 - hVar.c) + vVar.f10248b;
                    hVar.c = i17;
                    h hVar8 = hVar.d;
                    if (hVar8 == null) {
                        bArr = new byte[512];
                        hVar = new h(bArr, hVar);
                        i17 = 0;
                    } else {
                        i17 = hVar8.f9999b;
                        hVar8.c = i17;
                        byte[] bArr8 = hVar8.f9998a;
                        length = bArr8.length;
                        hVar = hVar8;
                        bArr = bArr8;
                    }
                } else {
                    length = i12;
                }
                i11 = i17 + 1;
                bArr[i17] = (byte) ((codePoint & 63) | 128);
                i9++;
            } else {
                if (i11 == i12) {
                    vVar.f10248b = (i11 - hVar.c) + vVar.f10248b;
                    hVar.c = i11;
                    h hVar9 = hVar.d;
                    if (hVar9 == null) {
                        bArr = new byte[512];
                        hVar = new h(bArr, hVar);
                        i11 = 0;
                        i12 = 512;
                    } else {
                        i11 = hVar9.f9999b;
                        hVar9.c = i11;
                        byte[] bArr9 = hVar9.f9998a;
                        hVar = hVar9;
                        bArr = bArr9;
                        i12 = bArr9.length;
                    }
                }
                int i18 = i11 + 1;
                bArr[i11] = (byte) (((c4 >> '\f') & 15) | 224);
                if (i18 == i12) {
                    vVar.f10248b = (i18 - hVar.c) + vVar.f10248b;
                    hVar.c = i18;
                    h hVar10 = hVar.d;
                    if (hVar10 == null) {
                        bArr = new byte[512];
                        hVar = new h(bArr, hVar);
                        i18 = 0;
                        i12 = 512;
                    } else {
                        i18 = hVar10.f9999b;
                        hVar10.c = i18;
                        byte[] bArr10 = hVar10.f9998a;
                        i12 = bArr10.length;
                        hVar = hVar10;
                        bArr = bArr10;
                    }
                }
                int i19 = i18 + 1;
                bArr[i18] = (byte) (((c4 >> 6) & 63) | 128);
                if (i19 == i12) {
                    vVar.f10248b = (i19 - hVar.c) + vVar.f10248b;
                    hVar.c = i19;
                    h hVar11 = hVar.d;
                    if (hVar11 == null) {
                        bArr = new byte[512];
                        hVar = new h(bArr, hVar);
                        i19 = 0;
                    } else {
                        i19 = hVar11.f9999b;
                        hVar11.c = i19;
                        byte[] bArr11 = hVar11.f9998a;
                        length = bArr11.length;
                        hVar = hVar11;
                        bArr = bArr11;
                    }
                } else {
                    length = i12;
                }
                bArr[i19] = (byte) ((c4 & '?') | 128);
                i11 = i19 + 1;
            }
            i12 = length;
        }
    }

    public static h s(CharSequence charSequence, int i9, v vVar, h hVar) {
        byte[] bArr = hVar.f9998a;
        int i10 = hVar.c;
        int i11 = i10 + i9;
        int i12 = i10;
        int i13 = 0;
        char c4 = 0;
        while (true) {
            if (i13 != i9) {
                int i14 = i13 + 1;
                char cCharAt = charSequence.charAt(i13);
                if (cCharAt < 128) {
                    bArr[i12] = (byte) cCharAt;
                    i12++;
                    c4 = cCharAt;
                    i13 = i14;
                } else {
                    c4 = cCharAt;
                    i13 = i14;
                }
            }
            if (i13 == i9 && c4 < 128) {
                vVar.f10248b = (i12 - hVar.c) + vVar.f10248b;
                hVar.c = i12;
                return hVar;
            }
            if (c4 < 2048) {
                i11++;
                if (i11 > bArr.length) {
                    vVar.f10248b = (i12 - hVar.c) + vVar.f10248b;
                    hVar.c = i12;
                    return r(charSequence, i13 - 1, i9, bArr, i12, bArr.length, vVar, hVar);
                }
                int i15 = i12 + 1;
                bArr[i12] = (byte) (((c4 >> 6) & 31) | 192);
                i12 += 2;
                bArr[i15] = (byte) ((c4 & '?') | 128);
            } else {
                char c6 = c4;
                if (Character.isHighSurrogate(c6) && i13 < i9 && Character.isLowSurrogate(charSequence.charAt(i13))) {
                    i11 += 3;
                    if (i11 > bArr.length) {
                        vVar.f10248b = (i12 - hVar.c) + vVar.f10248b;
                        hVar.c = i12;
                        return r(charSequence, i13 - 1, i9, bArr, i12, bArr.length, vVar, hVar);
                    }
                    int codePoint = Character.toCodePoint(c6, charSequence.charAt(i13));
                    bArr[i12] = (byte) (((codePoint >> 18) & 7) | 240);
                    bArr[i12 + 1] = (byte) (((codePoint >> 12) & 63) | 128);
                    int i16 = i12 + 3;
                    bArr[i12 + 2] = (byte) (((codePoint >> 6) & 63) | 128);
                    i12 += 4;
                    bArr[i16] = (byte) ((codePoint & 63) | 128);
                    i13++;
                } else {
                    i11 += 2;
                    if (i11 > bArr.length) {
                        vVar.f10248b = (i12 - hVar.c) + vVar.f10248b;
                        hVar.c = i12;
                        return r(charSequence, i13 - 1, i9, bArr, i12, bArr.length, vVar, hVar);
                    }
                    bArr[i12] = (byte) (((c4 >> '\f') & 15) | 224);
                    int i17 = i12 + 2;
                    bArr[i12 + 1] = (byte) (((c4 >> 6) & 63) | 128);
                    i12 += 3;
                    bArr[i17] = (byte) ((c4 & '?') | 128);
                }
            }
            c4 = 0;
        }
    }

    public static h t(CharSequence charSequence, int i9, int i10, int i11, v vVar, h hVar) {
        int i12;
        int i13;
        int i14;
        int i15 = vVar.f10248b;
        int i16 = hVar.c;
        int i17 = i16 + i11;
        byte[] bArr = hVar.f9998a;
        if (i17 > bArr.length) {
            int i18 = i9 + i11;
            if (i18 <= 512) {
                i18 = 512;
            }
            h hVar2 = new h(i18, hVar);
            hVar2.c = i11;
            h hVarS = s(charSequence, i9, vVar, hVar2);
            int i19 = vVar.f10248b - i15;
            byte[] bArr2 = hVar2.f9998a;
            if (i19 < i10) {
                System.arraycopy(bArr2, i11, bArr2, i11 - 1, hVar2.c - i11);
                i14 = i11 - 1;
                hVar2.c--;
            } else {
                i14 = i11;
            }
            vVar.f10248b += i14;
            int i20 = 0;
            while (true) {
                i14--;
                if (i14 <= 0) {
                    bArr2[i20] = (byte) i19;
                    return hVarS;
                }
                bArr2[i20] = (byte) ((i19 & 127) | 128);
                i19 >>>= 7;
                i20++;
            }
        } else if (i17 + i9 > bArr.length) {
            hVar.c = i17;
            h hVarR = r(charSequence, 0, i9, bArr, i17, bArr.length, vVar, hVar);
            int i21 = vVar.f10248b - i15;
            if (i21 < i10) {
                System.arraycopy(bArr, i17, bArr, i17 - 1, hVar.c - i17);
                i13 = i11 - 1;
                hVar.c--;
            } else {
                i13 = i11;
            }
            vVar.f10248b += i13;
            while (true) {
                i13--;
                if (i13 <= 0) {
                    bArr[i16] = (byte) i21;
                    return hVarR;
                }
                bArr[i16] = (byte) ((i21 & 127) | 128);
                i21 >>>= 7;
                i16++;
            }
        } else {
            hVar.c = i17;
            h hVarS2 = s(charSequence, i9, vVar, hVar);
            int i22 = vVar.f10248b - i15;
            if (i22 < i10) {
                System.arraycopy(bArr, i17, bArr, i17 - 1, hVar.c - i17);
                i12 = i11 - 1;
                hVar.c--;
            } else {
                i12 = i11;
            }
            vVar.f10248b += i12;
            while (true) {
                i12--;
                if (i12 <= 0) {
                    bArr[i16] = (byte) i22;
                    return hVarS2;
                }
                bArr[i16] = (byte) ((i22 & 127) | 128);
                i22 >>>= 7;
                i16++;
            }
        }
    }

    public static void u(CharSequence charSequence, int i9, int i10, int i11, v vVar, h hVar) {
        int i12 = vVar.f10248b;
        int i13 = hVar.c;
        int i14 = i13 + i11;
        int i15 = i14 + i9;
        byte[] bArr = hVar.f9998a;
        if (i15 > bArr.length) {
            throw null;
        }
        hVar.c = i14;
        h hVarS = s(charSequence, i9, vVar, hVar);
        int i16 = vVar.f10248b;
        int i17 = i16 - i12;
        if (i17 < i10) {
            if (hVarS != hVar || i11 != 2) {
                int i18 = i11 - 1;
                vVar.f10248b = i16 + i18;
                int i19 = i13 + 1;
                while (true) {
                    i18--;
                    if (i18 <= 0) {
                        break;
                    }
                    bArr[i19] = (byte) ((i17 & 127) | 128);
                    i17 >>>= 7;
                    i19++;
                }
                bArr[i19] = (byte) i17;
                if (i13 != hVar.f9999b) {
                    throw null;
                }
                throw null;
            }
            System.arraycopy(bArr, i14, bArr, i14 - 1, hVar.c - i14);
            i11--;
            hVar.c--;
        }
        vVar.f10248b += i11;
        while (true) {
            i11--;
            if (i11 <= 0) {
                break;
            }
            bArr[i13] = (byte) ((i17 & 127) | 128);
            i17 >>>= 7;
            i13++;
        }
        bArr[i13] = (byte) i17;
        if (hVarS != hVar) {
            c(vVar, hVar);
        }
    }

    @Override // io.protostuff.q
    public /* synthetic */ void a(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
    }

    @Override // io.protostuff.q
    public Class b() {
        throw new UnsupportedOperationException();
    }

    @Override // io.protostuff.q
    public void d(b bVar, Object obj) {
        androidx.view.e.y(obj);
        throw null;
    }

    @Override // io.protostuff.q
    public void f(p pVar, Object obj) {
        androidx.view.e.y(obj);
        throw null;
    }

    @Override // io.protostuff.q
    public Object newMessage() {
        throw new UnsupportedOperationException();
    }
}
