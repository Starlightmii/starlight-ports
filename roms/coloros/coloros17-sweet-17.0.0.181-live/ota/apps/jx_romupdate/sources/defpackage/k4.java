package defpackage;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class k4 extends FilterInputStream {
    private long count;
    private long mark;
    private final long maxCount;
    private boolean propagateClose;

    public k4(InputStream inputStream, long j) {
        super(inputStream);
        this.mark = -1L;
        this.propagateClose = true;
        this.maxCount = j;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() {
        if (!x()) {
            return ((FilterInputStream) this).in.available();
        }
        onMaxLength(this.maxCount, this.count);
        return 0;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.propagateClose) {
            ((FilterInputStream) this).in.close();
        }
    }

    public long getCount() {
        return this.count;
    }

    public long getMaxLength() {
        return this.maxCount;
    }

    public boolean isPropagateClose() {
        return this.propagateClose;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i) {
        ((FilterInputStream) this).in.mark(i);
        this.mark = this.count;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return ((FilterInputStream) this).in.markSupported();
    }

    public void onMaxLength(long j, long j2) {
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        boolean zX = x();
        long j = this.maxCount;
        if (zX) {
            onMaxLength(j, this.count);
            return -1;
        }
        int i3 = ((FilterInputStream) this).in.read(bArr, i, (int) (j >= 0 ? Math.min(i2, j - this.count) : i2));
        if (i3 == -1) {
            return -1;
        }
        this.count += (long) i3;
        return i3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        ((FilterInputStream) this).in.reset();
        this.count = this.mark;
    }

    public void setPropagateClose(boolean z) {
        this.propagateClose = z;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) throws IOException {
        long j2 = this.maxCount;
        if (j2 >= 0) {
            j = Math.min(j, j2 - this.count);
        }
        long jSkip = ((FilterInputStream) this).in.skip(j);
        this.count += jSkip;
        return jSkip;
    }

    public String toString() {
        return ((FilterInputStream) this).in.toString();
    }

    public final boolean x() {
        long j = this.maxCount;
        return j >= 0 && this.count >= j;
    }

    public k4(InputStream inputStream) {
        this(inputStream, -1L);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        if (x()) {
            onMaxLength(this.maxCount, this.count);
            return -1;
        }
        int i = ((FilterInputStream) this).in.read();
        this.count++;
        return i;
    }
}
