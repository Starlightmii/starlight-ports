package androidx.fragment.app;

import android.util.Log;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class r0 extends androidx.lifecycle.v0 {
    public static final k0 j = new k0();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f1594g;
    public final HashMap d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f1592e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f1593f = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1595h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1596i = false;

    public r0(boolean z10) {
        this.f1594g = z10;
    }

    @Override // androidx.lifecycle.v0
    public final void b() {
        if (p0.G(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f1595h = true;
    }

    public final void c(Fragment fragment) {
        if (this.f1596i) {
            if (p0.G(2)) {
                Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
                return;
            }
            return;
        }
        HashMap map = this.d;
        if (map.containsKey(fragment.mWho)) {
            return;
        }
        map.put(fragment.mWho, fragment);
        if (p0.G(2)) {
            Log.v("FragmentManager", "Updating retained Fragments: Added " + fragment);
        }
    }

    public final void d(Fragment fragment) {
        if (p0.G(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + fragment);
        }
        e(fragment.mWho);
    }

    public final void e(String str) {
        HashMap map = this.f1592e;
        r0 r0Var = (r0) map.get(str);
        if (r0Var != null) {
            r0Var.b();
            map.remove(str);
        }
        HashMap map2 = this.f1593f;
        androidx.lifecycle.z0 z0Var = (androidx.lifecycle.z0) map2.get(str);
        if (z0Var != null) {
            z0Var.a();
            map2.remove(str);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && r0.class == obj.getClass()) {
            r0 r0Var = (r0) obj;
            if (this.d.equals(r0Var.d) && this.f1592e.equals(r0Var.f1592e) && this.f1593f.equals(r0Var.f1593f)) {
                return true;
            }
        }
        return false;
    }

    public final void f(Fragment fragment) {
        if (this.f1596i) {
            if (p0.G(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.d.remove(fragment.mWho) == null || !p0.G(2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + fragment);
        }
    }

    public final int hashCode() {
        return this.f1593f.hashCode() + ((this.f1592e.hashCode() + (this.d.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator it = this.d.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator it2 = this.f1592e.keySet().iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator it3 = this.f1593f.keySet().iterator();
        while (it3.hasNext()) {
            sb.append((String) it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
