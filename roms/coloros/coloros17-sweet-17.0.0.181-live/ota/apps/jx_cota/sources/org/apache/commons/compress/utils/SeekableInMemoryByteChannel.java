package org.apache.commons.compress.utils;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.SeekableByteChannel;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class SeekableInMemoryByteChannel implements SeekableByteChannel {
    private static final int NAIVE_RESIZE_LIMIT = 1073741823;
    private final AtomicBoolean closed;
    private byte[] data;
    private int position;
    private int size;

    public SeekableInMemoryByteChannel() {
        this(ByteUtils.EMPTY_BYTE_ARRAY);
    }

    private void ensureOpen() throws ClosedChannelException {
        if (!isOpen()) {
            throw new ClosedChannelException();
        }
    }

    private void resize(int i7) {
        int length = this.data.length;
        if (length <= 0) {
            length = 1;
        }
        if (i7 < NAIVE_RESIZE_LIMIT) {
            while (length < i7) {
                length <<= 1;
            }
            i7 = length;
        }
        this.data = Arrays.copyOf(this.data, i7);
    }

    public byte[] array() {
        return this.data;
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.closed.set(true);
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.closed.get();
    }

    @Override // java.nio.channels.SeekableByteChannel
    public long position() {
        return this.position;
    }

    @Override // java.nio.channels.SeekableByteChannel, java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws ClosedChannelException {
        ensureOpen();
        int iRemaining = byteBuffer.remaining();
        int i7 = this.size;
        int i10 = this.position;
        int i11 = i7 - i10;
        if (i11 <= 0) {
            return -1;
        }
        if (iRemaining > i11) {
            iRemaining = i11;
        }
        byteBuffer.put(this.data, i10, iRemaining);
        this.position += iRemaining;
        return iRemaining;
    }

    @Override // java.nio.channels.SeekableByteChannel
    public long size() {
        return this.size;
    }

    @Override // java.nio.channels.SeekableByteChannel
    public SeekableByteChannel truncate(long j) {
        if (j < 0 || j > 2147483647L) {
            throw new IllegalArgumentException("Size has to be in range 0.. 2147483647");
        }
        if (this.size > j) {
            this.size = (int) j;
        }
        if (this.position > j) {
            this.position = (int) j;
        }
        return this;
    }

    @Override // java.nio.channels.SeekableByteChannel, java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws ClosedChannelException {
        ensureOpen();
        int iRemaining = byteBuffer.remaining();
        int i7 = this.size;
        int i10 = this.position;
        if (iRemaining > i7 - i10) {
            int i11 = i10 + iRemaining;
            if (i11 < 0) {
                resize(Integer.MAX_VALUE);
                iRemaining = Integer.MAX_VALUE - this.position;
            } else {
                resize(i11);
            }
        }
        byteBuffer.get(this.data, this.position, iRemaining);
        int i12 = this.position + iRemaining;
        this.position = i12;
        if (this.size < i12) {
            this.size = i12;
        }
        return iRemaining;
    }

    public SeekableInMemoryByteChannel(byte[] bArr) {
        this.closed = new AtomicBoolean();
        this.data = bArr;
        this.size = bArr.length;
    }

    @Override // java.nio.channels.SeekableByteChannel
    public SeekableByteChannel position(long j) throws IOException {
        ensureOpen();
        if (j < 0 || j > 2147483647L) {
            throw new IOException("Position has to be in range 0.. 2147483647");
        }
        this.position = (int) j;
        return this;
    }

    public SeekableInMemoryByteChannel(int i7) {
        this(new byte[i7]);
    }
}
