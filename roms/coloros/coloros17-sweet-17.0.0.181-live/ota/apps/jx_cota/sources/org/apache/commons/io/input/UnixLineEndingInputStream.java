package org.apache.commons.io.input;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class UnixLineEndingInputStream extends InputStream {
    private boolean atEos;
    private boolean atSlashCr;
    private boolean atSlashLf;
    private final InputStream in;
    private final boolean lineFeedAtEndOfFile;

    public UnixLineEndingInputStream(InputStream inputStream, boolean z10) {
        this.in = inputStream;
        this.lineFeedAtEndOfFile = z10;
    }

    private int handleEos(boolean z10) {
        if (z10 || !this.lineFeedAtEndOfFile || this.atSlashLf) {
            return -1;
        }
        this.atSlashLf = true;
        return 10;
    }

    private int readWithUpdate() throws IOException {
        int i7 = this.in.read();
        boolean z10 = i7 == -1;
        this.atEos = z10;
        if (z10) {
            return i7;
        }
        this.atSlashCr = i7 == 13;
        this.atSlashLf = i7 == 10;
        return i7;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        super.close();
        this.in.close();
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i7) {
        throw UnsupportedOperationExceptions.mark();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        boolean z10 = this.atSlashCr;
        if (this.atEos) {
            return handleEos(z10);
        }
        int withUpdate = readWithUpdate();
        if (this.atEos) {
            return handleEos(z10);
        }
        if (this.atSlashCr) {
            return 10;
        }
        return (z10 && this.atSlashLf) ? read() : withUpdate;
    }
}
