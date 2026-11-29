package com.google.common.hash;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes.dex */
final class Murmur3_32HashFunction extends b implements Serializable {
    private static final long serialVersionUID = 0;
    private final int seed;
    private final boolean supplementaryPlaneFix;
    static final k MURMUR3_32 = new Murmur3_32HashFunction(0, false);
    static final k MURMUR3_32_FIXED = new Murmur3_32HashFunction(0, true);
    static final k GOOD_FAST_HASH_32 = new Murmur3_32HashFunction(o.f6615a, true);

    public Murmur3_32HashFunction(int i9, boolean z10) {
        this.seed = i9;
        this.supplementaryPlaneFix = z10;
    }

    public static long a(char c) {
        return ((long) (c >>> '\f')) | 224 | ((long) ((((c >>> 6) & 63) | 128) << 8)) | ((long) (((c & '?') | 128) << 16));
    }

    public static long access$300(char c) {
        return ((long) (c >>> 6)) | 192 | ((long) (((c & '?') | 128) << 8));
    }

    public static long b(int i9) {
        return ((long) (i9 >>> 18)) | 240 | ((((long) ((i9 >>> 12) & 63)) | 128) << 8) | ((((long) ((i9 >>> 6) & 63)) | 128) << 16) | ((((long) (i9 & 63)) | 128) << 24);
    }

    public static j c(int i9, int i10) {
        int i11 = i9 ^ i10;
        int i12 = (i11 ^ (i11 >>> 16)) * (-2048144789);
        int i13 = (i12 ^ (i12 >>> 13)) * (-1028477387);
        return j.fromInt(i13 ^ (i13 >>> 16));
    }

    public static int d(int i9, byte[] bArr) {
        byte b4 = bArr[i9 + 3];
        byte b6 = bArr[i9 + 2];
        byte b10 = bArr[i9 + 1];
        return (bArr[i9] & 255) | (b4 << 24) | ((b6 & 255) << 16) | ((b10 & 255) << 8);
    }

    public static int e(int i9, int i10) {
        return (Integer.rotateLeft(i9 ^ i10, 13) * 5) - 430675100;
    }

    public static int f(int i9) {
        return Integer.rotateLeft(i9 * (-862048943), 15) * 461845907;
    }

    public int bits() {
        return 32;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Murmur3_32HashFunction)) {
            return false;
        }
        Murmur3_32HashFunction murmur3_32HashFunction = (Murmur3_32HashFunction) obj;
        return this.seed == murmur3_32HashFunction.seed && this.supplementaryPlaneFix == murmur3_32HashFunction.supplementaryPlaneFix;
    }

    @Override // com.google.common.hash.b
    public j hashBytes(byte[] bArr, int i9, int i10) {
        com.google.common.base.y.n(i9, i9 + i10, bArr.length);
        int iE = this.seed;
        int unsignedInt = 0;
        int i11 = 0;
        while (true) {
            int i12 = i11 + 4;
            if (i12 > i10) {
                break;
            }
            iE = e(iE, f(d(i11 + i9, bArr)));
            i11 = i12;
        }
        int i13 = i11;
        int i14 = 0;
        while (i13 < i10) {
            unsignedInt ^= Byte.toUnsignedInt(bArr[i9 + i13]) << i14;
            i13++;
            i14 += 8;
        }
        return c(iE ^ f(unsignedInt), i10);
    }

    public int hashCode() {
        return this.seed ^ Murmur3_32HashFunction.class.hashCode();
    }

    @Override // com.google.common.hash.b
    public j hashInt(int i9) {
        return c(e(this.seed, f(i9)), 4);
    }

    @Override // com.google.common.hash.b
    public j hashLong(long j2) {
        return c(e(e(this.seed, f((int) j2)), f((int) (j2 >>> 32))), 8);
    }

    @Override // com.google.common.hash.b
    public j hashString(CharSequence charSequence, Charset charset) {
        if (!charset.equals(StandardCharsets.UTF_8)) {
            return hashBytes(charSequence.toString().getBytes(charset));
        }
        int length = charSequence.length();
        int iE = this.seed;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int i12 = i10 + 4;
            if (i12 > length) {
                break;
            }
            char cCharAt = charSequence.charAt(i10);
            char cCharAt2 = charSequence.charAt(i10 + 1);
            char cCharAt3 = charSequence.charAt(i10 + 2);
            char cCharAt4 = charSequence.charAt(i10 + 3);
            if (cCharAt >= 128 || cCharAt2 >= 128 || cCharAt3 >= 128 || cCharAt4 >= 128) {
                break;
            }
            iE = e(iE, f((cCharAt2 << '\b') | cCharAt | (cCharAt3 << 16) | (cCharAt4 << 24)));
            i11 += 4;
            i10 = i12;
        }
        long jA = 0;
        while (i10 < length) {
            char cCharAt5 = charSequence.charAt(i10);
            if (cCharAt5 < 128) {
                jA |= ((long) cCharAt5) << i9;
                i9 += 8;
                i11++;
            } else if (cCharAt5 < 2048) {
                jA |= ((((long) (cCharAt5 >>> 6)) | 192) | ((long) (((cCharAt5 & '?') | 128) << 8))) << i9;
                i9 += 16;
                i11 += 2;
            } else if (cCharAt5 < 55296 || cCharAt5 > 57343) {
                jA |= a(cCharAt5) << i9;
                i9 += 24;
                i11 += 3;
            } else {
                int iCodePointAt = Character.codePointAt(charSequence, i10);
                if (iCodePointAt == cCharAt5) {
                    return hashBytes(charSequence.toString().getBytes(charset));
                }
                i10++;
                jA |= b(iCodePointAt) << i9;
                if (this.supplementaryPlaneFix) {
                    i9 += 32;
                }
                i11 += 4;
            }
            if (i9 >= 32) {
                iE = e(iE, f((int) jA));
                jA >>>= 32;
                i9 -= 32;
            }
            i10++;
        }
        return c(f((int) jA) ^ iE, i11);
    }

    @Override // com.google.common.hash.b
    public j hashUnencodedChars(CharSequence charSequence) {
        int iF = this.seed;
        for (int i9 = 1; i9 < charSequence.length(); i9 += 2) {
            iF = e(iF, f(charSequence.charAt(i9 - 1) | (charSequence.charAt(i9) << 16)));
        }
        if ((charSequence.length() & 1) == 1) {
            iF ^= f(charSequence.charAt(charSequence.length() - 1));
        }
        return c(iF, charSequence.length() * 2);
    }

    @Override // com.google.common.hash.k
    public l newHasher() {
        int i9 = this.seed;
        z zVar = new z();
        zVar.f6623i = i9;
        zVar.f6626l = 0;
        zVar.f6627m = false;
        return zVar;
    }

    public String toString() {
        return dc.a.h(new StringBuilder("Hashing.murmur3_32("), this.seed, ")");
    }
}
