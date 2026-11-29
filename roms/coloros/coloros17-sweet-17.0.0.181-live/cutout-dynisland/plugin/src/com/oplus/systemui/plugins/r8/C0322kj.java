package com.oplus.systemui.plugins.r8;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.kj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0322kj extends InputStream implements AutoCloseable {
    public final /* synthetic */ C0350lj b;

    public C0322kj(C0350lj c0350lj) {
        this.b = c0350lj;
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        C0350lj c0350lj = this.b;
        if (c0350lj.d) {
            throw new IOException("closed");
        }
        return (int) Math.min(c0350lj.b.c, 2147483647L);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.b.close();
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        C0350lj c0350lj = this.b;
        if (c0350lj.d) {
            throw new IOException("closed");
        }
        okio.a aVar = c0350lj.b;
        if (aVar.c == 0 && c0350lj.c.q(aVar, 8192L) == -1) {
            return -1;
        }
        return aVar.p() & 255;
    }

    public final String toString() {
        return this.b + ".inputStream()";
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        C0350lj c0350lj = this.b;
        if (!c0350lj.d) {
            AbstractC0523rp.a(bArr.length, i, i2);
            okio.a aVar = c0350lj.b;
            if (aVar.c == 0 && c0350lj.c.q(aVar, 8192L) == -1) {
                return -1;
            }
            return aVar.m(bArr, i, i2);
        }
        throw new IOException("closed");
    }
}
