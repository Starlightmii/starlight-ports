package s2;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public abstract class i extends Drawable implements f, g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f12967a;

    public i(String str) {
        this.f12967a = new e(str, this);
    }

    public void e() {
        this.f12967a.e();
    }

    public void f() {
        this.f12967a.f();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        this.f12967a.getClass();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        this.f12967a.l(iArr);
        return super.onStateChange(iArr);
    }
}
