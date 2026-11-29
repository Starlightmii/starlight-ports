package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SpecialEffectsController$Operation$State f1778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SpecialEffectsController$Operation$LifecycleImpact f1779b;
    public final u c;
    public final ArrayList d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet f1780e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1781f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1782g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p0 f1783h;

    public w0(SpecialEffectsController$Operation$State specialEffectsController$Operation$State, SpecialEffectsController$Operation$LifecycleImpact specialEffectsController$Operation$LifecycleImpact, p0 p0Var, androidx.core.os.b bVar) {
        u uVar = p0Var.c;
        this.d = new ArrayList();
        this.f1780e = new HashSet();
        this.f1781f = false;
        this.f1782g = false;
        this.f1778a = specialEffectsController$Operation$State;
        this.f1779b = specialEffectsController$Operation$LifecycleImpact;
        this.c = uVar;
        bVar.a(new f(this, 2));
        this.f1783h = p0Var;
    }

    public final void a() {
        if (this.f1781f) {
            return;
        }
        this.f1781f = true;
        HashSet hashSet = this.f1780e;
        if (hashSet.isEmpty()) {
            b();
            return;
        }
        for (androidx.core.os.b bVar : new ArrayList(hashSet)) {
            synchronized (bVar) {
                try {
                    if (!bVar.f1368a) {
                        bVar.f1368a = true;
                        bVar.c = true;
                        androidx.core.os.a aVar = bVar.f1369b;
                        if (aVar != null) {
                            try {
                                aVar.a();
                            } catch (Throwable th) {
                                synchronized (bVar) {
                                    bVar.c = false;
                                    bVar.notifyAll();
                                    throw th;
                                }
                            }
                        }
                        synchronized (bVar) {
                            bVar.c = false;
                            bVar.notifyAll();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final void b() {
        if (!this.f1782g) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.f1782g = true;
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }
        this.f1783h.k();
    }

    public final void c(SpecialEffectsController$Operation$State specialEffectsController$Operation$State, SpecialEffectsController$Operation$LifecycleImpact specialEffectsController$Operation$LifecycleImpact) {
        int i9 = v0.f1776b[specialEffectsController$Operation$LifecycleImpact.ordinal()];
        u uVar = this.c;
        if (i9 == 1) {
            if (this.f1778a == SpecialEffectsController$Operation$State.REMOVED) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + uVar + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + this.f1779b + " to ADDING.");
                }
                this.f1778a = SpecialEffectsController$Operation$State.VISIBLE;
                this.f1779b = SpecialEffectsController$Operation$LifecycleImpact.ADDING;
                return;
            }
            return;
        }
        if (i9 == 2) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "SpecialEffectsController: For fragment " + uVar + " mFinalState = " + this.f1778a + " -> REMOVED. mLifecycleImpact  = " + this.f1779b + " to REMOVING.");
            }
            this.f1778a = SpecialEffectsController$Operation$State.REMOVED;
            this.f1779b = SpecialEffectsController$Operation$LifecycleImpact.REMOVING;
            return;
        }
        if (i9 == 3 && this.f1778a != SpecialEffectsController$Operation$State.REMOVED) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "SpecialEffectsController: For fragment " + uVar + " mFinalState = " + this.f1778a + " -> " + specialEffectsController$Operation$State + ". ");
            }
            this.f1778a = specialEffectsController$Operation$State;
        }
    }

    public final void d() {
        if (this.f1779b == SpecialEffectsController$Operation$LifecycleImpact.ADDING) {
            p0 p0Var = this.f1783h;
            u uVar = p0Var.c;
            View viewFindFocus = uVar.L.findFocus();
            if (viewFindFocus != null) {
                uVar.h().f1750k = viewFindFocus;
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + uVar);
                }
            }
            View viewV = this.c.V();
            if (viewV.getParent() == null) {
                p0Var.b();
                viewV.setAlpha(0.0f);
            }
            if (viewV.getAlpha() == 0.0f && viewV.getVisibility() == 0) {
                viewV.setVisibility(4);
            }
            s sVar = uVar.O;
            viewV.setAlpha(sVar == null ? 1.0f : sVar.f1749j);
        }
    }

    public final String toString() {
        return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {mFinalState = " + this.f1778a + "} {mLifecycleImpact = " + this.f1779b + "} {mFragment = " + this.c + "}";
    }
}
