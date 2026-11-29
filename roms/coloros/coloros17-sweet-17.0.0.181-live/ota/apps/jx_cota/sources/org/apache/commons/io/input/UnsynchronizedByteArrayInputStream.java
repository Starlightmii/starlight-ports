package org.apache.commons.io.input;

import java.io.InputStream;
import java.util.Objects;
import org.apache.commons.io.build.AbstractStreamBuilder;

/* JADX INFO: loaded from: classes.dex */
public class UnsynchronizedByteArrayInputStream extends InputStream {
    public static final int END_OF_STREAM = -1;
    private final byte[] data;
    private final int eod;
    private int markedOffset;
    private int offset;

    public static class Builder extends AbstractStreamBuilder<UnsynchronizedByteArrayInputStream, Builder> {
        private int length;
        private int offset;

        public Builder setLength(int i7) {
            if (i7 < 0) {
                throw new IllegalArgumentException("length cannot be negative");
            }
            this.length = i7;
            return this;
        }

        public Builder setOffset(int i7) {
            if (i7 < 0) {
                throw new IllegalArgumentException("offset cannot be negative");
            }
            this.offset = i7;
            return this;
        }

        @Override // org.apache.commons.io.function.IOSupplier, org.apache.commons.lang3.Functions.FailableSupplier
        public UnsynchronizedByteArrayInputStream get() {
            return new UnsynchronizedByteArrayInputStream(checkOrigin().getByteArray(), this.offset, this.length);
        }

        @Override // org.apache.commons.io.build.AbstractOriginSupplier
        public Builder setByteArray(byte[] bArr) {
            Objects.requireNonNull(bArr, "origin");
            this.length = bArr.length;
            return (Builder) super.setByteArray(bArr);
        }
    }

    @Deprecated
    public UnsynchronizedByteArrayInputStream(byte[] bArr) {
        this(bArr, bArr.length, 0, 0);
    }

    public static Builder builder() {
        return new Builder();
    }

    private static int minPosLen(byte[] bArr, int i7) {
        requireNonNegative(i7, "defaultValue");
        return Math.min(i7, bArr.length > 0 ? bArr.length : i7);
    }

    private static int requireNonNegative(int i7, String str) {
        if (i7 >= 0) {
            return i7;
        }
        throw new IllegalArgumentException(a0.c.n(str, " cannot be negative"));
    }

    @Override // java.io.InputStream
    public int available() {
        int i7 = this.offset;
        int i10 = this.eod;
        if (i7 < i10) {
            return i10 - i7;
        }
        return 0;
    }

    @Override // java.io.InputStream
    public void mark(int i7) {
        this.markedOffset = this.offset;
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public int read() {
        int i7 = this.offset;
        if (i7 >= this.eod) {
            return -1;
        }
        byte[] bArr = this.data;
        this.offset = i7 + 1;
        return bArr[i7] & 255;
    }

    @Override // java.io.InputStream
    public void reset() {
        this.offset = this.markedOffset;
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        if (j < 0) {
            throw new IllegalArgumentException("Skipping backward is not supported");
        }
        int i7 = this.eod;
        int i10 = this.offset;
        long j3 = i7 - i10;
        if (j < j3) {
            j3 = j;
        }
        this.offset = Math.addExact(i10, Math.toIntExact(j));
        return j3;
    }

    @Deprecated
    public UnsynchronizedByteArrayInputStream(byte[] bArr, int i7) {
        this(bArr, bArr.length, Math.min(requireNonNegative(i7, "offset"), minPosLen(bArr, i7)), minPosLen(bArr, i7));
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        Objects.requireNonNull(bArr, "dest");
        return read(bArr, 0, bArr.length);
    }

    @Deprecated
    public UnsynchronizedByteArrayInputStream(byte[] bArr, int i7, int i10) {
        requireNonNegative(i7, "offset");
        requireNonNegative(i10, "length");
        Objects.requireNonNull(bArr, "data");
        this.data = bArr;
        this.eod = Math.min(minPosLen(bArr, i7) + i10, bArr.length);
        this.offset = minPosLen(bArr, i7);
        this.markedOffset = minPosLen(bArr, i7);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i7, int i10) {
        Objects.requireNonNull(bArr, "dest");
        if (i7 >= 0 && i10 >= 0 && i7 + i10 <= bArr.length) {
            int i11 = this.offset;
            int i12 = this.eod;
            if (i11 >= i12) {
                return -1;
            }
            int i13 = i12 - i11;
            if (i10 >= i13) {
                i10 = i13;
            }
            if (i10 <= 0) {
                return 0;
            }
            System.arraycopy(this.data, i11, bArr, i7, i10);
            this.offset += i10;
            return i10;
        }
        throw new IndexOutOfBoundsException();
    }

    private UnsynchronizedByteArrayInputStream(byte[] bArr, int i7, int i10, int i11) {
        Objects.requireNonNull(bArr, "data");
        this.data = bArr;
        this.eod = i7;
        this.offset = i10;
        this.markedOffset = i11;
    }
}
