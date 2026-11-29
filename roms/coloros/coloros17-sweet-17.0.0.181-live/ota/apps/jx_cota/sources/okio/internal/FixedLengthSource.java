package okio.internal;

import java.io.EOFException;
import java.io.IOException;
import ka.i;
import okio.Buffer;
import okio.ForwardingSource;
import okio.Source;

/* JADX INFO: loaded from: classes.dex */
public final class FixedLengthSource extends ForwardingSource {
    private long bytesReceived;
    private final long size;
    private final boolean truncate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FixedLengthSource(Source source, long j, boolean z10) {
        super(source);
        i.e(source, "delegate");
        this.size = j;
        this.truncate = z10;
    }

    private final void truncateToSize(Buffer buffer, long j) throws EOFException {
        Buffer buffer2 = new Buffer();
        buffer2.writeAll(buffer);
        buffer.write(buffer2, j);
        buffer2.clear();
    }

    @Override // okio.ForwardingSource, okio.Source
    public long read(Buffer buffer, long j) throws IOException {
        i.e(buffer, "sink");
        long j3 = this.bytesReceived;
        long j4 = this.size;
        if (j3 > j4) {
            j = 0;
        } else if (this.truncate) {
            long j6 = j4 - j3;
            if (j6 == 0) {
                return -1L;
            }
            j = Math.min(j, j6);
        }
        long j7 = super.read(buffer, j);
        if (j7 != -1) {
            this.bytesReceived += j7;
        }
        long j10 = this.bytesReceived;
        long j11 = this.size;
        if ((j10 >= j11 || j7 != -1) && j10 <= j11) {
            return j7;
        }
        if (j7 > 0 && j10 > j11) {
            truncateToSize(buffer, buffer.size() - (this.bytesReceived - this.size));
        }
        throw new IOException("expected " + this.size + " bytes but got " + this.bytesReceived);
    }
}
