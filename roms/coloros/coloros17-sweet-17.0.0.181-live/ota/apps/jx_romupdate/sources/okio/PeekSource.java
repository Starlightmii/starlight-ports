package okio;

import defpackage.a9;
import defpackage.k3;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
final class PeekSource implements Source {
    public final BufferedSource a;
    public final Buffer b;
    public Segment c;
    public int d;
    public boolean e;
    public long f;

    public PeekSource(BufferedSource bufferedSource) {
        this.a = bufferedSource;
        Buffer bufferA = bufferedSource.a();
        this.b = bufferA;
        Segment segment = bufferA.a;
        this.c = segment;
        this.d = segment != null ? segment.b : -1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.e = true;
    }

    @Override // okio.Source
    public final long read(Buffer buffer, long j) {
        Segment segment;
        Segment segment2;
        if (j < 0) {
            k3.w(a9.c("byteCount < 0: ", j));
            return 0L;
        }
        if (this.e) {
            k3.k("closed");
            return 0L;
        }
        Segment segment3 = this.c;
        Buffer buffer2 = this.b;
        if (segment3 != null && (segment3 != (segment2 = buffer2.a) || this.d != segment2.b)) {
            k3.k("Peek source is invalid because upstream source was used");
            return 0L;
        }
        if (j == 0) {
            return 0L;
        }
        if (!this.a.f(this.f + 1)) {
            return -1L;
        }
        if (this.c == null && (segment = buffer2.a) != null) {
            this.c = segment;
            this.d = segment.b;
        }
        long jMin = Math.min(j, buffer2.b - this.f);
        this.b.A(this.f, buffer, jMin);
        this.f += jMin;
        return jMin;
    }

    @Override // okio.Source
    public final Timeout timeout() {
        return this.a.timeout();
    }
}
