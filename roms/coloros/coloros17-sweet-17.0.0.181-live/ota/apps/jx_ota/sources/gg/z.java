package gg;

import com.allawn.cryptography.util.cbor.CborTagType;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import okhttp3.internal.http2.ErrorCode;
import okio.Buffer;
import okio.BufferedSink;

/* JADX INFO: loaded from: classes2.dex */
public final class z implements Closeable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Logger f9335f = Logger.getLogger(f.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BufferedSink f9336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Buffer f9337b;
    public int c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f9338e;

    public z(BufferedSink sink) {
        kotlin.jvm.internal.j.g(sink, "sink");
        this.f9336a = sink;
        Buffer buffer = new Buffer();
        this.f9337b = buffer;
        this.c = 16384;
        this.f9338e = new d(buffer);
    }

    public final synchronized void a(c0 peerSettings) {
        try {
            kotlin.jvm.internal.j.g(peerSettings, "peerSettings");
            if (this.d) {
                throw new IOException("closed");
            }
            int i9 = this.c;
            int i10 = peerSettings.f9250a;
            if ((i10 & 32) != 0) {
                i9 = peerSettings.f9251b[5];
            }
            this.c = i9;
            if (((i10 & 2) != 0 ? peerSettings.f9251b[1] : -1) != -1) {
                d dVar = this.f9338e;
                int i11 = (i10 & 2) != 0 ? peerSettings.f9251b[1] : -1;
                dVar.getClass();
                int iMin = Math.min(i11, 16384);
                int i12 = dVar.f9254e;
                if (i12 != iMin) {
                    if (iMin < i12) {
                        dVar.c = Math.min(dVar.c, iMin);
                    }
                    dVar.d = true;
                    dVar.f9254e = iMin;
                    int i13 = dVar.f9258i;
                    if (iMin < i13) {
                        if (iMin == 0) {
                            b[] bVarArr = dVar.f9255f;
                            kotlin.collections.k.P(bVarArr, null, 0, bVarArr.length);
                            dVar.f9256g = dVar.f9255f.length - 1;
                            dVar.f9257h = 0;
                            dVar.f9258i = 0;
                        } else {
                            dVar.a(i13 - iMin);
                        }
                    }
                }
            }
            c(0, 0, 4, 1);
            this.f9336a.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b(boolean z10, int i9, Buffer buffer, int i10) {
        if (this.d) {
            throw new IOException("closed");
        }
        c(i9, i10, 0, z10 ? 1 : 0);
        if (i10 > 0) {
            kotlin.jvm.internal.j.d(buffer);
            this.f9336a.write(buffer, i10);
        }
    }

    public final void c(int i9, int i10, int i11, int i12) throws IOException {
        Level level = Level.FINE;
        Logger logger = f9335f;
        if (logger.isLoggable(level)) {
            logger.fine(f.a(i9, i10, i11, i12, false));
        }
        if (i10 > this.c) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.c + ": " + i10).toString());
        }
        if ((Integer.MIN_VALUE & i9) != 0) {
            throw new IllegalArgumentException(androidx.view.e.f(i9, "reserved bit set: ").toString());
        }
        byte[] bArr = cg.b.f2947a;
        BufferedSink bufferedSink = this.f9336a;
        kotlin.jvm.internal.j.g(bufferedSink, "<this>");
        bufferedSink.writeByte((i10 >>> 16) & 255);
        bufferedSink.writeByte((i10 >>> 8) & 255);
        bufferedSink.writeByte(i10 & 255);
        bufferedSink.writeByte(i11 & 255);
        bufferedSink.writeByte(i12 & 255);
        bufferedSink.writeInt(i9 & CborTagType.MAX_VALUE);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.d = true;
        this.f9336a.close();
    }

    public final synchronized void d(int i9, ErrorCode errorCode, byte[] bArr) {
        kotlin.jvm.internal.j.g(errorCode, "errorCode");
        if (this.d) {
            throw new IOException("closed");
        }
        if (errorCode.getHttpCode() == -1) {
            throw new IllegalArgumentException("errorCode.httpCode == -1");
        }
        c(0, bArr.length + 8, 7, 0);
        this.f9336a.writeInt(i9);
        this.f9336a.writeInt(errorCode.getHttpCode());
        if (bArr.length != 0) {
            this.f9336a.write(bArr);
        }
        this.f9336a.flush();
    }

    public final synchronized void e(boolean z10, int i9, ArrayList arrayList) {
        if (this.d) {
            throw new IOException("closed");
        }
        this.f9338e.d(arrayList);
        long size = this.f9337b.size();
        long jMin = Math.min(this.c, size);
        int i10 = size == jMin ? 4 : 0;
        if (z10) {
            i10 |= 1;
        }
        c(i9, (int) jMin, 1, i10);
        this.f9336a.write(this.f9337b, jMin);
        if (size > jMin) {
            long j2 = size - jMin;
            while (j2 > 0) {
                long jMin2 = Math.min(this.c, j2);
                j2 -= jMin2;
                c(i9, (int) jMin2, 9, j2 == 0 ? 4 : 0);
                this.f9336a.write(this.f9337b, jMin2);
            }
        }
    }

    public final synchronized void f(int i9, int i10, boolean z10) {
        if (this.d) {
            throw new IOException("closed");
        }
        c(0, 8, 6, z10 ? 1 : 0);
        this.f9336a.writeInt(i9);
        this.f9336a.writeInt(i10);
        this.f9336a.flush();
    }

    public final synchronized void flush() {
        if (this.d) {
            throw new IOException("closed");
        }
        this.f9336a.flush();
    }

    public final synchronized void g(int i9, ErrorCode errorCode) {
        kotlin.jvm.internal.j.g(errorCode, "errorCode");
        if (this.d) {
            throw new IOException("closed");
        }
        if (errorCode.getHttpCode() == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        c(i9, 4, 3, 0);
        this.f9336a.writeInt(errorCode.getHttpCode());
        this.f9336a.flush();
    }

    public final synchronized void h(int i9, long j2) {
        if (this.d) {
            throw new IOException("closed");
        }
        if (j2 == 0 || j2 > 2147483647L) {
            throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j2).toString());
        }
        c(i9, 4, 8, 0);
        this.f9336a.writeInt((int) j2);
        this.f9336a.flush();
    }
}
