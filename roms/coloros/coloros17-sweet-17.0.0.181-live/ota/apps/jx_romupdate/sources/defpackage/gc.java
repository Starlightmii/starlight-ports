package defpackage;

import java.io.Reader;
import java.lang.invoke.VarHandle;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class gc extends z {
    public CharsetEncoder a;

    @Override // defpackage.a0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final hc get() {
        Reader readerE = checkOrigin().e(getCharset());
        CharsetEncoder charsetEncoderNewEncoder = this.a;
        int bufferSize = getBufferSize();
        hc hcVar = new hc();
        hcVar.a = readerE;
        if (charsetEncoderNewEncoder == null) {
            charsetEncoderNewEncoder = Charset.defaultCharset().newEncoder();
        }
        hcVar.b = charsetEncoderNewEncoder;
        float fMaxBytesPerChar = charsetEncoderNewEncoder.maxBytesPerChar() * 2.0f;
        if (bufferSize < fMaxBytesPerChar) {
            throw new IllegalArgumentException(String.format("Buffer size %,d must be at least %s for a CharsetEncoder %s.", Integer.valueOf(bufferSize), Float.valueOf(fMaxBytesPerChar), charsetEncoderNewEncoder.charset().displayName()));
        }
        CharBuffer charBufferAllocate = CharBuffer.allocate(bufferSize);
        hcVar.c = charBufferAllocate;
        charBufferAllocate.flip();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(CpioConstants.C_IWUSR);
        hcVar.d = byteBufferAllocate;
        byteBufferAllocate.flip();
        VarHandle.storeStoreFence();
        return hcVar;
    }

    public final void c(Charset charset) {
        super.setCharset(charset);
        Charset charset2 = getCharset();
        int i = v4.a;
        if (charset2 == null) {
            charset2 = Charset.defaultCharset();
        }
        CharsetEncoder charsetEncoderNewEncoder = charset2.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        this.a = charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
    }

    @Override // defpackage.z
    public final /* bridge */ /* synthetic */ z setCharset(Charset charset) {
        c(charset);
        return this;
    }
}
