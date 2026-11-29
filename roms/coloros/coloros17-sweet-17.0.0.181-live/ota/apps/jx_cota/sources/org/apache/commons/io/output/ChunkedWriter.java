package org.apache.commons.io.output;

import java.io.FilterWriter;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes.dex */
public class ChunkedWriter extends FilterWriter {
    private static final int DEFAULT_CHUNK_SIZE = 8192;
    private final int chunkSize;

    public ChunkedWriter(Writer writer) {
        this(writer, 8192);
    }

    @Override // java.io.FilterWriter, java.io.Writer
    public void write(char[] cArr, int i7, int i10) throws IOException {
        while (i10 > 0) {
            int iMin = Math.min(i10, this.chunkSize);
            ((FilterWriter) this).out.write(cArr, i7, iMin);
            i10 -= iMin;
            i7 += iMin;
        }
    }

    public ChunkedWriter(Writer writer, int i7) {
        super(writer);
        if (i7 <= 0) {
            throw new IllegalArgumentException();
        }
        this.chunkSize = i7;
    }
}
