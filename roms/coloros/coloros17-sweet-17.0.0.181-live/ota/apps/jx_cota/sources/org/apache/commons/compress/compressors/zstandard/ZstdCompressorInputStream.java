package org.apache.commons.compress.compressors.zstandard;

import com.github.luben.zstd.BufferPool;
import com.github.luben.zstd.ZstdInputStream;
import java.io.InputStream;
import org.apache.commons.compress.compressors.CompressorInputStream;
import org.apache.commons.compress.utils.InputStreamStatistics;
import org.apache.commons.io.IOUtils;
import org.apache.commons.io.input.CountingInputStream;

/* JADX INFO: loaded from: classes.dex */
public class ZstdCompressorInputStream extends CompressorInputStream implements InputStreamStatistics {
    private final CountingInputStream countingStream;
    private final ZstdInputStream decIS;

    public ZstdCompressorInputStream(InputStream inputStream) {
        CountingInputStream countingInputStream = new CountingInputStream(inputStream);
        this.countingStream = countingInputStream;
        this.decIS = new ZstdInputStream(countingInputStream);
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
    public synchronized void mark(int i7) {
        this.decIS.mark(i7);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.decIS.markSupported();
    }

    @Override // java.io.InputStream
    public int read() {
        int i7 = this.decIS.read();
        count(i7 == -1 ? 0 : 1);
        return i7;
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        this.decIS.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        return IOUtils.skip((InputStream) this.decIS, j);
    }

    public String toString() {
        return this.decIS.toString();
    }

    public ZstdCompressorInputStream(InputStream inputStream, BufferPool bufferPool) {
        CountingInputStream countingInputStream = new CountingInputStream(inputStream);
        this.countingStream = countingInputStream;
        this.decIS = new ZstdInputStream(countingInputStream, bufferPool);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i7, int i10) {
        if (i10 == 0) {
            return 0;
        }
        int i11 = this.decIS.read(bArr, i7, i10);
        count(i11);
        return i11;
    }
}
