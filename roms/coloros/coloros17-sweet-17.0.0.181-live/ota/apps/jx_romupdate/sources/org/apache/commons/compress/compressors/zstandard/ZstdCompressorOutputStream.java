package org.apache.commons.compress.compressors.zstandard;

import com.github.luben.zstd.ZstdOutputStream;
import java.io.OutputStream;
import org.apache.commons.compress.compressors.CompressorOutputStream;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class ZstdCompressorOutputStream extends CompressorOutputStream {
    private final ZstdOutputStream encOS;

    public ZstdCompressorOutputStream(OutputStream outputStream, int i, boolean z, boolean z2) {
        ZstdOutputStream zstdOutputStream = new ZstdOutputStream(outputStream, i);
        this.encOS = zstdOutputStream;
        zstdOutputStream.setCloseFrameOnFlush(z);
        zstdOutputStream.setChecksum(z2);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.encOS.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() {
        this.encOS.flush();
    }

    public String toString() {
        return this.encOS.toString();
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
        this.encOS.write(bArr, i, i2);
    }

    @Override // java.io.OutputStream
    public void write(int i) {
        this.encOS.write(i);
    }

    public ZstdCompressorOutputStream(OutputStream outputStream, int i) {
        this.encOS = new ZstdOutputStream(outputStream, i);
    }

    public ZstdCompressorOutputStream(OutputStream outputStream, int i, boolean z) {
        ZstdOutputStream zstdOutputStream = new ZstdOutputStream(outputStream, i);
        this.encOS = zstdOutputStream;
        zstdOutputStream.setCloseFrameOnFlush(z);
    }

    public ZstdCompressorOutputStream(OutputStream outputStream) {
        this.encOS = new ZstdOutputStream(outputStream);
    }
}
