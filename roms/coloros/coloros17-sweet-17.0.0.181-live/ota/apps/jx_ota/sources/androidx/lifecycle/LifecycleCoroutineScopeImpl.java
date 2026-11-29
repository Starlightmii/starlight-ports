package androidx.lifecycle;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/lifecycle/LifecycleCoroutineScopeImpl;", "Landroidx/lifecycle/t;", "Landroidx/lifecycle/w;", "lifecycle-runtime-ktx_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LifecycleCoroutineScopeImpl extends t implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f1798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlin.coroutines.i f1799b;

    public LifecycleCoroutineScopeImpl(r rVar, kotlin.coroutines.i coroutineContext) {
        kotlin.jvm.internal.j.g(coroutineContext, "coroutineContext");
        this.f1798a = rVar;
        this.f1799b = coroutineContext;
        if (((b0) rVar).c == Lifecycle$State.DESTROYED) {
            kotlinx.coroutines.a0.c(coroutineContext, null);
        }
    }

    @Override // kotlinx.coroutines.y
    /* JADX INFO: renamed from: g, reason: from getter */
    public final kotlin.coroutines.i getF1799b() {
        return this.f1799b;
    }

    @Override // androidx.lifecycle.w
    public final void onStateChanged(y yVar, Lifecycle$Event lifecycle$Event) {
        r rVar = this.f1798a;
        if (((b0) rVar).c.compareTo(Lifecycle$State.DESTROYED) <= 0) {
            rVar.b(this);
            kotlinx.coroutines.a0.c(this.f1799b, null);
        }
    }
}
