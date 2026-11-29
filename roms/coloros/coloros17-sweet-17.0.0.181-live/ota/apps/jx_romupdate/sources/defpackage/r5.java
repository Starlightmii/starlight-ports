package defpackage;

import java.util.function.IntFunction;
import org.apache.commons.compress.harmony.archive.internal.nls.Messages;
import org.apache.commons.compress.harmony.unpack200.CpBands;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r5 implements IntFunction {
    public final /* synthetic */ int a;
    public /* synthetic */ Object b;

    public /* synthetic */ r5(int i) {
        this.a = i;
    }

    @Override // java.util.function.IntFunction
    public final Object apply(int i) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return ((CpBands) obj).lambda$parseCpString$2(i);
            default:
                return Messages.lambda$format$0((Object[]) obj, i);
        }
    }
}
