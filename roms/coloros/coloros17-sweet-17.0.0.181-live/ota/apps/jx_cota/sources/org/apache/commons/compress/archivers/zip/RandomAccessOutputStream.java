package org.apache.commons.compress.archivers.zip;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
abstract class RandomAccessOutputStream extends OutputStream {
    public abstract long position();

    @Override // java.io.OutputStream
    public void write(int i7) throws IOException {
        write(new byte[]{(byte) i7});
    }

    public abstract void writeFully(byte[] bArr, int i7, int i10, long j);

    public void writeFully(byte[] bArr, long j) {
        writeFully(bArr, 0, bArr.length, j);
    }
}
