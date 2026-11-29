package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public final class i implements kotlinx.coroutines.h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g0 f1835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k0 f1836b;
    public boolean c;

    public i(g0 source, k0 mediator) {
        kotlin.jvm.internal.j.g(source, "source");
        kotlin.jvm.internal.j.g(mediator, "mediator");
        this.f1835a = source;
        this.f1836b = mediator;
    }

    @Override // kotlinx.coroutines.h0
    public final void dispose() {
        ag.e eVar = kotlinx.coroutines.g0.f11138a;
        kotlinx.coroutines.a0.p(kotlinx.coroutines.a0.a(((xf.d) kotlinx.coroutines.internal.l.f11177a).f13620f), null, null, new EmittedSource$dispose$1(this, null), 3);
    }
}
