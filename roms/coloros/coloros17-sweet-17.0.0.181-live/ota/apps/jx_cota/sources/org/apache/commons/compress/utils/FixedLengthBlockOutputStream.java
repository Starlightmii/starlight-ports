package org.apache.commons.compress.utils;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.WritableByteChannel;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class FixedLengthBlockOutputStream extends OutputStream implements WritableByteChannel {
    private final int blockSize;
    private final ByteBuffer buffer;
    private final AtomicBoolean closed = new AtomicBoolean();
    private final WritableByteChannel out;

    public static final class BufferAtATimeOutputChannel implements WritableByteChannel {
        private final AtomicBoolean closed;
        private final OutputStream out;

        @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.closed.compareAndSet(false, true)) {
                this.out.close();
            }
        }

        @Override // java.nio.channels.Channel
        public boolean isOpen() {
            return !this.closed.get();
        }

        @Override // java.nio.channels.WritableByteChannel
        public int write(ByteBuffer byteBuffer) throws IOException {
            if (!isOpen()) {
                throw new ClosedChannelException();
            }
            if (!byteBuffer.hasArray()) {
                throw new IOException("Direct buffer somehow written to BufferAtATimeOutputChannel");
            }
            try {
                int iPosition = byteBuffer.position();
                int iLimit = byteBuffer.limit() - iPosition;
                this.out.write(byteBuffer.array(), byteBuffer.arrayOffset() + iPosition, iLimit);
                byteBuffer.position(byteBuffer.limit());
                return iLimit;
            } catch (IOException e10) {
                try {
                    close();
                } catch (IOException unused) {
                }
                throw e10;
            }
        }

        private BufferAtATimeOutputChannel(OutputStream outputStream) {
            this.closed = new AtomicBoolean();
            this.out = outputStream;
        }
    }

    public FixedLengthBlockOutputStream(OutputStream outputStream, int i7) {
        if (outputStream instanceof FileOutputStream) {
            this.out = ((FileOutputStream) outputStream).getChannel();
            this.buffer = ByteBuffer.allocateDirect(i7);
        } else {
            this.out = new BufferAtATimeOutputChannel(outputStream);
            this.buffer = ByteBuffer.allocate(i7);
        }
        this.blockSize = i7;
    }

    private void maybeFlush() throws IOException {
        if (this.buffer.hasRemaining()) {
            return;
        }
        writeBlock();
    }

    private void padBlock() {
        this.buffer.order(ByteOrder.nativeOrder());
        int iRemaining = this.buffer.remaining();
        if (iRemaining > 8) {
            int iPosition = this.buffer.position() & 7;
            if (iPosition != 0) {
                int i7 = 8 - iPosition;
                for (int i10 = 0; i10 < i7; i10++) {
                    this.buffer.put((byte) 0);
                }
                iRemaining -= i7;
            }
            while (iRemaining >= 8) {
                this.buffer.putLong(0L);
                iRemaining -= 8;
            }
        }
        while (this.buffer.hasRemaining()) {
            this.buffer.put((byte) 0);
        }
    }

    private void writeBlock() throws IOException {
        this.buffer.flip();
        int iWrite = this.out.write(this.buffer);
        boolean zHasRemaining = this.buffer.hasRemaining();
        int i7 = this.blockSize;
        if (iWrite != i7 || zHasRemaining) {
            throw new IOException(String.format("Failed to write %,d bytes atomically. Only wrote  %,d", Integer.valueOf(i7), Integer.valueOf(iWrite)));
        }
        this.buffer.clear();
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() throws IOException {
        if (this.closed.compareAndSet(false, true)) {
            try {
                flushBlock();
            } finally {
                this.out.close();
            }
        }
    }

    public void flushBlock() throws IOException {
        if (this.buffer.position() != 0) {
            padBlock();
            writeBlock();
        }
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        if (!this.out.isOpen()) {
            this.closed.set(true);
        }
        return !this.closed.get();
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i7, int i10) throws IOException {
        if (!isOpen()) {
            throw new ClosedChannelException();
        }
        while (i10 > 0) {
            int iMin = Math.min(i10, this.buffer.remaining());
            this.buffer.put(bArr, i7, iMin);
            maybeFlush();
            i10 -= iMin;
            i7 += iMin;
        }
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        int i7;
        if (isOpen()) {
            int iRemaining = byteBuffer.remaining();
            if (iRemaining < this.buffer.remaining()) {
                this.buffer.put(byteBuffer);
                return iRemaining;
            }
            int iLimit = byteBuffer.limit();
            if (this.buffer.position() != 0) {
                int iRemaining2 = this.buffer.remaining();
                byteBuffer.limit(byteBuffer.position() + iRemaining2);
                this.buffer.put(byteBuffer);
                writeBlock();
                i7 = iRemaining - iRemaining2;
            } else {
                i7 = iRemaining;
            }
            while (i7 >= this.blockSize) {
                byteBuffer.limit(byteBuffer.position() + this.blockSize);
                this.out.write(byteBuffer);
                i7 -= this.blockSize;
            }
            byteBuffer.limit(iLimit);
            this.buffer.put(byteBuffer);
            return iRemaining;
        }
        throw new ClosedChannelException();
    }

    public FixedLengthBlockOutputStream(WritableByteChannel writableByteChannel, int i7) {
        this.out = writableByteChannel;
        this.blockSize = i7;
        this.buffer = ByteBuffer.allocateDirect(i7);
    }

    @Override // java.io.OutputStream
    public void write(int i7) throws IOException {
        if (isOpen()) {
            this.buffer.put((byte) i7);
            maybeFlush();
            return;
        }
        throw new ClosedChannelException();
    }
}
