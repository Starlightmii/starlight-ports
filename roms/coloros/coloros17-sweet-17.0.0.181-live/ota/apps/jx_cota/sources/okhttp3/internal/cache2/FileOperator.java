package okhttp3.internal.cache2;

import java.io.IOException;
import java.nio.channels.FileChannel;
import ka.i;
import okio.Buffer;

/* JADX INFO: loaded from: classes.dex */
public final class FileOperator {
    private final FileChannel fileChannel;

    public FileOperator(FileChannel fileChannel) {
        i.e(fileChannel, "fileChannel");
        this.fileChannel = fileChannel;
    }

    public final void read(long j, Buffer buffer, long j3) throws IOException {
        i.e(buffer, "sink");
        if (j3 < 0) {
            throw new IndexOutOfBoundsException();
        }
        long j4 = j;
        long j6 = j3;
        while (j6 > 0) {
            long jTransferTo = this.fileChannel.transferTo(j4, j6, buffer);
            j4 += jTransferTo;
            j6 -= jTransferTo;
        }
    }

    public final void write(long j, Buffer buffer, long j3) throws IOException {
        i.e(buffer, "source");
        if (j3 < 0 || j3 > buffer.size()) {
            throw new IndexOutOfBoundsException();
        }
        long j4 = j;
        long j6 = j3;
        while (j6 > 0) {
            long jTransferFrom = this.fileChannel.transferFrom(buffer, j4, j6);
            j4 += jTransferFrom;
            j6 -= jTransferFrom;
        }
    }
}
