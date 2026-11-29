package gg;

import java.io.IOException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.StreamResetException;
import okio.Buffer;
import okio.Source;
import okio.Timeout;

/* JADX INFO: loaded from: classes2.dex */
public final class w implements Source {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f9319b;
    public final Buffer c = new Buffer();
    public final Buffer d = new Buffer();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f9320e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y f9321f;

    public w(y yVar, long j2, boolean z10) {
        this.f9321f = yVar;
        this.f9318a = j2;
        this.f9319b = z10;
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        long size;
        y yVar = this.f9321f;
        synchronized (yVar) {
            this.f9320e = true;
            size = this.d.size();
            this.d.clear();
            yVar.notifyAll();
        }
        if (size > 0) {
            byte[] bArr = cg.b.f2947a;
            this.f9321f.f9324b.f(size);
        }
        this.f9321f.a();
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0092 A[LOOP:0: B:4:0x0011->B:45:0x0092, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x009a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x009b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x009d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x009e  */
    /* JADX WARN: Code duplicated, block: B:72:0x0096 A[SYNTHETIC] */
    @Override // okio.Source
    public final long read(Buffer sink, long j2) throws Throwable {
        ErrorCode errorCode;
        Throwable streamResetException;
        boolean z10;
        long j3;
        kotlin.jvm.internal.j.g(sink, "sink");
        long j4 = 0;
        if (j2 < 0) {
            throw new IllegalArgumentException(androidx.view.e.k("byteCount < 0: ", j2).toString());
        }
        while (true) {
            y yVar = this.f9321f;
            synchronized (yVar) {
                yVar.f9331k.enter();
                try {
                    synchronized (yVar) {
                        errorCode = yVar.f9333m;
                    }
                    if (z10) {
                        if (j3 != -1) {
                            return j3;
                        }
                        if (streamResetException == null) {
                            return -1L;
                        }
                        throw streamResetException;
                    }
                    j4 = 0;
                } catch (Throwable th) {
                    yVar.f9331k.a();
                    throw th;
                }
            }
            if (errorCode == null || this.f9319b) {
                streamResetException = null;
            } else {
                streamResetException = yVar.f9334n;
                if (streamResetException == null) {
                    synchronized (yVar) {
                        ErrorCode errorCode2 = yVar.f9333m;
                        kotlin.jvm.internal.j.d(errorCode2);
                        streamResetException = new StreamResetException(errorCode2);
                    }
                }
            }
            if (this.f9320e) {
                throw new IOException("stream closed");
            }
            z10 = false;
            if (this.d.size() > j4) {
                Buffer buffer = this.d;
                j3 = buffer.read(sink, Math.min(j2, buffer.size()));
                long j10 = yVar.c + j3;
                yVar.c = j10;
                long j11 = j10 - yVar.d;
                if (streamResetException == null && j11 >= yVar.f9324b.f9301w.a() / 2) {
                    yVar.f9324b.i(yVar.f9323a, j11);
                    yVar.d = yVar.c;
                }
            } else {
                if (!this.f9319b && streamResetException == null) {
                    yVar.k();
                    z10 = true;
                }
                j3 = -1;
            }
            yVar.f9331k.a();
            if (z10) {
                if (j3 != -1) {
                    return j3;
                }
                if (streamResetException == null) {
                    return -1L;
                }
                throw streamResetException;
            }
            j4 = 0;
        }
    }

    @Override // okio.Source
    /* JADX INFO: renamed from: timeout */
    public final Timeout getTimeout() {
        return this.f9321f.f9331k;
    }
}
