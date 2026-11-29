package org.apache.commons.io.output;

import java.io.Writer;

/* JADX INFO: loaded from: classes.dex */
public class NullWriter extends Writer {
    public static final NullWriter INSTANCE;

    @Deprecated
    public static final NullWriter NULL_WRITER;

    static {
        NullWriter nullWriter = new NullWriter();
        INSTANCE = nullWriter;
        NULL_WRITER = nullWriter;
    }

    @Deprecated
    public NullWriter() {
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(char c5) {
        return this;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
    }

    @Override // java.io.Writer
    public void write(int i7) {
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence) {
        return this;
    }

    @Override // java.io.Writer
    public void write(String str) {
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence, int i7, int i10) {
        return this;
    }

    @Override // java.io.Writer
    public void write(String str, int i7, int i10) {
    }

    @Override // java.io.Writer
    public void write(char[] cArr) {
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i7, int i10) {
    }
}
