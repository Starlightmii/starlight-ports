package org.apache.commons.io.output;

import java.io.IOException;
import java.io.Writer;
import java.lang.Appendable;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class AppendableWriter<T extends Appendable> extends Writer {
    private final T appendable;

    public AppendableWriter(T t9) {
        this.appendable = t9;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
    }

    public T getAppendable() {
        return this.appendable;
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i7, int i10) throws IOException {
        Objects.requireNonNull(cArr, "Character array is missing");
        if (i10 < 0 || i7 + i10 > cArr.length) {
            StringBuilder sb = new StringBuilder("Array Size=");
            okio.a.t(sb, cArr.length, ", offset=", i7, ", length=");
            sb.append(i10);
            throw new IndexOutOfBoundsException(sb.toString());
        }
        for (int i11 = 0; i11 < i10; i11++) {
            this.appendable.append(cArr[i7 + i11]);
        }
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(char c5) throws IOException {
        this.appendable.append(c5);
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence) throws IOException {
        this.appendable.append(charSequence);
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence, int i7, int i10) throws IOException {
        this.appendable.append(charSequence, i7, i10);
        return this;
    }

    @Override // java.io.Writer
    public void write(int i7) throws IOException {
        this.appendable.append((char) i7);
    }

    @Override // java.io.Writer
    public void write(String str, int i7, int i10) throws IOException {
        Objects.requireNonNull(str, "String is missing");
        this.appendable.append(str, i7, i10 + i7);
    }
}
