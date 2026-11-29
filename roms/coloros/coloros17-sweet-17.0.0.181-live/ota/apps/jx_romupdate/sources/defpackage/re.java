package defpackage;

import java.io.StringWriter;
import java.util.function.BiConsumer;
import org.apache.commons.compress.archivers.tar.TarArchiveOutputStream;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class re implements BiConsumer {
    public /* synthetic */ StringWriter a;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        TarArchiveOutputStream.lambda$encodeExtendedPaxHeadersContents$0(this.a, (String) obj, (String) obj2);
    }
}
