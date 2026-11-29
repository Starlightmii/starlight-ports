package i0;

import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class i1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i1 f6317b = f1.f6313g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g1 f6318a;

    public i1(WindowInsets windowInsets) {
        this.f6318a = new f1(this, windowInsets);
    }

    public static i1 f(WindowInsets windowInsets, View view) {
        windowInsets.getClass();
        i1 i1Var = new i1(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = o0.f6329a;
            i1 i1VarA = g0.a(view);
            g1 g1Var = i1Var.f6318a;
            g1Var.o(i1VarA);
            g1Var.d(view.getRootView());
        }
        return i1Var;
    }

    public final int a() {
        return this.f6318a.i().d;
    }

    public final int b() {
        return this.f6318a.i().f10a;
    }

    public final int c() {
        return this.f6318a.i().f12c;
    }

    public final int d() {
        return this.f6318a.i().f11b;
    }

    public final WindowInsets e() {
        g1 g1Var = this.f6318a;
        if (g1Var instanceof b1) {
            return ((b1) g1Var).f6299c;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i1)) {
            return false;
        }
        return Objects.equals(this.f6318a, ((i1) obj).f6318a);
    }

    public final int hashCode() {
        g1 g1Var = this.f6318a;
        if (g1Var == null) {
            return 0;
        }
        return g1Var.hashCode();
    }

    public i1() {
        this.f6318a = new g1(this);
    }
}
