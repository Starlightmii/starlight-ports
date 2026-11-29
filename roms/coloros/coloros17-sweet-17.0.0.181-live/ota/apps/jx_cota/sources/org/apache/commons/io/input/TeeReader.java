package org.apache.commons.io.input;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.CharBuffer;

/* JADX INFO: loaded from: classes.dex */
public class TeeReader extends ProxyReader {
    private final Writer branch;
    private final boolean closeBranch;

    public TeeReader(Reader reader, Writer writer) {
        this(reader, writer, false);
    }

    @Override // org.apache.commons.io.input.ProxyReader, java.io.FilterReader, java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            super.close();
        } finally {
            if (this.closeBranch) {
                this.branch.close();
            }
        }
    }

    @Override // org.apache.commons.io.input.ProxyReader, java.io.FilterReader, java.io.Reader
    public int read() throws IOException {
        int i7 = super.read();
        if (i7 != -1) {
            this.branch.write(i7);
        }
        return i7;
    }

    public TeeReader(Reader reader, Writer writer, boolean z10) {
        super(reader);
        this.branch = writer;
        this.closeBranch = z10;
    }

    @Override // org.apache.commons.io.input.ProxyReader, java.io.Reader
    public int read(char[] cArr) throws IOException {
        int i7 = super.read(cArr);
        if (i7 != -1) {
            this.branch.write(cArr, 0, i7);
        }
        return i7;
    }

    @Override // org.apache.commons.io.input.ProxyReader, java.io.FilterReader, java.io.Reader
    public int read(char[] cArr, int i7, int i10) throws IOException {
        int i11 = super.read(cArr, i7, i10);
        if (i11 != -1) {
            this.branch.write(cArr, i7, i11);
        }
        return i11;
    }

    @Override // org.apache.commons.io.input.ProxyReader, java.io.Reader, java.lang.Readable
    public int read(CharBuffer charBuffer) throws IOException {
        int iPosition = charBuffer.position();
        int i7 = super.read(charBuffer);
        if (i7 == -1) {
            return i7;
        }
        int iPosition2 = charBuffer.position();
        int iLimit = charBuffer.limit();
        try {
            charBuffer.position(iPosition).limit(iPosition2);
            this.branch.append((CharSequence) charBuffer);
            return i7;
        } finally {
            charBuffer.position(iPosition2).limit(iLimit);
        }
    }
}
