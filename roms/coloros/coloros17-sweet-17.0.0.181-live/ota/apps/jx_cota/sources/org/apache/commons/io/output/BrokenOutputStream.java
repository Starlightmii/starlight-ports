package org.apache.commons.io.output;

import java.io.IOException;
import java.io.OutputStream;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes.dex */
public class BrokenOutputStream extends OutputStream {
    public static final BrokenOutputStream INSTANCE = new BrokenOutputStream();
    private final Supplier<IOException> exceptionSupplier;

    public BrokenOutputStream() {
        this(new org.apache.commons.compress.archivers.zip.a(22));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IOException lambda$new$0() {
        return new IOException("Broken output stream");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IOException lambda$new$1(IOException iOException) {
        return iOException;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        throw this.exceptionSupplier.get();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        throw this.exceptionSupplier.get();
    }

    @Override // java.io.OutputStream
    public void write(int i7) throws IOException {
        throw this.exceptionSupplier.get();
    }

    public BrokenOutputStream(IOException iOException) {
        this(new org.apache.commons.io.input.b(iOException, 2));
    }

    public BrokenOutputStream(Supplier<IOException> supplier) {
        this.exceptionSupplier = supplier;
    }
}
