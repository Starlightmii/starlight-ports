package defpackage;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class x6 extends fc {
    private final FileChannel channel;
    private long position;

    public x6(Path path) {
        this(path, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING, StandardOpenOption.WRITE);
    }

    public FileChannel channel() {
        return this.channel;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.channel.close();
    }

    @Override // defpackage.fc
    public synchronized long position() {
        return this.position;
    }

    @Override // java.io.OutputStream
    public synchronized void write(byte[] bArr, int i, int i2) {
        ph.writeFully(this.channel, ByteBuffer.wrap(bArr, i, i2));
        this.position += (long) i2;
    }

    @Override // defpackage.fc
    public void writeFully(byte[] bArr, int i, int i2, long j) throws IOException {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i, i2);
        while (byteBufferWrap.hasRemaining()) {
            int iWrite = this.channel.write(byteBufferWrap, j);
            if (iWrite <= 0) {
                k3.y(a9.a(iWrite, "Failed to fully write to file: written="));
                return;
            }
            j += (long) iWrite;
        }
    }

    public x6(FileChannel fileChannel) {
        Objects.requireNonNull(fileChannel, "channel");
        this.channel = fileChannel;
    }

    public x6(Path path, OpenOption... openOptionArr) {
        this(FileChannel.open(path, openOptionArr));
    }
}
