package defpackage;

import java.util.concurrent.Callable;
import org.apache.commons.compress.archivers.zip.ParallelScatterZipCreator;
import org.apache.commons.compress.archivers.zip.ZipArchiveEntryRequest;
import org.apache.commons.compress.archivers.zip.ZipArchiveEntryRequestSupplier;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qb implements Callable {
    public final /* synthetic */ int a;
    public /* synthetic */ ParallelScatterZipCreator b;
    public /* synthetic */ Object c;

    public /* synthetic */ qb(int i) {
        this.a = i;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
            case 0:
                return this.b.lambda$createCallable$1((ZipArchiveEntryRequestSupplier) this.c);
            case 1:
                return this.b.lambda$submit$2((Callable) this.c);
            default:
                return this.b.lambda$createCallable$0((ZipArchiveEntryRequest) this.c);
        }
    }
}
