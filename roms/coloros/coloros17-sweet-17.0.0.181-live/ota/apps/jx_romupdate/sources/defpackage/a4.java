package defpackage;

import java.util.ArrayList;
import java.util.Map;
import java.util.function.BiConsumer;
import org.apache.commons.compress.harmony.pack200.BandSet;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a4 implements BiConsumer {
    public /* synthetic */ Map a;
    public /* synthetic */ ArrayList b;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        BandSet.lambda$encodeWithPopulationCodec$1(this.a, this.b, (Integer) obj, (Integer) obj2);
    }
}
