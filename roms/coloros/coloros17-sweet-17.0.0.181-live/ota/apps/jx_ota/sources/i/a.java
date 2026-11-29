package i;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a extends f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f9731e = new HashMap();

    @Override // i.f
    public final c a(Object obj) {
        return (c) this.f9731e.get(obj);
    }

    @Override // i.f
    public final Object b(Object obj, Object obj2) {
        c cVarA = a(obj);
        if (cVarA != null) {
            return cVarA.f9735b;
        }
        HashMap map = this.f9731e;
        c cVar = new c(obj, obj2);
        this.d++;
        c cVar2 = this.f9739b;
        if (cVar2 == null) {
            this.f9738a = cVar;
            this.f9739b = cVar;
        } else {
            cVar2.c = cVar;
            cVar.d = cVar2;
            this.f9739b = cVar;
        }
        map.put(obj, cVar);
        return null;
    }

    @Override // i.f
    public final Object h(Object obj) {
        Object objH = super.h(obj);
        this.f9731e.remove(obj);
        return objH;
    }
}
