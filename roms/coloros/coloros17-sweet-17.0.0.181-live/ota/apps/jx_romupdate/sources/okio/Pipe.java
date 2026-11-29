package okio;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class Pipe {

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public final class PipeSink implements Sink {
        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            throw null;
        }

        @Override // okio.Sink, java.io.Flushable
        public final void flush() {
            throw null;
        }

        @Override // okio.Sink
        public final Timeout timeout() {
            return null;
        }

        @Override // okio.Sink
        public final void write(Buffer buffer, long j) {
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public final class PipeSource implements Source {
        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            throw null;
        }

        @Override // okio.Source
        public final long read(Buffer buffer, long j) {
            throw null;
        }

        @Override // okio.Source
        public final Timeout timeout() {
            return null;
        }
    }
}
