package org.apache.commons.io.input;

import java.io.IOException;
import java.io.InputStream;
import org.apache.commons.io.build.AbstractStreamBuilder;

/* JADX INFO: loaded from: classes.dex */
public final class UnsynchronizedBufferedInputStream extends UnsynchronizedFilterInputStream {
    protected volatile byte[] buffer;
    protected int count;
    protected int markLimit;
    protected int markPos;
    protected int pos;

    public static class Builder extends AbstractStreamBuilder<UnsynchronizedBufferedInputStream, Builder> {
        @Override // org.apache.commons.io.function.IOSupplier, org.apache.commons.lang3.Functions.FailableSupplier
        public UnsynchronizedBufferedInputStream get() {
            return new UnsynchronizedBufferedInputStream(getInputStream(), getBufferSize());
        }
    }

    private int fillBuffer(InputStream inputStream, byte[] bArr) throws IOException {
        int i7 = this.markPos;
        if (i7 != -1) {
            int i10 = this.pos - i7;
            int i11 = this.markLimit;
            if (i10 < i11) {
                if (i7 == 0 && i11 > bArr.length) {
                    int length = bArr.length * 2;
                    if (length <= i11) {
                        i11 = length;
                    }
                    byte[] bArr2 = new byte[i11];
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.buffer = bArr2;
                    bArr = bArr2;
                } else if (i7 > 0) {
                    System.arraycopy(bArr, i7, bArr, 0, bArr.length - i7);
                }
                int i12 = this.pos - this.markPos;
                this.pos = i12;
                this.markPos = 0;
                this.count = 0;
                int i13 = inputStream.read(bArr, i12, bArr.length - i12);
                int i14 = this.pos;
                if (i13 > 0) {
                    i14 += i13;
                }
                this.count = i14;
                return i13;
            }
        }
        int i15 = inputStream.read(bArr);
        if (i15 > 0) {
            this.markPos = -1;
            this.pos = 0;
            this.count = i15;
        }
        return i15;
    }

    @Override // org.apache.commons.io.input.UnsynchronizedFilterInputStream, java.io.InputStream
    public int available() throws IOException {
        InputStream inputStream = this.inputStream;
        if (this.buffer == null || inputStream == null) {
            throw new IOException("Stream is closed");
        }
        return inputStream.available() + (this.count - this.pos);
    }

    @Override // org.apache.commons.io.input.UnsynchronizedFilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.buffer = null;
        InputStream inputStream = this.inputStream;
        this.inputStream = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    public byte[] getBuffer() {
        return this.buffer;
    }

    @Override // org.apache.commons.io.input.UnsynchronizedFilterInputStream, java.io.InputStream
    public void mark(int i7) {
        this.markLimit = i7;
        this.markPos = this.pos;
    }

    @Override // org.apache.commons.io.input.UnsynchronizedFilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // org.apache.commons.io.input.UnsynchronizedFilterInputStream, java.io.InputStream
    public int read() throws IOException {
        byte[] bArr = this.buffer;
        InputStream inputStream = this.inputStream;
        if (bArr == null || inputStream == null) {
            throw new IOException("Stream is closed");
        }
        if (this.pos >= this.count && fillBuffer(inputStream, bArr) == -1) {
            return -1;
        }
        if (bArr != this.buffer && (bArr = this.buffer) == null) {
            throw new IOException("Stream is closed");
        }
        int i7 = this.count;
        int i10 = this.pos;
        if (i7 - i10 <= 0) {
            return -1;
        }
        this.pos = i10 + 1;
        return bArr[i10] & 255;
    }

    @Override // org.apache.commons.io.input.UnsynchronizedFilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        if (this.buffer == null) {
            throw new IOException("Stream is closed");
        }
        int i7 = this.markPos;
        if (-1 == i7) {
            throw new IOException("Mark has been invalidated");
        }
        this.pos = i7;
    }

    @Override // org.apache.commons.io.input.UnsynchronizedFilterInputStream, java.io.InputStream
    public long skip(long j) throws IOException {
        byte[] bArr = this.buffer;
        InputStream inputStream = this.inputStream;
        if (bArr == null) {
            throw new IOException("Stream is closed");
        }
        if (j < 1) {
            return 0L;
        }
        if (inputStream == null) {
            throw new IOException("Stream is closed");
        }
        int i7 = this.count;
        int i10 = this.pos;
        if (i7 - i10 >= j) {
            this.pos = i10 + ((int) j);
            return j;
        }
        int i11 = i7 - i10;
        this.pos = i7;
        if (this.markPos == -1 || j > this.markLimit) {
            long j3 = i11;
            return inputStream.skip(j - j3) + j3;
        }
        if (fillBuffer(inputStream, bArr) == -1) {
            return i11;
        }
        int i12 = this.count;
        int i13 = this.pos;
        if (i12 - i13 >= j - ((long) i11)) {
            this.pos = (((int) j) - i11) + i13;
            return j;
        }
        this.pos = i12;
        return (i12 - i13) + i11;
    }

    private UnsynchronizedBufferedInputStream(InputStream inputStream, int i7) {
        super(inputStream);
        this.markPos = -1;
        if (i7 <= 0) {
            throw new IllegalArgumentException("Size must be > 0");
        }
        this.buffer = new byte[i7];
    }

    @Override // org.apache.commons.io.input.UnsynchronizedFilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i7, int i10) throws IOException {
        int i11;
        int i12;
        byte[] bArr2 = this.buffer;
        if (bArr2 != null) {
            if (i7 > bArr.length - i10 || i7 < 0 || i10 < 0) {
                throw new IndexOutOfBoundsException();
            }
            if (i10 == 0) {
                return 0;
            }
            InputStream inputStream = this.inputStream;
            if (inputStream != null) {
                int i13 = this.pos;
                int i14 = this.count;
                if (i13 < i14) {
                    int i15 = i14 - i13 >= i10 ? i10 : i14 - i13;
                    System.arraycopy(bArr2, i13, bArr, i7, i15);
                    this.pos += i15;
                    if (i15 == i10 || inputStream.available() == 0) {
                        return i15;
                    }
                    i7 += i15;
                    i11 = i10 - i15;
                } else {
                    i11 = i10;
                }
                while (true) {
                    if (this.markPos == -1 && i11 >= bArr2.length) {
                        i12 = inputStream.read(bArr, i7, i11);
                        if (i12 == -1) {
                            if (i11 == i10) {
                                return -1;
                            }
                            return i10 - i11;
                        }
                    } else {
                        if (fillBuffer(inputStream, bArr2) == -1) {
                            if (i11 == i10) {
                                return -1;
                            }
                            return i10 - i11;
                        }
                        if (bArr2 != this.buffer && (bArr2 = this.buffer) == null) {
                            throw new IOException("Stream is closed");
                        }
                        int i16 = this.count;
                        int i17 = this.pos;
                        i12 = i16 - i17 >= i11 ? i11 : i16 - i17;
                        System.arraycopy(bArr2, i17, bArr, i7, i12);
                        this.pos += i12;
                    }
                    i11 -= i12;
                    if (i11 == 0) {
                        return i10;
                    }
                    if (inputStream.available() == 0) {
                        return i10 - i11;
                    }
                    i7 += i12;
                }
            } else {
                throw new IOException("Stream is closed");
            }
        } else {
            throw new IOException("Stream is closed");
        }
    }
}
