package org.apache.commons.io.output;

import java.io.IOException;
import java.io.Writer;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.stream.Stream;
import org.apache.commons.io.function.IOConsumer;

/* JADX INFO: loaded from: classes.dex */
public class FilterCollectionWriter extends Writer {
    protected final Collection<Writer> EMPTY_WRITERS;
    protected final Collection<Writer> writers;

    public FilterCollectionWriter(Collection<Writer> collection) {
        List list = Collections.EMPTY_LIST;
        this.EMPTY_WRITERS = list;
        this.writers = collection == null ? list : collection;
    }

    private FilterCollectionWriter forAllWriters(IOConsumer<Writer> iOConsumer) {
        IOConsumer.forAll(iOConsumer, writers());
        return this;
    }

    private Stream<Writer> writers() {
        return this.writers.stream().filter(new org.apache.commons.compress.archivers.sevenz.c(9));
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        forAllWriters(new org.apache.commons.io.g(7));
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        forAllWriters(new org.apache.commons.io.g(8));
    }

    @Override // java.io.Writer
    public void write(char[] cArr) {
        forAllWriters(new org.apache.commons.io.input.f(7, cArr));
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i7, int i10) {
        forAllWriters(new org.apache.commons.io.input.e(cArr, i7, i10, 2));
    }

    @Override // java.io.Writer
    public void write(int i7) {
        forAllWriters(new org.apache.commons.io.input.d(i7, 1));
    }

    public FilterCollectionWriter(Writer... writerArr) {
        List list = Collections.EMPTY_LIST;
        this.EMPTY_WRITERS = list;
        this.writers = writerArr != null ? Arrays.asList(writerArr) : list;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(final char c5) {
        return forAllWriters(new IOConsumer() { // from class: org.apache.commons.io.output.a
            @Override // org.apache.commons.io.function.IOConsumer
            public final void accept(Object obj) throws IOException {
                ((Writer) obj).append(c5);
            }
        });
    }

    @Override // java.io.Writer
    public void write(String str) {
        forAllWriters(new org.apache.commons.io.input.f(5, str));
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence) {
        return forAllWriters(new org.apache.commons.io.input.f(6, charSequence));
    }

    @Override // java.io.Writer
    public void write(String str, int i7, int i10) {
        forAllWriters(new org.apache.commons.io.input.e(str, i7, i10, 3));
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence, int i7, int i10) {
        return forAllWriters(new org.apache.commons.io.input.e(charSequence, i7, i10, 1));
    }
}
