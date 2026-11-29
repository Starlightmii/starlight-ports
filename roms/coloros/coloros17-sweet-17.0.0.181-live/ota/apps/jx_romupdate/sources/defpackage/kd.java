package defpackage;

import java.nio.ByteBuffer;
import java.nio.channels.SeekableByteChannel;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class kd extends fc {
    private final SeekableByteChannel channel;

    public kd(SeekableByteChannel seekableByteChannel) {
        this.channel = seekableByteChannel;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.channel.close();
    }

    @Override // defpackage.fc
    public synchronized long position() {
        return this.channel.position();
    }

    @Override // java.io.OutputStream
    public synchronized void write(byte[] bArr, int i, int i2) {
        ph.writeFully(this.channel, ByteBuffer.wrap(bArr, i, i2));
    }

    @Override // defpackage.fc
    public synchronized void writeFully(byte[] bArr, int i, int i2, long j) {
        long jPosition = this.channel.position();
        try {
            this.channel.position(j);
            ph.writeFully(this.channel, ByteBuffer.wrap(bArr, i, i2));
            this.channel.position(jPosition);
        } catch (Throwable th) {
            this.channel.position(jPosition);
            throw th;
        }
    }
}
