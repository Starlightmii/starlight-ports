package org.apache.commons.compress.compressors.brotli;

import java.io.InputStream;
import org.apache.commons.compress.compressors.CompressorInputStream;
import org.apache.commons.compress.utils.InputStreamStatistics;
import org.apache.commons.io.IOUtils;
import org.apache.commons.io.input.CountingInputStream;
import org.brotli.dec.BrotliInputStream;

/* JADX INFO: loaded from: classes.dex */
public class BrotliCompressorInputStream extends CompressorInputStream implements InputStreamStatistics {
    private final BrotliInputStream brotliInputStream;
    private final CountingInputStream countingInputStream;

    public BrotliCompressorInputStream(InputStream inputStream) {
        CountingInputStream countingInputStream = new CountingInputStream(inputStream);
        this.countingInputStream = countingInputStream;
        this.brotliInputStream = new BrotliInputStream(countingInputStream);
    }

    @Override // java.io.InputStream
    public int available() {
        return this.brotliInputStream.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.brotliInputStream.close();
    }

    @Override // org.apache.commons.compress.utils.InputStreamStatistics
    public long getCompressedCount() {
        return this.countingInputStream.getByteCount();
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i7) {
        this.brotliInputStream.mark(i7);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.brotliInputStream.markSupported();
    }

    @Override // java.io.InputStream
    public int read() {
        int i7 = this.brotliInputStream.read();
        count(i7 == -1 ? 0 : 1);
        return i7;
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        this.brotliInputStream.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        return IOUtils.skip((InputStream) this.brotliInputStream, j);
    }

    public String toString() {
        return this.brotliInputStream.toString();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return this.brotliInputStream.read(bArr);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i7, int i10) {
        int i11 = this.brotliInputStream.read(bArr, i7, i10);
        count(i11);
        return i11;
    }
}
