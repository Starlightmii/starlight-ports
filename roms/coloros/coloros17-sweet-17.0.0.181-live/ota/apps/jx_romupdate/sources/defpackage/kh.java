package defpackage;

import java.io.IOException;
import java.io.OutputStream;
import java.io.Writer;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class kh extends OutputStream {
    public static final /* synthetic */ int e = 0;
    public Writer a;
    public CharsetDecoder b;
    public ByteBuffer c;
    public CharBuffer d;

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        y(true);
        x();
        this.a.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        x();
        this.a.flush();
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        ByteBuffer byteBuffer = this.c;
        while (i2 > 0) {
            int iMin = Math.min(i2, byteBuffer.remaining());
            byteBuffer.put(bArr, i, iMin);
            y(false);
            i2 -= iMin;
            i += iMin;
        }
    }

    public final void x() throws IOException {
        CharBuffer charBuffer = this.d;
        if (charBuffer.position() > 0) {
            this.a.write(charBuffer.array(), 0, charBuffer.position());
            charBuffer.rewind();
        }
    }

    public final void y(boolean z) throws IOException {
        CoderResult coderResultDecode;
        ByteBuffer byteBuffer = this.c;
        byteBuffer.flip();
        while (true) {
            coderResultDecode = this.b.decode(byteBuffer, this.d, z);
            if (!coderResultDecode.isOverflow()) {
                break;
            } else {
                x();
            }
        }
        if (coderResultDecode.isUnderflow()) {
            byteBuffer.compact();
        } else {
            k3.y("Unexpected coder result");
        }
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public final void write(int i) throws IOException {
        write(new byte[]{(byte) i}, 0, 1);
    }
}
