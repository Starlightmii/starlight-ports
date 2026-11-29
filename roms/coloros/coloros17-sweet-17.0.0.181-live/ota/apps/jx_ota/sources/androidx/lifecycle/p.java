package androidx.lifecycle;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public final class p implements androidx.p001savedstate.a {
    public final void a(androidx.p001savedstate.c cVar) {
        Object obj;
        boolean z10;
        y0 y0VarQ = ((z0) cVar).Q();
        androidx.appcompat.widget.b0 b0VarB = cVar.b();
        y0VarQ.getClass();
        Iterator it = new HashSet(y0VarQ.f1862a.keySet()).iterator();
        while (it.hasNext()) {
            w0 w0Var = (w0) y0VarQ.f1862a.get((String) it.next());
            r lifecycle = cVar.getLifecycle();
            HashMap map = w0Var.f1858a;
            if (map == null) {
                obj = null;
            } else {
                synchronized (map) {
                    obj = w0Var.f1858a.get("androidx.lifecycle.savedstate.vm.tag");
                }
            }
            SavedStateHandleController savedStateHandleController = (SavedStateHandleController) obj;
            if (savedStateHandleController != null && !(z10 = savedStateHandleController.f1810a)) {
                if (z10) {
                    throw new IllegalStateException("Already attached to lifecycleOwner");
                }
                savedStateHandleController.f1810a = true;
                lifecycle.a(savedStateHandleController);
                throw null;
            }
        }
        if (new HashSet(y0VarQ.f1862a.keySet()).isEmpty()) {
            return;
        }
        if (!b0VarB.f700e) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        androidx.appcompat.app.k kVar = (androidx.appcompat.app.k) b0VarB.f699b;
        if (kVar == null) {
            kVar = new androidx.appcompat.app.k(b0VarB);
        }
        b0VarB.f699b = kVar;
        try {
            p.class.getDeclaredConstructor(null);
            androidx.appcompat.app.k kVar2 = (androidx.appcompat.app.k) b0VarB.f699b;
            if (kVar2 != null) {
                ((LinkedHashSet) kVar2.f482b).add(p.class.getName());
            }
        } catch (NoSuchMethodException e3) {
            throw new IllegalArgumentException("Class " + p.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e3);
        }
    }
}
