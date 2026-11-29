package com.google.common.hash;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public interface l extends a0 {
    @Override // com.google.common.hash.a0
    l a(int i9);

    @Override // com.google.common.hash.a0
    l b(long j2);

    l d(ByteBuffer byteBuffer);

    l e(int i9, byte[] bArr, int i10);

    /* JADX INFO: renamed from: g */
    l f(CharSequence charSequence, Charset charset);

    j h();
}
