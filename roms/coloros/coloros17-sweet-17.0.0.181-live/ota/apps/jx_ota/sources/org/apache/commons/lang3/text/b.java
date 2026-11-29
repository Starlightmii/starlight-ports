package org.apache.commons.lang3.text;

import java.io.Reader;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends Reader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12380b;
    public final /* synthetic */ StrBuilder c;

    public b(StrBuilder strBuilder) {
        this.c = strBuilder;
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // java.io.Reader
    public final void mark(int i9) {
        this.f12380b = this.f12379a;
    }

    @Override // java.io.Reader
    public final boolean markSupported() {
        return true;
    }

    @Override // java.io.Reader
    public final int read() {
        if (!ready()) {
            return -1;
        }
        int i9 = this.f12379a;
        this.f12379a = i9 + 1;
        return this.c.charAt(i9);
    }

    @Override // java.io.Reader
    public final boolean ready() {
        return this.f12379a < this.c.size();
    }

    @Override // java.io.Reader
    public final void reset() {
        this.f12379a = this.f12380b;
    }

    @Override // java.io.Reader
    public final long skip(long j2) {
        long j3 = ((long) this.f12379a) + j2;
        StrBuilder strBuilder = this.c;
        if (j3 > strBuilder.size()) {
            j2 = strBuilder.size() - this.f12379a;
        }
        if (j2 < 0) {
            return 0L;
        }
        this.f12379a = Math.addExact(this.f12379a, Math.toIntExact(j2));
        return j2;
    }

    @Override // java.io.Reader
    public final int read(char[] cArr, int i9, int i10) {
        int i11;
        if (i9 < 0 || i10 < 0 || i9 > cArr.length || (i11 = i9 + i10) > cArr.length || i11 < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i10 == 0) {
            return 0;
        }
        int i12 = this.f12379a;
        StrBuilder strBuilder = this.c;
        if (i12 >= strBuilder.size()) {
            return -1;
        }
        if (this.f12379a + i10 > strBuilder.size()) {
            i10 = strBuilder.size() - this.f12379a;
        }
        int i13 = this.f12379a;
        strBuilder.getChars(i13, i13 + i10, cArr, i9);
        this.f12379a += i10;
        return i10;
    }
}
