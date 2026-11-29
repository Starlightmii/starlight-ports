package androidx.core.view;

import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class n1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n1 f1400b = k1.f1391g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l1 f1401a;

    public n1(WindowInsets windowInsets) {
        this.f1401a = new k1(this, windowInsets);
    }

    public static n1 f(WindowInsets windowInsets, View view) {
        windowInsets.getClass();
        n1 n1Var = new n1(windowInsets);
        if (view != null) {
            WeakHashMap weakHashMap = t0.f1408a;
            if (h0.b(view)) {
                n1 n1VarA = l0.a(view);
                l1 l1Var = n1Var.f1401a;
                l1Var.n(n1VarA);
                l1Var.d(view.getRootView());
            }
        }
        return n1Var;
    }

    public final int a() {
        return this.f1401a.i().d;
    }

    public final int b() {
        return this.f1401a.i().f13208a;
    }

    public final int c() {
        return this.f1401a.i().c;
    }

    public final int d() {
        return this.f1401a.i().f13209b;
    }

    public final WindowInsets e() {
        l1 l1Var = this.f1401a;
        if (l1Var instanceof g1) {
            return ((g1) l1Var).c;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n1)) {
            return false;
        }
        return androidx.core.util.b.a(this.f1401a, ((n1) obj).f1401a);
    }

    public final int hashCode() {
        l1 l1Var = this.f1401a;
        if (l1Var == null) {
            return 0;
        }
        return l1Var.hashCode();
    }

    public n1() {
        this.f1401a = new l1(this);
    }
}
