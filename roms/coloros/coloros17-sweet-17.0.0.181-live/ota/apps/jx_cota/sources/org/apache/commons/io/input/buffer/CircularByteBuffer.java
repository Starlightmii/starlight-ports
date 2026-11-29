package org.apache.commons.io.input.buffer;

import java.util.Objects;
import okio.a;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes.dex */
public class CircularByteBuffer {
    private final byte[] buffer;
    private int currentNumberOfBytes;
    private int endOffset;
    private int startOffset;

    public CircularByteBuffer() {
        this(8192);
    }

    public void add(byte b10) {
        int i7 = this.currentNumberOfBytes;
        byte[] bArr = this.buffer;
        if (i7 >= bArr.length) {
            throw new IllegalStateException("No space available");
        }
        int i10 = this.endOffset;
        bArr[i10] = b10;
        this.currentNumberOfBytes = i7 + 1;
        int i11 = i10 + 1;
        this.endOffset = i11;
        if (i11 == bArr.length) {
            this.endOffset = 0;
        }
    }

    public void clear() {
        this.startOffset = 0;
        this.endOffset = 0;
        this.currentNumberOfBytes = 0;
    }

    public int getCurrentNumberOfBytes() {
        return this.currentNumberOfBytes;
    }

    public int getSpace() {
        return this.buffer.length - this.currentNumberOfBytes;
    }

    public boolean hasBytes() {
        return this.currentNumberOfBytes > 0;
    }

    public boolean hasSpace() {
        return this.currentNumberOfBytes < this.buffer.length;
    }

    public boolean peek(byte[] bArr, int i7, int i10) {
        Objects.requireNonNull(bArr, "Buffer");
        if (i7 < 0 || i7 >= bArr.length) {
            throw new IllegalArgumentException(a.f(i7, "Illegal offset: "));
        }
        if (i10 < 0 || i10 > this.buffer.length) {
            throw new IllegalArgumentException(a.f(i10, "Illegal length: "));
        }
        if (i10 < this.currentNumberOfBytes) {
            return false;
        }
        int i11 = this.startOffset;
        for (int i12 = 0; i12 < i10; i12++) {
            byte[] bArr2 = this.buffer;
            if (bArr2[i11] != bArr[i12 + i7]) {
                return false;
            }
            i11++;
            if (i11 == bArr2.length) {
                i11 = 0;
            }
        }
        return true;
    }

    public byte read() {
        int i7 = this.currentNumberOfBytes;
        if (i7 <= 0) {
            throw new IllegalStateException("No bytes available.");
        }
        byte[] bArr = this.buffer;
        int i10 = this.startOffset;
        byte b10 = bArr[i10];
        this.currentNumberOfBytes = i7 - 1;
        int i11 = i10 + 1;
        this.startOffset = i11;
        if (i11 == bArr.length) {
            this.startOffset = 0;
        }
        return b10;
    }

    public CircularByteBuffer(int i7) {
        this.buffer = IOUtils.byteArray(i7);
        this.startOffset = 0;
        this.endOffset = 0;
        this.currentNumberOfBytes = 0;
    }

    public boolean hasSpace(int i7) {
        return this.currentNumberOfBytes + i7 <= this.buffer.length;
    }

    public void add(byte[] bArr, int i7, int i10) {
        Objects.requireNonNull(bArr, "Buffer");
        if (i7 < 0 || i7 >= bArr.length) {
            throw new IllegalArgumentException(a.f(i7, "Illegal offset: "));
        }
        if (i10 >= 0) {
            if (this.currentNumberOfBytes + i10 <= this.buffer.length) {
                for (int i11 = 0; i11 < i10; i11++) {
                    byte[] bArr2 = this.buffer;
                    int i12 = this.endOffset;
                    bArr2[i12] = bArr[i7 + i11];
                    int i13 = i12 + 1;
                    this.endOffset = i13;
                    if (i13 == bArr2.length) {
                        this.endOffset = 0;
                    }
                }
                this.currentNumberOfBytes += i10;
                return;
            }
            throw new IllegalStateException("No space available");
        }
        throw new IllegalArgumentException(a.f(i10, "Illegal length: "));
    }

    public void read(byte[] bArr, int i7, int i10) {
        Objects.requireNonNull(bArr, "targetBuffer");
        if (i7 >= 0 && i7 < bArr.length) {
            if (i10 >= 0 && i10 <= this.buffer.length) {
                int i11 = i7 + i10;
                if (i11 <= bArr.length) {
                    if (this.currentNumberOfBytes < i10) {
                        throw new IllegalStateException("Currently, there are only " + this.currentNumberOfBytes + "in the buffer, not " + i10);
                    }
                    int i12 = 0;
                    while (i12 < i10) {
                        int i13 = i7 + 1;
                        byte[] bArr2 = this.buffer;
                        int i14 = this.startOffset;
                        bArr[i7] = bArr2[i14];
                        this.currentNumberOfBytes--;
                        int i15 = i14 + 1;
                        this.startOffset = i15;
                        if (i15 == bArr2.length) {
                            this.startOffset = 0;
                        }
                        i12++;
                        i7 = i13;
                    }
                    return;
                }
                StringBuilder sb = new StringBuilder("The supplied byte array contains only ");
                sb.append(bArr.length);
                sb.append(" bytes, but offset, and length would require ");
                sb.append(i11 - 1);
                throw new IllegalArgumentException(sb.toString());
            }
            throw new IllegalArgumentException(a.f(i10, "Illegal length: "));
        }
        throw new IllegalArgumentException(a.f(i7, "Illegal offset: "));
    }
}
