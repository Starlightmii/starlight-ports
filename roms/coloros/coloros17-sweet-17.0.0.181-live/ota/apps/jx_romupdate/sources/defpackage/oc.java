package defpackage;

import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class oc extends nc {
    public jb b;

    @Override // defpackage.nc
    public final Object d() {
        return this.b.d();
    }

    @Override // defpackage.nc
    public final Object e(Object obj) {
        return obj;
    }

    @Override // defpackage.nc
    public final void f(Object obj, v8 v8Var, mc mcVar) throws IllegalAccessException {
        Field field = mcVar.b;
        Object objB = mcVar.h.b(v8Var);
        if (objB == null && mcVar.k) {
            return;
        }
        if (mcVar.l) {
            throw new q8("Cannot set value of 'static final' ".concat(lc.d(field, false)));
        }
        field.set(obj, objB);
    }
}
