package defpackage;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class uf extends xf {
    public /* synthetic */ Method b;
    public /* synthetic */ int c;

    @Override // defpackage.xf
    public final Object a(Class cls) {
        String strF = i1.f(cls);
        if (strF == null) {
            return this.b.invoke(null, cls, Integer.valueOf(this.c));
        }
        throw new AssertionError("UnsafeAllocator is used for non-instantiable type: ".concat(strF));
    }
}
