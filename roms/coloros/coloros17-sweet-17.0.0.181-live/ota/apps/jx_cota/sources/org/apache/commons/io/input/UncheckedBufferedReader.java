package org.apache.commons.io.input;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.nio.CharBuffer;
import org.apache.commons.io.build.AbstractStreamBuilder;
import org.apache.commons.io.function.Uncheck;

/* JADX INFO: loaded from: classes.dex */
public final class UncheckedBufferedReader extends BufferedReader {

    public static class Builder extends AbstractStreamBuilder<UncheckedBufferedReader, Builder> {
        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ UncheckedBufferedReader lambda$get$0() {
            return new UncheckedBufferedReader(checkOrigin().getReader(getCharset()), getBufferSize());
        }

        @Override // org.apache.commons.io.function.IOSupplier, org.apache.commons.lang3.Functions.FailableSupplier
        public UncheckedBufferedReader get() {
            return (UncheckedBufferedReader) Uncheck.get(new a9.a(14, this));
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$close$0() throws IOException {
        super.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$mark$1(int i7) throws IOException {
        super.mark(i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$read$2() {
        return Integer.valueOf(super.read());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$read$3(char[] cArr) {
        return Integer.valueOf(super.read(cArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$read$4(char[] cArr, int i7, int i10) {
        return Integer.valueOf(super.read(cArr, i7, i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$read$5(CharBuffer charBuffer) {
        return Integer.valueOf(super.read(charBuffer));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$readLine$6() {
        return super.readLine();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$ready$7() {
        return Boolean.valueOf(super.ready());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$reset$8() throws IOException {
        super.reset();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$skip$9(long j) {
        return Long.valueOf(super.skip(j));
    }

    @Override // java.io.BufferedReader, java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Uncheck.run(new h(this, 1));
    }

    @Override // java.io.BufferedReader, java.io.Reader
    public void mark(int i7) {
        Uncheck.accept(new f(2, this), Integer.valueOf(i7));
    }

    @Override // java.io.BufferedReader, java.io.Reader
    public int read() {
        return ((Integer) Uncheck.get(new g(this, 5))).intValue();
    }

    @Override // java.io.BufferedReader
    public String readLine() {
        return (String) Uncheck.get(new g(this, 1));
    }

    @Override // java.io.BufferedReader, java.io.Reader
    public boolean ready() {
        return ((Boolean) Uncheck.get(new g(this, 6))).booleanValue();
    }

    @Override // java.io.BufferedReader, java.io.Reader
    public void reset() {
        Uncheck.run(new h(this, 0));
    }

    @Override // java.io.BufferedReader, java.io.Reader
    public long skip(long j) {
        return ((Long) Uncheck.apply(new g(this, 4), Long.valueOf(j))).longValue();
    }

    private UncheckedBufferedReader(Reader reader, int i7) {
        super(reader, i7);
    }

    @Override // java.io.Reader
    public int read(char[] cArr) {
        return ((Integer) Uncheck.apply(new g(this, 0), cArr)).intValue();
    }

    @Override // java.io.BufferedReader, java.io.Reader
    public int read(char[] cArr, int i7, int i10) {
        return ((Integer) Uncheck.apply(new g(this, 3), cArr, Integer.valueOf(i7), Integer.valueOf(i10))).intValue();
    }

    @Override // java.io.Reader, java.lang.Readable
    public int read(CharBuffer charBuffer) {
        return ((Integer) Uncheck.apply(new g(this, 2), charBuffer)).intValue();
    }
}
