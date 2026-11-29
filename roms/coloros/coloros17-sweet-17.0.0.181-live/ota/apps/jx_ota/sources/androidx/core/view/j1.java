package androidx.core.view;

import android.graphics.Insets;
import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public abstract class j1 extends i1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public u.c f1390f;

    public j1(n1 n1Var, WindowInsets windowInsets) {
        super(n1Var, windowInsets);
        this.f1390f = null;
    }

    @Override // androidx.core.view.l1
    public u.c h() {
        if (this.f1390f == null) {
            Insets systemGestureInsets = this.c.getSystemGestureInsets();
            this.f1390f = u.c.a(systemGestureInsets.left, systemGestureInsets.top, systemGestureInsets.right, systemGestureInsets.bottom);
        }
        return this.f1390f;
    }

    @Override // androidx.core.view.l1
    public n1 j(int i9, int i10, int i11, int i12) {
        return n1.f(this.c.inset(i9, i10, i11, i12), null);
    }
}
