package org.apache.commons.io.output;

import java.io.FilterWriter;
import java.io.IOException;
import java.io.Writer;
import org.apache.commons.io.build.AbstractStreamBuilder;
import org.apache.commons.io.function.Uncheck;

/* JADX INFO: loaded from: classes.dex */
public final class UncheckedFilterWriter extends FilterWriter {

    public static class Builder extends AbstractStreamBuilder<UncheckedFilterWriter, Builder> {
        @Override // org.apache.commons.io.function.IOSupplier, org.apache.commons.lang3.Functions.FailableSupplier
        public UncheckedFilterWriter get() {
            return new UncheckedFilterWriter(getWriter());
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Writer lambda$append$0(char c5) {
        return super.append(c5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Writer lambda$append$1(CharSequence charSequence) {
        return super.append(charSequence);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Writer lambda$append$2(CharSequence charSequence, int i7, int i10) {
        return super.append(charSequence, i7, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$close$3() throws IOException {
        super.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$flush$4() throws IOException {
        super.flush();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$write$5(char[] cArr) throws IOException {
        super.write(cArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$write$6(char[] cArr, int i7, int i10) throws IOException {
        super.write(cArr, i7, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$write$7(int i7) throws IOException {
        super.write(i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$write$8(String str) throws IOException {
        super.write(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$write$9(String str, int i7, int i10) throws IOException {
        super.write(str, i7, i10);
    }

    @Override // java.io.FilterWriter, java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Uncheck.run(new f(this, 1));
    }

    @Override // java.io.FilterWriter, java.io.Writer, java.io.Flushable
    public void flush() {
        Uncheck.run(new f(this, 0));
    }

    @Override // java.io.Writer
    public void write(char[] cArr) {
        Uncheck.accept(new g(this, 0), cArr);
    }

    private UncheckedFilterWriter(Writer writer) {
        super(writer);
    }

    @Override // java.io.FilterWriter, java.io.Writer
    public void write(char[] cArr, int i7, int i10) {
        Uncheck.accept(new e(this, 3), cArr, Integer.valueOf(i7), Integer.valueOf(i10));
    }

    @Override // java.io.FilterWriter, java.io.Writer
    public void write(int i7) {
        Uncheck.accept(new g(this, 2), Integer.valueOf(i7));
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(char c5) {
        return (Writer) Uncheck.apply(new e(this, 1), Character.valueOf(c5));
    }

    @Override // java.io.Writer
    public void write(String str) {
        Uncheck.accept(new g(this, 1), str);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence) {
        return (Writer) Uncheck.apply(new e(this, 0), charSequence);
    }

    @Override // java.io.FilterWriter, java.io.Writer
    public void write(String str, int i7, int i10) {
        Uncheck.accept(new e(this, 2), str, Integer.valueOf(i7), Integer.valueOf(i10));
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence, int i7, int i10) {
        return (Writer) Uncheck.apply(new e(this, 4), charSequence, Integer.valueOf(i7), Integer.valueOf(i10));
    }
}
