package defpackage;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class ve extends OutputStream {
    public int a;
    public k3 b;
    public a8 c;
    public long d;
    public boolean e;

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            flush();
        } catch (IOException unused) {
        }
        ((OutputStream) this.c.a(this)).close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        ((OutputStream) this.c.a(this)).flush();
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        x(bArr.length);
        ((OutputStream) this.c.a(this)).write(bArr);
        this.d += (long) bArr.length;
    }

    public final void x(int i) {
        if (this.e || this.d + ((long) i) <= this.a) {
            return;
        }
        this.e = true;
        this.b.getClass();
        throw new IllegalArgumentException(String.format("Cannot read more than %,d into a byte array", Integer.MAX_VALUE));
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        x(i2);
        ((OutputStream) this.c.a(this)).write(bArr, i, i2);
        this.d += (long) i2;
    }

    @Override // java.io.OutputStream
    public final void write(int i) throws IOException {
        x(1);
        ((OutputStream) this.c.a(this)).write(i);
        this.d++;
    }
}
