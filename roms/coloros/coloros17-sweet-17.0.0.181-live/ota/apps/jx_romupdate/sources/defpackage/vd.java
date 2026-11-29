package defpackage;

import java.util.function.IntToLongFunction;
import org.apache.commons.compress.archivers.sevenz.SevenZOutputFile;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vd implements IntToLongFunction {
    public /* synthetic */ SevenZOutputFile a;

    @Override // java.util.function.IntToLongFunction
    public final long applyAsLong(int i) {
        return this.a.lambda$closeArchiveEntry$0(i);
    }
}
