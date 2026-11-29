package com.google.common.io;

import com.google.common.base.y;
import java.math.RoundingMode;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final char[] f6632b;
    public final int c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f6633e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f6634f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final byte[] f6635g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean[] f6636h;

    public a(String str, char[] cArr) {
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        int i9 = 0;
        while (true) {
            if (i9 >= cArr.length) {
                this.f6631a = str;
                this.f6632b = cArr;
                try {
                    int iF = a.a.F(cArr.length, RoundingMode.UNNECESSARY);
                    this.d = iF;
                    int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(iF);
                    int i10 = 1 << (3 - iNumberOfTrailingZeros);
                    this.f6633e = i10;
                    this.f6634f = iF >> iNumberOfTrailingZeros;
                    this.c = cArr.length - 1;
                    this.f6635g = bArr;
                    boolean[] zArr = new boolean[i10];
                    for (int i11 = 0; i11 < this.f6634f; i11++) {
                        zArr[a.a.p(i11 * 8, this.d, RoundingMode.CEILING)] = true;
                    }
                    this.f6636h = zArr;
                    return;
                } catch (ArithmeticException e3) {
                    throw new IllegalArgumentException("Illegal alphabet length " + cArr.length, e3);
                }
            }
            char c = cArr[i9];
            if (!(c < 128)) {
                throw new IllegalArgumentException(y.y("Non-ASCII character: %s", Character.valueOf(c)));
            }
            if (!(bArr[c] == -1)) {
                throw new IllegalArgumentException(y.y("Duplicate character: %s", Character.valueOf(c)));
            }
            bArr[c] = (byte) i9;
            i9++;
        }
    }

    public final int a(char c) throws BaseEncoding$DecodingException {
        if (c > 127) {
            throw new BaseEncoding$DecodingException("Unrecognized character: 0x" + Integer.toHexString(c));
        }
        byte b4 = this.f6635g[c];
        if (b4 != -1) {
            return b4;
        }
        if (c <= ' ' || c == 127) {
            throw new BaseEncoding$DecodingException("Unrecognized character: 0x" + Integer.toHexString(c));
        }
        throw new BaseEncoding$DecodingException("Unrecognized character: " + c);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        aVar.getClass();
        return Arrays.equals(this.f6632b, aVar.f6632b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f6632b) + 1237;
    }

    public final String toString() {
        return this.f6631a;
    }
}
