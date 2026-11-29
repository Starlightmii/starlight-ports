package ug;

import androidx.core.view.z;
import java.io.BufferedInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import og.h;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile boolean f13342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final tg.b f13343b;
    public final tg.d c;

    public e(BufferedInputStream bufferedInputStream) {
        super(bufferedInputStream);
        this.f13343b = new z(13);
        this.c = tg.d.f13205a;
    }

    public void a(int i9) {
        this.c.getClass();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() {
        if (((FilterInputStream) this).in == null || this.f13342a) {
            return 0;
        }
        try {
            return ((FilterInputStream) this).in.available();
        } catch (IOException e3) {
            b(e3);
            return 0;
        }
    }

    public final void b(IOException iOException) {
        this.f13343b.accept(iOException);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        InputStream inputStream = ((FilterInputStream) this).in;
        byte[] bArr = h.f12065a;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e3) {
                b(e3);
            } catch (Exception e10) {
                b(new IOException(e10));
            }
        }
        this.f13342a = true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i9) {
        if (((FilterInputStream) this).in != null) {
            ((FilterInputStream) this).in.mark(i9);
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return ((FilterInputStream) this).in != null && ((FilterInputStream) this).in.markSupported();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() {
        try {
            int i9 = ((FilterInputStream) this).in.read();
            a(i9 != -1 ? 1 : -1);
            return i9;
        } catch (IOException e3) {
            b(e3);
            return -1;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        try {
            ((FilterInputStream) this).in.reset();
        } catch (IOException e3) {
            b(e3);
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j2) {
        try {
            return ((FilterInputStream) this).in.skip(j2);
        } catch (IOException e3) {
            b(e3);
            return 0L;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public e(a aVar) {
        pg.a aVar2 = aVar.f12570i;
        if (aVar2 != null) {
            super(aVar2.f12569i);
            this.f13343b = new z(13);
            this.c = tg.d.f13205a;
            return;
        }
        throw new IllegalStateException("origin == null");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) {
        try {
            byte[] bArr2 = h.f12065a;
            int i9 = ((FilterInputStream) this).in.read(bArr);
            a(i9);
            return i9;
        } catch (IOException e3) {
            b(e3);
            return -1;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i9, int i10) {
        try {
            int i11 = ((FilterInputStream) this).in.read(bArr, i9, i10);
            a(i11);
            return i11;
        } catch (IOException e3) {
            b(e3);
            return -1;
        }
    }
}
