package org.apache.commons.io.output;

import java.io.FilterWriter;
import java.io.IOException;
import java.io.Writer;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes.dex */
public class ProxyWriter extends FilterWriter {
    public ProxyWriter(Writer writer) {
        super(writer);
    }

    public void afterWrite(int i7) {
    }

    public void beforeWrite(int i7) {
    }

    @Override // java.io.FilterWriter, java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        IOUtils.close(((FilterWriter) this).out, new org.apache.commons.io.input.f(9, this));
    }

    @Override // java.io.FilterWriter, java.io.Writer, java.io.Flushable
    public void flush() {
        try {
            ((FilterWriter) this).out.flush();
        } catch (IOException e10) {
            handleIOException(e10);
        }
    }

    public void handleIOException(IOException iOException) {
        throw iOException;
    }

    @Override // java.io.Writer
    public void write(char[] cArr) {
        try {
            int length = IOUtils.length(cArr);
            beforeWrite(length);
            ((FilterWriter) this).out.write(cArr);
            afterWrite(length);
        } catch (IOException e10) {
            handleIOException(e10);
        }
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(char c5) {
        try {
            beforeWrite(1);
            ((FilterWriter) this).out.append(c5);
            afterWrite(1);
            return this;
        } catch (IOException e10) {
            handleIOException(e10);
            return this;
        }
    }

    @Override // java.io.FilterWriter, java.io.Writer
    public void write(char[] cArr, int i7, int i10) {
        try {
            beforeWrite(i10);
            ((FilterWriter) this).out.write(cArr, i7, i10);
            afterWrite(i10);
        } catch (IOException e10) {
            handleIOException(e10);
        }
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence) {
        try {
            int length = IOUtils.length(charSequence);
            beforeWrite(length);
            ((FilterWriter) this).out.append(charSequence);
            afterWrite(length);
            return this;
        } catch (IOException e10) {
            handleIOException(e10);
            return this;
        }
    }

    @Override // java.io.FilterWriter, java.io.Writer
    public void write(int i7) {
        try {
            beforeWrite(1);
            ((FilterWriter) this).out.write(i7);
            afterWrite(1);
        } catch (IOException e10) {
            handleIOException(e10);
        }
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence, int i7, int i10) {
        int i11 = i10 - i7;
        try {
            beforeWrite(i11);
            ((FilterWriter) this).out.append(charSequence, i7, i10);
            afterWrite(i11);
            return this;
        } catch (IOException e10) {
            handleIOException(e10);
            return this;
        }
    }

    @Override // java.io.Writer
    public void write(String str) {
        try {
            int length = IOUtils.length(str);
            beforeWrite(length);
            ((FilterWriter) this).out.write(str);
            afterWrite(length);
        } catch (IOException e10) {
            handleIOException(e10);
        }
    }

    @Override // java.io.FilterWriter, java.io.Writer
    public void write(String str, int i7, int i10) {
        try {
            beforeWrite(i10);
            ((FilterWriter) this).out.write(str, i7, i10);
            afterWrite(i10);
        } catch (IOException e10) {
            handleIOException(e10);
        }
    }
}
