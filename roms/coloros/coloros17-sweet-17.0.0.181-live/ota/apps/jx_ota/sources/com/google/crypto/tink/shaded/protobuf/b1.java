package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.InvalidMarkException;

/* JADX INFO: loaded from: classes.dex */
public final class b1 extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ByteBuffer f6809a;

    public b1(NioByteString nioByteString) {
        this.f6809a = nioByteString.buffer.slice();
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.f6809a.remaining();
    }

    @Override // java.io.InputStream
    public final void mark(int i9) {
        this.f6809a.mark();
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public final int read() {
        ByteBuffer byteBuffer = this.f6809a;
        if (byteBuffer.hasRemaining()) {
            return byteBuffer.get() & 255;
        }
        return -1;
    }

    @Override // java.io.InputStream
    public final void reset() throws IOException {
        try {
            this.f6809a.reset();
        } catch (InvalidMarkException e3) {
            throw new IOException(e3);
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i9, int i10) {
        ByteBuffer byteBuffer = this.f6809a;
        if (!byteBuffer.hasRemaining()) {
            return -1;
        }
        int iMin = Math.min(i10, byteBuffer.remaining());
        byteBuffer.get(bArr, i9, iMin);
        return iMin;
    }
}
