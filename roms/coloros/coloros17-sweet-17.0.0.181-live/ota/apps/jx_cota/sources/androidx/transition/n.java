package androidx.transition;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.g1;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class n extends g1 {
    public static boolean s(u uVar) {
        return (g1.h(uVar.getTargetIds()) && g1.h(uVar.getTargetNames()) && g1.h(uVar.getTargetTypes())) ? false : true;
    }

    @Override // androidx.fragment.app.g1
    public final void a(View view, Object obj) {
        ((u) obj).addTarget(view);
    }

    @Override // androidx.fragment.app.g1
    public final void b(Object obj, ArrayList arrayList) {
        u uVar = (u) obj;
        if (uVar == null) {
            return;
        }
        int i7 = 0;
        if (uVar instanceof a0) {
            a0 a0Var = (a0) uVar;
            int size = a0Var.f2146a.size();
            while (i7 < size) {
                b((i7 < 0 || i7 >= a0Var.f2146a.size()) ? null : (u) a0Var.f2146a.get(i7), arrayList);
                i7++;
            }
            return;
        }
        if (s(uVar) || !g1.h(uVar.getTargets())) {
            return;
        }
        int size2 = arrayList.size();
        while (i7 < size2) {
            uVar.addTarget((View) arrayList.get(i7));
            i7++;
        }
    }

    @Override // androidx.fragment.app.g1
    public final void c(ViewGroup viewGroup, Object obj) {
        y.a(viewGroup, (u) obj);
    }

    @Override // androidx.fragment.app.g1
    public final boolean e(Object obj) {
        return obj instanceof u;
    }

    @Override // androidx.fragment.app.g1
    public final Object f(Object obj) {
        if (obj != null) {
            return ((u) obj).mo0clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.g1
    public final Object i(Object obj, Object obj2, Object obj3) {
        u uVar = (u) obj;
        u uVar2 = (u) obj2;
        u uVar3 = (u) obj3;
        if (uVar != null && uVar2 != null) {
            a0 a0Var = new a0();
            a0Var.e(uVar);
            a0Var.e(uVar2);
            a0Var.h(1);
            uVar = a0Var;
        } else if (uVar == null) {
            uVar = uVar2 != null ? uVar2 : null;
        }
        if (uVar3 == null) {
            return uVar;
        }
        a0 a0Var2 = new a0();
        if (uVar != null) {
            a0Var2.e(uVar);
        }
        a0Var2.e(uVar3);
        return a0Var2;
    }

    @Override // androidx.fragment.app.g1
    public final Object j(Object obj, Object obj2) {
        a0 a0Var = new a0();
        if (obj != null) {
            a0Var.e((u) obj);
        }
        a0Var.e((u) obj2);
        return a0Var;
    }

    @Override // androidx.fragment.app.g1
    public final void k(Object obj, View view, ArrayList arrayList) {
        ((u) obj).addListener(new k(view, arrayList));
    }

    @Override // androidx.fragment.app.g1
    public final void l(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2) {
        ((u) obj).addListener(new l(this, obj2, arrayList, obj3, arrayList2));
    }

    @Override // androidx.fragment.app.g1
    public final void m(View view, Object obj) {
        if (view != null) {
            Rect rect = new Rect();
            g1.g(view, rect);
            ((u) obj).setEpicenterCallback(new j(0, rect));
        }
    }

    @Override // androidx.fragment.app.g1
    public final void n(Object obj, Rect rect) {
        ((u) obj).setEpicenterCallback(new j(1, rect));
    }

    @Override // androidx.fragment.app.g1
    public final void o(Object obj, e0.e eVar, androidx.fragment.app.i iVar) {
        u uVar = (u) obj;
        eVar.a(new r7.c(uVar));
        uVar.addListener(new m(iVar));
    }

    @Override // androidx.fragment.app.g1
    public final void p(Object obj, View view, ArrayList arrayList) {
        a0 a0Var = (a0) obj;
        List<View> targets = a0Var.getTargets();
        targets.clear();
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            g1.d((View) arrayList.get(i7), targets);
        }
        targets.add(view);
        arrayList.add(view);
        b(a0Var, arrayList);
    }

    @Override // androidx.fragment.app.g1
    public final void q(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        a0 a0Var = (a0) obj;
        if (a0Var != null) {
            a0Var.getTargets().clear();
            a0Var.getTargets().addAll(arrayList2);
            t(a0Var, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.g1
    public final Object r(Object obj) {
        if (obj == null) {
            return null;
        }
        a0 a0Var = new a0();
        a0Var.e((u) obj);
        return a0Var;
    }

    public final void t(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        u uVar = (u) obj;
        int i7 = 0;
        if (uVar instanceof a0) {
            a0 a0Var = (a0) uVar;
            int size = a0Var.f2146a.size();
            while (i7 < size) {
                t((i7 < 0 || i7 >= a0Var.f2146a.size()) ? null : (u) a0Var.f2146a.get(i7), arrayList, arrayList2);
                i7++;
            }
            return;
        }
        if (s(uVar)) {
            return;
        }
        List<View> targets = uVar.getTargets();
        if (targets.size() == arrayList.size() && targets.containsAll(arrayList)) {
            int size2 = arrayList2 == null ? 0 : arrayList2.size();
            while (i7 < size2) {
                uVar.addTarget((View) arrayList2.get(i7));
                i7++;
            }
            for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                uVar.removeTarget((View) arrayList.get(size3));
            }
        }
    }
}
