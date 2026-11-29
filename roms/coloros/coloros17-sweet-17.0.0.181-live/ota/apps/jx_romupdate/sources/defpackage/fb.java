package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class fb extends InputStream {
    public static final fb f;
    public long a;
    public long b;
    public long c;
    public boolean d;
    public boolean e;

    static {
        fb fbVar = new fb();
        fbVar.b = -1L;
        fbVar.e = true;
        VarHandle.storeStoreFence();
        f = fbVar;
    }

    @Override // java.io.InputStream
    public final int available() {
        long j = 0 - this.a;
        if (j <= 0) {
            return 0;
        }
        if (j > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) j;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.d = false;
        this.a = 0L;
        this.b = -1L;
    }

    @Override // java.io.InputStream
    public final synchronized void mark(int i) {
        if (!this.e) {
            throw new UnsupportedOperationException("mark/reset not supported");
        }
        this.b = this.a;
        this.c = i;
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return this.e;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        if (this.d) {
            k3.y("Read after end of file");
            return 0;
        }
        long j = this.a;
        if (j == 0) {
            this.d = true;
            return -1;
        }
        long j2 = j + ((long) i2);
        this.a = j2;
        if (j2 <= 0) {
            return i2;
        }
        int i3 = i2 - ((int) j2);
        this.a = 0L;
        return i3;
    }

    @Override // java.io.InputStream
    public final synchronized void reset() {
        if (!this.e) {
            throw new UnsupportedOperationException("mark/reset not supported");
        }
        long j = this.b;
        if (j < 0) {
            throw new IOException("No position has been marked");
        }
        if (this.a > this.c + j) {
            throw new IOException("Marked position [" + this.b + "] is no longer valid - passed the read limit [" + this.c + "]");
        }
        this.a = j;
        this.d = false;
    }

    @Override // java.io.InputStream
    public final long skip(long j) throws IOException {
        if (this.d) {
            k3.y("Skip after end of file");
            return 0L;
        }
        long j2 = this.a;
        if (j2 == 0) {
            this.d = true;
            return -1L;
        }
        long j3 = j2 + j;
        this.a = j3;
        if (j3 <= 0) {
            return j;
        }
        long j4 = j - j3;
        this.a = 0L;
        return j4;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        if (!this.d) {
            long j = this.a;
            if (j == 0) {
                this.d = true;
                return -1;
            }
            this.a = j + 1;
            return 0;
        }
        k3.y("Read after end of file");
        return 0;
    }
}
