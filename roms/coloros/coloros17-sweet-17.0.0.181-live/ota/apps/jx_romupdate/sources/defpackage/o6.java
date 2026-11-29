package defpackage;

import java.io.IOException;
import java.io.OutputStream;
import org.apache.commons.compress.archivers.ArchiveEntry;
import org.apache.commons.compress.archivers.ArchiveInputStream;
import org.apache.commons.compress.archivers.examples.Expander;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o6 implements r6, q6 {
    public /* synthetic */ ArchiveInputStream a;

    @Override // defpackage.q6
    public void accept(ArchiveEntry archiveEntry, OutputStream outputStream) throws IOException {
        c8.b(this.a, outputStream);
    }

    @Override // defpackage.r6
    public ArchiveEntry get() {
        return Expander.lambda$expand$0(this.a);
    }
}
