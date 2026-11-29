package okhttp3.internal.connection;

import g4.p;
import java.io.IOException;
import java.net.ProtocolException;
import okio.Buffer;
import okio.ForwardingSink;
import okio.Sink;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends ForwardingSink {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f12134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f12135b;
    public long c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f12136e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(p pVar, Sink delegate, long j2) {
        super(delegate);
        kotlin.jvm.internal.j.g(delegate, "delegate");
        this.f12136e = pVar;
        this.f12134a = j2;
    }

    public final IOException a(IOException iOException) {
        if (this.f12135b) {
            return iOException;
        }
        this.f12135b = true;
        return this.f12136e.b(false, true, iOException);
    }

    @Override // okio.ForwardingSink, okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.d) {
            return;
        }
        this.d = true;
        long j2 = this.f12134a;
        if (j2 != -1 && this.c != j2) {
            throw new ProtocolException("unexpected end of stream");
        }
        try {
            super.close();
            a(null);
        } catch (IOException e3) {
            throw a(e3);
        }
    }

    @Override // okio.ForwardingSink, okio.Sink, java.io.Flushable
    public final void flush() throws IOException {
        try {
            super.flush();
        } catch (IOException e3) {
            throw a(e3);
        }
    }

    @Override // okio.ForwardingSink, okio.Sink
    public final void write(Buffer source, long j2) throws IOException {
        kotlin.jvm.internal.j.g(source, "source");
        if (this.d) {
            throw new IllegalStateException("closed");
        }
        long j3 = this.f12134a;
        if (j3 != -1 && this.c + j2 > j3) {
            StringBuilder sbK = dc.a.k("expected ", j3, " bytes but received ");
            sbK.append(this.c + j2);
            throw new ProtocolException(sbK.toString());
        }
        try {
            super.write(source, j2);
            this.c += j2;
        } catch (IOException e3) {
            throw a(e3);
        }
    }
}
