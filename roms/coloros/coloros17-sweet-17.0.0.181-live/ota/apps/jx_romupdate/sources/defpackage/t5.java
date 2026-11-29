package defpackage;

import java.util.ArrayList;
import java.util.function.IntUnaryOperator;
import org.apache.commons.compress.harmony.pack200.CpBands;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t5 implements IntUnaryOperator {
    public final /* synthetic */ int a;
    public /* synthetic */ ArrayList b;

    public /* synthetic */ t5(int i) {
        this.a = i;
    }

    @Override // java.util.function.IntUnaryOperator
    public final int applyAsInt(int i) {
        int i2 = this.a;
        ArrayList arrayList = this.b;
        switch (i2) {
            case 0:
                return CpBands.lambda$writeCpSignature$3(arrayList, i);
            case 1:
                return CpBands.lambda$writeCpUtf8$4(arrayList, i);
            default:
                return CpBands.lambda$writeCpUtf8$5(arrayList, i);
        }
    }
}
