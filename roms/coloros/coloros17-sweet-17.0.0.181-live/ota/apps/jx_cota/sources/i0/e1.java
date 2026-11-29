package i0;

import android.graphics.Insets;
import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public abstract class e1 extends d1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a0.f f6305f;

    public e1(i1 i1Var, WindowInsets windowInsets) {
        super(i1Var, windowInsets);
        this.f6305f = null;
    }

    @Override // i0.g1
    public a0.f h() {
        if (this.f6305f == null) {
            Insets systemGestureInsets = this.f6299c.getSystemGestureInsets();
            this.f6305f = a0.f.a(systemGestureInsets.left, systemGestureInsets.top, systemGestureInsets.right, systemGestureInsets.bottom);
        }
        return this.f6305f;
    }

    @Override // i0.g1
    public i1 j(int i7, int i10, int i11, int i12) {
        return i1.f(this.f6299c.inset(i7, i10, i11, i12), null);
    }
}
