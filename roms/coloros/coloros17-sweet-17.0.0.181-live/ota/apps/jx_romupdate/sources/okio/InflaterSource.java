package okio;

import defpackage.a9;
import defpackage.k3;
import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class InflaterSource implements Source {
    public BufferedSource a;
    public Inflater b;
    public int c;
    public boolean d;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.d) {
            return;
        }
        this.b.end();
        this.d = true;
        ((RealBufferedSource) this.a).close();
    }

    @Override // okio.Source
    public final long read(Buffer buffer, long j) throws IOException {
        boolean z;
        BufferedSource bufferedSource = this.a;
        Inflater inflater = this.b;
        if (j < 0) {
            k3.w(a9.c("byteCount < 0: ", j));
            return 0L;
        }
        if (this.d) {
            k3.k("closed");
            return 0L;
        }
        if (j == 0) {
            return 0L;
        }
        do {
            z = false;
            if (inflater.needsInput()) {
                int i = this.c;
                if (i != 0) {
                    int remaining = i - inflater.getRemaining();
                    this.c -= remaining;
                    ((RealBufferedSource) bufferedSource).skip(remaining);
                }
                if (inflater.getRemaining() != 0) {
                    k3.k("?");
                    return 0L;
                }
                RealBufferedSource realBufferedSource = (RealBufferedSource) bufferedSource;
                if (realBufferedSource.j()) {
                    z = true;
                } else {
                    Segment segment = realBufferedSource.a.a;
                    int i2 = segment.c;
                    int i3 = segment.b;
                    int i4 = i2 - i3;
                    this.c = i4;
                    inflater.setInput(segment.a, i3, i4);
                }
            }
            try {
                Segment segmentL = buffer.L(1);
                int iInflate = inflater.inflate(segmentL.a, segmentL.c, (int) Math.min(j, 8192 - segmentL.c));
                if (iInflate > 0) {
                    segmentL.c += iInflate;
                    long j2 = iInflate;
                    buffer.b += j2;
                    return j2;
                }
                if (!inflater.finished() && !inflater.needsDictionary()) {
                }
                int i5 = this.c;
                if (i5 != 0) {
                    int remaining2 = i5 - inflater.getRemaining();
                    this.c -= remaining2;
                    ((RealBufferedSource) bufferedSource).skip(remaining2);
                }
                if (segmentL.b != segmentL.c) {
                    return -1L;
                }
                buffer.a = segmentL.a();
                SegmentPool.a(segmentL);
                return -1L;
            } catch (DataFormatException e) {
                throw new IOException(e);
            }
        } while (!z);
        throw new EOFException("source exhausted prematurely");
    }

    @Override // okio.Source
    public final Timeout timeout() {
        return ((RealBufferedSource) this.a).b.timeout();
    }
}
