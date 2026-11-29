package com.google.common.hash;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends u4.d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ByteBuffer f6602i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f6603j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f6604k;

    public c(int i9) {
        com.google.common.base.y.g(i9 % i9 == 0);
        this.f6602i = ByteBuffer.allocate(i9 + 7).order(ByteOrder.LITTLE_ENDIAN);
        this.f6603j = i9;
        this.f6604k = i9;
    }

    @Override // u4.d
    public final l W(char c) {
        this.f6602i.putChar(c);
        h0();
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

    @Override // com.google.common.hash.l
    public final l d(ByteBuffer byteBuffer) {
        ByteOrder byteOrderOrder = byteBuffer.order();
        try {
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            k0(byteBuffer);
            return this;
        } finally {
            byteBuffer.order(byteOrderOrder);
        }
    }

    @Override // com.google.common.hash.l
    public final l e(int i9, byte[] bArr, int i10) {
        k0(ByteBuffer.wrap(bArr, i9, i10).order(ByteOrder.LITTLE_ENDIAN));
        return this;
    }

    public abstract j f0();

    public final void g0() {
        ByteBuffer byteBuffer = this.f6602i;
        byteBuffer.flip();
        while (byteBuffer.remaining() >= this.f6604k) {
            i0(byteBuffer);
        }
        byteBuffer.compact();
    }

    @Override // com.google.common.hash.l
    public final j h() {
        g0();
        ByteBuffer byteBuffer = this.f6602i;
        byteBuffer.flip();
        if (byteBuffer.remaining() > 0) {
            j0(byteBuffer);
            byteBuffer.position(byteBuffer.limit());
        }
        return f0();
    }

    public final void h0() {
        if (this.f6602i.remaining() < 8) {
            g0();
        }
    }

    public abstract void i0(ByteBuffer byteBuffer);

    public abstract void j0(ByteBuffer byteBuffer);

    public final void k0(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        ByteBuffer byteBuffer2 = this.f6602i;
        if (iRemaining <= byteBuffer2.remaining()) {
            byteBuffer2.put(byteBuffer);
            h0();
            return;
        }
        int iPosition = this.f6603j - byteBuffer2.position();
        for (int i9 = 0; i9 < iPosition; i9++) {
            byteBuffer2.put(byteBuffer.get());
        }
        g0();
        while (byteBuffer.remaining() >= this.f6604k) {
            i0(byteBuffer);
        }
        byteBuffer2.put(byteBuffer);
    }

    @Override // com.google.common.hash.l, com.google.common.hash.a0
    public final l a(int i9) {
        this.f6602i.putInt(i9);
        h0();
        return this;
    }

    @Override // com.google.common.hash.l, com.google.common.hash.a0
    public final l b(long j2) {
        this.f6602i.putLong(j2);
        h0();
        return this;
    }
}
