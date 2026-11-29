package androidx.appcompat.app;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class s extends a8.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f510h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f511i;

    public /* synthetic */ s(Object obj, int i9) {
        this.f510h = i9;
        this.f511i = obj;
    }

    @Override // androidx.core.view.a1
    public final void a() {
        Object obj = this.f511i;
        switch (this.f510h) {
            case 0:
                r rVar = (r) obj;
                rVar.f507b.f449z.setAlpha(1.0f);
                f0 f0Var = rVar.f507b;
                f0Var.C.d(null);
                f0Var.C = null;
                break;
            case 1:
                f0 f0Var2 = (f0) obj;
                f0Var2.f449z.setAlpha(1.0f);
                f0Var2.C.d(null);
                f0Var2.C = null;
                break;
            default:
                aa.g gVar = (aa.g) obj;
                ((f0) gVar.c).f449z.setVisibility(8);
                f0 f0Var3 = (f0) gVar.c;
                PopupWindow popupWindow = f0Var3.A;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (f0Var3.f449z.getParent() instanceof View) {
                    View view = (View) f0Var3.f449z.getParent();
                    WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
                    androidx.core.view.i0.c(view);
                }
                f0Var3.f449z.e();
                f0Var3.C.d(null);
                f0Var3.C = null;
                ViewGroup viewGroup = f0Var3.E;
                WeakHashMap weakHashMap2 = androidx.core.view.t0.f1408a;
                androidx.core.view.i0.c(viewGroup);
                break;
        }
    }

    @Override // a8.e, androidx.core.view.a1
    public void c() {
        Object obj = this.f511i;
        switch (this.f510h) {
            case 0:
                ((r) obj).f507b.f449z.setVisibility(0);
                break;
            case 1:
                f0 f0Var = (f0) obj;
                f0Var.f449z.setVisibility(0);
                if (f0Var.f449z.getParent() instanceof View) {
                    View view = (View) f0Var.f449z.getParent();
                    WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
                    androidx.core.view.i0.c(view);
                }
                break;
        }
    }
}
