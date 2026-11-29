package defpackage;

import java.util.function.ToLongFunction;
import org.apache.commons.compress.archivers.tar.TarArchiveStructSparse;
import org.apache.commons.compress.archivers.zip.ZipArchiveEntry;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d4 implements ToLongFunction {
    public final /* synthetic */ int a;

    public /* synthetic */ d4(int i) {
        this.a = i;
    }

    @Override // java.util.function.ToLongFunction
    public final long applyAsLong(Object obj) {
        switch (this.a) {
            case 0:
                return ((Long) obj).longValue();
            case 1:
                return ((Integer) obj).longValue();
            case 2:
                return ((TarArchiveStructSparse) obj).getOffset();
            case 3:
                return ((ZipArchiveEntry) obj).getDiskNumberStart();
            default:
                return ((ZipArchiveEntry) obj).getLocalHeaderOffset();
        }
    }
}
