package androidx.appcompat.widget;

import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class z1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d2 f914b;

    public /* synthetic */ z1(d2 d2Var, int i9) {
        this.f913a = i9;
        this.f914b = d2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d2 d2Var = this.f914b;
        switch (this.f913a) {
            case 0:
                r1 r1Var = d2Var.c;
                if (r1Var != null) {
                    r1Var.setListSelectionHidden(true);
                    r1Var.requestLayout();
                }
                break;
            default:
                r1 r1Var2 = d2Var.c;
                if (r1Var2 != null) {
                    WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
                    if (androidx.core.view.h0.b(r1Var2) && d2Var.c.getCount() > d2Var.c.getChildCount() && d2Var.c.getChildCount() <= d2Var.f737s) {
                        d2Var.E.setInputMethodMode(2);
                        d2Var.show();
                        break;
                    }
                }
                break;
        }
    }
}
