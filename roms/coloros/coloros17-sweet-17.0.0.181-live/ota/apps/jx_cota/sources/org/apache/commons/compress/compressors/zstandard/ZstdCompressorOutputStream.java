package org.apache.commons.compress.compressors.zstandard;

import com.github.luben.zstd.ZstdOutputStream;
import java.io.OutputStream;
import org.apache.commons.compress.compressors.CompressorOutputStream;

/* JADX INFO: loaded from: classes.dex */
public class ZstdCompressorOutputStream extends CompressorOutputStream {
    private final ZstdOutputStream encOS;

    public ZstdCompressorOutputStream(OutputStream outputStream) {
        this.encOS = new ZstdOutputStream(outputStream);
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
    public void write(byte[] bArr, int i7, int i10) {
        this.encOS.write(bArr, i7, i10);
    }

    @Override // java.io.OutputStream
    public void write(int i7) {
        this.encOS.write(i7);
    }

    public ZstdCompressorOutputStream(OutputStream outputStream, int i7) {
        this.encOS = new ZstdOutputStream(outputStream, i7);
    }

    public ZstdCompressorOutputStream(OutputStream outputStream, int i7, boolean z10) {
        ZstdOutputStream zstdOutputStream = new ZstdOutputStream(outputStream, i7);
        this.encOS = zstdOutputStream;
        zstdOutputStream.setCloseFrameOnFlush(z10);
    }

    public ZstdCompressorOutputStream(OutputStream outputStream, int i7, boolean z10, boolean z11) {
        ZstdOutputStream zstdOutputStream = new ZstdOutputStream(outputStream, i7);
        this.encOS = zstdOutputStream;
        zstdOutputStream.setCloseFrameOnFlush(z10);
        zstdOutputStream.setChecksum(z11);
    }
}
