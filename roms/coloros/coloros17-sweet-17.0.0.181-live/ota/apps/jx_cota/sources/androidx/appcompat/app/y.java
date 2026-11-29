package androidx.appcompat.app;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class y extends x1.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f460b;

    public /* synthetic */ y(int i7, Object obj) {
        this.f459a = i7;
        this.f460b = obj;
    }

    @Override // i0.v0
    public final void onAnimationEnd() {
        Object obj = this.f460b;
        switch (this.f459a) {
            case 0:
                l0 l0Var = ((x) obj).f458b;
                l0Var.f393t.setAlpha(1.0f);
                l0Var.f396w.d(null);
                l0Var.f396w = null;
                break;
            case 1:
                l0 l0Var2 = (l0) obj;
                l0Var2.f393t.setAlpha(1.0f);
                l0Var2.f396w.d(null);
                l0Var2.f396w = null;
                break;
            default:
                r8.y yVar = (r8.y) obj;
                ((l0) yVar.f8692c).f393t.setVisibility(8);
                l0 l0Var3 = (l0) yVar.f8692c;
                PopupWindow popupWindow = l0Var3.f394u;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (l0Var3.f393t.getParent() instanceof View) {
                    View view = (View) l0Var3.f393t.getParent();
                    WeakHashMap weakHashMap = i0.o0.f6329a;
                    i0.d0.c(view);
                }
                l0Var3.f393t.e();
                l0Var3.f396w.d(null);
                l0Var3.f396w = null;
                ViewGroup viewGroup = l0Var3.f398y;
                WeakHashMap weakHashMap2 = i0.o0.f6329a;
                i0.d0.c(viewGroup);
                break;
        }
    }

    @Override // x1.b0, i0.v0
    public void onAnimationStart() {
        Object obj = this.f460b;
        switch (this.f459a) {
            case 0:
                ((x) obj).f458b.f393t.setVisibility(0);
                break;
            case 1:
                l0 l0Var = (l0) obj;
                l0Var.f393t.setVisibility(0);
                if (l0Var.f393t.getParent() instanceof View) {
                    View view = (View) l0Var.f393t.getParent();
                    WeakHashMap weakHashMap = i0.o0.f6329a;
                    i0.d0.c(view);
                }
                break;
        }
    }
}
