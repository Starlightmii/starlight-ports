package com.oplus.systemui.plugins.r8;

import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.nh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0404nh implements InterfaceC0186fm {
    public final /* synthetic */ InputStream b;

    public C0404nh(C0730z8 c0730z8, InputStream inputStream) {
        this.b = inputStream;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.b.close();
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0186fm
    public final long q(okio.a aVar, long j) throws IOException {
        try {
            if (Thread.interrupted()) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException("interrupted");
            }
            C0268il c0268ilD = aVar.D(1);
            int i = this.b.read(c0268ilD.a, c0268ilD.c, (int) Math.min(8192L, 8192 - c0268ilD.c));
            if (i != -1) {
                c0268ilD.c += i;
                long j2 = i;
                aVar.c += j2;
                return j2;
            }
            if (c0268ilD.b != c0268ilD.c) {
                return -1L;
            }
            aVar.b = c0268ilD.a();
            AbstractC0324kl.J(c0268ilD);
            return -1L;
        } catch (AssertionError e) {
            if (e.getCause() == null || e.getMessage() == null || !e.getMessage().contains("getsockname failed")) {
                throw e;
            }
            throw new IOException(e);
        }
    }

    public final String toString() {
        return "source(" + this.b + ")";
    }
}
