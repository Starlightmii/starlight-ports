package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class v0 implements e0.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1611b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f1612c;
    public Object d;

    public v0() {
        this.f1610a = new ArrayList();
        this.f1611b = new HashMap();
        this.f1612c = new HashMap();
    }

    public void a(Fragment fragment) {
        if (((ArrayList) this.f1610a).contains(fragment)) {
            throw new IllegalStateException("Fragment already added: " + fragment);
        }
        synchronized (((ArrayList) this.f1610a)) {
            ((ArrayList) this.f1610a).add(fragment);
        }
        fragment.mAdded = true;
    }

    public Fragment b(String str) {
        u0 u0Var = (u0) ((HashMap) this.f1611b).get(str);
        if (u0Var != null) {
            return u0Var.f1604c;
        }
        return null;
    }

    public Fragment c(String str) {
        Fragment fragmentFindFragmentByWho;
        for (u0 u0Var : ((HashMap) this.f1611b).values()) {
            if (u0Var != null && (fragmentFindFragmentByWho = u0Var.f1604c.findFragmentByWho(str)) != null) {
                return fragmentFindFragmentByWho;
            }
        }
        return null;
    }

    public ArrayList d() {
        ArrayList arrayList = new ArrayList();
        for (u0 u0Var : ((HashMap) this.f1611b).values()) {
            if (u0Var != null) {
                arrayList.add(u0Var);
            }
        }
        return arrayList;
    }

    public ArrayList e() {
        ArrayList arrayList = new ArrayList();
        for (u0 u0Var : ((HashMap) this.f1611b).values()) {
            if (u0Var != null) {
                arrayList.add(u0Var.f1604c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public List f() {
        ArrayList arrayList;
        if (((ArrayList) this.f1610a).isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (((ArrayList) this.f1610a)) {
            arrayList = new ArrayList((ArrayList) this.f1610a);
        }
        return arrayList;
    }

    public void g(u0 u0Var) {
        Fragment fragment = u0Var.f1604c;
        String str = fragment.mWho;
        HashMap map = (HashMap) this.f1611b;
        if (map.get(str) != null) {
            return;
        }
        map.put(fragment.mWho, u0Var);
        if (fragment.mRetainInstanceChangedWhileDetached) {
            if (fragment.mRetainInstance) {
                ((r0) this.d).c(fragment);
            } else {
                ((r0) this.d).f(fragment);
            }
            fragment.mRetainInstanceChangedWhileDetached = false;
        }
        if (p0.G(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + fragment);
        }
    }

    public void h(u0 u0Var) {
        Fragment fragment = u0Var.f1604c;
        if (fragment.mRetainInstance) {
            ((r0) this.d).f(fragment);
        }
        if (((u0) ((HashMap) this.f1611b).put(fragment.mWho, null)) != null && p0.G(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + fragment);
        }
    }

    @Override // e0.d
    public void onCancel() {
        View view = (View) this.f1610a;
        view.clearAnimation();
        ((ViewGroup) this.f1611b).endViewTransition(view);
        ((j) this.f1612c).a();
        if (p0.G(2)) {
            Log.v("FragmentManager", "Animation from operation " + ((k1) this.d) + " has been cancelled.");
        }
    }

    public v0(View view, ViewGroup viewGroup, j jVar, k1 k1Var) {
        this.f1610a = view;
        this.f1611b = viewGroup;
        this.f1612c = jVar;
        this.d = k1Var;
    }
}
