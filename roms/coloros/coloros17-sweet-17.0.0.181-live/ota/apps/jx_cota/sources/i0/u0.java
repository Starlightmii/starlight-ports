package i0;

import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f6338a;

    public u0(View view) {
        this.f6338a = new WeakReference(view);
    }

    public final void a(float f2) {
        View view = (View) this.f6338a.get();
        if (view != null) {
            view.animate().alpha(f2);
        }
    }

    public final void b() {
        View view = (View) this.f6338a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public final void c(long j) {
        View view = (View) this.f6338a.get();
        if (view != null) {
            view.animate().setDuration(j);
        }
    }

    public final void d(v0 v0Var) {
        View view = (View) this.f6338a.get();
        if (view != null) {
            if (v0Var != null) {
                view.animate().setListener(new androidx.appcompat.widget.d(v0Var, view));
            } else {
                view.animate().setListener(null);
            }
        }
    }

    public final void e(float f2) {
        View view = (View) this.f6338a.get();
        if (view != null) {
            view.animate().translationY(f2);
        }
    }
}
