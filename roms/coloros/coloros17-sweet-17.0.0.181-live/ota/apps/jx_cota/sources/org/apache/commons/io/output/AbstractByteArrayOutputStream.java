package org.apache.commons.io.output;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.SequenceInputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.apache.commons.io.IOUtils;
import org.apache.commons.io.input.ClosedInputStream;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractByteArrayOutputStream extends OutputStream {
    static final int DEFAULT_SIZE = 1024;
    protected int count;
    private byte[] currentBuffer;
    private int currentBufferIndex;
    private int filledBufferSum;
    private final List<byte[]> buffers = new ArrayList();
    private boolean reuseBuffers = true;

    @FunctionalInterface
    public interface InputStreamConstructor<T extends InputStream> {
        T construct(byte[] bArr, int i7, int i10);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    public void needNewBuffer(int i7) {
        if (this.currentBufferIndex < this.buffers.size() - 1) {
            this.filledBufferSum += this.currentBuffer.length;
            int i10 = this.currentBufferIndex + 1;
            this.currentBufferIndex = i10;
            this.currentBuffer = this.buffers.get(i10);
            return;
        }
        byte[] bArr = this.currentBuffer;
        if (bArr == null) {
            this.filledBufferSum = 0;
        } else {
            i7 = Math.max(bArr.length << 1, i7 - this.filledBufferSum);
            this.filledBufferSum += this.currentBuffer.length;
        }
        this.currentBufferIndex++;
        byte[] bArrByteArray = IOUtils.byteArray(i7);
        this.currentBuffer = bArrByteArray;
        this.buffers.add(bArrByteArray);
    }

    public abstract void reset();

    public void resetImpl() {
        this.count = 0;
        this.filledBufferSum = 0;
        this.currentBufferIndex = 0;
        if (this.reuseBuffers) {
            this.currentBuffer = this.buffers.get(0);
            return;
        }
        this.currentBuffer = null;
        int length = this.buffers.get(0).length;
        this.buffers.clear();
        needNewBuffer(length);
        this.reuseBuffers = true;
    }

    public abstract int size();

    public abstract byte[] toByteArray();

    public byte[] toByteArrayImpl() {
        int i7 = this.count;
        if (i7 == 0) {
            return IOUtils.EMPTY_BYTE_ARRAY;
        }
        byte[] bArrByteArray = IOUtils.byteArray(i7);
        int i10 = 0;
        for (byte[] bArr : this.buffers) {
            int iMin = Math.min(bArr.length, i7);
            System.arraycopy(bArr, 0, bArrByteArray, i10, iMin);
            i10 += iMin;
            i7 -= iMin;
            if (i7 == 0) {
                break;
            }
        }
        return bArrByteArray;
    }

    public abstract InputStream toInputStream();

    public <T extends InputStream> InputStream toInputStream(InputStreamConstructor<T> inputStreamConstructor) {
        int i7 = this.count;
        if (i7 == 0) {
            return ClosedInputStream.INSTANCE;
        }
        ArrayList arrayList = new ArrayList(this.buffers.size());
        for (byte[] bArr : this.buffers) {
            int iMin = Math.min(bArr.length, i7);
            arrayList.add(inputStreamConstructor.construct(bArr, 0, iMin));
            i7 -= iMin;
            if (i7 == 0) {
                break;
            }
        }
        this.reuseBuffers = false;
        return new SequenceInputStream(Collections.enumeration(arrayList));
    }

    @Deprecated
    public String toString() {
        return new String(toByteArray(), Charset.defaultCharset());
    }

    public abstract int write(InputStream inputStream);

    @Override // java.io.OutputStream
    public abstract void write(int i7);

    @Override // java.io.OutputStream
    public abstract void write(byte[] bArr, int i7, int i10);

    public void writeImpl(byte[] bArr, int i7, int i10) {
        int i11 = this.count;
        int i12 = i11 + i10;
        int i13 = i11 - this.filledBufferSum;
        int i14 = i10;
        while (i14 > 0) {
            int iMin = Math.min(i14, this.currentBuffer.length - i13);
            System.arraycopy(bArr, (i7 + i10) - i14, this.currentBuffer, i13, iMin);
            i14 -= iMin;
            if (i14 > 0) {
                needNewBuffer(i12);
                i13 = 0;
            }
        }
        this.count = i12;
    }

    public abstract void writeTo(OutputStream outputStream);

    public void writeToImpl(OutputStream outputStream) {
        int i7 = this.count;
        for (byte[] bArr : this.buffers) {
            int iMin = Math.min(bArr.length, i7);
            outputStream.write(bArr, 0, iMin);
            i7 -= iMin;
            if (i7 == 0) {
                return;
            }
        }
    }

    public String toString(Charset charset) {
        return new String(toByteArray(), charset);
    }

    public String toString(String str) {
        return new String(toByteArray(), str);
    }

    public int writeImpl(InputStream inputStream) throws IOException {
        int i7 = this.count - this.filledBufferSum;
        byte[] bArr = this.currentBuffer;
        int i10 = inputStream.read(bArr, i7, bArr.length - i7);
        int i11 = 0;
        while (i10 != -1) {
            i11 += i10;
            i7 += i10;
            this.count += i10;
            byte[] bArr2 = this.currentBuffer;
            if (i7 == bArr2.length) {
                needNewBuffer(bArr2.length);
                i7 = 0;
            }
            byte[] bArr3 = this.currentBuffer;
            i10 = inputStream.read(bArr3, i7, bArr3.length - i7);
        }
        return i11;
    }

    public void writeImpl(int i7) {
        int i10 = this.count;
        int i11 = i10 - this.filledBufferSum;
        if (i11 == this.currentBuffer.length) {
            needNewBuffer(i10 + 1);
            i11 = 0;
        }
        this.currentBuffer[i11] = (byte) i7;
        this.count++;
    }
}
