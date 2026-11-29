package defpackage;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.SeekableByteChannel;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class ph {
    private ph() {
    }

    public static void writeFully(SeekableByteChannel seekableByteChannel, ByteBuffer byteBuffer) throws IOException {
        while (byteBuffer.hasRemaining()) {
            int iRemaining = byteBuffer.remaining();
            int iWrite = seekableByteChannel.write(byteBuffer);
            if (iWrite <= 0) {
                throw new IOException("Failed to fully write: channel=" + seekableByteChannel + " length=" + iRemaining + " written=" + iWrite);
            }
        }
    }

    public static void writeFullyAt(FileChannel fileChannel, ByteBuffer byteBuffer, long j) throws IOException {
        while (byteBuffer.hasRemaining()) {
            int iRemaining = byteBuffer.remaining();
            int iWrite = fileChannel.write(byteBuffer, j);
            if (iWrite <= 0) {
                throw new IOException("Failed to fully write: channel=" + fileChannel + " length=" + iRemaining + " written=" + iWrite);
            }
            j += (long) iWrite;
        }
    }
}
