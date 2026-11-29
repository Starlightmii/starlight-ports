package defpackage;

import java.util.function.IntToLongFunction;
import org.apache.commons.compress.harmony.pack200.BHSDCodec;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y3 implements IntToLongFunction {
    public /* synthetic */ int a;

    @Override // java.util.function.IntToLongFunction
    public final long applyAsLong(int i) {
        return BHSDCodec.lambda$new$0(this.a, i);
    }
}
