package defpackage;

import java.lang.reflect.Constructor;
import java.util.function.Supplier;
import org.apache.commons.compress.archivers.zip.ExtraFieldUtils;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u6 implements Supplier {
    public /* synthetic */ Constructor a;
    public /* synthetic */ Class b;

    @Override // java.util.function.Supplier
    public final Object get() {
        return ExtraFieldUtils.lambda$register$0(this.a, this.b);
    }
}
