package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class hc extends InputStream {
    public static final /* synthetic */ int g = 0;
    public Reader a;
    public CharsetEncoder b;
    public CharBuffer c;
    public ByteBuffer d;
    public CoderResult e;
    public boolean f;

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.a.close();
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        ByteBuffer byteBuffer = this.d;
        Objects.requireNonNull(bArr, "array");
        if (i2 < 0 || i < 0 || i + i2 > bArr.length) {
            throw new IndexOutOfBoundsException("Array size=" + bArr.length + ", offset=" + i + ", length=" + i2);
        }
        int i3 = 0;
        if (i2 == 0) {
            return 0;
        }
        while (i2 > 0) {
            if (byteBuffer.hasRemaining()) {
                int iMin = Math.min(byteBuffer.remaining(), i2);
                byteBuffer.get(bArr, i, iMin);
                i += iMin;
                i2 -= iMin;
                i3 += iMin;
            } else {
                if (this.f) {
                    break;
                }
                x();
            }
        }
        if (i3 == 0 && this.f) {
            return -1;
        }
        return i3;
    }

    public final void x() throws IOException {
        CoderResult coderResult;
        CharsetEncoder charsetEncoder = this.b;
        ByteBuffer byteBuffer = this.d;
        CharBuffer charBuffer = this.c;
        boolean z = this.f;
        if (z) {
            return;
        }
        if (!z && ((coderResult = this.e) == null || coderResult.isUnderflow())) {
            charBuffer.compact();
            int iPosition = charBuffer.position();
            int i = this.a.read(charBuffer.array(), iPosition, charBuffer.remaining());
            if (i == -1) {
                this.f = true;
            } else {
                charBuffer.position(iPosition + i);
            }
            charBuffer.flip();
        }
        byteBuffer.compact();
        this.e = charsetEncoder.encode(charBuffer, byteBuffer, this.f);
        if (this.f) {
            this.e = charsetEncoder.flush(byteBuffer);
        }
        if (this.e.isError()) {
            this.e.throwException();
        }
        byteBuffer.flip();
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        ByteBuffer byteBuffer = this.d;
        while (!byteBuffer.hasRemaining()) {
            x();
            if (this.f && !byteBuffer.hasRemaining()) {
                return -1;
            }
        }
        return byteBuffer.get() & 255;
    }
}
