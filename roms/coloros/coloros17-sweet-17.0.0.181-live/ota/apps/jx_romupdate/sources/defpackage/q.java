package defpackage;

import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.Charset;
import java.nio.file.OpenOption;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class q extends v {
    @Override // defpackage.v
    public final OutputStream d(OpenOption... openOptionArr) {
        return (OutputStream) this.a;
    }

    @Override // defpackage.v
    public final Writer f(Charset charset, OpenOption... openOptionArr) {
        return new OutputStreamWriter((OutputStream) this.a, charset);
    }
}
