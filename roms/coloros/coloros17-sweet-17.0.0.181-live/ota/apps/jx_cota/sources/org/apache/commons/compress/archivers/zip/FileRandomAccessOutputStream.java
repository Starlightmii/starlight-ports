package org.apache.commons.compress.archivers.zip;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
class FileRandomAccessOutputStream extends RandomAccessOutputStream {
    private final FileChannel channel;
    private long position;

    public FileRandomAccessOutputStream(FileChannel fileChannel) {
        Objects.requireNonNull(fileChannel, "channel");
        this.channel = fileChannel;
    }

    public FileChannel channel() {
        return this.channel;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.channel.close();
    }

    @Override // org.apache.commons.compress.archivers.zip.RandomAccessOutputStream
    public synchronized long position() {
        return this.position;
    }

    @Override // java.io.OutputStream
    public synchronized void write(byte[] bArr, int i7, int i10) {
        ZipIoUtil.writeFully(this.channel, ByteBuffer.wrap(bArr, i7, i10));
        this.position += (long) i10;
    }

    @Override // org.apache.commons.compress.archivers.zip.RandomAccessOutputStream
    public void writeFully(byte[] bArr, int i7, int i10, long j) throws IOException {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i7, i10);
        while (byteBufferWrap.hasRemaining()) {
            int iWrite = this.channel.write(byteBufferWrap, j);
            if (iWrite <= 0) {
                throw new IOException(okio.a.f(iWrite, "Failed to fully write to file: written="));
            }
            j += (long) iWrite;
        }
    }

    public FileRandomAccessOutputStream(Path path) {
        this(path, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING, StandardOpenOption.WRITE);
    }

    public FileRandomAccessOutputStream(Path path, OpenOption... openOptionArr) {
        this(FileChannel.open(path, openOptionArr));
    }
}
