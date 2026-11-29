package org.apache.commons.io.input;

import java.io.IOException;
import java.io.Reader;

/* JADX INFO: loaded from: classes.dex */
public class BoundedReader extends Reader {
    private static final int INVALID = -1;
    private int charsRead;
    private int markedAt = -1;
    private final int maxCharsFromTargetReader;
    private int readAheadLimit;
    private final Reader target;

    public BoundedReader(Reader reader, int i7) {
        this.target = reader;
        this.maxCharsFromTargetReader = i7;
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.target.close();
    }

    @Override // java.io.Reader
    public void mark(int i7) throws IOException {
        int i10 = this.charsRead;
        this.readAheadLimit = i7 - i10;
        this.markedAt = i10;
        this.target.mark(i7);
    }

    @Override // java.io.Reader
    public int read() {
        int i7 = this.charsRead;
        if (i7 >= this.maxCharsFromTargetReader) {
            return -1;
        }
        int i10 = this.markedAt;
        if (i10 >= 0 && i7 - i10 >= this.readAheadLimit) {
            return -1;
        }
        this.charsRead = i7 + 1;
        return this.target.read();
    }

    @Override // java.io.Reader
    public void reset() throws IOException {
        this.charsRead = this.markedAt;
        this.target.reset();
    }

    @Override // java.io.Reader
    public int read(char[] cArr, int i7, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = read();
            if (i12 == -1) {
                if (i11 == 0) {
                    return -1;
                }
                return i11;
            }
            cArr[i7 + i11] = (char) i12;
        }
        return i10;
    }
}
