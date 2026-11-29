package org.apache.commons.io.input;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class WindowsLineEndingInputStream extends InputStream {
    private boolean atEos;
    private boolean atSlashCr;
    private boolean atSlashLf;
    private final InputStream in;
    private boolean injectSlashLf;
    private final boolean lineFeedAtEndOfFile;

    public WindowsLineEndingInputStream(InputStream inputStream, boolean z10) {
        this.in = inputStream;
        this.lineFeedAtEndOfFile = z10;
    }

    private int handleEos() {
        if (!this.lineFeedAtEndOfFile) {
            return -1;
        }
        boolean z10 = this.atSlashLf;
        if (!z10 && !this.atSlashCr) {
            this.atSlashCr = true;
            return 13;
        }
        if (z10) {
            return -1;
        }
        this.atSlashCr = false;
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
        if (this.atEos) {
            return handleEos();
        }
        if (this.injectSlashLf) {
            this.injectSlashLf = false;
            return 10;
        }
        boolean z10 = this.atSlashCr;
        int withUpdate = readWithUpdate();
        if (this.atEos) {
            return handleEos();
        }
        if (withUpdate != 10 || z10) {
            return withUpdate;
        }
        this.injectSlashLf = true;
        return 13;
    }
}
