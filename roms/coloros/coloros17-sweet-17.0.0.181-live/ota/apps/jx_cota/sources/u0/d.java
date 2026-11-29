package u0;

import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.p0;
import ka.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f9512a = c.f9511a;

    public static c a(Fragment fragment) {
        while (fragment != null) {
            if (fragment.isAdded()) {
                i.d(fragment.getParentFragmentManager(), "declaringFragment.parentFragmentManager");
            }
            fragment = fragment.getParentFragment();
        }
        return f9512a;
    }

    public static void b(h hVar) {
        if (p0.G(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(hVar.f9513a.getClass().getName()), hVar);
        }
    }

    public static final void c(Fragment fragment, String str) {
        i.e(fragment, "fragment");
        i.e(str, "previousFragmentId");
        b(new a(fragment, "Attempting to reuse fragment " + fragment + " with previous ID " + str));
        a(fragment).getClass();
    }
}
