package fg;

import java.io.IOException;
import kotlin.jvm.internal.j;
import okio.Buffer;
import okio.ForwardingTimeout;
import okio.Sink;
import okio.Timeout;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements Sink {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ForwardingTimeout f8963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f8964b;
    public final /* synthetic */ g c;

    public e(g gVar) {
        this.c = gVar;
        this.f8963a = new ForwardingTimeout(gVar.f8966b.getTimeout());
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f8964b) {
            return;
        }
        this.f8964b = true;
        g gVar = this.c;
        g.i(gVar, this.f8963a);
        gVar.c = 3;
    }

    @Override // okio.Sink, java.io.Flushable
    public final void flush() throws IOException {
        if (this.f8964b) {
            return;
        }
        this.c.f8966b.flush();
    }

    @Override // okio.Sink
    /* JADX INFO: renamed from: timeout */
    public final Timeout getTimeout() {
        return this.f8963a;
    }

    @Override // okio.Sink
    public final void write(Buffer source, long j2) throws IOException {
        j.g(source, "source");
        if (this.f8964b) {
            throw new IllegalStateException("closed");
        }
        cg.b.c(source.size(), 0L, j2);
        this.c.f8966b.write(source, j2);
    }
}
