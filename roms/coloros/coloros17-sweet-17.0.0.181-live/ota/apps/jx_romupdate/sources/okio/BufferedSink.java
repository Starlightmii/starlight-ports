package okio;

import java.nio.channels.WritableByteChannel;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public interface BufferedSink extends Sink, WritableByteChannel {
    Buffer a();

    long b(Source source);

    BufferedSink c(long j);

    BufferedSink e();

    @Override // okio.Sink, java.io.Flushable
    void flush();

    BufferedSink l(ByteString byteString);

    BufferedSink n();

    BufferedSink r(String str);

    BufferedSink s(long j);

    BufferedSink write(byte[] bArr);

    BufferedSink write(byte[] bArr, int i, int i2);

    BufferedSink writeByte(int i);

    BufferedSink writeInt(int i);

    BufferedSink writeShort(int i);
}
