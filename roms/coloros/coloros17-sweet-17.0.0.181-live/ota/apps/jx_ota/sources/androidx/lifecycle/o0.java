package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public final class o0 extends kotlinx.coroutines.u {
    public final h c = new h();

    @Override // kotlinx.coroutines.u
    public final void g(kotlin.coroutines.i context, Runnable block) {
        kotlin.jvm.internal.j.g(context, "context");
        kotlin.jvm.internal.j.g(block, "block");
        h hVar = this.c;
        hVar.getClass();
        ag.e eVar = kotlinx.coroutines.g0.f11138a;
        xf.d dVar = ((xf.d) kotlinx.coroutines.internal.l.f11177a).f13620f;
        if (!dVar.k(context)) {
            if (!(hVar.f1834b || !hVar.f1833a)) {
                if (!hVar.d.offer(block)) {
                    throw new IllegalStateException("cannot enqueue any more runnables");
                }
                hVar.a();
                return;
            }
        }
        dVar.g(context, new androidx.appcompat.app.l0(1, hVar, block));
    }

    @Override // kotlinx.coroutines.u
    public final boolean k(kotlin.coroutines.i context) {
        kotlin.jvm.internal.j.g(context, "context");
        ag.e eVar = kotlinx.coroutines.g0.f11138a;
        if (((xf.d) kotlinx.coroutines.internal.l.f11177a).f13620f.k(context)) {
            return true;
        }
        h hVar = this.c;
        return !(hVar.f1834b || !hVar.f1833a);
    }
}
