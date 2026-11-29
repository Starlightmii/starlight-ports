package org.apache.commons.io.output;

import java.io.IOException;
import java.io.Writer;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes.dex */
public class BrokenWriter extends Writer {
    public static final BrokenWriter INSTANCE = new BrokenWriter();
    private final Supplier<IOException> exceptionSupplier;

    public BrokenWriter() {
        this(new org.apache.commons.compress.archivers.zip.a(23));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IOException lambda$new$0() {
        return new IOException("Broken writer");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IOException lambda$new$1(IOException iOException) {
        return iOException;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        throw this.exceptionSupplier.get();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() throws IOException {
        throw this.exceptionSupplier.get();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i7, int i10) throws IOException {
        throw this.exceptionSupplier.get();
    }

    public BrokenWriter(IOException iOException) {
        this(new org.apache.commons.io.input.b(iOException, 3));
    }

    public BrokenWriter(Supplier<IOException> supplier) {
        this.exceptionSupplier = supplier;
    }
}
