package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.nio.file.OpenOption;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class s extends v {
    @Override // defpackage.v
    public final byte[] a() throws IOException {
        Reader reader = (Reader) this.a;
        Charset charsetDefaultCharset = Charset.defaultCharset();
        byte[] bArr = c8.a;
        m4 m4Var = new m4();
        synchronized (m4Var) {
            m4Var.x(1024);
        }
        int i = v4.a;
        if (charsetDefaultCharset == null) {
            charsetDefaultCharset = Charset.defaultCharset();
        }
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(m4Var, charsetDefaultCharset);
        c8.d(reader, outputStreamWriter);
        outputStreamWriter.flush();
        return m4Var.y();
    }

    @Override // defpackage.v
    public final CharSequence b(Charset charset) throws IOException {
        Reader reader = (Reader) this.a;
        byte[] bArr = c8.a;
        ge geVar = new ge();
        c8.d(reader, geVar);
        return geVar.a.toString();
    }

    @Override // defpackage.v
    public final InputStream c(OpenOption... openOptionArr) {
        int i = hc.g;
        gc gcVar = new gc();
        Charset charset = gcVar.getCharset();
        int i2 = v4.a;
        if (charset == null) {
            charset = Charset.defaultCharset();
        }
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        gcVar.a = charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
        gc gcVar2 = (gc) gcVar.setReader((Reader) this.a);
        gcVar2.c(Charset.defaultCharset());
        return gcVar2.get();
    }

    @Override // defpackage.v
    public final Reader e(Charset charset) {
        return (Reader) this.a;
    }
}
