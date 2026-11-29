package androidx.lifecycle;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
class ReflectiveGenericLifecycleObserver implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f1802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f1803b;

    public ReflectiveGenericLifecycleObserver(x xVar) {
        this.f1802a = xVar;
        d dVar = d.c;
        Class<?> cls = xVar.getClass();
        b bVar = (b) dVar.f1825a.get(cls);
        this.f1803b = bVar == null ? dVar.a(cls, null) : bVar;
    }

    @Override // androidx.lifecycle.w
    public final void onStateChanged(y yVar, Lifecycle$Event lifecycle$Event) {
        HashMap map = this.f1803b.f1813a;
        List list = (List) map.get(lifecycle$Event);
        x xVar = this.f1802a;
        b.a(list, yVar, lifecycle$Event, xVar);
        b.a((List) map.get(Lifecycle$Event.ON_ANY), yVar, lifecycle$Event, xVar);
    }
}
