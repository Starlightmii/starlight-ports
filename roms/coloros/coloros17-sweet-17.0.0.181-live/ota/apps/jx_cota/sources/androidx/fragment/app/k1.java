package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1546b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Fragment f1547c;
    public final ArrayList d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet f1548e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1549f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1550g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final u0 f1551h;

    public k1(int i7, int i10, u0 u0Var, e0.e eVar) {
        this.f1545a = i7;
        this.f1546b = i10;
        this.f1547c = u0Var.f1604c;
        eVar.a(new u(4, this));
        this.f1551h = u0Var;
    }

    public final void a() {
        if (this.f1549f) {
            return;
        }
        this.f1549f = true;
        HashSet hashSet = this.f1548e;
        if (hashSet.isEmpty()) {
            b();
            return;
        }
        ArrayList arrayList = new ArrayList(hashSet);
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            e0.e eVar = (e0.e) obj;
            synchronized (eVar) {
                try {
                    if (!eVar.f5531a) {
                        eVar.f5531a = true;
                        eVar.f5533c = true;
                        e0.d dVar = eVar.f5532b;
                        if (dVar != null) {
                            try {
                                dVar.onCancel();
                            } catch (Throwable th) {
                                synchronized (eVar) {
                                    eVar.f5533c = false;
                                    eVar.notifyAll();
                                    throw th;
                                }
                            }
                        }
                        synchronized (eVar) {
                            eVar.f5533c = false;
                            eVar.notifyAll();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final void b() {
        if (!this.f1550g) {
            if (p0.G(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.f1550g = true;
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                ((Runnable) obj).run();
            }
        }
        this.f1551h.j();
    }

    public final void c(int i7, int i10) {
        int iC = n.f.c(i10);
        Fragment fragment = this.f1547c;
        if (iC == 0) {
            if (this.f1545a != 1) {
                if (p0.G(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + fragment + " mFinalState = " + a0.c.C(this.f1545a) + " -> " + a0.c.C(i7) + ". ");
                }
                this.f1545a = i7;
                return;
            }
            return;
        }
        if (iC == 1) {
            if (this.f1545a == 1) {
                if (p0.G(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + fragment + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + a0.c.B(this.f1546b) + " to ADDING.");
                }
                this.f1545a = 2;
                this.f1546b = 2;
                return;
            }
            return;
        }
        if (iC != 2) {
            return;
        }
        if (p0.G(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: For fragment " + fragment + " mFinalState = " + a0.c.C(this.f1545a) + " -> REMOVED. mLifecycleImpact  = " + a0.c.B(this.f1546b) + " to REMOVING.");
        }
        this.f1545a = 1;
        this.f1546b = 3;
    }

    public final void d() {
        int i7 = this.f1546b;
        u0 u0Var = this.f1551h;
        if (i7 != 2) {
            if (i7 == 3) {
                Fragment fragment = u0Var.f1604c;
                View viewRequireView = fragment.requireView();
                if (p0.G(2)) {
                    Log.v("FragmentManager", "Clearing focus " + viewRequireView.findFocus() + " on view " + viewRequireView + " for Fragment " + fragment);
                }
                viewRequireView.clearFocus();
                return;
            }
            return;
        }
        Fragment fragment2 = u0Var.f1604c;
        View viewFindFocus = fragment2.mView.findFocus();
        if (viewFindFocus != null) {
            fragment2.setFocusedView(viewFindFocus);
            if (p0.G(2)) {
                Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + fragment2);
            }
        }
        View viewRequireView2 = this.f1547c.requireView();
        if (viewRequireView2.getParent() == null) {
            u0Var.a();
            viewRequireView2.setAlpha(0.0f);
        }
        if (viewRequireView2.getAlpha() == 0.0f && viewRequireView2.getVisibility() == 0) {
            viewRequireView2.setVisibility(4);
        }
        viewRequireView2.setAlpha(fragment2.getPostOnViewCreatedAlpha());
    }

    public final String toString() {
        return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {mFinalState = " + a0.c.C(this.f1545a) + "} {mLifecycleImpact = " + a0.c.B(this.f1546b) + "} {mFragment = " + this.f1547c + "}";
    }
}
