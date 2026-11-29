package v2;

import java.io.Closeable;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FileInputStream f9812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Charset f9813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f9814c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9815e;

    public e(FileInputStream fileInputStream, Charset charset) {
        if (charset == null) {
            throw null;
        }
        if (!charset.equals(f.f9816a)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.f9812a = fileInputStream;
        this.f9813b = charset;
        this.f9814c = new byte[8192];
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0040  */
    public final String b() {
        int i7;
        synchronized (this.f9812a) {
            try {
                byte[] bArr = this.f9814c;
                if (bArr == null) {
                    throw new IOException("LineReader is closed");
                }
                if (this.d >= this.f9815e) {
                    int i10 = this.f9812a.read(bArr, 0, bArr.length);
                    if (i10 == -1) {
                        throw new EOFException();
                    }
                    this.d = 0;
                    this.f9815e = i10;
                }
                for (int i11 = this.d; i11 != this.f9815e; i11++) {
                    byte[] bArr2 = this.f9814c;
                    if (bArr2[i11] == 10) {
                        int i12 = this.d;
                        if (i11 != i12) {
                            i7 = i11 - 1;
                            if (bArr2[i7] != 13) {
                                i7 = i11;
                            }
                        } else {
                            i7 = i11;
                        }
                        String str = new String(bArr2, i12, i7 - i12, this.f9813b.name());
                        this.d = i11 + 1;
                        return str;
                    }
                }
                d dVar = new d(this, (this.f9815e - this.d) + 80);
                while (true) {
                    byte[] bArr3 = this.f9814c;
                    int i13 = this.d;
                    dVar.write(bArr3, i13, this.f9815e - i13);
                    this.f9815e = -1;
                    byte[] bArr4 = this.f9814c;
                    int i14 = this.f9812a.read(bArr4, 0, bArr4.length);
                    if (i14 == -1) {
                        throw new EOFException();
                    }
                    this.d = 0;
                    this.f9815e = i14;
                    for (int i15 = 0; i15 != this.f9815e; i15++) {
                        byte[] bArr5 = this.f9814c;
                        if (bArr5[i15] == 10) {
                            int i16 = this.d;
                            if (i15 != i16) {
                                dVar.write(bArr5, i16, i15 - i16);
                            }
                            this.d = i15 + 1;
                            return dVar.toString();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.f9812a) {
            try {
                if (this.f9814c != null) {
                    this.f9814c = null;
                    this.f9812a.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
