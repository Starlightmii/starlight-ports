package fg;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.j;
import okhttp3.internal.connection.k;
import okio.Buffer;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends a {
    public long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f8962e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(g gVar, long j2) {
        super(gVar);
        this.f8962e = gVar;
        this.d = j2;
        if (j2 == 0) {
            a();
        }
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f8956b) {
            return;
        }
        if (this.d != 0 && !cg.b.i(this, TimeUnit.MILLISECONDS)) {
            ((k) this.f8962e.f8967e).k();
            a();
        }
        this.f8956b = true;
    }

    @Override // fg.a, okio.Source
    public final long read(Buffer sink, long j2) throws IOException {
        j.g(sink, "sink");
        if (j2 < 0) {
            throw new IllegalArgumentException(androidx.view.e.k("byteCount < 0: ", j2).toString());
        }
        if (this.f8956b) {
            throw new IllegalStateException("closed");
        }
        long j3 = this.d;
        if (j3 == 0) {
            return -1L;
        }
        long j4 = super.read(sink, Math.min(j3, j2));
        if (j4 == -1) {
            ((k) this.f8962e.f8967e).k();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            a();
            throw protocolException;
        }
        long j10 = this.d - j4;
        this.d = j10;
        if (j10 == 0) {
            a();
        }
        return j4;
    }
}
