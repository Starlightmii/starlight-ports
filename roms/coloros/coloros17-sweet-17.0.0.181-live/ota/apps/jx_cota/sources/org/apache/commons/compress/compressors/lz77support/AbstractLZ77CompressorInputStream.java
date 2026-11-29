package org.apache.commons.compress.compressors.lz77support;

import a9.a;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import org.apache.commons.compress.compressors.CompressorInputStream;
import org.apache.commons.compress.utils.ByteUtils;
import org.apache.commons.compress.utils.IOUtils;
import org.apache.commons.compress.utils.InputStreamStatistics;
import org.apache.commons.io.input.CountingInputStream;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractLZ77CompressorInputStream extends CompressorInputStream implements InputStreamStatistics {
    private int backReferenceOffset;
    private final byte[] buf;
    private long bytesRemaining;
    private final CountingInputStream in;
    private int readIndex;
    private int size;
    private final int windowSize;
    private int writeIndex;
    private final byte[] oneByte = new byte[1];
    protected final ByteUtils.ByteSupplier supplier = new a(5, this);

    public AbstractLZ77CompressorInputStream(InputStream inputStream, int i7) {
        this.in = new CountingInputStream(inputStream);
        if (i7 <= 0) {
            throw new IllegalArgumentException("windowSize must be bigger than 0");
        }
        this.windowSize = i7;
        this.buf = new byte[i7 * 3];
        this.readIndex = 0;
        this.writeIndex = 0;
        this.bytesRemaining = 0L;
    }

    private int readFromBuffer(byte[] bArr, int i7, int i10) {
        int iMin = Math.min(i10, available());
        if (iMin > 0) {
            System.arraycopy(this.buf, this.readIndex, bArr, i7, iMin);
            int i11 = this.readIndex + iMin;
            this.readIndex = i11;
            if (i11 > this.windowSize * 2) {
                slideBuffer();
            }
        }
        this.size += iMin;
        return iMin;
    }

    private void slideBuffer() {
        byte[] bArr = this.buf;
        int i7 = this.windowSize;
        System.arraycopy(bArr, i7, bArr, 0, i7 * 2);
        int i10 = this.writeIndex;
        int i11 = this.windowSize;
        this.writeIndex = i10 - i11;
        this.readIndex -= i11;
    }

    private void tryToCopy(int i7) {
        int iMin = Math.min((int) Math.min(i7, this.bytesRemaining), this.buf.length - this.writeIndex);
        if (iMin != 0) {
            int i10 = this.backReferenceOffset;
            if (i10 == 1) {
                byte[] bArr = this.buf;
                int i11 = this.writeIndex;
                Arrays.fill(bArr, i11, i11 + iMin, bArr[i11 - 1]);
                this.writeIndex += iMin;
            } else if (iMin < i10) {
                byte[] bArr2 = this.buf;
                int i12 = this.writeIndex;
                System.arraycopy(bArr2, i12 - i10, bArr2, i12, iMin);
                this.writeIndex += iMin;
            } else {
                int i13 = iMin / i10;
                for (int i14 = 0; i14 < i13; i14++) {
                    byte[] bArr3 = this.buf;
                    int i15 = this.writeIndex;
                    int i16 = this.backReferenceOffset;
                    System.arraycopy(bArr3, i15 - i16, bArr3, i15, i16);
                    this.writeIndex += this.backReferenceOffset;
                }
                int i17 = this.backReferenceOffset;
                int i18 = iMin - (i13 * i17);
                if (i18 > 0) {
                    byte[] bArr4 = this.buf;
                    int i19 = this.writeIndex;
                    System.arraycopy(bArr4, i19 - i17, bArr4, i19, i18);
                    this.writeIndex += i18;
                }
            }
        }
        this.bytesRemaining -= (long) iMin;
    }

    private void tryToReadLiteral(int i7) throws IOException {
        int iMin = Math.min((int) Math.min(i7, this.bytesRemaining), this.buf.length - this.writeIndex);
        int fully = iMin > 0 ? IOUtils.readFully(this.in, this.buf, this.writeIndex, iMin) : 0;
        count(fully);
        if (iMin != fully) {
            throw new IOException("Premature end of stream reading literal");
        }
        this.writeIndex += iMin;
        this.bytesRemaining -= (long) iMin;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.writeIndex - this.readIndex;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.in.close();
    }

    @Override // org.apache.commons.compress.utils.InputStreamStatistics
    public long getCompressedCount() {
        return this.in.getByteCount();
    }

    public int getSize() {
        return this.size;
    }

    public final boolean hasMoreDataInBlock() {
        return this.bytesRemaining > 0;
    }

    public void prefill(byte[] bArr) {
        if (this.writeIndex != 0) {
            throw new IllegalStateException("The stream has already been read from, can't prefill anymore");
        }
        int iMin = Math.min(this.windowSize, bArr.length);
        System.arraycopy(bArr, bArr.length - iMin, this.buf, 0, iMin);
        this.writeIndex += iMin;
        this.readIndex += iMin;
    }

    @Override // java.io.InputStream
    public int read() {
        if (read(this.oneByte, 0, 1) == -1) {
            return -1;
        }
        return this.oneByte[0] & 255;
    }

    public final int readBackReference(byte[] bArr, int i7, int i10) {
        int iAvailable = available();
        if (i10 > iAvailable) {
            tryToCopy(i10 - iAvailable);
        }
        return readFromBuffer(bArr, i7, i10);
    }

    public final int readLiteral(byte[] bArr, int i7, int i10) throws IOException {
        int iAvailable = available();
        if (i10 > iAvailable) {
            tryToReadLiteral(i10 - iAvailable);
        }
        return readFromBuffer(bArr, i7, i10);
    }

    public final int readOneByte() {
        int i7 = this.in.read();
        if (i7 == -1) {
            return -1;
        }
        count(1);
        return i7 & 255;
    }

    public final void startBackReference(int i7, long j) {
        if (i7 <= 0 || i7 > this.writeIndex) {
            throw new IllegalArgumentException("offset must be bigger than 0 but not bigger than the number of bytes available for back-references");
        }
        if (j < 0) {
            throw new IllegalArgumentException("length must not be negative");
        }
        this.backReferenceOffset = i7;
        this.bytesRemaining = j;
    }

    public final void startLiteral(long j) {
        if (j < 0) {
            throw new IllegalArgumentException("length must not be negative");
        }
        this.bytesRemaining = j;
    }
}
