package androidx.fragment.app;

import android.transition.Transition;

/* JADX INFO: loaded from: classes.dex */
public final class l extends k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f1552c;
    public final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f1553e;

    public l(k1 k1Var, e0.e eVar, boolean z10, boolean z11) {
        super(k1Var, eVar);
        int i7 = k1Var.f1545a;
        Fragment fragment = k1Var.f1547c;
        if (i7 == 2) {
            this.f1552c = z10 ? fragment.getReenterTransition() : fragment.getEnterTransition();
            this.d = z10 ? fragment.getAllowReturnTransitionOverlap() : fragment.getAllowEnterTransitionOverlap();
        } else {
            this.f1552c = z10 ? fragment.getReturnTransition() : fragment.getExitTransition();
            this.d = true;
        }
        if (!z11) {
            this.f1553e = null;
        } else if (z10) {
            this.f1553e = fragment.getSharedElementReturnTransition();
        } else {
            this.f1553e = fragment.getSharedElementEnterTransition();
        }
    }

    public final g1 c(Object obj) {
        if (obj == null) {
            return null;
        }
        e1 e1Var = z0.f1654a;
        if (obj instanceof Transition) {
            return e1Var;
        }
        g1 g1Var = z0.f1655b;
        if (g1Var != null && g1Var.e(obj)) {
            return g1Var;
        }
        throw new IllegalArgumentException("Transition " + obj + " for fragment " + this.f1543a.f1547c + " is not a valid framework Transition or AndroidX Transition");
    }
}
