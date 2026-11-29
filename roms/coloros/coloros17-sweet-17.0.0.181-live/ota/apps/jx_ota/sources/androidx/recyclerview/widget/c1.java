package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2049b;

    public /* synthetic */ c1(Object obj, int i9) {
        this.f2048a = i9;
        this.f2049b = obj;
    }

    public int a(View view) {
        switch (this.f2048a) {
            case 0:
                f1 f1Var = (f1) view.getLayoutParams();
                ((e1) this.f2049b).getClass();
                return e1.B(view) + ((ViewGroup.MarginLayoutParams) f1Var).rightMargin;
            default:
                f1 f1Var2 = (f1) view.getLayoutParams();
                ((e1) this.f2049b).getClass();
                return e1.y(view) + ((ViewGroup.MarginLayoutParams) f1Var2).bottomMargin;
        }
    }

    public int b(View view) {
        switch (this.f2048a) {
            case 0:
                f1 f1Var = (f1) view.getLayoutParams();
                ((e1) this.f2049b).getClass();
                return e1.z(view) - ((ViewGroup.MarginLayoutParams) f1Var).leftMargin;
            default:
                f1 f1Var2 = (f1) view.getLayoutParams();
                ((e1) this.f2049b).getClass();
                return e1.C(view) - ((ViewGroup.MarginLayoutParams) f1Var2).topMargin;
        }
    }

    public int c() {
        switch (this.f2048a) {
            case 0:
                e1 e1Var = (e1) this.f2049b;
                return e1Var.f2091n - e1Var.H();
            default:
                e1 e1Var2 = (e1) this.f2049b;
                return e1Var2.f2092o - e1Var2.F();
        }
    }

    public int d() {
        switch (this.f2048a) {
            case 0:
                return ((e1) this.f2049b).G();
            default:
                return ((e1) this.f2049b).I();
        }
    }
}
