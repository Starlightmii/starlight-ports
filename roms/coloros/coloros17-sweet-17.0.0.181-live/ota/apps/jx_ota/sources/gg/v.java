package gg;

import okhttp3.internal.http2.ErrorCode;
import okio.Buffer;
import okio.Sink;
import okio.Timeout;

/* JADX INFO: loaded from: classes2.dex */
public final class v implements Sink {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f9316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Buffer f9317b = new Buffer();
    public boolean c;
    public final /* synthetic */ y d;

    public v(y yVar, boolean z10) {
        this.d = yVar;
        this.f9316a = z10;
    }

    public final void a(boolean z10) {
        long jMin;
        boolean z11;
        y yVar = this.d;
        synchronized (yVar) {
            yVar.f9332l.enter();
            while (yVar.f9325e >= yVar.f9326f && !this.f9316a && !this.c) {
                try {
                    synchronized (yVar) {
                        ErrorCode errorCode = yVar.f9333m;
                        if (errorCode != null) {
                            break;
                        } else {
                            yVar.k();
                        }
                    }
                } catch (Throwable th) {
                    yVar.f9332l.a();
                    throw th;
                }
            }
            yVar.f9332l.a();
            yVar.b();
            jMin = Math.min(yVar.f9326f - yVar.f9325e, this.f9317b.size());
            yVar.f9325e += jMin;
            z11 = z10 && jMin == this.f9317b.size();
        }
        this.d.f9332l.enter();
        try {
            y yVar2 = this.d;
            yVar2.f9324b.g(yVar2.f9323a, z11, this.f9317b, jMin);
        } finally {
            this.d.f9332l.a();
        }
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean z10;
        y yVar = this.d;
        byte[] bArr = cg.b.f2947a;
        synchronized (yVar) {
            if (this.c) {
                return;
            }
            synchronized (yVar) {
                z10 = yVar.f9333m == null;
            }
            if (!this.d.f9330j.f9316a) {
                if (this.f9317b.size() > 0) {
                    while (this.f9317b.size() > 0) {
                        a(true);
                    }
                } else if (z10) {
                    y yVar2 = this.d;
                    yVar2.f9324b.g(yVar2.f9323a, true, null, 0L);
                }
            }
            synchronized (this.d) {
                this.c = true;
            }
            this.d.f9324b.D.flush();
            this.d.a();
        }
    }

    @Override // okio.Sink, java.io.Flushable
    public final void flush() {
        y yVar = this.d;
        byte[] bArr = cg.b.f2947a;
        synchronized (yVar) {
            yVar.b();
        }
        while (this.f9317b.size() > 0) {
            a(false);
            this.d.f9324b.D.flush();
        }
    }

    @Override // okio.Sink
    /* JADX INFO: renamed from: timeout */
    public final Timeout getTimeout() {
        return this.d.f9332l;
    }

    @Override // okio.Sink
    public final void write(Buffer source, long j2) {
        kotlin.jvm.internal.j.g(source, "source");
        byte[] bArr = cg.b.f2947a;
        Buffer buffer = this.f9317b;
        buffer.write(source, j2);
        while (buffer.size() >= 16384) {
            a(false);
        }
    }
}
