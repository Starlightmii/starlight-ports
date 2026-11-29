package androidx.fragment.app;

import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.R$id;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.y0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.UUID;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f1720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f1721b;
    public final u c;
    public boolean d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1722e = -1;

    public p0(y yVar, i iVar, u uVar) {
        this.f1720a = yVar;
        this.f1721b = iVar;
        this.c = uVar;
    }

    public final void a() {
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        u uVar = this.c;
        if (zIsLoggable) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + uVar);
        }
        Bundle bundle = uVar.f1756b;
        uVar.f1771z.J();
        uVar.f1755a = 3;
        uVar.J = false;
        uVar.t();
        if (!uVar.J) {
            throw new SuperNotCalledException("Fragment " + uVar + " did not call through to super.onActivityCreated()");
        }
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + uVar);
        }
        View view = uVar.L;
        if (view != null) {
            Bundle bundle2 = uVar.f1756b;
            SparseArray<Parcelable> sparseArray = uVar.c;
            if (sparseArray != null) {
                view.restoreHierarchyState(sparseArray);
                uVar.c = null;
            }
            if (uVar.L != null) {
                uVar.T.c.d(uVar.d);
                uVar.d = null;
            }
            uVar.J = false;
            uVar.N(bundle2);
            if (!uVar.J) {
                throw new SuperNotCalledException("Fragment " + uVar + " did not call through to super.onViewStateRestored()");
            }
            if (uVar.L != null) {
                uVar.T.a(Lifecycle$Event.ON_CREATE);
            }
        }
        uVar.f1756b = null;
        k0 k0Var = uVar.f1771z;
        k0Var.f1704y = false;
        k0Var.f1705z = false;
        k0Var.F.f1712h = false;
        k0Var.p(4);
        this.f1720a.a(false);
    }

    public final void b() {
        View view;
        View view2;
        i iVar = this.f1721b;
        iVar.getClass();
        u uVar = this.c;
        ViewGroup viewGroup = uVar.K;
        int iIndexOfChild = -1;
        if (viewGroup != null) {
            ArrayList arrayList = (ArrayList) iVar.f1676a;
            int iIndexOf = arrayList.indexOf(uVar);
            for (int i9 = iIndexOf - 1; i9 >= 0; i9--) {
                u uVar2 = (u) arrayList.get(i9);
                if (uVar2.K == viewGroup && (view2 = uVar2.L) != null) {
                    iIndexOfChild = viewGroup.indexOfChild(view2) + 1;
                }
            }
            while (true) {
                iIndexOf++;
                if (iIndexOf >= arrayList.size()) {
                    break;
                }
                u uVar3 = (u) arrayList.get(iIndexOf);
                if (uVar3.K == viewGroup && (view = uVar3.L) != null) {
                    iIndexOfChild = viewGroup.indexOfChild(view);
                    break;
                }
            }
        }
        uVar.K.addView(uVar.L, iIndexOfChild);
    }

    public final void c() {
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        u uVar = this.c;
        if (zIsLoggable) {
            Log.d("FragmentManager", "moveto ATTACHED: " + uVar);
        }
        u uVar2 = uVar.f1759g;
        i iVar = this.f1721b;
        p0 p0Var = null;
        if (uVar2 != null) {
            p0 p0Var2 = (p0) ((HashMap) iVar.f1677b).get(uVar2.f1757e);
            if (p0Var2 == null) {
                throw new IllegalStateException("Fragment " + uVar + " declared target fragment " + uVar.f1759g + " that does not belong to this FragmentManager!");
            }
            uVar.f1760h = uVar.f1759g.f1757e;
            uVar.f1759g = null;
            p0Var = p0Var2;
        } else {
            String str = uVar.f1760h;
            if (str != null && (p0Var = (p0) ((HashMap) iVar.f1677b).get(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(uVar);
                sb2.append(" declared target fragment ");
                throw new IllegalStateException(androidx.view.e.p(sb2, uVar.f1760h, " that does not belong to this FragmentManager!"));
            }
        }
        if (p0Var != null) {
            p0Var.k();
        }
        k0 k0Var = uVar.x;
        uVar.f1770y = k0Var.f1694n;
        uVar.A = k0Var.f1696p;
        y yVar = this.f1720a;
        yVar.g(false);
        ArrayList arrayList = uVar.W;
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            throw androidx.view.e.e(it);
        }
        arrayList.clear();
        uVar.f1771z.b(uVar.f1770y, uVar.g(), uVar);
        uVar.f1755a = 0;
        uVar.J = false;
        uVar.x(uVar.f1770y.f1785j);
        if (!uVar.J) {
            throw new SuperNotCalledException("Fragment " + uVar + " did not call through to super.onAttach()");
        }
        Iterator it2 = uVar.x.f1692l.iterator();
        while (it2.hasNext()) {
            ((m0) it2.next()).a();
        }
        k0 k0Var2 = uVar.f1771z;
        k0Var2.f1704y = false;
        k0Var2.f1705z = false;
        k0Var2.F.f1712h = false;
        k0Var2.p(0);
        yVar.b(false);
    }

    public final int d() {
        u uVar = this.c;
        if (uVar.x == null) {
            return uVar.f1755a;
        }
        int iMin = this.f1722e;
        int i9 = o0.f1717a[uVar.R.ordinal()];
        if (i9 != 1) {
            if (i9 == 2) {
                iMin = Math.min(iMin, 5);
            } else if (i9 != 3) {
                iMin = i9 != 4 ? Math.min(iMin, -1) : Math.min(iMin, 0);
            } else {
                iMin = Math.min(iMin, 1);
            }
        }
        if (uVar.f1765s) {
            if (uVar.f1766t) {
                iMin = Math.max(this.f1722e, 2);
                View view = uVar.L;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = this.f1722e < 4 ? Math.min(iMin, uVar.f1755a) : Math.min(iMin, 1);
            }
        }
        if (!uVar.f1763p) {
            iMin = Math.min(iMin, 1);
        }
        ViewGroup viewGroup = uVar.K;
        SpecialEffectsController$Operation$LifecycleImpact specialEffectsController$Operation$LifecycleImpact = null;
        w0 w0Var = null;
        if (viewGroup != null) {
            l lVarF = l.f(viewGroup, uVar.m().D());
            lVarF.getClass();
            w0 w0VarD = lVarF.d(uVar);
            SpecialEffectsController$Operation$LifecycleImpact specialEffectsController$Operation$LifecycleImpact2 = w0VarD != null ? w0VarD.f1779b : null;
            for (w0 w0Var2 : lVarF.c) {
                if (w0Var2.c.equals(uVar) && !w0Var2.f1781f) {
                    w0Var = w0Var2;
                    break;
                }
            }
            specialEffectsController$Operation$LifecycleImpact = (w0Var == null || !(specialEffectsController$Operation$LifecycleImpact2 == null || specialEffectsController$Operation$LifecycleImpact2 == SpecialEffectsController$Operation$LifecycleImpact.NONE)) ? specialEffectsController$Operation$LifecycleImpact2 : w0Var.f1779b;
        }
        if (specialEffectsController$Operation$LifecycleImpact == SpecialEffectsController$Operation$LifecycleImpact.ADDING) {
            iMin = Math.min(iMin, 6);
        } else if (specialEffectsController$Operation$LifecycleImpact == SpecialEffectsController$Operation$LifecycleImpact.REMOVING) {
            iMin = Math.max(iMin, 3);
        } else if (uVar.f1764r) {
            iMin = uVar.f1769w > 0 ? Math.min(iMin, 1) : Math.min(iMin, -1);
        }
        if (uVar.M && uVar.f1755a < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + iMin + " for " + uVar);
        }
        return iMin;
    }

    public final void e() {
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        final u uVar = this.c;
        if (zIsLoggable) {
            Log.d("FragmentManager", "moveto CREATED: " + uVar);
        }
        if (uVar.Q) {
            uVar.W(uVar.f1756b);
            uVar.f1755a = 1;
            return;
        }
        y yVar = this.f1720a;
        yVar.h(false);
        Bundle bundle = uVar.f1756b;
        uVar.f1771z.J();
        uVar.f1755a = 1;
        uVar.J = false;
        uVar.S.a(new androidx.lifecycle.w() { // from class: androidx.fragment.app.Fragment$5
            @Override // androidx.lifecycle.w
            public final void onStateChanged(androidx.lifecycle.y yVar2, Lifecycle$Event lifecycle$Event) {
                View view;
                if (lifecycle$Event != Lifecycle$Event.ON_STOP || (view = uVar.L) == null) {
                    return;
                }
                view.cancelPendingInputEvents();
            }
        });
        uVar.V.d(bundle);
        uVar.z(bundle);
        uVar.Q = true;
        if (uVar.J) {
            uVar.S.e(Lifecycle$Event.ON_CREATE);
            yVar.c(false);
        } else {
            throw new SuperNotCalledException("Fragment " + uVar + " did not call through to super.onCreate()");
        }
    }

    public final void f() {
        String resourceName;
        u uVar = this.c;
        if (uVar.f1765s) {
            return;
        }
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + uVar);
        }
        LayoutInflater layoutInflaterF = uVar.F(uVar.f1756b);
        ViewGroup viewGroup = uVar.K;
        if (viewGroup == null) {
            int i9 = uVar.C;
            if (i9 == 0) {
                viewGroup = null;
            } else {
                if (i9 == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + uVar + " for a container view with no id");
                }
                viewGroup = (ViewGroup) uVar.x.f1695o.J(i9);
                if (viewGroup == null && !uVar.f1767u) {
                    try {
                        resourceName = uVar.n().getResourceName(uVar.C);
                    } catch (Resources.NotFoundException unused) {
                        resourceName = "unknown";
                    }
                    throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(uVar.C) + " (" + resourceName + ") for fragment " + uVar);
                }
            }
        }
        uVar.K = viewGroup;
        uVar.O(layoutInflaterF, viewGroup, uVar.f1756b);
        View view = uVar.L;
        if (view != null) {
            view.setSaveFromParentEnabled(false);
            uVar.L.setTag(R$id.fragment_container_view_tag, uVar);
            if (viewGroup != null) {
                b();
            }
            if (uVar.E) {
                uVar.L.setVisibility(8);
            }
            View view2 = uVar.L;
            WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
            if (androidx.core.view.h0.b(view2)) {
                androidx.core.view.i0.c(uVar.L);
            } else {
                View view3 = uVar.L;
                view3.addOnAttachStateChangeListener(new n0(view3));
            }
            uVar.M(uVar.L, uVar.f1756b);
            uVar.f1771z.p(2);
            this.f1720a.m(false);
            int visibility = uVar.L.getVisibility();
            uVar.h().f1749j = uVar.L.getAlpha();
            if (uVar.K != null && visibility == 0) {
                View viewFindFocus = uVar.L.findFocus();
                if (viewFindFocus != null) {
                    uVar.h().f1750k = viewFindFocus;
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + uVar);
                    }
                }
                uVar.L.setAlpha(0.0f);
            }
        }
        uVar.f1755a = 2;
    }

    public final void g() {
        u uVarC;
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        u uVar = this.c;
        if (zIsLoggable) {
            Log.d("FragmentManager", "movefrom CREATED: " + uVar);
        }
        boolean zIsChangingConfigurations = true;
        boolean z10 = uVar.f1764r && uVar.f1769w <= 0;
        i iVar = this.f1721b;
        if (!z10) {
            l0 l0Var = (l0) iVar.c;
            if (!((l0Var.c.containsKey(uVar.f1757e) && l0Var.f1710f) ? l0Var.f1711g : true)) {
                String str = uVar.f1760h;
                if (str != null && (uVarC = iVar.c(str)) != null && uVarC.G) {
                    uVar.f1759g = uVarC;
                }
                uVar.f1755a = 0;
                return;
            }
        }
        x xVar = uVar.f1770y;
        if (xVar != null) {
            zIsChangingConfigurations = ((l0) iVar.c).f1711g;
        } else {
            FragmentActivity fragmentActivity = xVar.f1785j;
            if (fragmentActivity != null) {
                zIsChangingConfigurations = true ^ fragmentActivity.isChangingConfigurations();
            }
        }
        if (z10 || zIsChangingConfigurations) {
            l0 l0Var2 = (l0) iVar.c;
            l0Var2.getClass();
            if (Log.isLoggable("FragmentManager", 3)) {
                Log.d("FragmentManager", "Clearing non-config state for " + uVar);
            }
            HashMap map = l0Var2.d;
            l0 l0Var3 = (l0) map.get(uVar.f1757e);
            if (l0Var3 != null) {
                l0Var3.a();
                map.remove(uVar.f1757e);
            }
            HashMap map2 = l0Var2.f1709e;
            y0 y0Var = (y0) map2.get(uVar.f1757e);
            if (y0Var != null) {
                y0Var.a();
                map2.remove(uVar.f1757e);
            }
        }
        uVar.f1771z.k();
        uVar.S.e(Lifecycle$Event.ON_DESTROY);
        uVar.f1755a = 0;
        uVar.J = false;
        uVar.Q = false;
        uVar.C();
        if (!uVar.J) {
            throw new SuperNotCalledException("Fragment " + uVar + " did not call through to super.onDestroy()");
        }
        this.f1720a.d(false);
        for (p0 p0Var : iVar.e()) {
            if (p0Var != null) {
                String str2 = uVar.f1757e;
                u uVar2 = p0Var.c;
                if (str2.equals(uVar2.f1760h)) {
                    uVar2.f1759g = uVar;
                    uVar2.f1760h = null;
                }
            }
        }
        String str3 = uVar.f1760h;
        if (str3 != null) {
            uVar.f1759g = iVar.c(str3);
        }
        iVar.h(this);
    }

    public final void h() {
        View view;
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        u uVar = this.c;
        if (zIsLoggable) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + uVar);
        }
        ViewGroup viewGroup = uVar.K;
        if (viewGroup != null && (view = uVar.L) != null) {
            viewGroup.removeView(view);
        }
        uVar.f1771z.p(1);
        if (uVar.L != null) {
            s0 s0Var = uVar.T;
            s0Var.c();
            if (s0Var.f1752b.c.isAtLeast(Lifecycle$State.CREATED)) {
                uVar.T.a(Lifecycle$Event.ON_DESTROY);
            }
        }
        uVar.f1755a = 1;
        uVar.J = false;
        uVar.D();
        if (!uVar.J) {
            throw new SuperNotCalledException("Fragment " + uVar + " did not call through to super.onDestroyView()");
        }
        k.k kVar = ((i0.a) new a8.d(uVar, uVar.Q()).c).c;
        if (kVar.c > 0) {
            kVar.f10578b[0].getClass();
            throw new ClassCastException();
        }
        uVar.f1768v = false;
        this.f1720a.n(false);
        uVar.K = null;
        uVar.L = null;
        uVar.T = null;
        uVar.U.setValue(null);
        uVar.f1766t = false;
    }

    public final void i() {
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        u uVar = this.c;
        if (zIsLoggable) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + uVar);
        }
        uVar.f1755a = -1;
        uVar.J = false;
        uVar.E();
        if (!uVar.J) {
            throw new SuperNotCalledException("Fragment " + uVar + " did not call through to super.onDetach()");
        }
        k0 k0Var = uVar.f1771z;
        if (!k0Var.A) {
            k0Var.k();
            uVar.f1771z = new k0();
        }
        this.f1720a.e(false);
        uVar.f1755a = -1;
        uVar.f1770y = null;
        uVar.A = null;
        uVar.x = null;
        if (!uVar.f1764r || uVar.f1769w > 0) {
            l0 l0Var = (l0) this.f1721b.c;
            boolean z10 = true;
            if (l0Var.c.containsKey(uVar.f1757e) && l0Var.f1710f) {
                z10 = l0Var.f1711g;
            }
            if (!z10) {
                return;
            }
        }
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "initState called for fragment: " + uVar);
        }
        uVar.S = new androidx.lifecycle.b0(uVar);
        uVar.V = new a5.g(uVar);
        uVar.f1757e = UUID.randomUUID().toString();
        uVar.f1763p = false;
        uVar.f1764r = false;
        uVar.f1765s = false;
        uVar.f1766t = false;
        uVar.f1767u = false;
        uVar.f1769w = 0;
        uVar.x = null;
        uVar.f1771z = new k0();
        uVar.f1770y = null;
        uVar.B = 0;
        uVar.C = 0;
        uVar.D = null;
        uVar.E = false;
        uVar.F = false;
    }

    public final void j() {
        u uVar = this.c;
        if (uVar.f1765s && uVar.f1766t && !uVar.f1768v) {
            if (Log.isLoggable("FragmentManager", 3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + uVar);
            }
            uVar.O(uVar.F(uVar.f1756b), null, uVar.f1756b);
            View view = uVar.L;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                uVar.L.setTag(R$id.fragment_container_view_tag, uVar);
                if (uVar.E) {
                    uVar.L.setVisibility(8);
                }
                uVar.M(uVar.L, uVar.f1756b);
                uVar.f1771z.p(2);
                this.f1720a.m(false);
                uVar.f1755a = 2;
            }
        }
    }

    public final void k() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        boolean z10 = this.d;
        u uVar = this.c;
        if (z10) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + uVar);
                return;
            }
            return;
        }
        try {
            this.d = true;
            while (true) {
                int iD = d();
                int i9 = uVar.f1755a;
                if (iD == i9) {
                    if (uVar.P) {
                        if (uVar.L != null && (viewGroup = uVar.K) != null) {
                            l lVarF = l.f(viewGroup, uVar.m().D());
                            if (uVar.E) {
                                lVarF.getClass();
                                if (Log.isLoggable("FragmentManager", 2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + uVar);
                                }
                                lVarF.a(SpecialEffectsController$Operation$State.GONE, SpecialEffectsController$Operation$LifecycleImpact.NONE, this);
                            } else {
                                lVarF.getClass();
                                if (Log.isLoggable("FragmentManager", 2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + uVar);
                                }
                                lVarF.a(SpecialEffectsController$Operation$State.VISIBLE, SpecialEffectsController$Operation$LifecycleImpact.NONE, this);
                            }
                        }
                        k0 k0Var = uVar.x;
                        if (k0Var != null && uVar.f1763p && k0.F(uVar)) {
                            k0Var.x = true;
                        }
                        uVar.P = false;
                    }
                    return;
                }
                if (iD <= i9) {
                    switch (i9 - 1) {
                        case -1:
                            i();
                            break;
                        case 0:
                            g();
                            break;
                        case 1:
                            h();
                            uVar.f1755a = 1;
                            break;
                        case 2:
                            uVar.f1766t = false;
                            uVar.f1755a = 2;
                            break;
                        case 3:
                            if (Log.isLoggable("FragmentManager", 3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + uVar);
                            }
                            if (uVar.L != null && uVar.c == null) {
                                o();
                            }
                            if (uVar.L != null && (viewGroup3 = uVar.K) != null) {
                                l lVarF2 = l.f(viewGroup3, uVar.m().D());
                                lVarF2.getClass();
                                if (Log.isLoggable("FragmentManager", 2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + uVar);
                                }
                                lVarF2.a(SpecialEffectsController$Operation$State.REMOVED, SpecialEffectsController$Operation$LifecycleImpact.REMOVING, this);
                            }
                            uVar.f1755a = 3;
                            break;
                        case 4:
                            q();
                            break;
                        case 5:
                            uVar.f1755a = 5;
                            break;
                        case 6:
                            l();
                            break;
                    }
                } else {
                    switch (i9 + 1) {
                        case 0:
                            c();
                            break;
                        case 1:
                            e();
                            break;
                        case 2:
                            j();
                            f();
                            break;
                        case 3:
                            a();
                            break;
                        case 4:
                            if (uVar.L != null && (viewGroup2 = uVar.K) != null) {
                                l lVarF3 = l.f(viewGroup2, uVar.m().D());
                                SpecialEffectsController$Operation$State specialEffectsController$Operation$StateFrom = SpecialEffectsController$Operation$State.from(uVar.L.getVisibility());
                                lVarF3.getClass();
                                if (Log.isLoggable("FragmentManager", 2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + uVar);
                                }
                                lVarF3.a(specialEffectsController$Operation$StateFrom, SpecialEffectsController$Operation$LifecycleImpact.ADDING, this);
                            }
                            uVar.f1755a = 4;
                            break;
                        case 5:
                            p();
                            break;
                        case 6:
                            uVar.f1755a = 6;
                            break;
                        case 7:
                            n();
                            break;
                    }
                }
            }
        } finally {
            this.d = false;
        }
    }

    public final void l() {
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        u uVar = this.c;
        if (zIsLoggable) {
            Log.d("FragmentManager", "movefrom RESUMED: " + uVar);
        }
        uVar.f1771z.p(5);
        if (uVar.L != null) {
            uVar.T.a(Lifecycle$Event.ON_PAUSE);
        }
        uVar.S.e(Lifecycle$Event.ON_PAUSE);
        uVar.f1755a = 6;
        uVar.J = false;
        uVar.H();
        if (uVar.J) {
            this.f1720a.f(false);
            return;
        }
        throw new SuperNotCalledException("Fragment " + uVar + " did not call through to super.onPause()");
    }

    public final void m(ClassLoader classLoader) {
        u uVar = this.c;
        Bundle bundle = uVar.f1756b;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        uVar.c = uVar.f1756b.getSparseParcelableArray("android:view_state");
        uVar.d = uVar.f1756b.getBundle("android:view_registry_state");
        String string = uVar.f1756b.getString("android:target_state");
        uVar.f1760h = string;
        if (string != null) {
            uVar.f1761i = uVar.f1756b.getInt("android:target_req_state", 0);
        }
        boolean z10 = uVar.f1756b.getBoolean("android:user_visible_hint", true);
        uVar.N = z10;
        if (z10) {
            return;
        }
        uVar.M = true;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0041  */
    /* JADX WARN: Code duplicated, block: B:21:0x0052  */
    /* JADX WARN: Code duplicated, block: B:22:0x0055  */
    public final void n() {
        boolean zRequestFocus;
        String str;
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        u uVar = this.c;
        if (zIsLoggable) {
            Log.d("FragmentManager", "moveto RESUMED: " + uVar);
        }
        s sVar = uVar.O;
        View view = sVar == null ? null : sVar.f1750k;
        if (view != null) {
            if (view == uVar.L) {
                zRequestFocus = view.requestFocus();
                if (Log.isLoggable("FragmentManager", 2)) {
                    StringBuilder sb2 = new StringBuilder("requestFocus: Restoring focused view ");
                    sb2.append(view);
                    sb2.append(" ");
                    if (zRequestFocus) {
                        str = "succeeded";
                    } else {
                        str = "failed";
                    }
                    sb2.append(str);
                    sb2.append(" on Fragment ");
                    sb2.append(uVar);
                    sb2.append(" resulting in focused view ");
                    sb2.append(uVar.L.findFocus());
                    Log.v("FragmentManager", sb2.toString());
                }
            } else {
                ViewParent parent = view.getParent();
                while (true) {
                    if (parent != null) {
                        if (parent == uVar.L) {
                            zRequestFocus = view.requestFocus();
                            if (Log.isLoggable("FragmentManager", 2)) {
                                StringBuilder sb3 = new StringBuilder("requestFocus: Restoring focused view ");
                                sb3.append(view);
                                sb3.append(" ");
                                if (zRequestFocus) {
                                    str = "succeeded";
                                } else {
                                    str = "failed";
                                }
                                sb3.append(str);
                                sb3.append(" on Fragment ");
                                sb3.append(uVar);
                                sb3.append(" resulting in focused view ");
                                sb3.append(uVar.L.findFocus());
                                Log.v("FragmentManager", sb3.toString());
                            }
                        } else {
                            parent = parent.getParent();
                        }
                    }
                }
            }
        }
        uVar.h().f1750k = null;
        uVar.f1771z.J();
        uVar.f1771z.u(true);
        uVar.f1755a = 7;
        uVar.J = false;
        uVar.I();
        if (!uVar.J) {
            throw new SuperNotCalledException("Fragment " + uVar + " did not call through to super.onResume()");
        }
        androidx.lifecycle.b0 b0Var = uVar.S;
        Lifecycle$Event lifecycle$Event = Lifecycle$Event.ON_RESUME;
        b0Var.e(lifecycle$Event);
        if (uVar.L != null) {
            uVar.T.a(lifecycle$Event);
        }
        k0 k0Var = uVar.f1771z;
        k0Var.f1704y = false;
        k0Var.f1705z = false;
        k0Var.F.f1712h = false;
        k0Var.p(7);
        this.f1720a.i(false);
        uVar.f1756b = null;
        uVar.c = null;
        uVar.d = null;
    }

    public final void o() {
        u uVar = this.c;
        if (uVar.L == null) {
            return;
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        uVar.L.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            uVar.c = sparseArray;
        }
        Bundle bundle = new Bundle();
        uVar.T.c.e(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        uVar.d = bundle;
    }

    public final void p() {
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        u uVar = this.c;
        if (zIsLoggable) {
            Log.d("FragmentManager", "moveto STARTED: " + uVar);
        }
        uVar.f1771z.J();
        uVar.f1771z.u(true);
        uVar.f1755a = 5;
        uVar.J = false;
        uVar.K();
        if (!uVar.J) {
            throw new SuperNotCalledException("Fragment " + uVar + " did not call through to super.onStart()");
        }
        androidx.lifecycle.b0 b0Var = uVar.S;
        Lifecycle$Event lifecycle$Event = Lifecycle$Event.ON_START;
        b0Var.e(lifecycle$Event);
        if (uVar.L != null) {
            uVar.T.a(lifecycle$Event);
        }
        k0 k0Var = uVar.f1771z;
        k0Var.f1704y = false;
        k0Var.f1705z = false;
        k0Var.F.f1712h = false;
        k0Var.p(5);
        this.f1720a.k(false);
    }

    public final void q() {
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        u uVar = this.c;
        if (zIsLoggable) {
            Log.d("FragmentManager", "movefrom STARTED: " + uVar);
        }
        k0 k0Var = uVar.f1771z;
        k0Var.f1705z = true;
        k0Var.F.f1712h = true;
        k0Var.p(4);
        if (uVar.L != null) {
            uVar.T.a(Lifecycle$Event.ON_STOP);
        }
        uVar.S.e(Lifecycle$Event.ON_STOP);
        uVar.f1755a = 4;
        uVar.J = false;
        uVar.L();
        if (uVar.J) {
            this.f1720a.l(false);
            return;
        }
        throw new SuperNotCalledException("Fragment " + uVar + " did not call through to super.onStop()");
    }

    public p0(y yVar, i iVar, ClassLoader classLoader, f0 f0Var, FragmentState fragmentState) {
        this.f1720a = yVar;
        this.f1721b = iVar;
        u uVarA = f0Var.a(fragmentState.f1618a);
        this.c = uVarA;
        Bundle bundle = fragmentState.f1625j;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        uVarA.Y(bundle);
        uVarA.f1757e = fragmentState.f1619b;
        uVarA.f1765s = fragmentState.c;
        uVarA.f1767u = true;
        uVarA.B = fragmentState.d;
        uVarA.C = fragmentState.f1620e;
        uVarA.D = fragmentState.f1621f;
        uVarA.G = fragmentState.f1622g;
        uVarA.f1764r = fragmentState.f1623h;
        uVarA.F = fragmentState.f1624i;
        uVarA.E = fragmentState.f1626p;
        uVarA.R = Lifecycle$State.values()[fragmentState.f1627r];
        Bundle bundle2 = fragmentState.f1628s;
        if (bundle2 != null) {
            uVarA.f1756b = bundle2;
        } else {
            uVarA.f1756b = new Bundle();
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Instantiated fragment " + uVarA);
        }
    }

    public p0(y yVar, i iVar, u uVar, FragmentState fragmentState) {
        this.f1720a = yVar;
        this.f1721b = iVar;
        this.c = uVar;
        uVar.c = null;
        uVar.d = null;
        uVar.f1769w = 0;
        uVar.f1766t = false;
        uVar.f1763p = false;
        u uVar2 = uVar.f1759g;
        uVar.f1760h = uVar2 != null ? uVar2.f1757e : null;
        uVar.f1759g = null;
        Bundle bundle = fragmentState.f1628s;
        if (bundle != null) {
            uVar.f1756b = bundle;
        } else {
            uVar.f1756b = new Bundle();
        }
    }
}
