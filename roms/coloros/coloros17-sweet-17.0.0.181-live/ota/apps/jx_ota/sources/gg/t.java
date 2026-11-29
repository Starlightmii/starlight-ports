package gg;

import com.allawn.cryptography.util.cbor.CborTagType;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Source;
import okio.Timeout;

/* JADX INFO: loaded from: classes2.dex */
public final class t implements Source {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BufferedSource f9310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9311b;
    public int c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9312e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9313f;

    public t(BufferedSource source) {
        kotlin.jvm.internal.j.g(source, "source");
        this.f9310a = source;
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // okio.Source
    public final long read(Buffer sink, long j2) throws IOException {
        int i9;
        int i10;
        kotlin.jvm.internal.j.g(sink, "sink");
        do {
            int i11 = this.f9312e;
            BufferedSource bufferedSource = this.f9310a;
            if (i11 != 0) {
                long j3 = bufferedSource.read(sink, Math.min(j2, i11));
                if (j3 == -1) {
                    return -1L;
                }
                this.f9312e -= (int) j3;
                return j3;
            }
            bufferedSource.skip(this.f9313f);
            this.f9313f = 0;
            if ((this.c & 4) != 0) {
                return -1L;
            }
            i9 = this.d;
            int iV = cg.b.v(bufferedSource);
            this.f9312e = iV;
            this.f9311b = iV;
            int i12 = bufferedSource.readByte() & 255;
            this.c = bufferedSource.readByte() & 255;
            Logger logger = u.d;
            if (logger.isLoggable(Level.FINE)) {
                ByteString byteString = f.f9261a;
                logger.fine(f.a(this.d, this.f9311b, i12, this.c, true));
            }
            i10 = bufferedSource.readInt() & CborTagType.MAX_VALUE;
            this.d = i10;
            if (i12 != 9) {
                throw new IOException(i12 + " != TYPE_CONTINUATION");
            }
        } while (i10 == i9);
        throw new IOException("TYPE_CONTINUATION streamId changed");
    }

    @Override // okio.Source
    /* JADX INFO: renamed from: timeout */
    public final Timeout getTimeout() {
        return this.f9310a.getTimeout();
    }
}
