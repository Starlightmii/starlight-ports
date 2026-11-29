package org.apache.commons.compress.compressors.lzma;

import defpackage.c8;
import defpackage.o5;
import java.io.IOException;
import java.io.InputStream;
import org.apache.commons.compress.MemoryLimitException;
import org.apache.commons.compress.compressors.CompressorInputStream;
import org.apache.commons.compress.utils.InputStreamStatistics;
import org.tukaani.xz.LZMAInputStream;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class LZMACompressorInputStream extends CompressorInputStream implements InputStreamStatistics {
    private final o5 countingStream;
    private final InputStream in;

    public LZMACompressorInputStream(InputStream inputStream, int i) throws MemoryLimitException {
        try {
            o5 o5Var = new o5(inputStream);
            this.countingStream = o5Var;
            this.in = new LZMAInputStream(o5Var, i);
        } catch (org.tukaani.xz.MemoryLimitException e) {
            throw new MemoryLimitException(e.getMemoryNeeded(), e.getMemoryLimit(), e);
        }
    }

    public static boolean matches(byte[] bArr, int i) {
        return bArr != null && i >= 3 && bArr[0] == 93 && bArr[1] == 0 && bArr[2] == 0;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.in.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.in.close();
    }

    @Override // org.apache.commons.compress.utils.InputStreamStatistics
    public long getCompressedCount() {
        return this.countingStream.getByteCount();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        int i = this.in.read();
        count(i == -1 ? 0 : 1);
        return i;
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        return c8.f(this.in, j);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.in.read(bArr, i, i2);
        count(i3);
        return i3;
    }

    public LZMACompressorInputStream(InputStream inputStream) {
        o5 o5Var = new o5(inputStream);
        this.countingStream = o5Var;
        this.in = new LZMAInputStream(o5Var, -1);
    }
}
