package org.apache.commons.compress.compressors.xz;

import defpackage.c8;
import defpackage.o5;
import java.io.IOException;
import java.io.InputStream;
import org.apache.commons.compress.compressors.CompressorInputStream;
import org.apache.commons.compress.utils.InputStreamStatistics;
import org.tukaani.xz.MemoryLimitException;
import org.tukaani.xz.SingleXZInputStream;
import org.tukaani.xz.XZ;
import org.tukaani.xz.XZInputStream;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class XZCompressorInputStream extends CompressorInputStream implements InputStreamStatistics {
    private final o5 countingStream;
    private final InputStream in;

    public XZCompressorInputStream(InputStream inputStream, boolean z, int i) {
        o5 o5Var = new o5(inputStream);
        this.countingStream = o5Var;
        if (z) {
            this.in = new XZInputStream(o5Var, i);
        } else {
            this.in = new SingleXZInputStream(o5Var, i);
        }
    }

    public static boolean matches(byte[] bArr, int i) {
        if (i < XZ.HEADER_MAGIC.length) {
            return false;
        }
        for (int i2 = 0; i2 < XZ.HEADER_MAGIC.length; i2++) {
            if (bArr[i2] != XZ.HEADER_MAGIC[i2]) {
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
            int i = this.in.read();
            int i2 = -1;
            if (i != -1) {
                i2 = 1;
            }
            count(i2);
            return i;
        } catch (MemoryLimitException e) {
            throw new org.apache.commons.compress.MemoryLimitException(e.getMemoryNeeded(), e.getMemoryLimit(), e);
        }
    }

    @Override // java.io.InputStream
    public long skip(long j) throws org.apache.commons.compress.MemoryLimitException {
        try {
            return c8.f(this.in, j);
        } catch (MemoryLimitException e) {
            throw new org.apache.commons.compress.MemoryLimitException(e.getMemoryNeeded(), e.getMemoryLimit(), e);
        }
    }

    public XZCompressorInputStream(InputStream inputStream, boolean z) {
        this(inputStream, z, -1);
    }

    public XZCompressorInputStream(InputStream inputStream) {
        this(inputStream, false);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        try {
            int i3 = this.in.read(bArr, i, i2);
            count(i3);
            return i3;
        } catch (MemoryLimitException e) {
            throw new org.apache.commons.compress.MemoryLimitException(e.getMemoryNeeded(), e.getMemoryLimit(), e);
        }
    }
}
