package okio;

import defpackage.a9;
import defpackage.k3;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
final class RealBufferedSource implements BufferedSource {
    public Buffer a;
    public Source b;
    public boolean c;

    @Override // okio.BufferedSource, okio.BufferedSink
    public final Buffer a() {
        return this.a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() throws IOException {
        if (this.c) {
            return;
        }
        this.c = true;
        this.b.close();
        this.a.x();
    }

    @Override // okio.BufferedSource
    public final ByteString d(long j) throws EOFException {
        q(j);
        return this.a.d(j);
    }

    @Override // okio.BufferedSource
    public final boolean f(long j) {
        Buffer buffer;
        if (j < 0) {
            k3.w(a9.c("byteCount < 0: ", j));
            return false;
        }
        if (this.c) {
            k3.k("closed");
            return false;
        }
        do {
            buffer = this.a;
            if (buffer.b >= j) {
                return true;
            }
        } while (this.b.read(buffer, 8192L) != -1);
        return false;
    }

    @Override // okio.BufferedSource
    public final String g() {
        return p(Long.MAX_VALUE);
    }

    @Override // okio.BufferedSource
    public final byte[] h() {
        Buffer buffer = this.a;
        buffer.b(this.b);
        return buffer.h();
    }

    @Override // okio.BufferedSource
    public final Buffer i() {
        return this.a;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.c;
    }

    @Override // okio.BufferedSource
    public final boolean j() {
        Buffer buffer = this.a;
        if (!this.c) {
            return buffer.j() && this.b.read(buffer, 8192L) == -1;
        }
        k3.k("closed");
        return false;
    }

    @Override // okio.BufferedSource
    public final byte[] k(long j) throws EOFException {
        q(j);
        return this.a.k(j);
    }

    @Override // okio.BufferedSource
    public final void m(Buffer buffer, long j) throws EOFException {
        Buffer buffer2 = this.a;
        try {
            q(j);
            buffer2.m(buffer, j);
        } catch (EOFException e) {
            buffer.b(buffer2);
            throw e;
        }
    }

    @Override // okio.BufferedSource
    public final long o() throws EOFException {
        Buffer buffer = this.a;
        q(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (!f(i2)) {
                break;
            }
            byte B = buffer.B(i);
            if ((B < 48 || B > 57) && !(i == 0 && B == 45)) {
                if (i != 0) {
                    break;
                }
                throw new NumberFormatException(String.format("Expected leading [0-9] or '-' character but was %#x", Byte.valueOf(B)));
            }
            i = i2;
        }
        return buffer.o();
    }

    @Override // okio.BufferedSource
    public final String p(long j) throws EOFException {
        Buffer buffer = this.a;
        if (j < 0) {
            k3.w(a9.c("limit < 0: ", j));
            return null;
        }
        long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        long jX = x((byte) 10, 0L, j2);
        if (jX != -1) {
            return buffer.J(jX);
        }
        if (j2 < Long.MAX_VALUE && f(j2) && buffer.B(j2 - 1) == 13 && f(j2 + 1) && buffer.B(j2) == 10) {
            return buffer.J(j2);
        }
        Buffer buffer2 = new Buffer();
        buffer.A(0L, buffer2, Math.min(32L, buffer.b));
        throw new EOFException("\\n not found: limit=" + Math.min(buffer.b, j) + " content=" + buffer2.F().h() + (char) 8230);
    }

    @Override // okio.BufferedSource
    public final BufferedSource peek() {
        return Okio.c(new PeekSource(this));
    }

    @Override // okio.BufferedSource
    public final void q(long j) throws EOFException {
        if (f(j)) {
            return;
        }
        k3.d();
    }

    @Override // okio.Source
    public final long read(Buffer buffer, long j) {
        Buffer buffer2 = this.a;
        if (buffer == null) {
            k3.w("sink == null");
            return 0L;
        }
        if (j < 0) {
            k3.w(a9.c("byteCount < 0: ", j));
            return 0L;
        }
        if (this.c) {
            k3.k("closed");
            return 0L;
        }
        if (buffer2.b == 0 && this.b.read(buffer2, 8192L) == -1) {
            return -1L;
        }
        return buffer2.read(buffer, Math.min(j, buffer2.b));
    }

    @Override // okio.BufferedSource
    public final byte readByte() throws EOFException {
        q(1L);
        return this.a.readByte();
    }

    @Override // okio.BufferedSource
    public final void readFully(byte[] bArr) throws EOFException {
        Buffer buffer = this.a;
        try {
            q(bArr.length);
            buffer.readFully(bArr);
        } catch (EOFException e) {
            int i = 0;
            while (true) {
                long j = buffer.b;
                if (j <= 0) {
                    throw e;
                }
                int i2 = buffer.read(bArr, i, (int) j);
                if (i2 == -1) {
                    throw new AssertionError();
                }
                i += i2;
            }
        }
    }

    @Override // okio.BufferedSource
    public final int readInt() throws EOFException {
        q(4L);
        return this.a.readInt();
    }

    @Override // okio.BufferedSource
    public final long readLong() throws EOFException {
        q(8L);
        return this.a.readLong();
    }

    @Override // okio.BufferedSource
    public final short readShort() throws EOFException {
        q(2L);
        return this.a.readShort();
    }

    @Override // okio.BufferedSource
    public final void skip(long j) throws EOFException {
        Buffer buffer = this.a;
        if (this.c) {
            k3.k("closed");
            return;
        }
        while (j > 0) {
            if (buffer.b == 0 && this.b.read(buffer, 8192L) == -1) {
                k3.d();
                return;
            } else {
                long jMin = Math.min(j, buffer.b);
                buffer.skip(jMin);
                j -= jMin;
            }
        }
    }

    @Override // okio.BufferedSource
    public final long t() throws EOFException {
        Buffer buffer = this.a;
        q(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (!f(i2)) {
                break;
            }
            byte B = buffer.B(i);
            if ((B < 48 || B > 57) && ((B < 97 || B > 102) && (B < 65 || B > 70))) {
                if (i != 0) {
                    break;
                }
                throw new NumberFormatException(String.format("Expected leading [0-9a-fA-F] character but was %#x", Byte.valueOf(B)));
            }
            i = i2;
        }
        return buffer.t();
    }

    @Override // okio.Source
    public final Timeout timeout() {
        return this.b.timeout();
    }

    public final String toString() {
        return "buffer(" + this.b + ")";
    }

    @Override // okio.BufferedSource
    public final String u(Charset charset) {
        Buffer buffer = this.a;
        if (charset != null) {
            buffer.b(this.b);
            return buffer.u(charset);
        }
        k3.w("charset == null");
        return null;
    }

    @Override // okio.BufferedSource
    public final InputStream v() {
        return new InputStream() { // from class: okio.RealBufferedSource.1
            @Override // java.io.InputStream
            public final int available() throws IOException {
                RealBufferedSource realBufferedSource = RealBufferedSource.this;
                if (!realBufferedSource.c) {
                    return (int) Math.min(realBufferedSource.a.b, 2147483647L);
                }
                k3.y("closed");
                return 0;
            }

            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws IOException {
                RealBufferedSource.this.close();
            }

            @Override // java.io.InputStream
            public final int read(byte[] bArr, int i, int i2) throws IOException {
                RealBufferedSource realBufferedSource = RealBufferedSource.this;
                Buffer buffer = realBufferedSource.a;
                if (realBufferedSource.c) {
                    k3.y("closed");
                    return 0;
                }
                Util.a(bArr.length, i, i2);
                if (buffer.b == 0 && realBufferedSource.b.read(buffer, 8192L) == -1) {
                    return -1;
                }
                return buffer.read(bArr, i, i2);
            }

            public final String toString() {
                return RealBufferedSource.this + ".inputStream()";
            }

            @Override // java.io.InputStream
            public final int read() throws IOException {
                RealBufferedSource realBufferedSource = RealBufferedSource.this;
                Buffer buffer = realBufferedSource.a;
                if (realBufferedSource.c) {
                    k3.y("closed");
                    return 0;
                }
                if (buffer.b == 0 && realBufferedSource.b.read(buffer, 8192L) == -1) {
                    return -1;
                }
                return buffer.readByte() & 255;
            }
        };
    }

    @Override // okio.BufferedSource
    public final int w(Options options) throws EOFException {
        Buffer buffer = this.a;
        if (this.c) {
            k3.k("closed");
            return 0;
        }
        do {
            int iK = buffer.K(options, true);
            if (iK == -1) {
                break;
            }
            if (iK != -2) {
                buffer.skip(options.a[iK].m());
                return iK;
            }
        } while (this.b.read(buffer, 8192L) != -1);
        return -1;
    }

    public final long x(byte b, long j, long j2) {
        if (this.c) {
            k3.k("closed");
            return 0L;
        }
        if (j2 < 0) {
            k3.w(a9.c("fromIndex=0 toIndex=", j2));
            return 0L;
        }
        long jMax = 0;
        while (jMax < j2) {
            byte b2 = b;
            long j3 = j2;
            long jC = this.a.C(b2, jMax, j3);
            if (jC != -1) {
                return jC;
            }
            Buffer buffer = this.a;
            long j4 = buffer.b;
            if (j4 >= j3 || this.b.read(buffer, 8192L) == -1) {
                break;
            }
            jMax = Math.max(jMax, j4);
            b = b2;
            j2 = j3;
        }
        return -1L;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        Buffer buffer = this.a;
        if (buffer.b == 0 && this.b.read(buffer, 8192L) == -1) {
            return -1;
        }
        return buffer.read(byteBuffer);
    }
}
