package defpackage;

import java.io.OutputStream;
import java.io.Writer;
import java.nio.charset.Charset;
import java.nio.file.OpenOption;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class u extends v {
    @Override // defpackage.v
    public final OutputStream d(OpenOption... openOptionArr) {
        int i = kh.e;
        jh jhVar = new jh();
        jhVar.a = jhVar.getCharset().newDecoder();
        jh jhVar2 = (jh) jhVar.setWriter((Writer) this.a);
        jhVar2.c(Charset.defaultCharset());
        return jhVar2.get();
    }

    @Override // defpackage.v
    public final Writer f(Charset charset, OpenOption... openOptionArr) {
        return (Writer) this.a;
    }
}
