package okio;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class HashingSource extends ForwardingSource {
    @Override // okio.ForwardingSource, okio.Source
    public final long read(Buffer buffer, long j) {
        long j2 = super.read(buffer, j);
        if (j2 != -1) {
            long j3 = buffer.b;
            long j4 = j3 - j2;
            Segment segment = buffer.a;
            while (j3 > j4) {
                segment = segment.g;
                j3 -= (long) (segment.c - segment.b);
            }
            if (j3 < buffer.b) {
                int i = segment.b;
                Object obj = null;
                obj.getClass();
                throw null;
            }
        }
        return j2;
    }
}
