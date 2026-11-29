package okio;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class DeflaterSink implements Sink {
    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // okio.Sink, java.io.Flushable
    public final void flush() {
        throw null;
    }

    @Override // okio.Sink
    public final Timeout timeout() {
        throw null;
    }

    public final String toString() {
        return "DeflaterSink(null)";
    }

    @Override // okio.Sink
    public final void write(Buffer buffer, long j) {
        Util.a(buffer.b, 0L, j);
        if (j <= 0) {
            return;
        }
        Segment segment = buffer.a;
        Math.min(j, segment.c - segment.b);
        throw null;
    }
}
