package com.oplus.systemui.plugins.r8;

import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import okio.ByteString;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.lj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0350lj implements InterfaceC0501r3 {
    public final okio.a b = new okio.a();
    public final InterfaceC0186fm c;
    public boolean d;

    public C0350lj(InterfaceC0186fm interfaceC0186fm) {
        this.c = interfaceC0186fm;
    }

    public final long a(ByteString byteString) {
        if (this.d) {
            throw new IllegalStateException("closed");
        }
        long jMax = 0;
        while (true) {
            okio.a aVar = this.b;
            long jB = aVar.b(byteString, jMax);
            if (jB != -1) {
                return jB;
            }
            long j = aVar.c;
            if (this.c.q(aVar, 8192L) == -1) {
                return -1L;
            }
            jMax = Math.max(jMax, j);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() throws IOException {
        if (this.d) {
            return;
        }
        this.d = true;
        this.c.close();
        okio.a aVar = this.b;
        try {
            aVar.C(aVar.c);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0501r3
    public final okio.a f() {
        return this.b;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0501r3
    public final boolean i(long j) {
        okio.a aVar;
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (this.d) {
            throw new IllegalStateException("closed");
        }
        do {
            aVar = this.b;
            if (aVar.c >= j) {
                return true;
            }
        } while (this.c.q(aVar, 8192L) != -1);
        return false;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.d;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0186fm
    public final long q(okio.a aVar, long j) {
        if (this.d) {
            throw new IllegalStateException("closed");
        }
        okio.a aVar2 = this.b;
        if (aVar2.c == 0 && this.c.q(aVar2, 8192L) == -1) {
            return -1L;
        }
        return aVar2.q(aVar, Math.min(8192L, aVar2.c));
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        okio.a aVar = this.b;
        if (aVar.c == 0 && this.c.q(aVar, 8192L) == -1) {
            return -1;
        }
        return aVar.read(byteBuffer);
    }

    public final String toString() {
        return "buffer(" + this.c + ")";
    }
}
