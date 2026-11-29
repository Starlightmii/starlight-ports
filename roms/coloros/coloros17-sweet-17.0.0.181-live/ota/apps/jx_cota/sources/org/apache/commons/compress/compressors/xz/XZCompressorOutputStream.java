package org.apache.commons.compress.compressors.xz;

import java.io.OutputStream;
import org.apache.commons.compress.compressors.CompressorOutputStream;
import org.tukaani.xz.LZMA2Options;
import org.tukaani.xz.XZOutputStream;

/* JADX INFO: loaded from: classes.dex */
public class XZCompressorOutputStream extends CompressorOutputStream {
    private final XZOutputStream out;

    public XZCompressorOutputStream(OutputStream outputStream) {
        this.out = new XZOutputStream(outputStream, new LZMA2Options());
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.out.close();
    }

    public void finish() {
        this.out.finish();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() {
        this.out.flush();
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i7, int i10) {
        this.out.write(bArr, i7, i10);
    }

    @Override // java.io.OutputStream
    public void write(int i7) {
        this.out.write(i7);
    }

    public XZCompressorOutputStream(OutputStream outputStream, int i7) {
        this.out = new XZOutputStream(outputStream, new LZMA2Options(i7));
    }
}
