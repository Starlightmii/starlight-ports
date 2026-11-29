package r8;

import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public final class k0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f8569b = x1.j.k(b0.d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f8570a = new LinkedHashSet();

    public final void a(int i7) {
        Iterator it = this.f8570a.iterator();
        while (it.hasNext()) {
            ((j0) it.next()).a(i7);
        }
    }

    public final void b(j0 j0Var) {
        ka.i.e(j0Var, "observer");
        this.f8570a.remove(j0Var);
    }
}
