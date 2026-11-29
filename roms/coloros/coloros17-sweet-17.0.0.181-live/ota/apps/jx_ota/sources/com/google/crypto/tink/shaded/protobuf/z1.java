package com.google.crypto.tink.shaded.protobuf;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public abstract class z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y1 f6917a;

    static {
        f6917a = (x1.f6908f && x1.f6907e && !c.a()) ? new y1(1) : new y1(0);
    }

    public static int a(int i9, byte[] bArr, int i10) {
        byte b4 = bArr[i9 - 1];
        int i11 = i10 - i9;
        if (i11 == 0) {
            if (b4 > -12) {
                b4 = -1;
            }
            return b4;
        }
        if (i11 == 1) {
            return d(b4, bArr[i9]);
        }
        if (i11 == 2) {
            return e(b4, bArr[i9], bArr[i9 + 1]);
        }
        throw new AssertionError();
    }

    public static int b(int i9, int i10, int i11, ByteBuffer byteBuffer) {
        if (i11 == 0) {
            if (i9 > -12) {
                return -1;
            }
            return i9;
        }
        if (i11 == 1) {
            return d(i9, byteBuffer.get(i10));
        }
        if (i11 == 2) {
            return e(i9, byteBuffer.get(i10), byteBuffer.get(i10 + 1));
        }
        throw new AssertionError();
    }

    public static int c(String str) {
        int length = str.length();
        int i9 = 0;
        int i10 = 0;
        while (i10 < length && str.charAt(i10) < 128) {
            i10++;
        }
        int i11 = length;
        while (i10 < length) {
            char cCharAt = str.charAt(i10);
            if (cCharAt >= 2048) {
                int length2 = str.length();
                while (i10 < length2) {
                    char cCharAt2 = str.charAt(i10);
                    if (cCharAt2 < 2048) {
                        i9 += (127 - cCharAt2) >>> 31;
                    } else {
                        i9 += 2;
                        if (55296 <= cCharAt2 && cCharAt2 <= 57343) {
                            if (Character.codePointAt(str, i10) < 65536) {
                                throw new Utf8$UnpairedSurrogateException(i10, length2);
                            }
                            i10++;
                        }
                    }
                    i10++;
                }
                i11 += i9;
                break;
            }
            i11 += (127 - cCharAt) >>> 31;
            i10++;
        }
        if (i11 >= length) {
            return i11;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) i11) + 4294967296L));
    }

    public static int d(int i9, int i10) {
        if (i9 > -12 || i10 > -65) {
            return -1;
        }
        return i9 ^ (i10 << 8);
    }

    public static int e(int i9, int i10, int i11) {
        if (i9 > -12 || i10 > -65 || i11 > -65) {
            return -1;
        }
        return (i9 ^ (i10 << 8)) ^ (i11 << 16);
    }

    public static boolean f(int i9, byte[] bArr, int i10) {
        return f6917a.U(i9, bArr, i10);
    }
}
