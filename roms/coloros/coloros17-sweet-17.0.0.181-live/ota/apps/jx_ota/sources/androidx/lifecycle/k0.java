package androidx.lifecycle;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class k0 extends l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i.f f1840a = new i.f();

    public final void b(g0 g0Var, m0 m0Var) {
        if (g0Var == null) {
            throw new NullPointerException("source cannot be null");
        }
        j0 j0Var = new j0(g0Var, m0Var);
        j0 j0Var2 = (j0) this.f1840a.b(g0Var, j0Var);
        if (j0Var2 != null && j0Var2.f1838b != m0Var) {
            throw new IllegalArgumentException("This source was already added with the different observer");
        }
        if (j0Var2 == null && hasActiveObservers()) {
            g0Var.observeForever(j0Var);
        }
    }

    public final void c(g0 g0Var) {
        j0 j0Var = (j0) this.f1840a.h(g0Var);
        if (j0Var != null) {
            j0Var.f1837a.removeObserver(j0Var);
        }
    }

    @Override // androidx.lifecycle.g0
    public final void onActive() {
        Iterator it = this.f1840a.iterator();
        while (true) {
            i.b bVar = (i.b) it;
            if (!bVar.hasNext()) {
                return;
            }
            j0 j0Var = (j0) ((Map.Entry) bVar.next()).getValue();
            j0Var.f1837a.observeForever(j0Var);
        }
    }

    @Override // androidx.lifecycle.g0
    public final void onInactive() {
        Iterator it = this.f1840a.iterator();
        while (true) {
            i.b bVar = (i.b) it;
            if (!bVar.hasNext()) {
                return;
            }
            j0 j0Var = (j0) ((Map.Entry) bVar.next()).getValue();
            j0Var.f1837a.removeObserver(j0Var);
        }
    }
}
