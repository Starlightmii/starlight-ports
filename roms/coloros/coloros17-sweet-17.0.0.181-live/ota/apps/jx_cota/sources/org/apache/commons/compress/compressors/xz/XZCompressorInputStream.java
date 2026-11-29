package org.apache.commons.compress.compressors.xz;

import java.io.IOException;
import java.io.InputStream;
import org.apache.commons.compress.compressors.CompressorInputStream;
import org.apache.commons.compress.utils.InputStreamStatistics;
import org.apache.commons.io.IOUtils;
import org.apache.commons.io.input.CountingInputStream;
import org.tukaani.xz.MemoryLimitException;
import org.tukaani.xz.SingleXZInputStream;
import org.tukaani.xz.XZ;
import org.tukaani.xz.XZInputStream;

/* JADX INFO: loaded from: classes.dex */
public class XZCompressorInputStream extends CompressorInputStream implements InputStreamStatistics {
    private final CountingInputStream countingStream;
    private final InputStream in;

    public XZCompressorInputStream(InputStream inputStream) {
        this(inputStream, false);
    }

    public static boolean matches(byte[] bArr, int i7) {
        if (i7 < XZ.HEADER_MAGIC.length) {
            return false;
        }
        for (int i10 = 0; i10 < XZ.HEADER_MAGIC.length; i10++) {
            if (bArr[i10] != XZ.HEADER_MAGIC[i10]) {
                return false;
            }
        }
        return true;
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
        try {
            int i7 = this.in.read();
            int i10 = -1;
            if (i7 != -1) {
                i10 = 1;
            }
            count(i10);
            return i7;
        } catch (MemoryLimitException e10) {
            throw new org.apache.commons.compress.MemoryLimitException(e10.getMemoryNeeded(), e10.getMemoryLimit(), e10);
        }
    }

    @Override // java.io.InputStream
    public long skip(long j) throws org.apache.commons.compress.MemoryLimitException {
        try {
            return IOUtils.skip(this.in, j);
        } catch (MemoryLimitException e10) {
            throw new org.apache.commons.compress.MemoryLimitException(e10.getMemoryNeeded(), e10.getMemoryLimit(), e10);
        }
    }

    public XZCompressorInputStream(InputStream inputStream, boolean z10) {
        this(inputStream, z10, -1);
    }

    public XZCompressorInputStream(InputStream inputStream, boolean z10, int i7) {
        CountingInputStream countingInputStream = new CountingInputStream(inputStream);
        this.countingStream = countingInputStream;
        if (z10) {
            this.in = new XZInputStream(countingInputStream, i7);
        } else {
            this.in = new SingleXZInputStream(countingInputStream, i7);
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i7, int i10) throws IOException {
        if (i10 == 0) {
            return 0;
        }
        try {
            int i11 = this.in.read(bArr, i7, i10);
            count(i11);
            return i11;
        } catch (MemoryLimitException e10) {
            throw new org.apache.commons.compress.MemoryLimitException(e10.getMemoryNeeded(), e10.getMemoryLimit(), e10);
        }
    }
}
