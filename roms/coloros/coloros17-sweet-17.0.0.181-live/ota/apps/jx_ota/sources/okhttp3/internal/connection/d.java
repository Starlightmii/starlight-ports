package okhttp3.internal.connection;

import g4.p;
import java.io.IOException;
import java.net.ProtocolException;
import okhttp3.r;
import okio.Buffer;
import okio.ForwardingSource;
import okio.Source;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends ForwardingSource {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f12137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f12138b;
    public boolean c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f12139e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p f12140f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(p pVar, Source delegate, long j2) {
        super(delegate);
        kotlin.jvm.internal.j.g(delegate, "delegate");
        this.f12140f = pVar;
        this.f12137a = j2;
        this.c = true;
        if (j2 == 0) {
            a(null);
        }
    }

    public final IOException a(IOException iOException) {
        if (this.d) {
            return iOException;
        }
        this.d = true;
        p pVar = this.f12140f;
        if (iOException == null && this.c) {
            this.c = false;
            ((r) pVar.c).getClass();
            i call = (i) pVar.f9125b;
            kotlin.jvm.internal.j.g(call, "call");
        }
        return pVar.b(true, false, iOException);
    }

    @Override // okio.ForwardingSource, okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.f12139e) {
            return;
        }
        this.f12139e = true;
        try {
            super.close();
            a(null);
        } catch (IOException e3) {
            throw a(e3);
        }
    }

    @Override // okio.ForwardingSource, okio.Source
    public final long read(Buffer sink, long j2) throws IOException {
        kotlin.jvm.internal.j.g(sink, "sink");
        if (this.f12139e) {
            throw new IllegalStateException("closed");
        }
        try {
            long j3 = delegate().read(sink, j2);
            if (this.c) {
                this.c = false;
                p pVar = this.f12140f;
                r rVar = (r) pVar.c;
                i call = (i) pVar.f9125b;
                rVar.getClass();
                kotlin.jvm.internal.j.g(call, "call");
            }
            if (j3 == -1) {
                a(null);
                return -1L;
            }
            long j4 = this.f12138b + j3;
            long j10 = this.f12137a;
            if (j10 == -1 || j4 <= j10) {
                this.f12138b = j4;
                if (j4 == j10) {
                    a(null);
                }
                return j3;
            }
            throw new ProtocolException("expected " + j10 + " bytes but received " + j4);
        } catch (IOException e3) {
            throw a(e3);
        }
    }
}
