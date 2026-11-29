package androidx.appcompat.app;

import android.view.ViewGroup;
import androidx.core.view.z0;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f0 f507b;

    public /* synthetic */ r(f0 f0Var, int i9) {
        this.f506a = i9;
        this.f507b = f0Var;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002a  */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z10;
        ViewGroup viewGroup;
        f0 f0Var = this.f507b;
        switch (this.f506a) {
            case 0:
                if ((f0Var.d0 & 1) != 0) {
                    f0Var.s(0);
                }
                if ((f0Var.d0 & 4096) != 0) {
                    f0Var.s(108);
                }
                f0Var.f430c0 = false;
                f0Var.d0 = 0;
                break;
            default:
                f0Var.A.showAtLocation(f0Var.f449z, 55, 0, 0);
                z0 z0Var = f0Var.C;
                if (z0Var != null) {
                    z0Var.b();
                }
                if (f0Var.D && (viewGroup = f0Var.E) != null) {
                    WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
                    z10 = androidx.core.view.h0.c(viewGroup);
                }
                if (!z10) {
                    f0Var.f449z.setAlpha(1.0f);
                    f0Var.f449z.setVisibility(0);
                } else {
                    f0Var.f449z.setAlpha(0.0f);
                    z0 z0VarA = androidx.core.view.t0.a(f0Var.f449z);
                    z0VarA.a(1.0f);
                    f0Var.C = z0VarA;
                    z0VarA.d(new s(this, 0));
                }
                break;
        }
    }
}
