package org.apache.commons.compress.compressors.zstandard;

import com.github.luben.zstd.BufferPool;
import com.github.luben.zstd.ZstdInputStream;
import defpackage.c8;
import defpackage.o5;
import java.io.InputStream;
import org.apache.commons.compress.compressors.CompressorInputStream;
import org.apache.commons.compress.utils.InputStreamStatistics;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class ZstdCompressorInputStream extends CompressorInputStream implements InputStreamStatistics {
    private final o5 countingStream;
    private final ZstdInputStream decIS;

    public ZstdCompressorInputStream(InputStream inputStream) {
        o5 o5Var = new o5(inputStream);
        this.countingStream = o5Var;
        this.decIS = new ZstdInputStream(o5Var);
    }

    @Override // java.io.InputStream
    public int available() {
        return this.decIS.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.decIS.close();
    }

    @Override // org.apache.commons.compress.utils.InputStreamStatistics
    public long getCompressedCount() {
        return this.countingStream.getByteCount();
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i) {
        this.decIS.mark(i);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.decIS.markSupported();
    }

    @Override // java.io.InputStream
    public int read() {
        int i = this.decIS.read();
        count(i == -1 ? 0 : 1);
        return i;
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        this.decIS.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        return c8.f(this.decIS, j);
    }

    public String toString() {
        return this.decIS.toString();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.decIS.read(bArr, i, i2);
        count(i3);
        return i3;
    }

    public ZstdCompressorInputStream(InputStream inputStream, BufferPool bufferPool) {
        o5 o5Var = new o5(inputStream);
        this.countingStream = o5Var;
        this.decIS = new ZstdInputStream(o5Var, bufferPool);
    }
}
