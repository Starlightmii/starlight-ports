package org.apache.commons.io.input;

import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import org.apache.commons.io.function.Uncheck;

/* JADX INFO: loaded from: classes.dex */
public class SequenceReader extends Reader {
    private Reader reader;
    private final Iterator<? extends Reader> readers;

    public SequenceReader(Iterable<? extends Reader> iterable) {
        Objects.requireNonNull(iterable, "readers");
        this.readers = iterable.iterator();
        this.reader = (Reader) Uncheck.get(new a9.a(13, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Reader nextReader() throws IOException {
        Reader reader = this.reader;
        if (reader != null) {
            reader.close();
        }
        if (this.readers.hasNext()) {
            this.reader = this.readers.next();
        } else {
            this.reader = null;
        }
        return this.reader;
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        while (nextReader() != null) {
        }
    }

    @Override // java.io.Reader
    public int read() throws IOException {
        int i7 = -1;
        while (true) {
            Reader reader = this.reader;
            if (reader == null) {
                return i7;
            }
            i7 = reader.read();
            if (i7 != -1) {
                return i7;
            }
            nextReader();
        }
    }

    public SequenceReader(Reader... readerArr) {
        this(Arrays.asList(readerArr));
    }

    @Override // java.io.Reader
    public int read(char[] cArr, int i7, int i10) throws IOException {
        Objects.requireNonNull(cArr, "cbuf");
        if (i10 < 0 || i7 < 0 || i7 + i10 > cArr.length) {
            StringBuilder sb = new StringBuilder("Array Size=");
            okio.a.t(sb, cArr.length, ", offset=", i7, ", length=");
            sb.append(i10);
            throw new IndexOutOfBoundsException(sb.toString());
        }
        int i11 = 0;
        while (true) {
            Reader reader = this.reader;
            if (reader == null) {
                break;
            }
            int i12 = reader.read(cArr, i7, i10);
            if (i12 == -1) {
                nextReader();
            } else {
                i11 += i12;
                i7 += i12;
                i10 -= i12;
                if (i10 <= 0) {
                    break;
                }
            }
        }
        if (i11 > 0) {
            return i11;
        }
        return -1;
    }
}
