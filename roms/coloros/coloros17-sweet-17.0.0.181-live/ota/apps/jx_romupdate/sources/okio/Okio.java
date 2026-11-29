package okio;

import defpackage.a9;
import defpackage.k3;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.invoke.VarHandle;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class Okio {
    public static final Logger a = Logger.getLogger(Okio.class.getName());

    /* JADX INFO: renamed from: okio.Okio$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    final class AnonymousClass1 implements Sink {
        public /* synthetic */ Timeout a;
        public /* synthetic */ OutputStream b;

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            this.b.close();
        }

        @Override // okio.Sink, java.io.Flushable
        public final void flush() throws IOException {
            this.b.flush();
        }

        @Override // okio.Sink
        public final Timeout timeout() {
            return this.a;
        }

        public final String toString() {
            return "sink(" + this.b + ")";
        }

        @Override // okio.Sink
        public final void write(Buffer buffer, long j) throws IOException {
            Util.a(buffer.b, 0L, j);
            while (j > 0) {
                this.a.throwIfReached();
                Segment segment = buffer.a;
                int iMin = (int) Math.min(j, segment.c - segment.b);
                this.b.write(segment.a, segment.b, iMin);
                int i = segment.b + iMin;
                segment.b = i;
                long j2 = iMin;
                j -= j2;
                buffer.b -= j2;
                if (i == segment.c) {
                    buffer.a = segment.a();
                    SegmentPool.a(segment);
                }
            }
        }
    }

    /* JADX INFO: renamed from: okio.Okio$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    final class AnonymousClass2 implements Source {
        public /* synthetic */ Timeout a;
        public /* synthetic */ InputStream b;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            this.b.close();
        }

        @Override // okio.Source
        public final long read(Buffer buffer, long j) throws IOException {
            if (j < 0) {
                k3.w(a9.c("byteCount < 0: ", j));
                return 0L;
            }
            if (j == 0) {
                return 0L;
            }
            try {
                this.a.throwIfReached();
                Segment segmentL = buffer.L(1);
                int i = this.b.read(segmentL.a, segmentL.c, (int) Math.min(j, 8192 - segmentL.c));
                if (i != -1) {
                    segmentL.c += i;
                    long j2 = i;
                    buffer.b += j2;
                    return j2;
                }
                if (segmentL.b != segmentL.c) {
                    return -1L;
                }
                buffer.a = segmentL.a();
                SegmentPool.a(segmentL);
                return -1L;
            } catch (AssertionError e) {
                Logger logger = Okio.a;
                if (e.getCause() == null || e.getMessage() == null || !e.getMessage().contains("getsockname failed")) {
                    throw e;
                }
                throw new IOException(e);
            }
        }

        @Override // okio.Source
        public final Timeout timeout() {
            return this.a;
        }

        public final String toString() {
            return "source(" + this.b + ")";
        }
    }

    /* JADX INFO: renamed from: okio.Okio$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    final class AnonymousClass3 implements Sink {
        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }

        @Override // okio.Sink, java.io.Flushable
        public final void flush() {
        }

        @Override // okio.Sink
        public final Timeout timeout() {
            return Timeout.NONE;
        }

        @Override // okio.Sink
        public final void write(Buffer buffer, long j) throws EOFException {
            buffer.skip(j);
        }
    }

    /* JADX INFO: renamed from: okio.Okio$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    final class AnonymousClass4 extends AsyncTimeout {
        public /* synthetic */ Socket a;

        @Override // okio.AsyncTimeout
        public final IOException newTimeoutException(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        @Override // okio.AsyncTimeout
        public final void timedOut() {
            Socket socket = this.a;
            try {
                socket.close();
            } catch (AssertionError e) {
                Logger logger = Okio.a;
                if (e.getCause() == null || e.getMessage() == null || !e.getMessage().contains("getsockname failed")) {
                    throw e;
                }
                Okio.a.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e);
            } catch (Exception e2) {
                Okio.a.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e2);
            }
        }
    }

    public static Sink a() {
        return new AnonymousClass3();
    }

    public static BufferedSink b(Sink sink) {
        RealBufferedSink realBufferedSink = new RealBufferedSink();
        realBufferedSink.a = new Buffer();
        if (sink == null) {
            k3.t("sink == null");
            return null;
        }
        realBufferedSink.b = sink;
        VarHandle.storeStoreFence();
        return realBufferedSink;
    }

    public static BufferedSource c(Source source) {
        RealBufferedSource realBufferedSource = new RealBufferedSource();
        realBufferedSource.a = new Buffer();
        if (source == null) {
            k3.t("source == null");
            return null;
        }
        realBufferedSource.b = source;
        VarHandle.storeStoreFence();
        return realBufferedSource;
    }

    public static Sink d(OutputStream outputStream, Timeout timeout) {
        if (outputStream == null) {
            k3.w("out == null");
            return null;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.a = timeout;
        anonymousClass1.b = outputStream;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    public static Sink e(Socket socket) throws IOException {
        if (socket == null) {
            k3.w("socket == null");
            return null;
        }
        if (socket.getOutputStream() == null) {
            k3.y("socket's output stream == null");
            return null;
        }
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.a = socket;
        VarHandle.storeStoreFence();
        return anonymousClass4.sink(d(socket.getOutputStream(), anonymousClass4));
    }

    public static Source f(InputStream inputStream, Timeout timeout) {
        if (inputStream == null) {
            k3.w("in == null");
            return null;
        }
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.a = timeout;
        anonymousClass2.b = inputStream;
        VarHandle.storeStoreFence();
        return anonymousClass2;
    }

    public static Source g(Socket socket) throws IOException {
        if (socket == null) {
            k3.w("socket == null");
            return null;
        }
        if (socket.getInputStream() == null) {
            k3.y("socket's input stream == null");
            return null;
        }
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.a = socket;
        VarHandle.storeStoreFence();
        return anonymousClass4.source(f(socket.getInputStream(), anonymousClass4));
    }
}
