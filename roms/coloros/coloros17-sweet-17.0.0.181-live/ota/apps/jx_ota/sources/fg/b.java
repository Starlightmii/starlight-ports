package fg;

import java.io.IOException;
import kotlin.jvm.internal.j;
import okio.Buffer;
import okio.BufferedSink;
import okio.ForwardingTimeout;
import okio.Sink;
import okio.Timeout;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements Sink {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ForwardingTimeout f8957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f8958b;
    public final /* synthetic */ g c;

    public b(g gVar) {
        this.c = gVar;
        this.f8957a = new ForwardingTimeout(gVar.f8966b.getTimeout());
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.f8958b) {
            return;
        }
        this.f8958b = true;
        this.c.f8966b.writeUtf8("0\r\n\r\n");
        g.i(this.c, this.f8957a);
        this.c.c = 3;
    }

    @Override // okio.Sink, java.io.Flushable
    public final synchronized void flush() {
        if (this.f8958b) {
            return;
        }
        this.c.f8966b.flush();
    }

    @Override // okio.Sink
    /* JADX INFO: renamed from: timeout */
    public final Timeout getTimeout() {
        return this.f8957a;
    }

    @Override // okio.Sink
    public final void write(Buffer source, long j2) throws IOException {
        j.g(source, "source");
        if (this.f8958b) {
            throw new IllegalStateException("closed");
        }
        if (j2 == 0) {
            return;
        }
        g gVar = this.c;
        gVar.f8966b.writeHexadecimalUnsignedLong(j2);
        BufferedSink bufferedSink = gVar.f8966b;
        bufferedSink.writeUtf8("\r\n");
        bufferedSink.write(source, j2);
        bufferedSink.writeUtf8("\r\n");
    }
}
