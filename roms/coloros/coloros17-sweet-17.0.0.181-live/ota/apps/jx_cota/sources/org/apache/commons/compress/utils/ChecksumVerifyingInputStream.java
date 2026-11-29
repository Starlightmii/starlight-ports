package org.apache.commons.compress.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.zip.CheckedInputStream;
import java.util.zip.Checksum;

/* JADX INFO: loaded from: classes.dex */
public class ChecksumVerifyingInputStream extends CheckedInputStream {
    private final long expected;
    private long remaining;

    public ChecksumVerifyingInputStream(Checksum checksum, InputStream inputStream, long j, long j3) {
        super(inputStream, checksum);
        this.expected = j3;
        this.remaining = j;
    }

    private void verify() throws IOException {
        if (this.remaining <= 0 && this.expected != getChecksum().getValue()) {
            throw new IOException("Checksum verification failed");
        }
    }

    public long getBytesRemaining() {
        return this.remaining;
    }

    @Override // java.util.zip.CheckedInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        if (this.remaining <= 0) {
            return -1;
        }
        int i7 = super.read();
        if (i7 >= 0) {
            this.remaining--;
        }
        verify();
        return i7;
    }

    @Override // java.util.zip.CheckedInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i7, int i10) throws IOException {
        if (i10 == 0) {
            return 0;
        }
        int i11 = super.read(bArr, i7, i10);
        if (i11 >= 0) {
            this.remaining -= (long) i11;
        }
        verify();
        return i11;
    }
}
