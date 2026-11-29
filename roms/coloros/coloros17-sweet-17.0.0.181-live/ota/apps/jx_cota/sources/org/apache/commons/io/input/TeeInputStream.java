package org.apache.commons.io.input;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public class TeeInputStream extends ProxyInputStream {
    private final OutputStream branch;
    private final boolean closeBranch;

    public TeeInputStream(InputStream inputStream, OutputStream outputStream) {
        this(inputStream, outputStream, false);
    }

    @Override // org.apache.commons.io.input.ProxyInputStream, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            super.close();
        } finally {
            if (this.closeBranch) {
                this.branch.close();
            }
        }
    }

    @Override // org.apache.commons.io.input.ProxyInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int i7 = super.read();
        if (i7 != -1) {
            this.branch.write(i7);
        }
        return i7;
    }

    public TeeInputStream(InputStream inputStream, OutputStream outputStream, boolean z10) {
        super(inputStream);
        this.branch = outputStream;
        this.closeBranch = z10;
    }

    @Override // org.apache.commons.io.input.ProxyInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        int i7 = super.read(bArr);
        if (i7 != -1) {
            this.branch.write(bArr, 0, i7);
        }
        return i7;
    }

    @Override // org.apache.commons.io.input.ProxyInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i7, int i10) throws IOException {
        int i11 = super.read(bArr, i7, i10);
        if (i11 != -1) {
            this.branch.write(bArr, i7, i11);
        }
        return i11;
    }
}
