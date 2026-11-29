package org.apache.commons.compress.compressors.brotli;

import defpackage.c8;
import defpackage.o5;
import java.io.InputStream;
import org.apache.commons.compress.compressors.CompressorInputStream;
import org.apache.commons.compress.utils.InputStreamStatistics;
import org.brotli.dec.BrotliInputStream;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class BrotliCompressorInputStream extends CompressorInputStream implements InputStreamStatistics {
    private final BrotliInputStream brotliInputStream;
    private final o5 countingInputStream;

    public BrotliCompressorInputStream(InputStream inputStream) {
        o5 o5Var = new o5(inputStream);
        this.countingInputStream = o5Var;
        this.brotliInputStream = new BrotliInputStream(o5Var);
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
    public synchronized void mark(int i) {
        this.brotliInputStream.mark(i);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.brotliInputStream.markSupported();
    }

    @Override // java.io.InputStream
    public int read() {
        int i = this.brotliInputStream.read();
        count(i == -1 ? 0 : 1);
        return i;
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        this.brotliInputStream.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        return c8.f(this.brotliInputStream, j);
    }

    public String toString() {
        return this.brotliInputStream.toString();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return this.brotliInputStream.read(bArr);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        int i3 = this.brotliInputStream.read(bArr, i, i2);
        count(i3);
        return i3;
    }
}
