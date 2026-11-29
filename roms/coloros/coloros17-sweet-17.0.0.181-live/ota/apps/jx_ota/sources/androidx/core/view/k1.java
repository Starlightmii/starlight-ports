package androidx.core.view;

import android.graphics.Insets;
import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public final class k1 extends j1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final n1 f1391g = n1.f(WindowInsets.CONSUMED, null);

    public k1(n1 n1Var, WindowInsets windowInsets) {
        super(n1Var, windowInsets);
    }

    @Override // androidx.core.view.l1
    public final void d(View view) {
    }

    @Override // androidx.core.view.l1
    public u.c f(int i9) {
        Insets insets = this.c.getInsets(m1.a(i9));
        return u.c.a(insets.left, insets.top, insets.right, insets.bottom);
    }
}
