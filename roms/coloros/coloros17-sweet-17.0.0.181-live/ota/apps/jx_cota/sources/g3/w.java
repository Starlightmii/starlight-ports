package g3;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.apache.commons.compress.harmony.unpack200.IcTuple;

/* JADX INFO: loaded from: classes.dex */
public final class w extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile byte[] f6045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6047c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6048e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a3.g f6049f;

    public w(InputStream inputStream, a3.g gVar) {
        super(inputStream);
        this.d = -1;
        this.f6049f = gVar;
        this.f6045a = (byte[]) gVar.c(IcTuple.NESTED_CLASS_FLAG, byte[].class);
    }

    public static void n() throws IOException {
        throw new IOException("BufferedInputStream is closed");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int available() {
        InputStream inputStream;
        inputStream = ((FilterInputStream) this).in;
        if (this.f6045a == null || inputStream == null) {
            n();
            throw null;
        }
        return (this.f6046b - this.f6048e) + inputStream.available();
    }

    public final int b(InputStream inputStream, byte[] bArr) throws IOException {
        int i7 = this.d;
        if (i7 != -1) {
            int i10 = this.f6048e - i7;
            int i11 = this.f6047c;
            if (i10 < i11) {
                if (i7 == 0 && i11 > bArr.length && this.f6046b == bArr.length) {
                    int length = bArr.length * 2;
                    if (length <= i11) {
                        i11 = length;
                    }
                    byte[] bArr2 = (byte[]) this.f6049f.c(i11, byte[].class);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.f6045a = bArr2;
                    this.f6049f.g(bArr);
                    bArr = bArr2;
                } else if (i7 > 0) {
                    System.arraycopy(bArr, i7, bArr, 0, bArr.length - i7);
                }
                int i12 = this.f6048e - this.d;
                this.f6048e = i12;
                this.d = 0;
                this.f6046b = 0;
                int i13 = inputStream.read(bArr, i12, bArr.length - i12);
                int i14 = this.f6048e;
                if (i13 > 0) {
                    i14 += i13;
                }
                this.f6046b = i14;
                return i13;
            }
        }
        int i15 = inputStream.read(bArr);
        if (i15 > 0) {
            this.d = -1;
            this.f6048e = 0;
            this.f6046b = i15;
        }
        return i15;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.f6045a != null) {
            this.f6049f.g(this.f6045a);
            this.f6045a = null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        ((FilterInputStream) this).in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    public final synchronized void j() {
        if (this.f6045a != null) {
            this.f6049f.g(this.f6045a);
            this.f6045a = null;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i7) {
        this.f6047c = Math.max(this.f6047c, i7);
        this.d = this.f6048e;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read() {
        byte[] bArr = this.f6045a;
        InputStream inputStream = ((FilterInputStream) this).in;
        if (bArr == null || inputStream == null) {
            n();
            throw null;
        }
        if (this.f6048e >= this.f6046b && b(inputStream, bArr) == -1) {
            return -1;
        }
        if (bArr != this.f6045a && (bArr = this.f6045a) == null) {
            n();
            throw null;
        }
        int i7 = this.f6046b;
        int i10 = this.f6048e;
        if (i7 - i10 <= 0) {
            return -1;
        }
        this.f6048e = i10 + 1;
        return bArr[i10] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() {
        if (this.f6045a == null) {
            throw new IOException("Stream is closed");
        }
        int i7 = this.d;
        if (-1 == i7) {
            throw new v("Mark has been invalidated, pos: " + this.f6048e + " markLimit: " + this.f6047c);
        }
        this.f6048e = i7;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized long skip(long j) {
        if (j < 1) {
            return 0L;
        }
        byte[] bArr = this.f6045a;
        if (bArr == null) {
            n();
            throw null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream == null) {
            n();
            throw null;
        }
        int i7 = this.f6046b;
        int i10 = this.f6048e;
        if (i7 - i10 >= j) {
            this.f6048e = (int) (((long) i10) + j);
            return j;
        }
        long j3 = ((long) i7) - ((long) i10);
        this.f6048e = i7;
        if (this.d == -1 || j > this.f6047c) {
            long jSkip = inputStream.skip(j - j3);
            if (jSkip > 0) {
                this.d = -1;
            }
            return j3 + jSkip;
        }
        if (b(inputStream, bArr) == -1) {
            return j3;
        }
        int i11 = this.f6046b;
        int i12 = this.f6048e;
        if (i11 - i12 >= j - j3) {
            this.f6048e = (int) ((((long) i12) + j) - j3);
            return j;
        }
        long j4 = (j3 + ((long) i11)) - ((long) i12);
        this.f6048e = i11;
        return j4;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read(byte[] bArr, int i7, int i10) {
        int i11;
        int i12;
        byte[] bArr2 = this.f6045a;
        if (bArr2 == null) {
            n();
            throw null;
        }
        if (i10 == 0) {
            return 0;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream != null) {
            int i13 = this.f6048e;
            int i14 = this.f6046b;
            if (i13 < i14) {
                int i15 = i14 - i13;
                if (i15 >= i10) {
                    i15 = i10;
                }
                System.arraycopy(bArr2, i13, bArr, i7, i15);
                this.f6048e += i15;
                if (i15 == i10 || inputStream.available() == 0) {
                    return i15;
                }
                i7 += i15;
                i11 = i10 - i15;
            } else {
                i11 = i10;
            }
            while (true) {
                if (this.d == -1 && i11 >= bArr2.length) {
                    i12 = inputStream.read(bArr, i7, i11);
                    if (i12 == -1) {
                        return i11 != i10 ? i10 - i11 : -1;
                    }
                } else {
                    if (b(inputStream, bArr2) == -1) {
                        return i11 != i10 ? i10 - i11 : -1;
                    }
                    if (bArr2 != this.f6045a && (bArr2 = this.f6045a) == null) {
                        n();
                        throw null;
                    }
                    int i16 = this.f6046b;
                    int i17 = this.f6048e;
                    i12 = i16 - i17;
                    if (i12 >= i11) {
                        i12 = i11;
                    }
                    System.arraycopy(bArr2, i17, bArr, i7, i12);
                    this.f6048e += i12;
                }
                i11 -= i12;
                if (i11 == 0) {
                    return i10;
                }
                if (inputStream.available() == 0) {
                    return i10 - i11;
                }
                i7 += i12;
            }
        } else {
            n();
            throw null;
        }
    }
}
