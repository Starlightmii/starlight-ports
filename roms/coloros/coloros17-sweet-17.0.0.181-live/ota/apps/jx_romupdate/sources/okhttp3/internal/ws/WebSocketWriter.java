package okhttp3.internal.ws;

import defpackage.k3;
import java.io.IOException;
import java.util.Random;
import okio.Buffer;
import okio.BufferedSink;
import okio.ByteString;
import okio.Sink;
import okio.Timeout;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
final class WebSocketWriter {
    boolean activeWriter;
    final Buffer buffer = new Buffer();
    final FrameSink frameSink = new FrameSink();
    final boolean isClient;
    private final Buffer.UnsafeCursor maskCursor;
    private final byte[] maskKey;
    final Random random;
    final BufferedSink sink;
    final Buffer sinkBuffer;
    boolean writerClosed;

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public final class FrameSink implements Sink {
        boolean closed;
        long contentLength;
        int formatOpcode;
        boolean isFirstFrame;

        public FrameSink() {
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.closed) {
                k3.y("closed");
                return;
            }
            WebSocketWriter webSocketWriter = WebSocketWriter.this;
            webSocketWriter.writeMessageFrame(this.formatOpcode, webSocketWriter.buffer.b, this.isFirstFrame, true);
            this.closed = true;
            WebSocketWriter.this.activeWriter = false;
        }

        @Override // okio.Sink, java.io.Flushable
        public void flush() throws IOException {
            if (this.closed) {
                k3.y("closed");
                return;
            }
            WebSocketWriter webSocketWriter = WebSocketWriter.this;
            webSocketWriter.writeMessageFrame(this.formatOpcode, webSocketWriter.buffer.b, this.isFirstFrame, false);
            this.isFirstFrame = false;
        }

        @Override // okio.Sink
        public Timeout timeout() {
            return WebSocketWriter.this.sink.timeout();
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0027  */
        @Override // okio.Sink
        public void write(Buffer buffer, long j) throws IOException {
            boolean z;
            if (this.closed) {
                k3.y("closed");
                return;
            }
            WebSocketWriter.this.buffer.write(buffer, j);
            if (this.isFirstFrame) {
                long j2 = this.contentLength;
                if (j2 == -1 || WebSocketWriter.this.buffer.b <= j2 - 8192) {
                    z = false;
                } else {
                    z = true;
                }
            } else {
                z = false;
            }
            long jZ = WebSocketWriter.this.buffer.z();
            if (jZ <= 0 || z) {
                return;
            }
            WebSocketWriter.this.writeMessageFrame(this.formatOpcode, jZ, this.isFirstFrame, false);
            this.isFirstFrame = false;
        }
    }

    public WebSocketWriter(boolean z, BufferedSink bufferedSink, Random random) {
        if (bufferedSink == null) {
            k3.t("sink == null");
            throw null;
        }
        if (random == null) {
            k3.t("random == null");
            throw null;
        }
        this.isClient = z;
        this.sink = bufferedSink;
        this.sinkBuffer = bufferedSink.a();
        this.random = random;
        this.maskKey = z ? new byte[4] : null;
        this.maskCursor = z ? new Buffer.UnsafeCursor() : null;
    }

    private void writeControlFrame(int i, ByteString byteString) throws IOException {
        if (this.writerClosed) {
            k3.y("closed");
            return;
        }
        int iM = byteString.m();
        if (iM > 125) {
            k3.w("Payload size must be less than or equal to 125");
            return;
        }
        this.sinkBuffer.N(i | CpioConstants.C_IWUSR);
        boolean z = this.isClient;
        Buffer buffer = this.sinkBuffer;
        if (z) {
            buffer.N(iM | CpioConstants.C_IWUSR);
            this.random.nextBytes(this.maskKey);
            this.sinkBuffer.m0write(this.maskKey);
            if (iM > 0) {
                Buffer buffer2 = this.sinkBuffer;
                long j = buffer2.b;
                byteString.r(buffer2);
                this.sinkBuffer.E(this.maskCursor);
                this.maskCursor.x(j);
                WebSocketProtocol.toggleMask(this.maskCursor, this.maskKey);
                this.maskCursor.close();
            }
        } else {
            buffer.N(iM);
            Buffer buffer3 = this.sinkBuffer;
            buffer3.getClass();
            byteString.r(buffer3);
        }
        this.sink.flush();
    }

    public Sink newMessageSink(int i, long j) {
        if (this.activeWriter) {
            k3.k("Another message writer is active. Did you call close()?");
            return null;
        }
        this.activeWriter = true;
        FrameSink frameSink = this.frameSink;
        frameSink.formatOpcode = i;
        frameSink.contentLength = j;
        frameSink.isFirstFrame = true;
        frameSink.closed = false;
        return frameSink;
    }

    public void writeClose(int i, ByteString byteString) {
        ByteString byteStringF = ByteString.e;
        if (i != 0 || byteString != null) {
            if (i != 0) {
                WebSocketProtocol.validateCloseCode(i);
            }
            Buffer buffer = new Buffer();
            buffer.S(i);
            if (byteString != null) {
                byteString.r(buffer);
            }
            byteStringF = buffer.F();
        }
        try {
            writeControlFrame(8, byteStringF);
        } finally {
            this.writerClosed = true;
        }
    }

    public void writeMessageFrame(int i, long j, boolean z, boolean z2) throws IOException {
        if (this.writerClosed) {
            k3.y("closed");
            return;
        }
        if (!z) {
            i = 0;
        }
        if (z2) {
            i |= CpioConstants.C_IWUSR;
        }
        this.sinkBuffer.N(i);
        int i2 = this.isClient ? CpioConstants.C_IWUSR : 0;
        Buffer buffer = this.sinkBuffer;
        if (j <= 125) {
            buffer.N(((int) j) | i2);
        } else if (j <= 65535) {
            buffer.N(i2 | 126);
            this.sinkBuffer.S((int) j);
        } else {
            buffer.N(i2 | 127);
            this.sinkBuffer.R(j);
        }
        if (this.isClient) {
            this.random.nextBytes(this.maskKey);
            this.sinkBuffer.m0write(this.maskKey);
            if (j > 0) {
                Buffer buffer2 = this.sinkBuffer;
                long j2 = buffer2.b;
                buffer2.write(this.buffer, j);
                this.sinkBuffer.E(this.maskCursor);
                this.maskCursor.x(j2);
                WebSocketProtocol.toggleMask(this.maskCursor, this.maskKey);
                this.maskCursor.close();
            }
        } else {
            this.sinkBuffer.write(this.buffer, j);
        }
        this.sink.e();
    }

    public void writePing(ByteString byteString) {
        writeControlFrame(9, byteString);
    }

    public void writePong(ByteString byteString) throws IOException {
        writeControlFrame(10, byteString);
    }
}
