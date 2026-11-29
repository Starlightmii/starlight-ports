package androidx.appcompat.app;

import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class x implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0 f458b;

    public /* synthetic */ x(l0 l0Var, int i7) {
        this.f457a = i7;
        this.f458b = l0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        switch (this.f457a) {
            case 0:
                l0 l0Var = this.f458b;
                if ((l0Var.X & 1) != 0) {
                    l0Var.r(0);
                }
                if ((l0Var.X & 4096) != 0) {
                    l0Var.r(108);
                }
                l0Var.W = false;
                l0Var.X = 0;
                break;
            default:
                l0 l0Var2 = this.f458b;
                l0Var2.f394u.showAtLocation(l0Var2.f393t, 55, 0, 0);
                i0.u0 u0Var = l0Var2.f396w;
                if (u0Var != null) {
                    u0Var.b();
                }
                if (!(l0Var2.f397x && (viewGroup = l0Var2.f398y) != null && viewGroup.isLaidOut())) {
                    l0Var2.f393t.setAlpha(1.0f);
                    l0Var2.f393t.setVisibility(0);
                } else {
                    l0Var2.f393t.setAlpha(0.0f);
                    i0.u0 u0VarA = i0.o0.a(l0Var2.f393t);
                    u0VarA.a(1.0f);
                    l0Var2.f396w = u0VarA;
                    u0VarA.d(new y(0, this));
                }
                break;
        }
    }
}
