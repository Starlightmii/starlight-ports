package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class i implements androidx.core.os.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1677b;
    public Object c;

    public i() {
        this.f1676a = new ArrayList();
        this.f1677b = new HashMap();
    }

    @Override // androidx.core.os.a
    public void a() {
        View view = (View) this.f1676a;
        view.clearAnimation();
        ((ViewGroup) this.f1677b).endViewTransition(view);
        ((j) this.c).b();
    }

    public void b(u uVar) {
        if (((ArrayList) this.f1676a).contains(uVar)) {
            throw new IllegalStateException("Fragment already added: " + uVar);
        }
        synchronized (((ArrayList) this.f1676a)) {
            ((ArrayList) this.f1676a).add(uVar);
        }
        uVar.f1763p = true;
    }

    public u c(String str) {
        p0 p0Var = (p0) ((HashMap) this.f1677b).get(str);
        if (p0Var != null) {
            return p0Var.c;
        }
        return null;
    }

    public u d(String str) {
        for (p0 p0Var : ((HashMap) this.f1677b).values()) {
            if (p0Var != null) {
                u uVarD = p0Var.c;
                if (!str.equals(uVarD.f1757e)) {
                    uVarD = uVarD.f1771z.c.d(str);
                }
                if (uVarD != null) {
                    return uVarD;
                }
            }
        }
        return null;
    }

    public ArrayList e() {
        ArrayList arrayList = new ArrayList();
        for (p0 p0Var : ((HashMap) this.f1677b).values()) {
            if (p0Var != null) {
                arrayList.add(p0Var);
            }
        }
        return arrayList;
    }

    public List f() {
        ArrayList arrayList;
        if (((ArrayList) this.f1676a).isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (((ArrayList) this.f1676a)) {
            arrayList = new ArrayList((ArrayList) this.f1676a);
        }
        return arrayList;
    }

    public void g(p0 p0Var) {
        u uVar = p0Var.c;
        String str = uVar.f1757e;
        HashMap map = (HashMap) this.f1677b;
        if (map.get(str) != null) {
            return;
        }
        map.put(uVar.f1757e, p0Var);
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Added fragment to active set " + uVar);
        }
    }

    public void h(p0 p0Var) {
        u uVar = p0Var.c;
        if (uVar.G) {
            ((l0) this.c).b(uVar);
        }
        if (((p0) ((HashMap) this.f1677b).put(uVar.f1757e, null)) != null && Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + uVar);
        }
    }

    public i(View view, ViewGroup viewGroup, j jVar) {
        this.f1676a = view;
        this.f1677b = viewGroup;
        this.c = jVar;
    }
}
