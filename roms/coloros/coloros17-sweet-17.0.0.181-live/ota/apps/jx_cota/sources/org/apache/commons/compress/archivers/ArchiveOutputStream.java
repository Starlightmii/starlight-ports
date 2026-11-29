package org.apache.commons.compress.archivers;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import org.apache.commons.compress.archivers.ArchiveEntry;

/* JADX INFO: loaded from: classes.dex */
public abstract class ArchiveOutputStream<E extends ArchiveEntry> extends OutputStream {
    static final int BYTE_MASK = 255;
    private long bytesWritten;
    private final byte[] oneByte = new byte[1];

    public boolean canWriteEntryData(ArchiveEntry archiveEntry) {
        return true;
    }

    public abstract void closeArchiveEntry();

    public void count(int i7) {
        count(i7);
    }

    public abstract E createArchiveEntry(File file, String str);

    public E createArchiveEntry(Path path, String str, LinkOption... linkOptionArr) {
        return (E) createArchiveEntry(path.toFile(), str);
    }

    public abstract void finish();

    public long getBytesWritten() {
        return this.bytesWritten;
    }

    @Deprecated
    public int getCount() {
        return (int) this.bytesWritten;
    }

    public abstract void putArchiveEntry(E e10);

    @Override // java.io.OutputStream
    public void write(int i7) throws IOException {
        byte[] bArr = this.oneByte;
        bArr[0] = (byte) (i7 & BYTE_MASK);
        write(bArr, 0, 1);
    }

    public void count(long j) {
        if (j != -1) {
            this.bytesWritten += j;
        }
    }
}
