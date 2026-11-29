package org.apache.commons.io.input.buffer;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;
import okio.a;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes.dex */
public class CircularBufferInputStream extends FilterInputStream {
    protected final CircularByteBuffer buffer;
    protected final int bufferSize;
    private boolean eof;

    public CircularBufferInputStream(InputStream inputStream) {
        this(inputStream, 8192);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        super.close();
        this.eof = true;
        this.buffer.clear();
    }

    public void fillBuffer() throws IOException {
        if (this.eof) {
            return;
        }
        int space = this.buffer.getSpace();
        byte[] bArrByteArray = IOUtils.byteArray(space);
        while (space > 0) {
            int i7 = ((FilterInputStream) this).in.read(bArrByteArray, 0, space);
            if (i7 == -1) {
                this.eof = true;
                return;
            } else if (i7 > 0) {
                this.buffer.add(bArrByteArray, 0, i7);
                space -= i7;
            }
        }
    }

    public boolean haveBytes(int i7) throws IOException {
        if (this.buffer.getCurrentNumberOfBytes() < i7) {
            fillBuffer();
        }
        return this.buffer.hasBytes();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() {
        if (haveBytes(1)) {
            return this.buffer.read() & 255;
        }
        return -1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CircularBufferInputStream(InputStream inputStream, int i7) {
        super(inputStream);
        Objects.requireNonNull(inputStream, "inputStream");
        if (i7 <= 0) {
            throw new IllegalArgumentException(a.f(i7, "Illegal bufferSize: "));
        }
        this.buffer = new CircularByteBuffer(i7);
        this.bufferSize = i7;
        this.eof = false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i7, int i10) {
        Objects.requireNonNull(bArr, "targetBuffer");
        if (i7 < 0) {
            throw new IllegalArgumentException("Offset must not be negative");
        }
        if (i10 >= 0) {
            if (!haveBytes(i10)) {
                return -1;
            }
            int iMin = Math.min(i10, this.buffer.getCurrentNumberOfBytes());
            for (int i11 = 0; i11 < iMin; i11++) {
                bArr[i7 + i11] = this.buffer.read();
            }
            return iMin;
        }
        throw new IllegalArgumentException("Length must not be negative");
    }
}
