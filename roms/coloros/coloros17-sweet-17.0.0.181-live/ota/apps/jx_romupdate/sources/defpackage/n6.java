package defpackage;

import java.io.IOException;
import java.io.OutputStream;
import org.apache.commons.compress.archivers.ArchiveEntry;
import org.apache.commons.compress.archivers.examples.Expander;
import org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry;
import org.apache.commons.compress.archivers.sevenz.SevenZFile;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n6 implements r6, q6 {
    public /* synthetic */ SevenZFile a;

    @Override // defpackage.q6
    public void accept(ArchiveEntry archiveEntry, OutputStream outputStream) throws IOException {
        Expander.lambda$expand$2(this.a, (SevenZArchiveEntry) archiveEntry, outputStream);
    }

    @Override // defpackage.r6
    public ArchiveEntry get() {
        return this.a.getNextEntry();
    }
}
