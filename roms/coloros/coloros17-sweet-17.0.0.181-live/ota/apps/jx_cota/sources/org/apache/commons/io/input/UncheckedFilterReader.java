package org.apache.commons.io.input;

import java.io.FilterReader;
import java.io.IOException;
import java.io.Reader;
import java.nio.CharBuffer;
import org.apache.commons.io.build.AbstractStreamBuilder;
import org.apache.commons.io.function.Uncheck;

/* JADX INFO: loaded from: classes.dex */
public final class UncheckedFilterReader extends FilterReader {

    public static class Builder extends AbstractStreamBuilder<UncheckedFilterReader, Builder> {
        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ UncheckedFilterReader lambda$get$0() {
            return new UncheckedFilterReader(checkOrigin().getReader(getCharset()));
        }

        @Override // org.apache.commons.io.function.IOSupplier, org.apache.commons.lang3.Functions.FailableSupplier
        public UncheckedFilterReader get() {
            return (UncheckedFilterReader) Uncheck.get(new a9.a(16, this));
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
    public /* synthetic */ Boolean lambda$ready$6() {
        return Boolean.valueOf(super.ready());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$reset$7() throws IOException {
        super.reset();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$skip$8(long j) {
        return Long.valueOf(super.skip(j));
    }

    @Override // java.io.FilterReader, java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Uncheck.run(new l(this, 0));
    }

    @Override // java.io.FilterReader, java.io.Reader
    public void mark(int i7) {
        Uncheck.accept(new f(3, this), Integer.valueOf(i7));
    }

    @Override // java.io.FilterReader, java.io.Reader
    public int read() {
        return ((Integer) Uncheck.get(new k(this, 0))).intValue();
    }

    @Override // java.io.FilterReader, java.io.Reader
    public boolean ready() {
        return ((Boolean) Uncheck.get(new k(this, 4))).booleanValue();
    }

    @Override // java.io.FilterReader, java.io.Reader
    public void reset() {
        Uncheck.run(new l(this, 1));
    }

    @Override // java.io.FilterReader, java.io.Reader
    public long skip(long j) {
        return ((Long) Uncheck.apply(new k(this, 5), Long.valueOf(j))).longValue();
    }

    private UncheckedFilterReader(Reader reader) {
        super(reader);
    }

    @Override // java.io.Reader
    public int read(char[] cArr) {
        return ((Integer) Uncheck.apply(new k(this, 3), cArr)).intValue();
    }

    @Override // java.io.FilterReader, java.io.Reader
    public int read(char[] cArr, int i7, int i10) {
        return ((Integer) Uncheck.apply(new k(this, 1), cArr, Integer.valueOf(i7), Integer.valueOf(i10))).intValue();
    }

    @Override // java.io.Reader, java.lang.Readable
    public int read(CharBuffer charBuffer) {
        return ((Integer) Uncheck.apply(new k(this, 2), charBuffer)).intValue();
    }
}
