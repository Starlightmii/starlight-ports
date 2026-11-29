package org.apache.commons.compress.archivers.sevenz;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.SeekableByteChannel;

/* JADX INFO: loaded from: classes.dex */
final class BoundedSeekableByteChannelInputStream extends InputStream {
    private static final int MAX_BUF_LEN = 8192;
    private final ByteBuffer buffer;
    private long bytesRemaining;
    private final SeekableByteChannel channel;

    public BoundedSeekableByteChannelInputStream(SeekableByteChannel seekableByteChannel, long j) {
        this.channel = seekableByteChannel;
        this.bytesRemaining = j;
        if (j >= 8192 || j <= 0) {
            this.buffer = ByteBuffer.allocate(8192);
        } else {
            this.buffer = ByteBuffer.allocate((int) j);
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        long j = this.bytesRemaining;
        if (j <= 0) {
            return -1;
        }
        this.bytesRemaining = j - 1;
        int i7 = read(1);
        return i7 < 0 ? i7 : this.buffer.get() & 255;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i7, int i10) throws IOException {
        ByteBuffer byteBufferAllocate;
        int i11;
        if (i10 == 0) {
            return 0;
        }
        long j = this.bytesRemaining;
        if (j <= 0) {
            return -1;
        }
        if (i10 > j) {
            i10 = (int) j;
        }
        if (i10 <= this.buffer.capacity()) {
            byteBufferAllocate = this.buffer;
            i11 = read(i10);
        } else {
            byteBufferAllocate = ByteBuffer.allocate(i10);
            i11 = this.channel.read(byteBufferAllocate);
            byteBufferAllocate.flip();
        }
        if (i11 >= 0) {
            byteBufferAllocate.get(bArr, i7, i11);
            this.bytesRemaining -= (long) i11;
        }
        return i11;
    }

    private int read(int i7) throws IOException {
        this.buffer.rewind().limit(i7);
        int i10 = this.channel.read(this.buffer);
        this.buffer.flip();
        return i10;
    }
}
