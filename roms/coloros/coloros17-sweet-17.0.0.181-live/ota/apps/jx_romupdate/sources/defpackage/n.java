package defpackage;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import java.nio.file.OpenOption;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class n extends v {
    @Override // defpackage.v
    public final byte[] a() {
        return ((CharSequence) this.a).toString().getBytes(Charset.defaultCharset());
    }

    @Override // defpackage.v
    public final CharSequence b(Charset charset) {
        return (CharSequence) this.a;
    }

    @Override // defpackage.v
    public final InputStream c(OpenOption... openOptionArr) {
        return new ByteArrayInputStream(((CharSequence) this.a).toString().getBytes(Charset.defaultCharset()));
    }

    @Override // defpackage.v
    public final Reader e(Charset charset) {
        return new InputStreamReader(c(new OpenOption[0]), charset);
    }
}
