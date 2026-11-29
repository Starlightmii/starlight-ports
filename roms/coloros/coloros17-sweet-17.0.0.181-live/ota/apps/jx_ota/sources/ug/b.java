package ug;

import androidx.core.view.z;
import java.io.FilterInputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f13336i = 0;
    public long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f13337e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f13338f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final z f13339g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f13340h;

    public b(a aVar) {
        super(aVar);
        this.d = 0L;
        this.f13338f = aVar.f13333j;
        this.f13340h = aVar.f13335r;
        this.f13339g = aVar.f13334p;
    }

    @Override // ug.e
    public final synchronized void a(int i9) {
        if (i9 != -1) {
            try {
                this.d += (long) i9;
            } catch (Throwable th) {
                throw th;
            }
        }
        super.a(i9);
    }

    @Override // ug.e, java.io.FilterInputStream, java.io.InputStream
    public final int available() {
        if (!d()) {
            return ((FilterInputStream) this).in.available();
        }
        c();
        this.f13339g.getClass();
        return 0;
    }

    public final synchronized long c() {
        return this.d;
    }

    @Override // ug.e, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f13340h) {
            super.close();
        }
    }

    public final boolean d() {
        long j2 = this.f13338f;
        return j2 >= 0 && c() >= j2;
    }

    @Override // ug.e, java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i9) {
        ((FilterInputStream) this).in.mark(i9);
        this.f13337e = this.d;
    }

    @Override // ug.e, java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return ((FilterInputStream) this).in.markSupported();
    }

    @Override // ug.e, java.io.FilterInputStream, java.io.InputStream
    public final int read() {
        if (!d()) {
            return super.read();
        }
        c();
        this.f13339g.getClass();
        return -1;
    }

    @Override // ug.e, java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() {
        ((FilterInputStream) this).in.reset();
        this.d = this.f13337e;
    }

    @Override // ug.e, java.io.FilterInputStream, java.io.InputStream
    public final synchronized long skip(long j2) {
        long jSkip;
        long j3 = this.f13338f;
        if (j3 >= 0) {
            j2 = Math.min(j2, j3 - c());
        }
        jSkip = super.skip(j2);
        this.d += jSkip;
        return jSkip;
    }

    public final String toString() {
        return ((FilterInputStream) this).in.toString();
    }

    @Override // ug.e, java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // ug.e, java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i9, int i10) {
        if (d()) {
            c();
            this.f13339g.getClass();
            return -1;
        }
        long jMin = i10;
        long j2 = this.f13338f;
        if (j2 >= 0) {
            jMin = Math.min(jMin, j2 - c());
        }
        return super.read(bArr, i9, (int) jMin);
    }
}
