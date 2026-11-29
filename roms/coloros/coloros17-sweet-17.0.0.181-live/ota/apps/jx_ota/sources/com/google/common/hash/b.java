package com.google.common.hash;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements k {
    @Override // com.google.common.hash.k
    public j hashBytes(byte[] bArr) {
        return hashBytes(bArr, 0, bArr.length);
    }

    public j hashInt(int i9) {
        return newHasher(4).a(i9).h();
    }

    public j hashLong(long j2) {
        return newHasher(8).b(j2).h();
    }

    @Override // com.google.common.hash.k
    public <T> j hashObject(T t4, Funnel<? super T> funnel) {
        u4.d dVar = (u4.d) newHasher();
        dVar.getClass();
        funnel.funnel(t4, dVar);
        return dVar.h();
    }

    public j hashString(CharSequence charSequence, Charset charset) {
        return newHasher().f(charSequence, charset).h();
    }

    public j hashUnencodedChars(CharSequence charSequence) {
        u4.d dVar = (u4.d) newHasher(charSequence.length() * 2);
        dVar.getClass();
        int length = charSequence.length();
        for (int i9 = 0; i9 < length; i9++) {
            dVar.W(charSequence.charAt(i9));
        }
        return dVar.h();
    }

    public l newHasher(int i9) {
        com.google.common.base.y.e("expectedInputSize must be >= 0 but was %s", i9, i9 >= 0);
        return newHasher();
    }

    public j hashBytes(byte[] bArr, int i9, int i10) {
        com.google.common.base.y.n(i9, i9 + i10, bArr.length);
        return newHasher(i10).e(i9, bArr, i10).h();
    }

    public j hashBytes(ByteBuffer byteBuffer) {
        return newHasher(byteBuffer.remaining()).d(byteBuffer).h();
    }
}
