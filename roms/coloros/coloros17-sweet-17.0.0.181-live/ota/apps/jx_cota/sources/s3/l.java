package s3;

import java.io.FilterInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class l extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8874a;

    public l(e eVar) {
        super(eVar);
        this.f8874a = Integer.MIN_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() {
        int i7 = this.f8874a;
        return i7 == Integer.MIN_VALUE ? super.available() : Math.min(i7, super.available());
    }

    public final long b(long j) {
        int i7 = this.f8874a;
        if (i7 == 0) {
            return -1L;
        }
        return (i7 == Integer.MIN_VALUE || j <= ((long) i7)) ? j : i7;
    }

    public final void j(long j) {
        int i7 = this.f8874a;
        if (i7 == Integer.MIN_VALUE || j == -1) {
            return;
        }
        this.f8874a = (int) (((long) i7) - j);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i7) {
        super.mark(i7);
        this.f8874a = i7;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        if (b(1L) == -1) {
            return -1;
        }
        int i7 = super.read();
        j(1L);
        return i7;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() {
        super.reset();
        this.f8874a = Integer.MIN_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j) throws IOException {
        long jB = b(j);
        if (jB == -1) {
            return 0L;
        }
        long jSkip = super.skip(jB);
        j(jSkip);
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i7, int i10) throws IOException {
        int iB = (int) b(i10);
        if (iB == -1) {
            return -1;
        }
        int i11 = super.read(bArr, i7, iB);
        j(i11);
        return i11;
    }
}
