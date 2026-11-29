package org.apache.commons.compress.compressors.lz77support;

import defpackage.k3;
import defpackage.l;
import defpackage.o5;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import org.apache.commons.compress.compressors.CompressorInputStream;
import org.apache.commons.compress.utils.ByteUtils;
import org.apache.commons.compress.utils.IOUtils;
import org.apache.commons.compress.utils.InputStreamStatistics;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractLZ77CompressorInputStream extends CompressorInputStream implements InputStreamStatistics {
    private int backReferenceOffset;
    private final byte[] buf;
    private long bytesRemaining;
    private final o5 in;
    private final byte[] oneByte = new byte[1];
    private int readIndex;
    private int size;
    protected final ByteUtils.ByteSupplier supplier;
    private final int windowSize;
    private int writeIndex;

    public AbstractLZ77CompressorInputStream(InputStream inputStream, int i) {
        l lVar = new l(0);
        lVar.b = this;
        VarHandle.storeStoreFence();
        this.supplier = lVar;
        this.in = new o5(inputStream);
        if (i <= 0) {
            k3.w("windowSize must be bigger than 0");
            throw null;
        }
        this.windowSize = i;
        this.buf = new byte[i * 3];
        this.readIndex = 0;
        this.writeIndex = 0;
        this.bytesRemaining = 0L;
    }

    private int readFromBuffer(byte[] bArr, int i, int i2) {
        int iMin = Math.min(i2, available());
        if (iMin > 0) {
            System.arraycopy(this.buf, this.readIndex, bArr, i, iMin);
            int i3 = this.readIndex + iMin;
            this.readIndex = i3;
            if (i3 > this.windowSize * 2) {
                slideBuffer();
            }
        }
        this.size += iMin;
        return iMin;
    }

    private void slideBuffer() {
        byte[] bArr = this.buf;
        int i = this.windowSize;
        System.arraycopy(bArr, i, bArr, 0, i * 2);
        int i2 = this.writeIndex;
        int i3 = this.windowSize;
        this.writeIndex = i2 - i3;
        this.readIndex -= i3;
    }

    private void tryToCopy(int i) {
        int iMin = Math.min((int) Math.min(i, this.bytesRemaining), this.buf.length - this.writeIndex);
        if (iMin != 0) {
            int i2 = this.backReferenceOffset;
            if (i2 == 1) {
                byte[] bArr = this.buf;
                int i3 = this.writeIndex;
                Arrays.fill(bArr, i3, i3 + iMin, bArr[i3 - 1]);
                this.writeIndex += iMin;
            } else if (iMin < i2) {
                byte[] bArr2 = this.buf;
                int i4 = this.writeIndex;
                System.arraycopy(bArr2, i4 - i2, bArr2, i4, iMin);
                this.writeIndex += iMin;
            } else {
                int i5 = iMin / i2;
                for (int i6 = 0; i6 < i5; i6++) {
                    byte[] bArr3 = this.buf;
                    int i7 = this.writeIndex;
                    int i8 = this.backReferenceOffset;
                    System.arraycopy(bArr3, i7 - i8, bArr3, i7, i8);
                    this.writeIndex += this.backReferenceOffset;
                }
                int i9 = this.backReferenceOffset;
                int i10 = iMin - (i5 * i9);
                if (i10 > 0) {
                    byte[] bArr4 = this.buf;
                    int i11 = this.writeIndex;
                    System.arraycopy(bArr4, i11 - i9, bArr4, i11, i10);
                    this.writeIndex += i10;
                }
            }
        }
        this.bytesRemaining -= (long) iMin;
    }

    private void tryToReadLiteral(int i) throws IOException {
        int iMin = Math.min((int) Math.min(i, this.bytesRemaining), this.buf.length - this.writeIndex);
        int fully = iMin > 0 ? IOUtils.readFully(this.in, this.buf, this.writeIndex, iMin) : 0;
        count(fully);
        if (iMin != fully) {
            k3.y("Premature end of stream reading literal");
        } else {
            this.writeIndex += iMin;
            this.bytesRemaining -= (long) iMin;
        }
    }

    @Override // java.io.InputStream
    public int available() {
        return this.writeIndex - this.readIndex;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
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
            k3.k("The stream has already been read from, can't prefill anymore");
            return;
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

    public final int readBackReference(byte[] bArr, int i, int i2) {
        int iAvailable = available();
        if (i2 > iAvailable) {
            tryToCopy(i2 - iAvailable);
        }
        return readFromBuffer(bArr, i, i2);
    }

    public final int readLiteral(byte[] bArr, int i, int i2) throws IOException {
        int iAvailable = available();
        if (i2 > iAvailable) {
            tryToReadLiteral(i2 - iAvailable);
        }
        return readFromBuffer(bArr, i, i2);
    }

    public final int readOneByte() throws IOException {
        int i = this.in.read();
        if (i == -1) {
            return -1;
        }
        count(1);
        return i & 255;
    }

    public final void startBackReference(int i, long j) {
        if (i <= 0 || i > this.writeIndex) {
            k3.w("offset must be bigger than 0 but not bigger than the number of bytes available for back-references");
        } else if (j < 0) {
            k3.w("length must not be negative");
        } else {
            this.backReferenceOffset = i;
            this.bytesRemaining = j;
        }
    }

    public final void startLiteral(long j) {
        if (j >= 0) {
            this.bytesRemaining = j;
        } else {
            k3.w("length must not be negative");
        }
    }
}
