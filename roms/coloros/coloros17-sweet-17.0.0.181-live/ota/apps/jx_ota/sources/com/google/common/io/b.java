package com.google.common.io;

import com.google.common.base.y;

/* JADX INFO: loaded from: classes.dex */
public final class b extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final char[] f6637e;

    public b(a aVar) {
        super(aVar, (Character) null);
        this.f6637e = new char[512];
        char[] cArr = aVar.f6632b;
        y.g(cArr.length == 16);
        for (int i9 = 0; i9 < 256; i9++) {
            char[] cArr2 = this.f6637e;
            cArr2[i9] = cArr[i9 >>> 4];
            cArr2[i9 | 256] = cArr[i9 & 15];
        }
    }

    @Override // com.google.common.io.d, com.google.common.io.e
    public final int b(byte[] bArr, CharSequence charSequence) throws BaseEncoding$DecodingException {
        if (charSequence.length() % 2 == 1) {
            throw new BaseEncoding$DecodingException("Invalid input length " + charSequence.length());
        }
        int i9 = 0;
        int i10 = 0;
        while (i9 < charSequence.length()) {
            char cCharAt = charSequence.charAt(i9);
            a aVar = this.c;
            bArr[i10] = (byte) ((aVar.a(cCharAt) << 4) | aVar.a(charSequence.charAt(i9 + 1)));
            i9 += 2;
            i10++;
        }
        return i10;
    }

    @Override // com.google.common.io.d, com.google.common.io.e
    public final void c(StringBuilder sb2, byte[] bArr, int i9) {
        y.n(0, i9, bArr.length);
        for (int i10 = 0; i10 < i9; i10++) {
            int i11 = bArr[i10] & 255;
            char[] cArr = this.f6637e;
            sb2.append(cArr[i11]);
            sb2.append(cArr[i11 | 256]);
        }
    }

    @Override // com.google.common.io.d
    public final e f(a aVar) {
        return new b(aVar);
    }
}
