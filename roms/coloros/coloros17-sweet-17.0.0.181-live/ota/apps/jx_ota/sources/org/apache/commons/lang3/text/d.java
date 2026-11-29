package org.apache.commons.lang3.text;

import java.io.Writer;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends Writer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ StrBuilder f12382a;

    public d(StrBuilder strBuilder) {
        this.f12382a = strBuilder;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() {
    }

    @Override // java.io.Writer
    public final void write(char[] cArr) {
        this.f12382a.append(cArr);
    }

    @Override // java.io.Writer
    public final void write(char[] cArr, int i9, int i10) {
        this.f12382a.append(cArr, i9, i10);
    }

    @Override // java.io.Writer
    public final void write(int i9) {
        this.f12382a.append((char) i9);
    }

    @Override // java.io.Writer
    public final void write(String str) {
        this.f12382a.append(str);
    }

    @Override // java.io.Writer
    public final void write(String str, int i9, int i10) {
        this.f12382a.append(str, i9, i10);
    }
}
