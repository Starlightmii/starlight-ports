package okio;

import java.io.RandomAccessFile;
import ka.i;

/* JADX INFO: loaded from: classes.dex */
public final class JvmFileHandle extends FileHandle {
    private final RandomAccessFile randomAccessFile;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JvmFileHandle(boolean z10, RandomAccessFile randomAccessFile) {
        super(z10);
        i.e(randomAccessFile, "randomAccessFile");
        this.randomAccessFile = randomAccessFile;
    }

    @Override // okio.FileHandle
    public synchronized void protectedClose() {
        this.randomAccessFile.close();
    }

    @Override // okio.FileHandle
    public synchronized void protectedFlush() {
        this.randomAccessFile.getFD().sync();
    }

    @Override // okio.FileHandle
    public synchronized int protectedRead(long j, byte[] bArr, int i7, int i10) {
        i.e(bArr, "array");
        this.randomAccessFile.seek(j);
        int i11 = 0;
        while (i11 < i10) {
            int i12 = this.randomAccessFile.read(bArr, i7, i10 - i11);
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
        JvmFileHandle jvmFileHandle;
        try {
            try {
                long size = size();
                long j3 = j - size;
                if (j3 > 0) {
                    int i7 = (int) j3;
                    jvmFileHandle = this;
                    jvmFileHandle.protectedWrite(size, new byte[i7], 0, i7);
                } else {
                    jvmFileHandle = this;
                    jvmFileHandle.randomAccessFile.setLength(j);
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
        return this.randomAccessFile.length();
    }

    @Override // okio.FileHandle
    public synchronized void protectedWrite(long j, byte[] bArr, int i7, int i10) {
        i.e(bArr, "array");
        this.randomAccessFile.seek(j);
        this.randomAccessFile.write(bArr, i7, i10);
    }
}
