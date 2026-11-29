package gg;

import com.allawn.cryptography.noiseprotocol.entity.HandshakePattern;
import com.allawn.cryptography.util.cbor.CborTagType;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import okhttp3.internal.http2.ErrorCode;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;

/* JADX INFO: loaded from: classes2.dex */
public final class u implements Closeable {
    public static final Logger d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BufferedSource f9314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f9315b;
    public final c c;

    static {
        Logger logger = Logger.getLogger(f.class.getName());
        kotlin.jvm.internal.j.f(logger, "getLogger(Http2::class.java.name)");
        d = logger;
    }

    public u(BufferedSource source) {
        kotlin.jvm.internal.j.g(source, "source");
        this.f9314a = source;
        t tVar = new t(source);
        this.f9315b = tVar;
        this.c = new c(tVar);
    }

    public final boolean a(boolean z10, k handler) throws IOException {
        ErrorCode errorCode;
        int i9;
        ErrorCode errorCode2;
        Object[] array;
        int i10 = 2;
        kotlin.jvm.internal.j.g(handler, "handler");
        int i11 = 0;
        try {
            this.f9314a.require(9L);
            int iV = cg.b.v(this.f9314a);
            if (iV > 16384) {
                throw new IOException(androidx.view.e.f(iV, "FRAME_SIZE_ERROR: "));
            }
            int i12 = this.f9314a.readByte() & 255;
            byte b4 = this.f9314a.readByte();
            int i13 = b4 & 255;
            int i14 = this.f9314a.readInt();
            int i15 = Integer.MAX_VALUE & i14;
            Logger logger = d;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(f.a(i15, iV, i12, i13, true));
            }
            if (z10 && i12 != 4) {
                StringBuilder sb2 = new StringBuilder("Expected a SETTINGS frame but was ");
                String[] strArr = f.f9262b;
                sb2.append(i12 < strArr.length ? strArr[i12] : cg.b.j("0x%02x", Integer.valueOf(i12)));
                throw new IOException(sb2.toString());
            }
            switch (i12) {
                case 0:
                    c(handler, iV, i13, i15);
                    return true;
                case 1:
                    e(handler, iV, i13, i15);
                    return true;
                case 2:
                    if (iV != 5) {
                        throw new IOException(androidx.view.e.h(iV, "TYPE_PRIORITY length: ", " != 5"));
                    }
                    if (i15 == 0) {
                        throw new IOException("TYPE_PRIORITY streamId == 0");
                    }
                    BufferedSource bufferedSource = this.f9314a;
                    bufferedSource.readInt();
                    bufferedSource.readByte();
                    return true;
                case 3:
                    if (iV != 4) {
                        throw new IOException(androidx.view.e.h(iV, "TYPE_RST_STREAM length: ", " != 4"));
                    }
                    if (i15 == 0) {
                        throw new IOException("TYPE_RST_STREAM streamId == 0");
                    }
                    int i16 = this.f9314a.readInt();
                    ErrorCode.Companion.getClass();
                    ErrorCode[] errorCodeArrValues = ErrorCode.values();
                    int length = errorCodeArrValues.length;
                    while (true) {
                        if (i11 < length) {
                            errorCode = errorCodeArrValues[i11];
                            if (errorCode.getHttpCode() != i16) {
                                i11++;
                            }
                        } else {
                            errorCode = null;
                        }
                    }
                    if (errorCode == null) {
                        throw new IOException(androidx.view.e.f(i16, "TYPE_RST_STREAM unexpected error code: "));
                    }
                    q qVar = handler.f9271b;
                    qVar.getClass();
                    if (i15 == 0 || (i14 & 1) != 0) {
                        y yVarD = qVar.d(i15);
                        if (yVarD != null) {
                            yVarD.j(errorCode);
                        }
                    } else {
                        qVar.f9293i.b(new n(qVar.c + '[' + i15 + "] onReset", qVar, i15, errorCode), 0L);
                    }
                    return true;
                case 4:
                    if (i15 != 0) {
                        throw new IOException("TYPE_SETTINGS streamId != 0");
                    }
                    if ((b4 & 1) == 0) {
                        if (iV % 6 != 0) {
                            throw new IOException(androidx.view.e.f(iV, "TYPE_SETTINGS length % 6 != 0: "));
                        }
                        c0 c0Var = new c0();
                        vf.a aVarU = hg.c.U(hg.c.W(0, iV), 6);
                        int i17 = aVarU.f13464a;
                        int i18 = aVarU.f13465b;
                        int i19 = aVarU.c;
                        if ((i19 > 0 && i17 <= i18) || (i19 < 0 && i18 <= i17)) {
                            while (true) {
                                BufferedSource bufferedSource2 = this.f9314a;
                                short s3 = bufferedSource2.readShort();
                                byte[] bArr = cg.b.f2947a;
                                int i20 = s3 & HandshakePattern.NULL;
                                i9 = bufferedSource2.readInt();
                                if (i20 != 2) {
                                    if (i20 == 3) {
                                        i20 = 4;
                                    } else if (i20 == 4) {
                                        if (i9 < 0) {
                                            throw new IOException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                                        }
                                        i20 = 7;
                                    } else if (i20 == 5 && (i9 < 16384 || i9 > 16777215)) {
                                    }
                                } else if (i9 != 0 && i9 != 1) {
                                    throw new IOException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                                }
                                c0Var.c(i20, i9);
                                if (i17 != i18) {
                                    i17 += i19;
                                }
                            }
                            throw new IOException(androidx.view.e.f(i9, "PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: "));
                        }
                        q qVar2 = handler.f9271b;
                        qVar2.f9292h.b(new i(androidx.view.e.p(new StringBuilder(), qVar2.c, " applyAndAckSettings"), handler, c0Var, i10), 0L);
                    } else if (iV != 0) {
                        throw new IOException("FRAME_SIZE_ERROR ack frame should be empty!");
                    }
                    return true;
                case 5:
                    f(handler, iV, i13, i15);
                    return true;
                case 6:
                    if (iV != 8) {
                        throw new IOException(androidx.view.e.f(iV, "TYPE_PING length != 8: "));
                    }
                    if (i15 != 0) {
                        throw new IOException("TYPE_PING streamId != 0");
                    }
                    int i21 = this.f9314a.readInt();
                    int i22 = this.f9314a.readInt();
                    if ((b4 & 1) != 0) {
                        q qVar3 = handler.f9271b;
                        synchronized (qVar3) {
                            try {
                                if (i21 == 1) {
                                    qVar3.f9297s++;
                                } else if (i21 == 2) {
                                    qVar3.f9299u++;
                                } else if (i21 == 3) {
                                    qVar3.notifyAll();
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    } else {
                        handler.f9271b.f9292h.b(new j(androidx.view.e.p(new StringBuilder(), handler.f9271b.c, " ping"), handler.f9271b, i21, i22), 0L);
                    }
                    return true;
                case 7:
                    if (iV < 8) {
                        throw new IOException(androidx.view.e.f(iV, "TYPE_GOAWAY length < 8: "));
                    }
                    if (i15 != 0) {
                        throw new IOException("TYPE_GOAWAY streamId != 0");
                    }
                    int i23 = this.f9314a.readInt();
                    int i24 = this.f9314a.readInt();
                    int i25 = iV - 8;
                    ErrorCode.Companion.getClass();
                    ErrorCode[] errorCodeArrValues2 = ErrorCode.values();
                    int length2 = errorCodeArrValues2.length;
                    int i26 = 0;
                    while (true) {
                        if (i26 < length2) {
                            ErrorCode errorCode3 = errorCodeArrValues2[i26];
                            if (errorCode3.getHttpCode() == i24) {
                                errorCode2 = errorCode3;
                            } else {
                                i26++;
                            }
                        } else {
                            errorCode2 = null;
                        }
                    }
                    if (errorCode2 == null) {
                        throw new IOException(androidx.view.e.f(i24, "TYPE_GOAWAY unexpected error code: "));
                    }
                    ByteString debugData = ByteString.EMPTY;
                    if (i25 > 0) {
                        debugData = this.f9314a.readByteString(i25);
                    }
                    kotlin.jvm.internal.j.g(debugData, "debugData");
                    debugData.size();
                    q qVar4 = handler.f9271b;
                    synchronized (qVar4) {
                        array = qVar4.f9288b.values().toArray(new y[0]);
                        qVar4.f9290f = true;
                    }
                    y[] yVarArr = (y[]) array;
                    int length3 = yVarArr.length;
                    while (i11 < length3) {
                        y yVar = yVarArr[i11];
                        if (yVar.f9323a > i23 && yVar.g()) {
                            yVar.j(ErrorCode.REFUSED_STREAM);
                            handler.f9271b.d(yVar.f9323a);
                        }
                        i11++;
                    }
                    return true;
                case 8:
                    if (iV != 4) {
                        throw new IOException(androidx.view.e.f(iV, "TYPE_WINDOW_UPDATE length !=4: "));
                    }
                    long j2 = ((long) this.f9314a.readInt()) & 2147483647L;
                    if (j2 == 0) {
                        throw new IOException("windowSizeIncrement was 0");
                    }
                    if (i15 != 0) {
                        y yVarC = handler.f9271b.c(i15);
                        if (yVarC != null) {
                            synchronized (yVarC) {
                                yVarC.f9326f += j2;
                                if (j2 > 0) {
                                    yVarC.notifyAll();
                                }
                            }
                        }
                        break;
                    } else {
                        q qVar5 = handler.f9271b;
                        synchronized (qVar5) {
                            qVar5.B += j2;
                            qVar5.notifyAll();
                        }
                    }
                    return true;
                default:
                    this.f9314a.skip(iV);
                    return true;
            }
        } catch (EOFException unused) {
            return false;
        }
    }

    public final void b(k handler) throws IOException {
        kotlin.jvm.internal.j.g(handler, "handler");
        if (!a(true, handler)) {
            throw new IOException("Required SETTINGS preface not received");
        }
    }

    public final void c(k kVar, int i9, int i10, int i11) throws IOException {
        int i12;
        boolean z10;
        boolean z11;
        long j2;
        if (i11 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
        }
        boolean z12 = (i10 & 1) != 0;
        if ((i10 & 32) != 0) {
            throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
        }
        if ((i10 & 8) != 0) {
            byte b4 = this.f9314a.readByte();
            byte[] bArr = cg.b.f2947a;
            i12 = b4 & 255;
        } else {
            i12 = 0;
        }
        int iA = s.a(i9, i10, i12);
        BufferedSource source = this.f9314a;
        kVar.getClass();
        kotlin.jvm.internal.j.g(source, "source");
        kVar.f9271b.getClass();
        long j3 = 0;
        if (i11 != 0 && (i11 & 1) == 0) {
            q qVar = kVar.f9271b;
            qVar.getClass();
            Buffer buffer = new Buffer();
            long j4 = iA;
            source.require(j4);
            source.read(buffer, j4);
            qVar.f9293i.b(new l(qVar.c + '[' + i11 + "] onData", qVar, i11, buffer, iA, z12), 0L);
        } else {
            y yVarC = kVar.f9271b.c(i11);
            if (yVarC == null) {
                kVar.f9271b.h(i11, ErrorCode.PROTOCOL_ERROR);
                long j10 = iA;
                kVar.f9271b.f(j10);
                source.skip(j10);
            } else {
                byte[] bArr2 = cg.b.f2947a;
                w wVar = yVarC.f9329i;
                long j11 = iA;
                wVar.getClass();
                long j12 = j11;
                while (true) {
                    if (j12 <= j3) {
                        byte[] bArr3 = cg.b.f2947a;
                        wVar.f9321f.f9324b.f(j11);
                        break;
                    }
                    synchronized (wVar.f9321f) {
                        z10 = wVar.f9319b;
                        z11 = j12 + wVar.d.size() > wVar.f9318a;
                    }
                    if (z11) {
                        source.skip(j12);
                        wVar.f9321f.e(ErrorCode.FLOW_CONTROL_ERROR);
                        break;
                    }
                    if (z10) {
                        source.skip(j12);
                        break;
                    }
                    long j13 = source.read(wVar.c, j12);
                    if (j13 == -1) {
                        throw new EOFException();
                    }
                    j12 -= j13;
                    y yVar = wVar.f9321f;
                    synchronized (yVar) {
                        try {
                            if (wVar.f9320e) {
                                wVar.c.clear();
                                j2 = 0;
                            } else {
                                j2 = 0;
                                boolean z13 = wVar.d.size() == 0;
                                wVar.d.writeAll(wVar.c);
                                if (z13) {
                                    yVar.notifyAll();
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    j3 = j2;
                }
                if (z12) {
                    yVarC.i(cg.b.f2948b, true);
                }
            }
        }
        this.f9314a.skip(i12);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f9314a.close();
    }

    public final List d(int i9, int i10, int i11, int i12) throws IOException {
        t tVar = this.f9315b;
        tVar.f9312e = i9;
        tVar.f9311b = i9;
        tVar.f9313f = i10;
        tVar.c = i11;
        tVar.d = i12;
        while (true) {
            c cVar = this.c;
            BufferedSource bufferedSource = cVar.c;
            boolean zExhausted = bufferedSource.exhausted();
            ArrayList arrayList = cVar.f9246b;
            if (zExhausted) {
                List listK0 = kotlin.collections.n.K0(arrayList);
                arrayList.clear();
                return listK0;
            }
            byte b4 = bufferedSource.readByte();
            byte[] bArr = cg.b.f2947a;
            int i13 = b4 & 255;
            if (i13 == 128) {
                throw new IOException("index == 0");
            }
            if ((b4 & 128) == 128) {
                int iE = cVar.e(i13, 127);
                int i14 = iE - 1;
                if (i14 >= 0) {
                    b[] bVarArr = e.f9259a;
                    if (i14 <= bVarArr.length - 1) {
                        arrayList.add(bVarArr[i14]);
                    }
                }
                int length = cVar.f9247e + 1 + (i14 - e.f9259a.length);
                if (length >= 0) {
                    b[] bVarArr2 = cVar.d;
                    if (length < bVarArr2.length) {
                        b bVar = bVarArr2[length];
                        kotlin.jvm.internal.j.d(bVar);
                        arrayList.add(bVar);
                    }
                }
                throw new IOException(androidx.view.e.f(iE, "Header index too large "));
            }
            if (i13 == 64) {
                b[] bVarArr3 = e.f9259a;
                ByteString byteStringD = cVar.d();
                e.a(byteStringD);
                cVar.c(new b(byteStringD, cVar.d()));
            } else if ((b4 & 64) == 64) {
                cVar.c(new b(cVar.b(cVar.e(i13, 63) - 1), cVar.d()));
            } else if ((b4 & 32) == 32) {
                int iE2 = cVar.e(i13, 31);
                cVar.f9245a = iE2;
                if (iE2 < 0 || iE2 > 4096) {
                    throw new IOException("Invalid dynamic table size update " + cVar.f9245a);
                }
                int i15 = cVar.f9249g;
                if (iE2 < i15) {
                    if (iE2 == 0) {
                        b[] bVarArr4 = cVar.d;
                        kotlin.collections.k.P(bVarArr4, null, 0, bVarArr4.length);
                        cVar.f9247e = cVar.d.length - 1;
                        cVar.f9248f = 0;
                        cVar.f9249g = 0;
                    } else {
                        cVar.a(i15 - iE2);
                    }
                }
            } else if (i13 == 16 || i13 == 0) {
                b[] bVarArr5 = e.f9259a;
                ByteString byteStringD2 = cVar.d();
                e.a(byteStringD2);
                arrayList.add(new b(byteStringD2, cVar.d()));
            } else {
                arrayList.add(new b(cVar.b(cVar.e(i13, 15) - 1), cVar.d()));
            }
        }
    }

    public final void e(k kVar, int i9, int i10, int i11) throws IOException {
        int i12;
        int i13 = 1;
        if (i11 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
        }
        boolean z10 = false;
        boolean z11 = (i10 & 1) != 0;
        if ((i10 & 8) != 0) {
            byte b4 = this.f9314a.readByte();
            byte[] bArr = cg.b.f2947a;
            i12 = b4 & 255;
        } else {
            i12 = 0;
        }
        if ((i10 & 32) != 0) {
            BufferedSource bufferedSource = this.f9314a;
            bufferedSource.readInt();
            bufferedSource.readByte();
            byte[] bArr2 = cg.b.f2947a;
            kVar.getClass();
            i9 -= 5;
        }
        List headerBlock = d(s.a(i9, i10, i12), i12, i10, i11);
        kVar.getClass();
        kotlin.jvm.internal.j.g(headerBlock, "headerBlock");
        kVar.f9271b.getClass();
        if (i11 != 0 && (i11 & 1) == 0) {
            z10 = true;
        }
        if (z10) {
            q qVar = kVar.f9271b;
            qVar.getClass();
            qVar.f9293i.b(new m(qVar.c + '[' + i11 + "] onHeaders", qVar, i11, headerBlock, z11), 0L);
            return;
        }
        q qVar2 = kVar.f9271b;
        synchronized (qVar2) {
            y yVarC = qVar2.c(i11);
            if (yVarC != null) {
                yVarC.i(cg.b.x(headerBlock), z11);
                return;
            }
            if (qVar2.f9290f) {
                return;
            }
            if (i11 <= qVar2.d) {
                return;
            }
            if (i11 % 2 == qVar2.f9289e % 2) {
                return;
            }
            y yVar = new y(i11, qVar2, false, z11, cg.b.x(headerBlock));
            qVar2.d = i11;
            qVar2.f9288b.put(Integer.valueOf(i11), yVar);
            qVar2.f9291g.e().b(new i(qVar2.c + '[' + i11 + "] onStream", qVar2, yVar, i13), 0L);
        }
    }

    public final void f(k kVar, int i9, int i10, int i11) throws IOException {
        int i12;
        if (i11 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
        }
        if ((i10 & 8) != 0) {
            byte b4 = this.f9314a.readByte();
            byte[] bArr = cg.b.f2947a;
            i12 = b4 & 255;
        } else {
            i12 = 0;
        }
        int i13 = this.f9314a.readInt() & CborTagType.MAX_VALUE;
        List requestHeaders = d(s.a(i9 - 4, i10, i12), i12, i10, i11);
        kVar.getClass();
        kotlin.jvm.internal.j.g(requestHeaders, "requestHeaders");
        q qVar = kVar.f9271b;
        qVar.getClass();
        synchronized (qVar) {
            if (qVar.F.contains(Integer.valueOf(i13))) {
                qVar.h(i13, ErrorCode.PROTOCOL_ERROR);
                return;
            }
            qVar.F.add(Integer.valueOf(i13));
            qVar.f9293i.b(new m(qVar.c + '[' + i13 + "] onRequest", qVar, i13, requestHeaders, 1), 0L);
        }
    }
}
