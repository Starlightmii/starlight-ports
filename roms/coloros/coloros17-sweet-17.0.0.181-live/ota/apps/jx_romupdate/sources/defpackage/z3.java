package defpackage;

import java.util.function.IntFunction;
import org.apache.commons.compress.harmony.pack200.ClassBands;
import org.apache.commons.compress.harmony.unpack200.BandSet;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z3 implements IntFunction {
    public final /* synthetic */ int a;
    public /* synthetic */ String[] b;
    public /* synthetic */ Object c;

    public /* synthetic */ z3(int i) {
        this.a = i;
    }

    @Override // java.util.function.IntFunction
    public final Object apply(int i) {
        switch (this.a) {
            case 0:
                return BandSet.lambda$getReferences$0(this.b, (int[]) this.c, i);
            default:
                return ((ClassBands) this.c).lambda$addClass$0(this.b, i);
        }
    }
}
