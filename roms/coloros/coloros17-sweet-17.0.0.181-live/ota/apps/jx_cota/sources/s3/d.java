package s3;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class d extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f8859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8860b;

    public d(InputStream inputStream, long j) {
        super(inputStream);
        this.f8859a = j;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int available() {
        return (int) Math.max(this.f8859a - ((long) this.f8860b), ((FilterInputStream) this).in.available());
    }

    public final void b(int i7) throws IOException {
        if (i7 >= 0) {
            this.f8860b += i7;
            return;
        }
        long j = this.f8860b;
        long j3 = this.f8859a;
        if (j3 - j <= 0) {
            return;
        }
        throw new IOException("Failed to read all expected data, expected: " + j3 + ", but read: " + this.f8860b);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read() {
        int i7;
        i7 = super.read();
        b(i7 >= 0 ? 1 : -1);
        return i7;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read(byte[] bArr, int i7, int i10) {
        int i11;
        i11 = super.read(bArr, i7, i10);
        b(i11);
        return i11;
    }
}
