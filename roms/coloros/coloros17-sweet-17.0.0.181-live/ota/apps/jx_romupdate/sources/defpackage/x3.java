package defpackage;

import java.util.List;
import java.util.function.IntUnaryOperator;
import org.apache.commons.compress.harmony.unpack200.AttributeLayout;
import org.apache.commons.compress.harmony.unpack200.ClassBands;
import org.apache.commons.compress.harmony.unpack200.bytecode.BCIRenumberedAttribute;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x3 implements IntUnaryOperator {
    public final /* synthetic */ int a;
    public /* synthetic */ Object b;
    public /* synthetic */ Object c;

    public /* synthetic */ x3(int i) {
        this.a = i;
    }

    @Override // java.util.function.IntUnaryOperator
    public final int applyAsInt(int i) {
        switch (this.a) {
            case 0:
                return BCIRenumberedAttribute.lambda$renumber$0((List) this.b, (int[]) this.c, i);
            default:
                return ((ClassBands) this.b).lambda$parseMethodMetadataBands$2((AttributeLayout[]) this.c, i);
        }
    }
}
