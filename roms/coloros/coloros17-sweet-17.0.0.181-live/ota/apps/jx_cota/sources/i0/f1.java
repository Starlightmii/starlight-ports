package i0;

import android.graphics.Insets;
import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public final class f1 extends e1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final i1 f6313g = i1.f(WindowInsets.CONSUMED, null);

    public f1(i1 i1Var, WindowInsets windowInsets) {
        super(i1Var, windowInsets);
    }

    @Override // i0.g1
    public final void d(View view) {
    }

    @Override // i0.g1
    public a0.f f(int i7) {
        Insets insets = this.f6299c.getInsets(h1.a(i7));
        return a0.f.a(insets.left, insets.top, insets.right, insets.bottom);
    }

    @Override // i0.g1
    public boolean m(int i7) {
        return this.f6299c.isVisible(h1.a(i7));
    }
}
