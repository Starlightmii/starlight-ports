package defpackage;

import java.util.Iterator;
import java.util.function.IntFunction;
import org.apache.commons.compress.harmony.unpack200.MetadataBandGroup;
import org.apache.commons.compress.harmony.unpack200.bytecode.CPUTF8;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ua implements IntFunction {
    public /* synthetic */ MetadataBandGroup a;
    public /* synthetic */ CPUTF8[] b;
    public /* synthetic */ int[] c;
    public /* synthetic */ Iterator d;

    @Override // java.util.function.IntFunction
    public final Object apply(int i) {
        return this.a.lambda$getAttribute$0(this.b, this.c, this.d, i);
    }
}
