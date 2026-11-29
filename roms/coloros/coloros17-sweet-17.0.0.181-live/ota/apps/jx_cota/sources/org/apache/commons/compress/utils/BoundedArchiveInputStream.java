package org.apache.commons.compress.utils;

import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public abstract class BoundedArchiveInputStream extends InputStream {
    private final long end;
    private long loc;
    private ByteBuffer singleByteBuffer;

    public BoundedArchiveInputStream(long j, long j3) {
        long j4 = j + j3;
        this.end = j4;
        if (j4 >= j) {
            this.loc = j;
            return;
        }
        throw new IllegalArgumentException("Invalid length of stream at offset=" + j + ", length=" + j3);
    }

    @Override // java.io.InputStream
    public synchronized int read() {
        try {
            if (this.loc >= this.end) {
                return -1;
            }
            ByteBuffer byteBuffer = this.singleByteBuffer;
            if (byteBuffer == null) {
                this.singleByteBuffer = ByteBuffer.allocate(1);
            } else {
                byteBuffer.rewind();
            }
            if (read(this.loc, this.singleByteBuffer) < 1) {
                return -1;
            }
            this.loc++;
            return this.singleByteBuffer.get() & 255;
        } catch (Throwable th) {
            throw th;
        }
    }

    public abstract int read(long j, ByteBuffer byteBuffer);

    @Override // java.io.InputStream
    public synchronized int read(byte[] bArr, int i7, int i10) {
        long j = this.loc;
        long j3 = this.end;
        if (j >= j3) {
            return -1;
        }
        long jMin = Math.min(i10, j3 - j);
        if (jMin <= 0) {
            return 0;
        }
        if (i7 >= 0 && i7 <= bArr.length && jMin <= bArr.length - i7) {
            int i11 = read(this.loc, ByteBuffer.wrap(bArr, i7, (int) jMin));
            if (i11 > 0) {
                this.loc += (long) i11;
            }
            return i11;
        }
        throw new IndexOutOfBoundsException("offset or len are out of bounds");
    }
}
