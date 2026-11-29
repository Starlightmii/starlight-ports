package org.apache.commons.compress.compressors.lzma;

import java.io.IOException;
import java.io.InputStream;
import org.apache.commons.compress.MemoryLimitException;
import org.apache.commons.compress.compressors.CompressorInputStream;
import org.apache.commons.compress.utils.InputStreamStatistics;
import org.apache.commons.io.IOUtils;
import org.apache.commons.io.input.CountingInputStream;
import org.tukaani.xz.LZMAInputStream;

/* JADX INFO: loaded from: classes.dex */
public class LZMACompressorInputStream extends CompressorInputStream implements InputStreamStatistics {
    private final CountingInputStream countingStream;
    private final InputStream in;

    public LZMACompressorInputStream(InputStream inputStream) {
        CountingInputStream countingInputStream = new CountingInputStream(inputStream);
        this.countingStream = countingInputStream;
        this.in = new LZMAInputStream(countingInputStream, -1);
    }

    public static boolean matches(byte[] bArr, int i7) {
        return bArr != null && i7 >= 3 && bArr[0] == 93 && bArr[1] == 0 && bArr[2] == 0;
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
        int i7 = this.in.read();
        count(i7 == -1 ? 0 : 1);
        return i7;
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        return IOUtils.skip(this.in, j);
    }

    public LZMACompressorInputStream(InputStream inputStream, int i7) throws MemoryLimitException {
        try {
            CountingInputStream countingInputStream = new CountingInputStream(inputStream);
            this.countingStream = countingInputStream;
            this.in = new LZMAInputStream(countingInputStream, i7);
        } catch (org.tukaani.xz.MemoryLimitException e10) {
            throw new MemoryLimitException(e10.getMemoryNeeded(), e10.getMemoryLimit(), e10);
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i7, int i10) throws IOException {
        int i11 = this.in.read(bArr, i7, i10);
        count(i11);
        return i11;
    }
}
