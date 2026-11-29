package org.apache.commons.io.input;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class BoundedInputStream extends FilterInputStream {
    private long count;
    private long mark;
    private final long maxCount;
    private boolean propagateClose;

    public BoundedInputStream(InputStream inputStream) {
        this(inputStream, -1L);
    }

    private boolean isMaxLength() {
        long j = this.maxCount;
        return j >= 0 && this.count >= j;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() {
        if (!isMaxLength()) {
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
    public synchronized void mark(int i7) {
        ((FilterInputStream) this).in.mark(i7);
        this.mark = this.count;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return ((FilterInputStream) this).in.markSupported();
    }

    public void onMaxLength(long j, long j3) {
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        if (isMaxLength()) {
            onMaxLength(this.maxCount, this.count);
            return -1;
        }
        int i7 = ((FilterInputStream) this).in.read();
        this.count++;
        return i7;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        ((FilterInputStream) this).in.reset();
        this.count = this.mark;
    }

    public void setPropagateClose(boolean z10) {
        this.propagateClose = z10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) throws IOException {
        long j3 = this.maxCount;
        if (j3 >= 0) {
            j = Math.min(j, j3 - this.count);
        }
        long jSkip = ((FilterInputStream) this).in.skip(j);
        this.count += jSkip;
        return jSkip;
    }

    public String toString() {
        return ((FilterInputStream) this).in.toString();
    }

    public BoundedInputStream(InputStream inputStream, long j) {
        super(inputStream);
        this.mark = -1L;
        this.propagateClose = true;
        this.maxCount = j;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i7, int i10) throws IOException {
        if (isMaxLength()) {
            onMaxLength(this.maxCount, this.count);
            return -1;
        }
        long j = this.maxCount;
        int i11 = ((FilterInputStream) this).in.read(bArr, i7, (int) (j >= 0 ? Math.min(i10, j - this.count) : i10));
        if (i11 == -1) {
            return -1;
        }
        this.count += (long) i11;
        return i11;
    }
}
