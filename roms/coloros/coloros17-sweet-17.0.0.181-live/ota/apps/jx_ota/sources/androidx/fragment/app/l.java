package androidx.fragment.app;

import android.animation.Animator;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.fragment.R$id;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f1706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f1707b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public boolean d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1708e = false;

    public l(ViewGroup viewGroup) {
        this.f1706a = viewGroup;
    }

    public static l f(ViewGroup viewGroup, e0 e0Var) {
        int i9 = R$id.special_effects_controller_view_tag;
        Object tag = viewGroup.getTag(i9);
        if (tag instanceof l) {
            return (l) tag;
        }
        e0Var.getClass();
        l lVar = new l(viewGroup);
        viewGroup.setTag(i9, lVar);
        return lVar;
    }

    public final void a(SpecialEffectsController$Operation$State specialEffectsController$Operation$State, SpecialEffectsController$Operation$LifecycleImpact specialEffectsController$Operation$LifecycleImpact, p0 p0Var) {
        synchronized (this.f1707b) {
            try {
                androidx.core.os.b bVar = new androidx.core.os.b();
                w0 w0VarD = d(p0Var.c);
                if (w0VarD != null) {
                    w0VarD.c(specialEffectsController$Operation$State, specialEffectsController$Operation$LifecycleImpact);
                    return;
                }
                w0 w0Var = new w0(specialEffectsController$Operation$State, specialEffectsController$Operation$LifecycleImpact, p0Var, bVar);
                this.f1707b.add(w0Var);
                w0Var.d.add(new u0(this, w0Var, 0));
                w0Var.d.add(new u0(this, w0Var, 1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(ArrayList arrayList, boolean z10) {
        int i9;
        boolean z11;
        SpecialEffectsController$Operation$State specialEffectsController$Operation$State;
        y yVarO;
        Iterator it = arrayList.iterator();
        w0 w0Var = null;
        w0 w0Var2 = null;
        while (true) {
            i9 = 2;
            if (!it.hasNext()) {
                break;
            }
            w0 w0Var3 = (w0) it.next();
            SpecialEffectsController$Operation$State specialEffectsController$Operation$StateFrom = SpecialEffectsController$Operation$State.from(w0Var3.c.L);
            int i10 = c.f1655a[w0Var3.f1778a.ordinal()];
            if (i10 == 1 || i10 == 2 || i10 == 3) {
                if (specialEffectsController$Operation$StateFrom == SpecialEffectsController$Operation$State.VISIBLE && w0Var == null) {
                    w0Var = w0Var3;
                }
            } else if (i10 == 4 && specialEffectsController$Operation$StateFrom != SpecialEffectsController$Operation$State.VISIBLE) {
                w0Var2 = w0Var3;
            }
        }
        ArrayList<j> arrayList2 = new ArrayList();
        ArrayList<k> arrayList3 = new ArrayList();
        ArrayList<w0> arrayList4 = new ArrayList(arrayList);
        Iterator it2 = arrayList.iterator();
        while (true) {
            z11 = false;
            if (!it2.hasNext()) {
                break;
            }
            w0 w0Var4 = (w0) it2.next();
            androidx.core.os.b bVar = new androidx.core.os.b();
            w0Var4.d();
            HashSet hashSet = w0Var4.f1780e;
            hashSet.add(bVar);
            j jVar = new j(w0Var4, bVar);
            jVar.f1679f = false;
            jVar.f1678e = z10;
            arrayList2.add(jVar);
            androidx.core.os.b bVar2 = new androidx.core.os.b();
            w0Var4.d();
            hashSet.add(bVar2);
            if (!z10 ? w0Var4 == w0Var2 : w0Var4 == w0Var) {
                z11 = true;
            }
            k kVar = new k(w0Var4, bVar2);
            SpecialEffectsController$Operation$State specialEffectsController$Operation$State2 = w0Var4.f1778a;
            SpecialEffectsController$Operation$State specialEffectsController$Operation$State3 = SpecialEffectsController$Operation$State.VISIBLE;
            u uVar = w0Var4.c;
            if (specialEffectsController$Operation$State2 == specialEffectsController$Operation$State3) {
                if (z10) {
                    uVar.getClass();
                } else {
                    uVar.getClass();
                }
                if (z10) {
                    uVar.getClass();
                } else {
                    uVar.getClass();
                }
            } else if (z10) {
                uVar.getClass();
            } else {
                uVar.getClass();
            }
            if (z11) {
                if (z10) {
                    uVar.getClass();
                } else {
                    uVar.getClass();
                }
            }
            arrayList3.add(kVar);
            w0Var4.d.add(new d(this, arrayList4, w0Var4));
        }
        HashMap map = new HashMap();
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            w0 w0Var5 = (w0) ((k) it3.next()).f376a;
            if (SpecialEffectsController$Operation$State.from(w0Var5.c.L) != w0Var5.f1778a) {
                SpecialEffectsController$Operation$State specialEffectsController$Operation$State4 = SpecialEffectsController$Operation$State.VISIBLE;
            }
        }
        for (k kVar2 : arrayList3) {
            map.put((w0) kVar2.f376a, Boolean.FALSE);
            kVar2.b();
        }
        boolean zContainsValue = map.containsValue(Boolean.TRUE);
        ViewGroup viewGroup = this.f1706a;
        Context context = viewGroup.getContext();
        ArrayList<j> arrayList5 = new ArrayList();
        boolean z12 = false;
        for (j jVar2 : arrayList2) {
            w0 w0Var6 = (w0) jVar2.f376a;
            SpecialEffectsController$Operation$State specialEffectsController$Operation$StateFrom2 = SpecialEffectsController$Operation$State.from(w0Var6.c.L);
            SpecialEffectsController$Operation$State specialEffectsController$Operation$State5 = w0Var6.f1778a;
            if (specialEffectsController$Operation$StateFrom2 == specialEffectsController$Operation$State5 || (!(specialEffectsController$Operation$StateFrom2 == (specialEffectsController$Operation$State = SpecialEffectsController$Operation$State.VISIBLE) || specialEffectsController$Operation$State5 == specialEffectsController$Operation$State) || (yVarO = jVar2.o(context)) == null)) {
                jVar2.b();
            } else {
                Animator animator = (Animator) yVarO.f1790b;
                if (animator == null) {
                    arrayList5.add(jVar2);
                } else {
                    w0 w0Var7 = (w0) jVar2.f376a;
                    boolean zEquals = Boolean.TRUE.equals(map.get(w0Var7));
                    u uVar2 = w0Var7.c;
                    if (zEquals) {
                        if (Log.isLoggable("FragmentManager", i9)) {
                            Log.v("FragmentManager", "Ignoring Animator set on " + uVar2 + " as this Fragment was involved in a Transition.");
                        }
                        jVar2.b();
                    } else {
                        boolean z13 = w0Var7.f1778a == SpecialEffectsController$Operation$State.GONE ? true : z11;
                        if (z13) {
                            arrayList4.remove(w0Var7);
                        }
                        View view = uVar2.L;
                        viewGroup.startViewTransition(view);
                        animator.addListener(new e(viewGroup, view, z13, w0Var7, jVar2));
                        animator.setTarget(view);
                        animator.start();
                        ((androidx.core.os.b) jVar2.f377b).a(new f(animator, 0));
                        i9 = 2;
                        z12 = true;
                    }
                    z11 = false;
                }
            }
            i9 = 2;
            z11 = false;
        }
        for (j jVar3 : arrayList5) {
            w0 w0Var8 = (w0) jVar3.f376a;
            u uVar3 = w0Var8.c;
            if (zContainsValue) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + uVar3 + " as Animations cannot run alongside Transitions.");
                }
                jVar3.b();
            } else if (z12) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + uVar3 + " as Animations cannot run alongside Animators.");
                }
                jVar3.b();
            } else {
                View view2 = uVar3.L;
                y yVarO2 = jVar3.o(context);
                yVarO2.getClass();
                Animation animation = (Animation) yVarO2.f1789a;
                animation.getClass();
                if (w0Var8.f1778a != SpecialEffectsController$Operation$State.REMOVED) {
                    view2.startAnimation(animation);
                    jVar3.b();
                } else {
                    viewGroup.startViewTransition(view2);
                    z zVar = new z(animation, viewGroup, view2);
                    zVar.setAnimationListener(new h(view2, viewGroup, jVar3));
                    view2.startAnimation(zVar);
                }
                ((androidx.core.os.b) jVar3.f377b).a(new i(view2, viewGroup, jVar3));
            }
        }
        for (w0 w0Var9 : arrayList4) {
            w0Var9.f1778a.applyState(w0Var9.c.L);
        }
        arrayList4.clear();
    }

    public final void c() {
        if (this.f1708e) {
            return;
        }
        ViewGroup viewGroup = this.f1706a;
        WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
        if (!androidx.core.view.h0.b(viewGroup)) {
            e();
            this.d = false;
            return;
        }
        synchronized (this.f1707b) {
            try {
                if (!this.f1707b.isEmpty()) {
                    ArrayList<w0> arrayList = new ArrayList(this.c);
                    this.c.clear();
                    for (w0 w0Var : arrayList) {
                        if (Log.isLoggable("FragmentManager", 2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + w0Var);
                        }
                        w0Var.a();
                        if (!w0Var.f1782g) {
                            this.c.add(w0Var);
                        }
                    }
                    g();
                    ArrayList arrayList2 = new ArrayList(this.f1707b);
                    this.f1707b.clear();
                    this.c.addAll(arrayList2);
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        ((w0) it.next()).d();
                    }
                    b(arrayList2, this.d);
                    this.d = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final w0 d(u uVar) {
        for (w0 w0Var : this.f1707b) {
            if (w0Var.c.equals(uVar) && !w0Var.f1781f) {
                return w0Var;
            }
        }
        return null;
    }

    public final void e() {
        ViewGroup viewGroup = this.f1706a;
        WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
        boolean zB = androidx.core.view.h0.b(viewGroup);
        synchronized (this.f1707b) {
            try {
                g();
                Iterator it = this.f1707b.iterator();
                while (it.hasNext()) {
                    ((w0) it.next()).d();
                }
                for (w0 w0Var : new ArrayList(this.c)) {
                    if (Log.isLoggable("FragmentManager", 2)) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("SpecialEffectsController: ");
                        sb2.append(zB ? "" : "Container " + this.f1706a + " is not attached to window. ");
                        sb2.append("Cancelling running operation ");
                        sb2.append(w0Var);
                        Log.v("FragmentManager", sb2.toString());
                    }
                    w0Var.a();
                }
                for (w0 w0Var2 : new ArrayList(this.f1707b)) {
                    if (Log.isLoggable("FragmentManager", 2)) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("SpecialEffectsController: ");
                        sb3.append(zB ? "" : "Container " + this.f1706a + " is not attached to window. ");
                        sb3.append("Cancelling pending operation ");
                        sb3.append(w0Var2);
                        Log.v("FragmentManager", sb3.toString());
                    }
                    w0Var2.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g() {
        for (w0 w0Var : this.f1707b) {
            if (w0Var.f1779b == SpecialEffectsController$Operation$LifecycleImpact.ADDING) {
                w0Var.c(SpecialEffectsController$Operation$State.from(w0Var.c.V().getVisibility()), SpecialEffectsController$Operation$LifecycleImpact.NONE);
            }
        }
    }
}
