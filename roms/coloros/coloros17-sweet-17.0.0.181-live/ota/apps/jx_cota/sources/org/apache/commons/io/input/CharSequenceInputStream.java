package org.apache.commons.io.input;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;
import java.util.Objects;
import org.apache.commons.io.Charsets;
import org.apache.commons.io.build.AbstractStreamBuilder;
import org.apache.commons.io.charset.CharsetEncoders;
import org.apache.commons.io.function.Uncheck;

/* JADX INFO: loaded from: classes.dex */
public class CharSequenceInputStream extends InputStream {
    private static final int NO_MARK = -1;
    private final ByteBuffer bBuf;
    private int bBufMark;
    private final CharBuffer cBuf;
    private int cBufMark;
    private final CharsetEncoder charsetEncoder;

    public static class Builder extends AbstractStreamBuilder<CharSequenceInputStream, Builder> {
        private CharsetEncoder charsetEncoder = CharSequenceInputStream.newEncoder(getCharset());

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ CharSequenceInputStream lambda$get$0() {
            return new CharSequenceInputStream(getCharSequence(), getBufferSize(), this.charsetEncoder);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ CharsetEncoder lambda$setCharsetEncoder$1() {
            return CharSequenceInputStream.newEncoder(getCharsetDefault());
        }

        public CharsetEncoder getCharsetEncoder() {
            return this.charsetEncoder;
        }

        public Builder setCharsetEncoder(CharsetEncoder charsetEncoder) {
            CharsetEncoder charsetEncoder2 = CharsetEncoders.toCharsetEncoder(charsetEncoder, new org.apache.commons.io.l(1, this));
            this.charsetEncoder = charsetEncoder2;
            super.setCharset(charsetEncoder2.charset());
            return this;
        }

        @Override // org.apache.commons.io.function.IOSupplier, org.apache.commons.lang3.Functions.FailableSupplier
        public CharSequenceInputStream get() {
            return (CharSequenceInputStream) Uncheck.get(new a9.a(12, this));
        }

        @Override // org.apache.commons.io.build.AbstractStreamBuilder
        public Builder setCharset(Charset charset) {
            super.setCharset(charset);
            this.charsetEncoder = CharSequenceInputStream.newEncoder(getCharset());
            return this;
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    private void fillBuffer() throws CharacterCodingException {
        this.bBuf.compact();
        CoderResult coderResultEncode = this.charsetEncoder.encode(this.cBuf, this.bBuf, true);
        if (coderResultEncode.isError()) {
            coderResultEncode.throwException();
        }
        this.bBuf.flip();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static CharsetEncoder newEncoder(Charset charset) {
        CharsetEncoder charsetEncoderNewEncoder = Charsets.toCharset(charset).newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        return charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
    }

    @Override // java.io.InputStream
    public int available() {
        return this.cBuf.remaining() + this.bBuf.remaining();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    public CharsetEncoder getCharsetEncoder() {
        return this.charsetEncoder;
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i7) {
        this.cBufMark = this.cBuf.position();
        this.bBufMark = this.bBuf.position();
        this.cBuf.mark();
        this.bBuf.mark();
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public int read() throws CharacterCodingException {
        while (!this.bBuf.hasRemaining()) {
            fillBuffer();
            if (!this.bBuf.hasRemaining() && !this.cBuf.hasRemaining()) {
                return -1;
            }
        }
        return this.bBuf.get() & 255;
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        try {
            if (this.cBufMark != -1) {
                if (this.cBuf.position() != 0) {
                    this.charsetEncoder.reset();
                    this.cBuf.rewind();
                    this.bBuf.rewind();
                    this.bBuf.limit(0);
                    while (this.cBuf.position() < this.cBufMark) {
                        this.bBuf.rewind();
                        this.bBuf.limit(0);
                        fillBuffer();
                    }
                }
                if (this.cBuf.position() != this.cBufMark) {
                    throw new IllegalStateException("Unexpected CharBuffer position: actual=" + this.cBuf.position() + " expected=" + this.cBufMark);
                }
                this.bBuf.position(this.bBufMark);
                this.cBufMark = -1;
                this.bBufMark = -1;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.InputStream
    public long skip(long j) throws CharacterCodingException {
        long j3 = 0;
        while (j > 0 && available() > 0) {
            read();
            j--;
            j3++;
        }
        return j3;
    }

    @Deprecated
    public CharSequenceInputStream(CharSequence charSequence, Charset charset) {
        this(charSequence, charset, 8192);
    }

    @Deprecated
    public CharSequenceInputStream(CharSequence charSequence, Charset charset, int i7) {
        this(charSequence, i7, newEncoder(charset));
    }

    private CharSequenceInputStream(CharSequence charSequence, int i7, CharsetEncoder charsetEncoder) {
        this.charsetEncoder = charsetEncoder;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(ReaderInputStream.checkMinBufferSize(charsetEncoder, i7));
        this.bBuf = byteBufferAllocate;
        byteBufferAllocate.flip();
        this.cBuf = CharBuffer.wrap(charSequence);
        this.cBufMark = -1;
        this.bBufMark = -1;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i7, int i10) throws CharacterCodingException {
        Objects.requireNonNull(bArr, "array");
        if (i10 < 0 || i7 + i10 > bArr.length) {
            StringBuilder sb = new StringBuilder("Array Size=");
            okio.a.t(sb, bArr.length, ", offset=", i7, ", length=");
            sb.append(i10);
            throw new IndexOutOfBoundsException(sb.toString());
        }
        int i11 = 0;
        if (i10 == 0) {
            return 0;
        }
        if (!this.bBuf.hasRemaining() && !this.cBuf.hasRemaining()) {
            return -1;
        }
        while (i10 > 0) {
            if (this.bBuf.hasRemaining()) {
                int iMin = Math.min(this.bBuf.remaining(), i10);
                this.bBuf.get(bArr, i7, iMin);
                i7 += iMin;
                i10 -= iMin;
                i11 += iMin;
            } else {
                fillBuffer();
                if (!this.bBuf.hasRemaining() && !this.cBuf.hasRemaining()) {
                    break;
                }
            }
        }
        if (i11 != 0 || this.cBuf.hasRemaining()) {
            return i11;
        }
        return -1;
    }

    @Deprecated
    public CharSequenceInputStream(CharSequence charSequence, String str) {
        this(charSequence, str, 8192);
    }

    @Deprecated
    public CharSequenceInputStream(CharSequence charSequence, String str, int i7) {
        this(charSequence, Charsets.toCharset(str), i7);
    }
}
