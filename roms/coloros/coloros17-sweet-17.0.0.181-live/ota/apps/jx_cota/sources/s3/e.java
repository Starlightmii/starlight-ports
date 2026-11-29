package s3;

import g3.w;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public final class e extends InputStream {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ArrayDeque f8861c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public w f8862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public IOException f8863b;

    static {
        char[] cArr = o.f8879a;
        f8861c = new ArrayDeque(0);
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.f8862a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f8862a.close();
    }

    @Override // java.io.InputStream
    public final void mark(int i7) {
        this.f8862a.mark(i7);
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        this.f8862a.getClass();
        return true;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        try {
            return this.f8862a.read();
        } catch (IOException e10) {
            this.f8863b = e10;
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public final synchronized void reset() {
        this.f8862a.reset();
    }

    @Override // java.io.InputStream
    public final long skip(long j) throws IOException {
        try {
            return this.f8862a.skip(j);
        } catch (IOException e10) {
            this.f8863b = e10;
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        try {
            return this.f8862a.read(bArr);
        } catch (IOException e10) {
            this.f8863b = e10;
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i7, int i10) throws IOException {
        try {
            return this.f8862a.read(bArr, i7, i10);
        } catch (IOException e10) {
            this.f8863b = e10;
            throw e10;
        }
    }
}
