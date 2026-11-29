package okhttp3.internal.http2;

import a0.c;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import ka.f;
import ka.i;
import okhttp3.internal.Util;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Source;
import okio.Timeout;
import okio.a;
import z7.d;

/* JADX INFO: loaded from: classes.dex */
public final class Http2Reader implements Closeable {
    public static final Companion Companion = new Companion(null);
    private static final Logger logger;
    private final boolean client;
    private final ContinuationSource continuation;
    private final Hpack.Reader hpackReader;
    private final BufferedSource source;

    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final Logger getLogger() {
            return Http2Reader.logger;
        }

        public final int lengthWithoutPadding(int i7, int i10, int i11) throws IOException {
            if ((i10 & 8) != 0) {
                i7--;
            }
            if (i11 <= i7) {
                return i7 - i11;
            }
            throw new IOException(a.i("PROTOCOL_ERROR padding ", i11, i7, " > remaining length "));
        }

        private Companion() {
        }
    }

    public static final class ContinuationSource implements Source {
        private int flags;
        private int left;
        private int length;
        private int padding;
        private final BufferedSource source;
        private int streamId;

        public ContinuationSource(BufferedSource bufferedSource) {
            i.e(bufferedSource, "source");
            this.source = bufferedSource;
        }

        private final void readContinuationHeader() throws IOException {
            int i7 = this.streamId;
            int medium = Util.readMedium(this.source);
            this.left = medium;
            this.length = medium;
            int iAnd = Util.and(this.source.readByte(), 255);
            this.flags = Util.and(this.source.readByte(), 255);
            Companion companion = Http2Reader.Companion;
            if (companion.getLogger().isLoggable(Level.FINE)) {
                companion.getLogger().fine(Http2.INSTANCE.frameLog(true, this.streamId, this.length, iAnd, this.flags));
            }
            int i10 = this.source.readInt() & Integer.MAX_VALUE;
            this.streamId = i10;
            if (iAnd == 9) {
                if (i10 != i7) {
                    throw new IOException("TYPE_CONTINUATION streamId changed");
                }
            } else {
                throw new IOException(iAnd + " != TYPE_CONTINUATION");
            }
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        public final int getFlags() {
            return this.flags;
        }

        public final int getLeft() {
            return this.left;
        }

        public final int getLength() {
            return this.length;
        }

        public final int getPadding() {
            return this.padding;
        }

        public final int getStreamId() {
            return this.streamId;
        }

        @Override // okio.Source
        public long read(Buffer buffer, long j) throws IOException {
            i.e(buffer, "sink");
            while (true) {
                int i7 = this.left;
                if (i7 != 0) {
                    long j3 = this.source.read(buffer, Math.min(j, i7));
                    if (j3 == -1) {
                        return -1L;
                    }
                    this.left -= (int) j3;
                    return j3;
                }
                this.source.skip(this.padding);
                this.padding = 0;
                if ((this.flags & 4) != 0) {
                    return -1L;
                }
                readContinuationHeader();
            }
        }

        public final void setFlags(int i7) {
            this.flags = i7;
        }

        public final void setLeft(int i7) {
            this.left = i7;
        }

        public final void setLength(int i7) {
            this.length = i7;
        }

        public final void setPadding(int i7) {
            this.padding = i7;
        }

        public final void setStreamId(int i7) {
            this.streamId = i7;
        }

        @Override // okio.Source
        public Timeout timeout() {
            return this.source.timeout();
        }
    }

    public interface Handler {
        void ackSettings();

        void alternateService(int i7, String str, ByteString byteString, String str2, int i10, long j);

        void data(boolean z10, int i7, BufferedSource bufferedSource, int i10);

        void goAway(int i7, ErrorCode errorCode, ByteString byteString);

        void headers(boolean z10, int i7, int i10, List<Header> list);

        void ping(boolean z10, int i7, int i10);

        void priority(int i7, int i10, int i11, boolean z10);

        void pushPromise(int i7, int i10, List<Header> list);

        void rstStream(int i7, ErrorCode errorCode);

        void settings(boolean z10, Settings settings);

        void windowUpdate(int i7, long j);
    }

    static {
        Logger logger2 = Logger.getLogger(Http2.class.getName());
        i.d(logger2, "getLogger(Http2::class.java.name)");
        logger = logger2;
    }

    public Http2Reader(BufferedSource bufferedSource, boolean z10) {
        i.e(bufferedSource, "source");
        this.source = bufferedSource;
        this.client = z10;
        ContinuationSource continuationSource = new ContinuationSource(bufferedSource);
        this.continuation = continuationSource;
        this.hpackReader = new Hpack.Reader(continuationSource, 4096, 0, 4, null);
    }

    private final void readData(Handler handler, int i7, int i10, int i11) throws IOException {
        if (i11 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
        }
        boolean z10 = (i10 & 1) != 0;
        if ((i10 & 32) != 0) {
            throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
        }
        int iAnd = (i10 & 8) != 0 ? Util.and(this.source.readByte(), 255) : 0;
        handler.data(z10, i11, this.source, Companion.lengthWithoutPadding(i7, i10, iAnd));
        this.source.skip(iAnd);
    }

    private final void readGoAway(Handler handler, int i7, int i10, int i11) throws IOException {
        if (i7 < 8) {
            throw new IOException(a.f(i7, "TYPE_GOAWAY length < 8: "));
        }
        if (i11 != 0) {
            throw new IOException("TYPE_GOAWAY streamId != 0");
        }
        int i12 = this.source.readInt();
        int i13 = this.source.readInt();
        int i14 = i7 - 8;
        ErrorCode errorCodeFromHttp2 = ErrorCode.Companion.fromHttp2(i13);
        if (errorCodeFromHttp2 == null) {
            throw new IOException(a.f(i13, "TYPE_GOAWAY unexpected error code: "));
        }
        ByteString byteString = ByteString.EMPTY;
        if (i14 > 0) {
            byteString = this.source.readByteString(i14);
        }
        handler.goAway(i12, errorCodeFromHttp2, byteString);
    }

    private final List<Header> readHeaderBlock(int i7, int i10, int i11, int i12) throws IOException {
        this.continuation.setLeft(i7);
        ContinuationSource continuationSource = this.continuation;
        continuationSource.setLength(continuationSource.getLeft());
        this.continuation.setPadding(i10);
        this.continuation.setFlags(i11);
        this.continuation.setStreamId(i12);
        this.hpackReader.readHeaders();
        return this.hpackReader.getAndResetHeaderList();
    }

    private final void readHeaders(Handler handler, int i7, int i10, int i11) throws IOException {
        if (i11 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
        }
        boolean z10 = (i10 & 1) != 0;
        int iAnd = (i10 & 8) != 0 ? Util.and(this.source.readByte(), 255) : 0;
        if ((i10 & 32) != 0) {
            readPriority(handler, i11);
            i7 -= 5;
        }
        handler.headers(z10, i11, -1, readHeaderBlock(Companion.lengthWithoutPadding(i7, i10, iAnd), iAnd, i10, i11));
    }

    private final void readPing(Handler handler, int i7, int i10, int i11) throws IOException {
        if (i7 != 8) {
            throw new IOException(a.f(i7, "TYPE_PING length != 8: "));
        }
        if (i11 != 0) {
            throw new IOException("TYPE_PING streamId != 0");
        }
        handler.ping((i10 & 1) != 0, this.source.readInt(), this.source.readInt());
    }

    private final void readPriority(Handler handler, int i7, int i10, int i11) throws IOException {
        if (i7 != 5) {
            throw new IOException(c.l("TYPE_PRIORITY length: ", i7, " != 5"));
        }
        if (i11 == 0) {
            throw new IOException("TYPE_PRIORITY streamId == 0");
        }
        readPriority(handler, i11);
    }

    private final void readPushPromise(Handler handler, int i7, int i10, int i11) throws IOException {
        if (i11 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
        }
        int iAnd = (i10 & 8) != 0 ? Util.and(this.source.readByte(), 255) : 0;
        handler.pushPromise(i11, this.source.readInt() & Integer.MAX_VALUE, readHeaderBlock(Companion.lengthWithoutPadding(i7 - 4, i10, iAnd), iAnd, i10, i11));
    }

    private final void readRstStream(Handler handler, int i7, int i10, int i11) throws IOException {
        if (i7 != 4) {
            throw new IOException(c.l("TYPE_RST_STREAM length: ", i7, " != 4"));
        }
        if (i11 == 0) {
            throw new IOException("TYPE_RST_STREAM streamId == 0");
        }
        int i12 = this.source.readInt();
        ErrorCode errorCodeFromHttp2 = ErrorCode.Companion.fromHttp2(i12);
        if (errorCodeFromHttp2 == null) {
            throw new IOException(a.f(i12, "TYPE_RST_STREAM unexpected error code: "));
        }
        handler.rstStream(i11, errorCodeFromHttp2);
    }

    private final void readSettings(Handler handler, int i7, int i10, int i11) throws IOException {
        if (i11 != 0) {
            throw new IOException("TYPE_SETTINGS streamId != 0");
        }
        if ((i10 & 1) != 0) {
            if (i7 != 0) {
                throw new IOException("FRAME_SIZE_ERROR ack frame should be empty!");
            }
            handler.ackSettings();
            return;
        }
        if (i7 % 6 != 0) {
            throw new IOException(a.f(i7, "TYPE_SETTINGS length % 6 != 0: "));
        }
        Settings settings = new Settings();
        pa.f fVarV = d.v(d.w(0, i7), 6);
        int i12 = fVarV.f8305a;
        int i13 = fVarV.f8306b;
        int i14 = fVarV.f8307c;
        if ((i14 > 0 && i12 <= i13) || (i14 < 0 && i13 <= i12)) {
            while (true) {
                int iAnd = Util.and(this.source.readShort(), Settings.DEFAULT_INITIAL_WINDOW_SIZE);
                int i15 = this.source.readInt();
                if (iAnd != 2) {
                    if (iAnd == 3) {
                        iAnd = 4;
                    } else if (iAnd != 4) {
                        if (iAnd == 5 && (i15 < 16384 || i15 > 16777215)) {
                            throw new IOException(a.f(i15, "PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: "));
                        }
                    } else {
                        if (i15 < 0) {
                            throw new IOException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                        }
                        iAnd = 7;
                    }
                } else if (i15 != 0 && i15 != 1) {
                    throw new IOException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                }
                settings.set(iAnd, i15);
                if (i12 != i13) {
                    i12 += i14;
                }
            }
        }
        handler.settings(false, settings);
    }

    private final void readWindowUpdate(Handler handler, int i7, int i10, int i11) throws IOException {
        if (i7 != 4) {
            throw new IOException(a.f(i7, "TYPE_WINDOW_UPDATE length !=4: "));
        }
        long jAnd = Util.and(this.source.readInt(), 2147483647L);
        if (jAnd == 0) {
            throw new IOException("windowSizeIncrement was 0");
        }
        handler.windowUpdate(i11, jAnd);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.source.close();
    }

    public final boolean nextFrame(boolean z10, Handler handler) throws IOException {
        i.e(handler, "handler");
        try {
            this.source.require(9L);
            int medium = Util.readMedium(this.source);
            if (medium > 16384) {
                throw new IOException(a.f(medium, "FRAME_SIZE_ERROR: "));
            }
            int iAnd = Util.and(this.source.readByte(), 255);
            int iAnd2 = Util.and(this.source.readByte(), 255);
            int i7 = this.source.readInt() & Integer.MAX_VALUE;
            Logger logger2 = logger;
            if (logger2.isLoggable(Level.FINE)) {
                logger2.fine(Http2.INSTANCE.frameLog(true, i7, medium, iAnd, iAnd2));
            }
            if (z10 && iAnd != 4) {
                throw new IOException("Expected a SETTINGS frame but was " + Http2.INSTANCE.formattedType$okhttp(iAnd));
            }
            switch (iAnd) {
                case 0:
                    readData(handler, medium, iAnd2, i7);
                    return true;
                case 1:
                    readHeaders(handler, medium, iAnd2, i7);
                    return true;
                case 2:
                    readPriority(handler, medium, iAnd2, i7);
                    return true;
                case 3:
                    readRstStream(handler, medium, iAnd2, i7);
                    return true;
                case 4:
                    readSettings(handler, medium, iAnd2, i7);
                    return true;
                case 5:
                    readPushPromise(handler, medium, iAnd2, i7);
                    return true;
                case 6:
                    readPing(handler, medium, iAnd2, i7);
                    return true;
                case 7:
                    readGoAway(handler, medium, iAnd2, i7);
                    return true;
                case 8:
                    readWindowUpdate(handler, medium, iAnd2, i7);
                    return true;
                default:
                    this.source.skip(medium);
                    return true;
            }
        } catch (EOFException unused) {
            return false;
        }
    }

    public final void readConnectionPreface(Handler handler) throws IOException {
        i.e(handler, "handler");
        if (this.client) {
            if (!nextFrame(true, handler)) {
                throw new IOException("Required SETTINGS preface not received");
            }
            return;
        }
        BufferedSource bufferedSource = this.source;
        ByteString byteString = Http2.CONNECTION_PREFACE;
        ByteString byteString2 = bufferedSource.readByteString(byteString.size());
        Logger logger2 = logger;
        if (logger2.isLoggable(Level.FINE)) {
            logger2.fine(Util.format("<< CONNECTION " + byteString2.hex(), new Object[0]));
        }
        if (i.a(byteString, byteString2)) {
            return;
        }
        throw new IOException("Expected a connection header but was " + byteString2.utf8());
    }

    private final void readPriority(Handler handler, int i7) {
        int i10 = this.source.readInt();
        handler.priority(i7, i10 & Integer.MAX_VALUE, Util.and(this.source.readByte(), 255) + 1, (Integer.MIN_VALUE & i10) != 0);
    }
}
