package androidx.lifecycle;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
class ReflectiveGenericLifecycleObserver implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f1663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f1664b;

    public ReflectiveGenericLifecycleObserver(t tVar) {
        this.f1663a = tVar;
        d dVar = d.f1688c;
        Class<?> cls = tVar.getClass();
        b bVar = (b) dVar.f1689a.get(cls);
        this.f1664b = bVar == null ? dVar.a(cls, null) : bVar;
    }

    @Override // androidx.lifecycle.s
    public final void a(u uVar, m mVar) {
        HashMap map = this.f1664b.f1684a;
        List list = (List) map.get(mVar);
        t tVar = this.f1663a;
        b.a(list, uVar, mVar, tVar);
        b.a((List) map.get(m.ON_ANY), uVar, mVar, tVar);
    }
}
