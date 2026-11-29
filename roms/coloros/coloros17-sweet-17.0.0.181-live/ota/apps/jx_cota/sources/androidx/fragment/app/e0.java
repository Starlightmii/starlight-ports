package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class e0 implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u0 f1508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f0 f1509b;

    public e0(f0 f0Var, u0 u0Var) {
        this.f1509b = f0Var;
        this.f1508a = u0Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        u0 u0Var = this.f1508a;
        Fragment fragment = u0Var.f1604c;
        u0Var.j();
        m.i((ViewGroup) fragment.mView.getParent(), this.f1509b.f1512a).g();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
