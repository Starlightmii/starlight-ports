package com.google.common.io;

import com.google.common.base.y;

/* JADX INFO: loaded from: classes.dex */
public final class c extends d {
    public c(String str, String str2) {
        this(new a(str, str2.toCharArray()), (Character) '=');
    }

    @Override // com.google.common.io.d, com.google.common.io.e
    public final int b(byte[] bArr, CharSequence charSequence) throws BaseEncoding$DecodingException {
        CharSequence charSequenceD = d(charSequence);
        int length = charSequenceD.length();
        a aVar = this.c;
        if (!aVar.f6636h[length % aVar.f6633e]) {
            throw new BaseEncoding$DecodingException("Invalid input length " + charSequenceD.length());
        }
        int i9 = 0;
        int i10 = 0;
        while (i9 < charSequenceD.length()) {
            int i11 = i9 + 2;
            int iA = (aVar.a(charSequenceD.charAt(i9 + 1)) << 12) | (aVar.a(charSequenceD.charAt(i9)) << 18);
            int i12 = i10 + 1;
            bArr[i10] = (byte) (iA >>> 16);
            if (i11 < charSequenceD.length()) {
                int i13 = i9 + 3;
                int iA2 = iA | (aVar.a(charSequenceD.charAt(i11)) << 6);
                int i14 = i10 + 2;
                bArr[i12] = (byte) ((iA2 >>> 8) & 255);
                if (i13 < charSequenceD.length()) {
                    i9 += 4;
                    i10 += 3;
                    bArr[i14] = (byte) ((iA2 | aVar.a(charSequenceD.charAt(i13))) & 255);
                } else {
                    i10 = i14;
                    i9 = i13;
                }
            } else {
                i10 = i12;
                i9 = i11;
            }
        }
        return i10;
    }

    @Override // com.google.common.io.d, com.google.common.io.e
    public final void c(StringBuilder sb2, byte[] bArr, int i9) {
        int i10 = 0;
        y.n(0, i9, bArr.length);
        for (int i11 = i9; i11 >= 3; i11 -= 3) {
            int i12 = i10 + 2;
            int i13 = ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10] & 255) << 16);
            i10 += 3;
            int i14 = i13 | (bArr[i12] & 255);
            a aVar = this.c;
            sb2.append(aVar.f6632b[i14 >>> 18]);
            char[] cArr = aVar.f6632b;
            sb2.append(cArr[(i14 >>> 12) & 63]);
            sb2.append(cArr[(i14 >>> 6) & 63]);
            sb2.append(cArr[i14 & 63]);
        }
        if (i10 < i9) {
            e(sb2, bArr, i10, i9 - i10);
        }
    }

    @Override // com.google.common.io.d
    public final e f(a aVar) {
        return new c(aVar, (Character) null);
    }

    public c(a aVar, Character ch2) {
        super(aVar, ch2);
        y.g(aVar.f6632b.length == 64);
    }
}
