package defpackage;

import android.view.View;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class tg {
    public WeakReference a;

    public final void a(float f) {
        View view = (View) this.a.get();
        if (view != null) {
            view.animate().alpha(f);
        }
    }

    public final void b() {
        View view = (View) this.a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public final void c(long j) {
        View view = (View) this.a.get();
        if (view != null) {
            view.animate().setDuration(j);
        }
    }

    public final void d(vg vgVar) {
        View view = (View) this.a.get();
        if (view != null) {
            if (vgVar != null) {
                view.animate().setListener(new s0(vgVar, view));
            } else {
                view.animate().setListener(null);
            }
        }
    }

    public final void e(g0 g0Var) {
        sg sgVar;
        View view = (View) this.a.get();
        if (view != null) {
            if (g0Var != null) {
                sgVar = new sg();
                sgVar.a = g0Var;
                VarHandle.storeStoreFence();
            } else {
                sgVar = null;
            }
            view.animate().setUpdateListener(sgVar);
        }
    }

    public final void f(float f) {
        View view = (View) this.a.get();
        if (view != null) {
            view.animate().translationY(f);
        }
    }
}
