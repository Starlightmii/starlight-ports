package org.apache.commons.io.output;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.apache.commons.io.build.AbstractStreamBuilder;

/* JADX INFO: loaded from: classes.dex */
public class ChunkedOutputStream extends FilterOutputStream {
    private final int chunkSize;

    public static class Builder extends AbstractStreamBuilder<ChunkedOutputStream, Builder> {
        @Override // org.apache.commons.io.function.IOSupplier, org.apache.commons.lang3.Functions.FailableSupplier
        public ChunkedOutputStream get() {
            return new ChunkedOutputStream(getOutputStream(), getBufferSize());
        }
    }

    @Deprecated
    public ChunkedOutputStream(OutputStream outputStream) {
        this(outputStream, 8192);
    }

    public static Builder builder() {
        return new Builder();
    }

    public int getChunkSize() {
        return this.chunkSize;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i7, int i10) throws IOException {
        while (i10 > 0) {
            int iMin = Math.min(i10, this.chunkSize);
            ((FilterOutputStream) this).out.write(bArr, i7, iMin);
            i10 -= iMin;
            i7 += iMin;
        }
    }

    @Deprecated
    public ChunkedOutputStream(OutputStream outputStream, int i7) {
        super(outputStream);
        if (i7 <= 0) {
            throw new IllegalArgumentException("chunkSize <= 0");
        }
        this.chunkSize = i7;
    }
}
