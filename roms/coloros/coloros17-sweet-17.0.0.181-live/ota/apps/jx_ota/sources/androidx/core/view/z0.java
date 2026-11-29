package androidx.core.view;

import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f1417a;

    public z0(View view) {
        this.f1417a = new WeakReference(view);
    }

    public final void a(float f3) {
        View view = (View) this.f1417a.get();
        if (view != null) {
            view.animate().alpha(f3);
        }
    }

    public final void b() {
        View view = (View) this.f1417a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public final void c(long j2) {
        View view = (View) this.f1417a.get();
        if (view != null) {
            view.animate().setDuration(j2);
        }
    }

    public final void d(a1 a1Var) {
        View view = (View) this.f1417a.get();
        if (view != null) {
            if (a1Var != null) {
                view.animate().setListener(new x0(0, a1Var, view));
            } else {
                view.animate().setListener(null);
            }
        }
    }

    public final void e(float f3) {
        View view = (View) this.f1417a.get();
        if (view != null) {
            view.animate().translationY(f3);
        }
    }
}
