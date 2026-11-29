package okio;

import defpackage.k3;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
final class RealBufferedSink implements BufferedSink {
    public Buffer a;
    public Sink b;
    public boolean c;

    /* JADX INFO: renamed from: okio.RealBufferedSink$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    class AnonymousClass1 extends OutputStream {
        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            throw null;
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public final void flush() {
            throw null;
        }

        public final String toString() {
            return "null.outputStream()";
        }

        @Override // java.io.OutputStream
        public final void write(int i) {
            throw null;
        }

        @Override // java.io.OutputStream
        public final void write(byte[] bArr, int i, int i2) {
            throw null;
        }
    }

    @Override // okio.BufferedSink
    public final Buffer a() {
        return this.a;
    }

    @Override // okio.BufferedSink
    public final long b(Source source) throws IOException {
        long j = 0;
        while (true) {
            long j2 = ((Okio.AnonymousClass2) source).read(this.a, 8192L);
            if (j2 == -1) {
                return j;
            }
            j += j2;
            n();
        }
    }

    @Override // okio.BufferedSink
    public final BufferedSink c(long j) {
        if (this.c) {
            k3.k("closed");
            return null;
        }
        this.a.P(j);
        n();
        return this;
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        Sink sink = this.b;
        if (this.c) {
            return;
        }
        Buffer buffer = this.a;
        long j = buffer.b;
        if (j > 0) {
            sink.write(buffer, j);
        }
        th = null;
        try {
            sink.close();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        this.c = true;
        if (th == null) {
            return;
        }
        Charset charset = Util.a;
        throw th;
    }

    @Override // okio.BufferedSink
    public final BufferedSink e() {
        if (this.c) {
            k3.k("closed");
            return null;
        }
        Buffer buffer = this.a;
        long j = buffer.b;
        if (j > 0) {
            this.b.write(buffer, j);
        }
        return this;
    }

    @Override // okio.BufferedSink, okio.Sink, java.io.Flushable
    public final void flush() {
        Sink sink = this.b;
        if (this.c) {
            k3.k("closed");
            return;
        }
        Buffer buffer = this.a;
        long j = buffer.b;
        if (j > 0) {
            sink.write(buffer, j);
        }
        sink.flush();
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.c;
    }

    @Override // okio.BufferedSink
    public final BufferedSink l(ByteString byteString) {
        if (this.c) {
            k3.k("closed");
            return null;
        }
        this.a.M(byteString);
        n();
        return this;
    }

    @Override // okio.BufferedSink
    public final BufferedSink n() {
        Buffer buffer = this.a;
        if (this.c) {
            k3.k("closed");
            return null;
        }
        long jZ = buffer.z();
        if (jZ > 0) {
            this.b.write(buffer, jZ);
        }
        return this;
    }

    @Override // okio.BufferedSink
    public final BufferedSink r(String str) {
        if (this.c) {
            k3.k("closed");
            return null;
        }
        this.a.U(str);
        n();
        return this;
    }

    @Override // okio.BufferedSink
    public final BufferedSink s(long j) {
        if (this.c) {
            k3.k("closed");
            return null;
        }
        this.a.O(j);
        n();
        return this;
    }

    @Override // okio.Sink
    public final Timeout timeout() {
        return this.b.timeout();
    }

    public final String toString() {
        return "buffer(" + this.b + ")";
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        if (this.c) {
            k3.k("closed");
            return 0;
        }
        int iWrite = this.a.write(byteBuffer);
        n();
        return iWrite;
    }

    @Override // okio.BufferedSink
    public final BufferedSink writeByte(int i) {
        if (this.c) {
            k3.k("closed");
            return null;
        }
        this.a.N(i);
        n();
        return this;
    }

    @Override // okio.BufferedSink
    public final BufferedSink writeInt(int i) {
        if (this.c) {
            k3.k("closed");
            return null;
        }
        this.a.Q(i);
        n();
        return this;
    }

    @Override // okio.BufferedSink
    public final BufferedSink writeShort(int i) {
        if (this.c) {
            k3.k("closed");
            return null;
        }
        this.a.S(i);
        n();
        return this;
    }

    @Override // okio.BufferedSink
    public final BufferedSink write(byte[] bArr) {
        if (!this.c) {
            this.a.m0write(bArr);
            n();
            return this;
        }
        k3.k("closed");
        return null;
    }

    @Override // okio.BufferedSink
    public final BufferedSink write(byte[] bArr, int i, int i2) {
        if (!this.c) {
            this.a.m1write(bArr, i, i2);
            n();
            return this;
        }
        k3.k("closed");
        return null;
    }

    @Override // okio.Sink
    public final void write(Buffer buffer, long j) {
        if (!this.c) {
            this.a.write(buffer, j);
            n();
        } else {
            k3.k("closed");
        }
    }
}
