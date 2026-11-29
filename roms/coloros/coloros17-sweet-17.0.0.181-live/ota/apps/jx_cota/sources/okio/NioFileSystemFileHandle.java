package okio;

import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import ka.i;

/* JADX INFO: loaded from: classes.dex */
public final class NioFileSystemFileHandle extends FileHandle {
    private final FileChannel fileChannel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NioFileSystemFileHandle(boolean z10, FileChannel fileChannel) {
        super(z10);
        i.e(fileChannel, "fileChannel");
        this.fileChannel = fileChannel;
    }

    @Override // okio.FileHandle
    public synchronized void protectedClose() {
        this.fileChannel.close();
    }

    @Override // okio.FileHandle
    public synchronized void protectedFlush() {
        this.fileChannel.force(true);
    }

    @Override // okio.FileHandle
    public synchronized int protectedRead(long j, byte[] bArr, int i7, int i10) {
        i.e(bArr, "array");
        this.fileChannel.position(j);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i7, i10);
        int i11 = 0;
        while (i11 < i10) {
            int i12 = this.fileChannel.read(byteBufferWrap);
            if (i12 == -1) {
                if (i11 != 0) {
                    break;
                }
                return -1;
            }
            i11 += i12;
        }
        return i11;
    }

    @Override // okio.FileHandle
    public synchronized void protectedResize(long j) throws Throwable {
        NioFileSystemFileHandle nioFileSystemFileHandle;
        try {
            try {
                long size = size();
                long j3 = j - size;
                if (j3 > 0) {
                    int i7 = (int) j3;
                    nioFileSystemFileHandle = this;
                    nioFileSystemFileHandle.protectedWrite(size, new byte[i7], 0, i7);
                } else {
                    nioFileSystemFileHandle = this;
                    nioFileSystemFileHandle.fileChannel.truncate(j);
                }
                return;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
        throw th;
    }

    @Override // okio.FileHandle
    public synchronized long protectedSize() {
        return this.fileChannel.size();
    }

    @Override // okio.FileHandle
    public synchronized void protectedWrite(long j, byte[] bArr, int i7, int i10) {
        i.e(bArr, "array");
        this.fileChannel.position(j);
        this.fileChannel.write(ByteBuffer.wrap(bArr, i7, i10));
    }
}
