package x4;

import android.graphics.Rect;

/* JADX INFO: loaded from: classes.dex */
public final class o0 extends p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f10587a = new Rect();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f10588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q0 f10589c;

    public o0(q0 q0Var) {
        this.f10589c = q0Var;
        this.f10588b = new Rect(0, q0Var.F, 0, 0);
    }

    @Override // x4.g0
    public final int getBarrierDirection() {
        return 3;
    }

    @Override // x4.g0
    public final Rect getDisplayFrame() {
        q0 q0Var = this.f10589c;
        Rect rect = q0Var.f10594a;
        int i7 = rect.bottom;
        int i10 = i7 - (i7 - q0Var.d.bottom);
        int iAbs = Math.abs(rect.width());
        int i11 = q0Var.f10594a.bottom;
        Rect rect2 = this.f10587a;
        rect2.set(0, i10, iAbs, i11);
        return rect2;
    }

    @Override // x4.g0
    public final Rect getOutsets() {
        return this.f10588b;
    }

    @Override // x4.g0
    public final int getType() {
        return 2;
    }
}
