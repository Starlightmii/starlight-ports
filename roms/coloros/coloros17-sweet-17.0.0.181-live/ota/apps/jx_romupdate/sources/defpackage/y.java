package defpackage;

import java.util.function.IntUnaryOperator;
import org.apache.commons.compress.harmony.pack200.BandSet;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y implements IntUnaryOperator {
    public final /* synthetic */ int a;
    public /* synthetic */ Object b;

    public /* synthetic */ y(int i) {
        this.a = i;
    }

    @Override // java.util.function.IntUnaryOperator
    public final int applyAsInt(int i) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                z.a((z) obj, i);
                return i;
            default:
                return BandSet.lambda$encodeFlags$0((long[]) obj, i);
        }
    }
}
