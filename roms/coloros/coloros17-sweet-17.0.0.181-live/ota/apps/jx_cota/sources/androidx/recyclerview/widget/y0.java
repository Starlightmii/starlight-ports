package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2097b;

    public /* synthetic */ y0(int i7, Object obj) {
        this.f2096a = i7;
        this.f2097b = obj;
    }

    public int a(View view) {
        switch (this.f2096a) {
            case 0:
                b1 b1Var = (b1) view.getLayoutParams();
                ((a1) this.f2097b).getClass();
                return a1.B(view) + ((ViewGroup.MarginLayoutParams) b1Var).rightMargin;
            default:
                b1 b1Var2 = (b1) view.getLayoutParams();
                ((a1) this.f2097b).getClass();
                return a1.y(view) + ((ViewGroup.MarginLayoutParams) b1Var2).bottomMargin;
        }
    }

    public int b(View view) {
        switch (this.f2096a) {
            case 0:
                b1 b1Var = (b1) view.getLayoutParams();
                ((a1) this.f2097b).getClass();
                return a1.z(view) - ((ViewGroup.MarginLayoutParams) b1Var).leftMargin;
            default:
                b1 b1Var2 = (b1) view.getLayoutParams();
                ((a1) this.f2097b).getClass();
                return a1.C(view) - ((ViewGroup.MarginLayoutParams) b1Var2).topMargin;
        }
    }

    public int c() {
        switch (this.f2096a) {
            case 0:
                a1 a1Var = (a1) this.f2097b;
                return a1Var.f1853n - a1Var.H();
            default:
                a1 a1Var2 = (a1) this.f2097b;
                return a1Var2.f1854o - a1Var2.F();
        }
    }

    public int d() {
        switch (this.f2096a) {
            case 0:
                return ((a1) this.f2097b).G();
            default:
                return ((a1) this.f2097b).I();
        }
    }
}
