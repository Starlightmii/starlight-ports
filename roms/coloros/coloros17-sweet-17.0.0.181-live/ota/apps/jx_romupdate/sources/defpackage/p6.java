package defpackage;

import java.util.Enumeration;
import org.apache.commons.compress.archivers.ArchiveEntry;
import org.apache.commons.compress.archivers.examples.Expander;
import org.apache.commons.compress.archivers.zip.ZipFile;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p6 implements r6 {
    public /* synthetic */ Enumeration a;
    public /* synthetic */ ZipFile b;

    @Override // defpackage.r6
    public final ArchiveEntry get() {
        return Expander.lambda$expand$5(this.a, this.b);
    }
}
