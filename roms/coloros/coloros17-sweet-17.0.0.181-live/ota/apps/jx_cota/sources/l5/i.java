package l5;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public abstract class i extends Drawable implements f, g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f7001a;

    public i(String str) {
        this.f7001a = new e(str, this);
    }

    @Override // l5.f
    public void e() {
        this.f7001a.e();
    }

    @Override // l5.f
    public void f() {
        this.f7001a.f();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        this.f7001a.getClass();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        this.f7001a.k(iArr);
        return super.onStateChange(iArr);
    }
}
