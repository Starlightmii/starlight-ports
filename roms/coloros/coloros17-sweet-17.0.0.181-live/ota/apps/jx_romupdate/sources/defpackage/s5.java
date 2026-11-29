package defpackage;

import java.util.function.IntToDoubleFunction;
import org.apache.commons.compress.harmony.unpack200.CpBands;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s5 implements IntToDoubleFunction {
    public /* synthetic */ long[] a;

    @Override // java.util.function.IntToDoubleFunction
    public final double applyAsDouble(int i) {
        return CpBands.lambda$parseCpDouble$1(this.a, i);
    }
}
