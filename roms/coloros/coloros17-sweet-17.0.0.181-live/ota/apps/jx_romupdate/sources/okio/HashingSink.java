package okio;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class HashingSink extends ForwardingSink {
    @Override // okio.ForwardingSink, okio.Sink
    public final void write(Buffer buffer, long j) {
        Util.a(buffer.b, 0L, j);
        Segment segment = buffer.a;
        if (0 >= j) {
            super.write(buffer, j);
            return;
        }
        Math.min(j, segment.c - segment.b);
        Object obj = null;
        obj.getClass();
        throw null;
    }
}
