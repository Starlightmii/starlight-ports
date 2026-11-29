package org.apache.commons.compress.archivers.zip;

import java.nio.ByteBuffer;
import java.nio.channels.SeekableByteChannel;

/* JADX INFO: loaded from: classes.dex */
class SeekableChannelRandomAccessOutputStream extends RandomAccessOutputStream {
    private final SeekableByteChannel channel;

    public SeekableChannelRandomAccessOutputStream(SeekableByteChannel seekableByteChannel) {
        this.channel = seekableByteChannel;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.channel.close();
    }

    @Override // org.apache.commons.compress.archivers.zip.RandomAccessOutputStream
    public synchronized long position() {
        return this.channel.position();
    }

    @Override // java.io.OutputStream
    public synchronized void write(byte[] bArr, int i7, int i10) {
        ZipIoUtil.writeFully(this.channel, ByteBuffer.wrap(bArr, i7, i10));
    }

    @Override // org.apache.commons.compress.archivers.zip.RandomAccessOutputStream
    public synchronized void writeFully(byte[] bArr, int i7, int i10, long j) {
        long jPosition = this.channel.position();
        try {
            this.channel.position(j);
            ZipIoUtil.writeFully(this.channel, ByteBuffer.wrap(bArr, i7, i10));
            this.channel.position(jPosition);
        } catch (Throwable th) {
            this.channel.position(jPosition);
            throw th;
        }
    }
}
