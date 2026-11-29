package okio;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public interface BufferedSource extends Source, ReadableByteChannel {
    Buffer a();

    ByteString d(long j);

    boolean f(long j);

    String g();

    byte[] h();

    Buffer i();

    boolean j();

    byte[] k(long j);

    void m(Buffer buffer, long j);

    long o();

    String p(long j);

    BufferedSource peek();

    void q(long j);

    byte readByte();

    void readFully(byte[] bArr);

    int readInt();

    long readLong();

    short readShort();

    void skip(long j);

    long t();

    String u(Charset charset);

    InputStream v();

    int w(Options options);
}
