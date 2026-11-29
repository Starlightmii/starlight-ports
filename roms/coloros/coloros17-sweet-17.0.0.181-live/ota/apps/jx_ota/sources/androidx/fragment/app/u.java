package androidx.fragment.app;

import android.app.Activity;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.runtime.R$id;
import androidx.lifecycle.y0;
import androidx.lifecycle.z0;
import com.oplus.ota.R;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class u implements ComponentCallbacks, View.OnCreateContextMenuListener, androidx.lifecycle.y, z0, androidx.lifecycle.o, androidx.p001savedstate.c {
    public static final Object X = new Object();
    public u A;
    public int B;
    public int C;
    public String D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean J;
    public ViewGroup K;
    public View L;
    public boolean M;
    public s O;
    public boolean P;
    public boolean Q;
    public androidx.lifecycle.b0 S;
    public s0 T;
    public a5.g V;
    public final ArrayList W;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Bundle f1756b;
    public SparseArray c;
    public Bundle d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Bundle f1758f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public u f1759g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1761i;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f1763p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f1764r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f1765s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f1766t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f1767u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f1768v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f1769w;
    public k0 x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public x f1770y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1755a = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f1757e = UUID.randomUUID().toString();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f1760h = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Boolean f1762j = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public k0 f1771z = new k0();
    public final boolean I = true;
    public boolean N = true;
    public Lifecycle$State R = Lifecycle$State.RESUMED;
    public final androidx.lifecycle.l0 U = new androidx.lifecycle.l0();

    public u() {
        new AtomicInteger();
        this.W = new ArrayList();
        this.S = new androidx.lifecycle.b0(this);
        this.V = new a5.g(this);
    }

    public static u r(FragmentActivity fragmentActivity, String str, Bundle bundle) {
        try {
            u uVar = (u) f0.c(str, fragmentActivity.getClassLoader()).getConstructor(null).newInstance(null);
            if (bundle != null) {
                bundle.setClassLoader(uVar.getClass().getClassLoader());
                uVar.Y(bundle);
            }
            return uVar;
        } catch (IllegalAccessException e3) {
            throw new Fragment$InstantiationException(dc.a.u("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e3);
        } catch (InstantiationException e10) {
            throw new Fragment$InstantiationException(dc.a.u("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e10);
        } catch (NoSuchMethodException e11) {
            throw new Fragment$InstantiationException(dc.a.u("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e11);
        } catch (InvocationTargetException e12) {
            throw new Fragment$InstantiationException(dc.a.u("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e12);
        }
    }

    public void A(Menu menu) {
    }

    public View B(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return null;
    }

    public void C() {
        this.J = true;
    }

    public void D() {
        this.J = true;
    }

    public void E() {
        this.J = true;
    }

    public LayoutInflater F(Bundle bundle) {
        x xVar = this.f1770y;
        if (xVar == null) {
            throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
        }
        FragmentActivity fragmentActivity = xVar.f1788s;
        LayoutInflater layoutInflaterCloneInContext = fragmentActivity.getLayoutInflater().cloneInContext(fragmentActivity);
        layoutInflaterCloneInContext.setFactory2(this.f1771z.f1686f);
        return layoutInflaterCloneInContext;
    }

    public boolean G(MenuItem menuItem) {
        return false;
    }

    public void H() {
        this.J = true;
    }

    public void I() {
        this.J = true;
    }

    public void J(Bundle bundle) {
    }

    public void K() {
        this.J = true;
    }

    public void L() {
        this.J = true;
    }

    public void M(View view, Bundle bundle) {
    }

    public void N(Bundle bundle) {
        this.J = true;
    }

    public void O(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f1771z.J();
        this.f1768v = true;
        this.T = new s0(Q());
        View viewB = B(layoutInflater, viewGroup, bundle);
        this.L = viewB;
        if (viewB == null) {
            if (this.T.f1752b != null) {
                throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
            }
            this.T = null;
            return;
        }
        this.T.c();
        this.L.setTag(R$id.view_tree_lifecycle_owner, this.T);
        this.L.setTag(androidx.lifecycle.viewmodel.R$id.view_tree_view_model_store_owner, this.T);
        View view = this.L;
        s0 s0Var = this.T;
        kotlin.jvm.internal.j.g(view, "<this>");
        view.setTag(androidx.p001savedstate.R$id.view_tree_saved_state_registry_owner, s0Var);
        this.U.setValue(this.T);
    }

    public final void P() {
        this.J = true;
        for (u uVar : this.f1771z.c.f()) {
            if (uVar != null) {
                uVar.P();
            }
        }
    }

    @Override // androidx.lifecycle.z0
    public final y0 Q() {
        if (this.x == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (l() == Lifecycle$State.INITIALIZED.ordinal()) {
            throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
        }
        HashMap map = this.x.F.f1709e;
        y0 y0Var = (y0) map.get(this.f1757e);
        if (y0Var != null) {
            return y0Var;
        }
        y0 y0Var2 = new y0();
        map.put(this.f1757e, y0Var2);
        return y0Var2;
    }

    public final void R(boolean z10) {
        for (u uVar : this.f1771z.c.f()) {
            if (uVar != null) {
                uVar.R(z10);
            }
        }
    }

    public final void S(boolean z10) {
        for (u uVar : this.f1771z.c.f()) {
            if (uVar != null) {
                uVar.S(z10);
            }
        }
    }

    public final FragmentActivity T() {
        FragmentActivity fragmentActivityI = i();
        if (fragmentActivityI != null) {
            return fragmentActivityI;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to an activity.");
    }

    public final Context U() {
        Context contextK = k();
        if (contextK != null) {
            return contextK;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to a context.");
    }

    public final View V() {
        View view = this.L;
        if (view != null) {
            return view;
        }
        throw new IllegalStateException("Fragment " + this + " did not return a View from onCreateView() or this was called before onCreateView().");
    }

    public final void W(Bundle bundle) {
        Parcelable parcelable;
        if (bundle == null || (parcelable = bundle.getParcelable("android:support:fragments")) == null) {
            return;
        }
        this.f1771z.O(parcelable);
        k0 k0Var = this.f1771z;
        k0Var.f1704y = false;
        k0Var.f1705z = false;
        k0Var.F.f1712h = false;
        k0Var.p(1);
    }

    public final void X(int i9, int i10, int i11, int i12) {
        if (this.O == null && i9 == 0 && i10 == 0 && i11 == 0 && i12 == 0) {
            return;
        }
        h().f1743b = i9;
        h().c = i10;
        h().d = i11;
        h().f1744e = i12;
    }

    public final void Y(Bundle bundle) {
        k0 k0Var = this.x;
        if (k0Var != null && (k0Var.f1704y || k0Var.f1705z)) {
            throw new IllegalStateException("Fragment already added and state has been saved");
        }
        this.f1758f = bundle;
    }

    public final void Z(androidx.preference.r rVar) {
        k0 k0Var = this.x;
        k0 k0Var2 = rVar.x;
        if (k0Var != null && k0Var2 != null && k0Var != k0Var2) {
            throw new IllegalArgumentException("Fragment " + rVar + " must share the same FragmentManager to be set as a target fragment");
        }
        for (u uVarQ = rVar; uVarQ != null; uVarQ = uVarQ.q()) {
            if (super.equals(this)) {
                throw new IllegalArgumentException("Setting " + rVar + " as the target of " + this + " would create a target cycle");
            }
        }
        if (this.x == null || rVar.x == null) {
            this.f1760h = null;
            this.f1759g = rVar;
        } else {
            this.f1760h = rVar.f1757e;
            this.f1759g = null;
        }
        this.f1761i = 0;
    }

    @Override // androidx.p001savedstate.c
    public final androidx.appcompat.widget.b0 b() {
        return (androidx.appcompat.widget.b0) this.V.d;
    }

    public s4.a g() {
        return new r(this);
    }

    @Override // androidx.lifecycle.y
    public final androidx.lifecycle.r getLifecycle() {
        return this.S;
    }

    public final s h() {
        if (this.O == null) {
            s sVar = new s();
            Object obj = X;
            sVar.f1746g = obj;
            sVar.f1747h = obj;
            sVar.f1748i = obj;
            sVar.f1749j = 1.0f;
            sVar.f1750k = null;
            this.O = sVar;
        }
        return this.O;
    }

    public final FragmentActivity i() {
        x xVar = this.f1770y;
        if (xVar == null) {
            return null;
        }
        return xVar.f1784i;
    }

    public final k0 j() {
        if (this.f1770y != null) {
            return this.f1771z;
        }
        throw new IllegalStateException("Fragment " + this + " has not been attached yet.");
    }

    public final Context k() {
        x xVar = this.f1770y;
        if (xVar == null) {
            return null;
        }
        return xVar.f1785j;
    }

    public final int l() {
        Lifecycle$State lifecycle$State = this.R;
        return (lifecycle$State == Lifecycle$State.INITIALIZED || this.A == null) ? lifecycle$State.ordinal() : Math.min(lifecycle$State.ordinal(), this.A.l());
    }

    public final k0 m() {
        k0 k0Var = this.x;
        if (k0Var != null) {
            return k0Var;
        }
        throw new IllegalStateException("Fragment " + this + " not associated with a fragment manager.");
    }

    public final Resources n() {
        return U().getResources();
    }

    public final String o(int i9) {
        return n().getString(i9);
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.J = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        T().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.J = true;
    }

    public final String p(Object... objArr) {
        return n().getString(R.string.failed_attempts_five_times_countdown, objArr);
    }

    public final u q() {
        String str;
        u uVar = this.f1759g;
        if (uVar != null) {
            return uVar;
        }
        k0 k0Var = this.x;
        if (k0Var == null || (str = this.f1760h) == null) {
            return null;
        }
        return k0Var.c.c(str);
    }

    public final boolean s() {
        return this.f1770y != null && this.f1763p;
    }

    public void t() {
        this.J = true;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append(getClass().getSimpleName());
        sb2.append("{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("} (");
        sb2.append(this.f1757e);
        if (this.B != 0) {
            sb2.append(" id=0x");
            sb2.append(Integer.toHexString(this.B));
        }
        if (this.D != null) {
            sb2.append(" tag=");
            sb2.append(this.D);
        }
        sb2.append(")");
        return sb2.toString();
    }

    public void u(int i9, int i10, Intent intent) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i9 + " resultCode: " + i10 + " data: " + intent);
        }
    }

    public void w(Activity activity) {
        this.J = true;
    }

    public void x(FragmentActivity fragmentActivity) {
        this.J = true;
        x xVar = this.f1770y;
        FragmentActivity fragmentActivity2 = xVar == null ? null : xVar.f1784i;
        if (fragmentActivity2 != null) {
            this.J = false;
            w(fragmentActivity2);
        }
    }

    public void z(Bundle bundle) {
        this.J = true;
        W(bundle);
        k0 k0Var = this.f1771z;
        if (k0Var.f1693m >= 1) {
            return;
        }
        k0Var.f1704y = false;
        k0Var.f1705z = false;
        k0Var.F.f1712h = false;
        k0Var.p(1);
    }
}
