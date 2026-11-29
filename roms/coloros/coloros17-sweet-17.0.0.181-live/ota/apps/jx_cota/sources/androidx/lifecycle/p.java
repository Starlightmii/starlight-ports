package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public final class p extends ca.i implements ja.p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f1727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LifecycleCoroutineScopeImpl f1728c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImpl, aa.f fVar) {
        super(fVar);
        this.f1728c = lifecycleCoroutineScopeImpl;
    }

    @Override // ca.a
    public final aa.f create(Object obj, aa.f fVar) {
        p pVar = new p(this.f1728c, fVar);
        pVar.f1727b = obj;
        return pVar;
    }

    @Override // ja.p
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        p pVar = (p) create((ta.r) obj, (aa.f) obj2);
        w9.k kVar = w9.k.f10214a;
        pVar.invokeSuspend(kVar);
        return kVar;
    }

    @Override // ca.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        ra.i.n(obj);
        ta.r rVar = (ta.r) this.f1727b;
        LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImpl = this.f1728c;
        o oVar = lifecycleCoroutineScopeImpl.f1661a;
        if (((w) oVar).d.compareTo(n.f1716b) >= 0) {
            oVar.a(lifecycleCoroutineScopeImpl);
        } else {
            ta.t.a(rVar.c(), null);
        }
        return w9.k.f10214a;
    }
}
