package com.bumptech.glide.load.data;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.apache.commons.compress.harmony.unpack200.IcTuple;

/* JADX INFO: loaded from: classes.dex */
public final class c extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FileOutputStream f2954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f2955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a3.g f2956c;
    public int d;

    public c(FileOutputStream fileOutputStream, a3.g gVar) {
        this.f2954a = fileOutputStream;
        this.f2956c = gVar;
        this.f2955b = (byte[]) gVar.c(IcTuple.NESTED_CLASS_FLAG, byte[].class);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        FileOutputStream fileOutputStream = this.f2954a;
        try {
            flush();
            fileOutputStream.close();
            byte[] bArr = this.f2955b;
            if (bArr != null) {
                this.f2956c.g(bArr);
                this.f2955b = null;
            }
        } catch (Throwable th) {
            fileOutputStream.close();
            throw th;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        int i7 = this.d;
        FileOutputStream fileOutputStream = this.f2954a;
        if (i7 > 0) {
            fileOutputStream.write(this.f2955b, 0, i7);
            this.d = 0;
        }
        fileOutputStream.flush();
    }

    @Override // java.io.OutputStream
    public final void write(int i7) throws IOException {
        byte[] bArr = this.f2955b;
        int i10 = this.d;
        int i11 = i10 + 1;
        this.d = i11;
        bArr[i10] = (byte) i7;
        if (i11 != bArr.length || i11 <= 0) {
            return;
        }
        this.f2954a.write(bArr, 0, i11);
        this.d = 0;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i7, int i10) throws IOException {
        int i11 = 0;
        do {
            int i12 = i10 - i11;
            int i13 = i7 + i11;
            int i14 = this.d;
            FileOutputStream fileOutputStream = this.f2954a;
            if (i14 == 0 && i12 >= this.f2955b.length) {
                fileOutputStream.write(bArr, i13, i12);
                return;
            }
            int iMin = Math.min(i12, this.f2955b.length - i14);
            System.arraycopy(bArr, i13, this.f2955b, this.d, iMin);
            int i15 = this.d + iMin;
            this.d = i15;
            i11 += iMin;
            byte[] bArr2 = this.f2955b;
            if (i15 == bArr2.length && i15 > 0) {
                fileOutputStream.write(bArr2, 0, i15);
                this.d = 0;
            }
        } while (i11 < i10);
    }
}
