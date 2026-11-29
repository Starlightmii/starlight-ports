package defpackage;

import java.util.Comparator;
import java.util.Map;
import org.apache.commons.compress.harmony.pack200.BandSet;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b4 implements Comparator {
    public /* synthetic */ Map a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return BandSet.lambda$encodeWithPopulationCodec$2(this.a, (Integer) obj, (Integer) obj2);
    }
}
