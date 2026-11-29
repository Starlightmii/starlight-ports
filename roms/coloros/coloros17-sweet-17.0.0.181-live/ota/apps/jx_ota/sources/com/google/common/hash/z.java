package com.google.common.hash;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes.dex */
public final class z extends u4.d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6623i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f6624j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f6625k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f6626l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f6627m;

    @Override // u4.d
    public final l W(char c) {
        f0(2, c);
        return this;
    }

    @Override // com.google.common.hash.l, com.google.common.hash.a0
    public final l a(int i9) {
        f0(4, i9);
        return this;
    }

    @Override // com.google.common.hash.a0
    public final /* bridge */ /* synthetic */ a0 b(long j2) {
        b(j2);
        return this;
    }

    @Override // com.google.common.hash.l
    public final l d(ByteBuffer byteBuffer) {
        ByteOrder byteOrderOrder = byteBuffer.order();
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        while (byteBuffer.remaining() >= 4) {
            a(byteBuffer.getInt());
        }
        while (byteBuffer.hasRemaining()) {
            f0(1, byteBuffer.get() & 255);
        }
        byteBuffer.order(byteOrderOrder);
        return this;
    }

    @Override // com.google.common.hash.l
    public final l e(int i9, byte[] bArr, int i10) {
        com.google.common.base.y.n(i9, i9 + i10, bArr.length);
        int i11 = 0;
        while (true) {
            int i12 = i11 + 4;
            if (i12 > i10) {
                break;
            }
            f0(4, Murmur3_32HashFunction.d(i11 + i9, bArr));
            i11 = i12;
        }
        while (i11 < i10) {
            f0(1, bArr[i9 + i11] & 255);
            i11++;
        }
        return this;
    }

    public final void f0(int i9, long j2) {
        long j3 = this.f6624j;
        int i10 = this.f6625k;
        long j4 = ((j2 & 4294967295L) << i10) | j3;
        this.f6624j = j4;
        int i11 = (i9 * 8) + i10;
        this.f6625k = i11;
        this.f6626l += i9;
        if (i11 >= 32) {
            this.f6623i = Murmur3_32HashFunction.e(this.f6623i, Murmur3_32HashFunction.f((int) j4));
            this.f6624j >>>= 32;
            this.f6625k -= 32;
        }
    }

    @Override // u4.d, com.google.common.hash.a0
    /* JADX INFO: renamed from: g */
    public final l f(CharSequence charSequence, Charset charset) {
        if (!charset.equals(StandardCharsets.UTF_8)) {
            return super.f(charSequence, charset);
        }
        int length = charSequence.length();
        int i9 = 0;
        while (true) {
            int i10 = i9 + 4;
            if (i10 > length) {
                break;
            }
            char cCharAt = charSequence.charAt(i9);
            char cCharAt2 = charSequence.charAt(i9 + 1);
            char cCharAt3 = charSequence.charAt(i9 + 2);
            char cCharAt4 = charSequence.charAt(i9 + 3);
            if (cCharAt >= 128 || cCharAt2 >= 128 || cCharAt3 >= 128 || cCharAt4 >= 128) {
                break;
            }
            f0(4, (cCharAt2 << '\b') | cCharAt | (cCharAt3 << 16) | (cCharAt4 << 24));
            i9 = i10;
        }
        while (i9 < length) {
            char cCharAt5 = charSequence.charAt(i9);
            if (cCharAt5 < 128) {
                f0(1, cCharAt5);
            } else if (cCharAt5 < 2048) {
                f0(2, Murmur3_32HashFunction.access$300(cCharAt5));
            } else if (cCharAt5 < 55296 || cCharAt5 > 57343) {
                f0(3, Murmur3_32HashFunction.a(cCharAt5));
            } else {
                int iCodePointAt = Character.codePointAt(charSequence, i9);
                if (iCodePointAt == cCharAt5) {
                    c(charSequence.subSequence(i9, length).toString().getBytes(charset));
                    return this;
                }
                i9++;
                f0(4, Murmur3_32HashFunction.b(iCodePointAt));
            }
            i9++;
        }
        return this;
    }

    @Override // com.google.common.hash.l
    public final j h() {
        com.google.common.base.y.q(!this.f6627m);
        this.f6627m = true;
        int iF = this.f6623i ^ Murmur3_32HashFunction.f((int) this.f6624j);
        this.f6623i = iF;
        return Murmur3_32HashFunction.c(iF, this.f6626l);
    }

    @Override // com.google.common.hash.a0
    public final a0 a(int i9) {
        f0(4, i9);
        return this;
    }

    @Override // com.google.common.hash.l, com.google.common.hash.a0
    public final l b(long j2) {
        f0(4, (int) j2);
        f0(4, j2 >>> 32);
        return this;
    }
}
