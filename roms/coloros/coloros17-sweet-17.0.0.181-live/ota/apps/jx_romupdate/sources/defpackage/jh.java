package defpackage;

import java.io.Writer;
import java.lang.invoke.VarHandle;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.StandardCharsets;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class jh extends z {
    public CharsetDecoder a;

    @Override // defpackage.a0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final kh get() {
        Writer writer = getWriter();
        CharsetDecoder charsetDecoderNewDecoder = this.a;
        int bufferSize = getBufferSize();
        kh khVar = new kh();
        khVar.c = ByteBuffer.allocate(CpioConstants.C_IWUSR);
        Charset charset = (charsetDecoderNewDecoder != null ? charsetDecoderNewDecoder : Charset.defaultCharset().newDecoder()).charset();
        if (StandardCharsets.UTF_16.name().equals(charset.name())) {
            byte[] bytes = "vés".getBytes(charset);
            CharsetDecoder charsetDecoderNewDecoder2 = charset.newDecoder();
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
            CharBuffer charBufferAllocate = CharBuffer.allocate(3);
            int length = bytes.length;
            int i = 0;
            while (i < length) {
                byteBufferAllocate.put(bytes[i]);
                byteBufferAllocate.flip();
                try {
                    charsetDecoderNewDecoder2.decode(byteBufferAllocate, charBufferAllocate, i == length + (-1));
                    byteBufferAllocate.compact();
                    i++;
                } catch (IllegalArgumentException unused) {
                    throw new UnsupportedOperationException("UTF-16 requested when running on an IBM JDK with broken UTF-16 support. Please find a JDK that supports UTF-16 if you intend to use UF-16 with WriterOutputStream");
                }
            }
            charBufferAllocate.rewind();
            if (!"vés".equals(charBufferAllocate.toString())) {
                throw new UnsupportedOperationException("UTF-16 requested when running on an IBM JDK with broken UTF-16 support. Please find a JDK that supports UTF-16 if you intend to use UF-16 with WriterOutputStream");
            }
        }
        khVar.a = writer;
        if (charsetDecoderNewDecoder == null) {
            charsetDecoderNewDecoder = Charset.defaultCharset().newDecoder();
        }
        khVar.b = charsetDecoderNewDecoder;
        khVar.d = CharBuffer.allocate(bufferSize);
        VarHandle.storeStoreFence();
        return khVar;
    }

    public final void c(Charset charset) {
        super.setCharset(charset);
        this.a = getCharset().newDecoder();
    }

    @Override // defpackage.z
    public final z setCharset(String str) {
        super.setCharset(str);
        this.a = getCharset().newDecoder();
        return this;
    }

    @Override // defpackage.z
    public final /* bridge */ /* synthetic */ z setCharset(Charset charset) {
        c(charset);
        return this;
    }
}
