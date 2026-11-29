package org.apache.commons.compress.compressors.deflate64;

import defpackage.a9;
import defpackage.c8;
import defpackage.k3;
import defpackage.u7;
import java.io.IOException;
import java.io.InputStream;
import org.apache.commons.compress.compressors.CompressorInputStream;
import org.apache.commons.compress.utils.InputStreamStatistics;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class Deflate64CompressorInputStream extends CompressorInputStream implements InputStreamStatistics {
    private long compressedBytesRead;
    private u7 decoder;
    private final byte[] oneByte;
    private InputStream originalStream;

    public Deflate64CompressorInputStream(u7 u7Var) {
        this.oneByte = new byte[1];
        this.decoder = u7Var;
    }

    private void closeDecoder() {
        c8.a(this.decoder);
        this.decoder = null;
    }

    @Override // java.io.InputStream
    public int available() {
        u7 u7Var = this.decoder;
        if (u7Var != null) {
            return u7Var.available();
        }
        return 0;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            closeDecoder();
            if (this.originalStream != null) {
            }
        } finally {
            if (this.originalStream != null) {
                this.originalStream.close();
                this.originalStream = null;
            }
        }
    }

    @Override // org.apache.commons.compress.utils.InputStreamStatistics
    public long getCompressedCount() {
        return this.compressedBytesRead;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        u7 u7Var = this.decoder;
        if (u7Var == null) {
            return -1;
        }
        try {
            int iDecode = u7Var.decode(bArr, i, i2);
            this.compressedBytesRead = this.decoder.getBytesRead();
            count(iDecode);
            if (iDecode == -1) {
                closeDecoder();
            }
            return iDecode;
        } catch (RuntimeException e) {
            throw new IOException("Invalid Deflate64 input", e);
        }
    }

    public Deflate64CompressorInputStream(InputStream inputStream) {
        this(new u7(inputStream));
        this.originalStream = inputStream;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        int i;
        do {
            i = read(this.oneByte);
            if (i == -1) {
                return -1;
            }
        } while (i == 0);
        if (i == 1) {
            return this.oneByte[0] & 255;
        }
        k3.k(a9.a(i, "Invalid return value from read: "));
        return 0;
    }
}
