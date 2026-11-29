package com.google.common.hash;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends u4.d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ByteBuffer f6593i;

    @Override // u4.d
    /* JADX INFO: renamed from: V */
    public final l c(byte[] bArr) {
        bArr.getClass();
        j0(bArr, 0, bArr.length);
        return this;
    }

    @Override // u4.d
    public final l W(char c) {
        ByteBuffer byteBufferF0 = f0();
        byteBufferF0.putChar(c);
        i0(byteBufferF0, 2);
        return this;
    }

    @Override // com.google.common.hash.a0
    public final /* bridge */ /* synthetic */ a0 a(int i9) {
        a(i9);
        return this;
    }

    @Override // com.google.common.hash.a0
    public final /* bridge */ /* synthetic */ a0 b(long j2) {
        b(j2);
        return this;
    }

    @Override // u4.d, com.google.common.hash.a0
    public final /* bridge */ /* synthetic */ a0 c(byte[] bArr) {
        c(bArr);
        return this;
    }

    @Override // com.google.common.hash.l
    public final l d(ByteBuffer byteBuffer) {
        h0(byteBuffer);
        return this;
    }

    @Override // com.google.common.hash.l
    public final l e(int i9, byte[] bArr, int i10) {
        com.google.common.base.y.n(i9, i9 + i10, bArr.length);
        j0(bArr, i9, i10);
        return this;
    }

    public final ByteBuffer f0() {
        if (this.f6593i == null) {
            this.f6593i = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN);
        }
        return this.f6593i;
    }

    public abstract void g0(byte b4);

    public void h0(ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray()) {
            j0(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.remaining());
            byteBuffer.position(byteBuffer.limit());
            return;
        }
        for (int iRemaining = byteBuffer.remaining(); iRemaining > 0; iRemaining--) {
            g0(byteBuffer.get());
        }
    }

    public final void i0(ByteBuffer byteBuffer, int i9) {
        try {
            j0(byteBuffer.array(), 0, i9);
        } finally {
            byteBuffer.clear();
        }
    }

    public abstract void j0(byte[] bArr, int i9, int i10);

    @Override // com.google.common.hash.l, com.google.common.hash.a0
    public final l a(int i9) {
        ByteBuffer byteBufferF0 = f0();
        byteBufferF0.putInt(i9);
        i0(byteBufferF0, 4);
        return this;
    }

    @Override // com.google.common.hash.l, com.google.common.hash.a0
    public final l b(long j2) {
        ByteBuffer byteBufferF0 = f0();
        byteBufferF0.putLong(j2);
        i0(byteBufferF0, 8);
        return this;
    }
}
