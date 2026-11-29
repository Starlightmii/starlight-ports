package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class i0 extends androidx.emoji2.text.f {
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i0(a1 a1Var, int i7) {
        super(a1Var);
        this.d = i7;
    }

    @Override // androidx.emoji2.text.f
    public final int b(View view) {
        switch (this.d) {
            case 0:
                b1 b1Var = (b1) view.getLayoutParams();
                ((a1) this.f1381b).getClass();
                return a1.B(view) + ((ViewGroup.MarginLayoutParams) b1Var).rightMargin;
            default:
                b1 b1Var2 = (b1) view.getLayoutParams();
                ((a1) this.f1381b).getClass();
                return a1.y(view) + ((ViewGroup.MarginLayoutParams) b1Var2).bottomMargin;
        }
    }

    @Override // androidx.emoji2.text.f
    public final int c(View view) {
        switch (this.d) {
            case 0:
                b1 b1Var = (b1) view.getLayoutParams();
                ((a1) this.f1381b).getClass();
                return a1.A(view) + ((ViewGroup.MarginLayoutParams) b1Var).leftMargin + ((ViewGroup.MarginLayoutParams) b1Var).rightMargin;
            default:
                b1 b1Var2 = (b1) view.getLayoutParams();
                ((a1) this.f1381b).getClass();
                Rect rect = ((b1) view.getLayoutParams()).f1861b;
                return view.getMeasuredHeight() + rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) b1Var2).topMargin + ((ViewGroup.MarginLayoutParams) b1Var2).bottomMargin;
        }
    }

    @Override // androidx.emoji2.text.f
    public final int d(View view) {
        switch (this.d) {
            case 0:
                b1 b1Var = (b1) view.getLayoutParams();
                ((a1) this.f1381b).getClass();
                Rect rect = ((b1) view.getLayoutParams()).f1861b;
                return view.getMeasuredHeight() + rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) b1Var).topMargin + ((ViewGroup.MarginLayoutParams) b1Var).bottomMargin;
            default:
                b1 b1Var2 = (b1) view.getLayoutParams();
                ((a1) this.f1381b).getClass();
                return a1.A(view) + ((ViewGroup.MarginLayoutParams) b1Var2).leftMargin + ((ViewGroup.MarginLayoutParams) b1Var2).rightMargin;
        }
    }

    @Override // androidx.emoji2.text.f
    public final int e(View view) {
        switch (this.d) {
            case 0:
                b1 b1Var = (b1) view.getLayoutParams();
                ((a1) this.f1381b).getClass();
                return a1.z(view) - ((ViewGroup.MarginLayoutParams) b1Var).leftMargin;
            default:
                b1 b1Var2 = (b1) view.getLayoutParams();
                ((a1) this.f1381b).getClass();
                return a1.C(view) - ((ViewGroup.MarginLayoutParams) b1Var2).topMargin;
        }
    }

    @Override // androidx.emoji2.text.f
    public final int f() {
        switch (this.d) {
            case 0:
                return ((a1) this.f1381b).f1853n;
            default:
                return ((a1) this.f1381b).f1854o;
        }
    }

    @Override // androidx.emoji2.text.f
    public final int g() {
        switch (this.d) {
            case 0:
                a1 a1Var = (a1) this.f1381b;
                return a1Var.f1853n - a1Var.H();
            default:
                a1 a1Var2 = (a1) this.f1381b;
                return a1Var2.f1854o - a1Var2.F();
        }
    }

    @Override // androidx.emoji2.text.f
    public final int h() {
        switch (this.d) {
            case 0:
                return ((a1) this.f1381b).H();
            default:
                return ((a1) this.f1381b).F();
        }
    }

    @Override // androidx.emoji2.text.f
    public final int i() {
        switch (this.d) {
            case 0:
                return ((a1) this.f1381b).f1851l;
            default:
                return ((a1) this.f1381b).f1852m;
        }
    }

    @Override // androidx.emoji2.text.f
    public final int j() {
        switch (this.d) {
            case 0:
                return ((a1) this.f1381b).f1852m;
            default:
                return ((a1) this.f1381b).f1851l;
        }
    }

    @Override // androidx.emoji2.text.f
    public final int k() {
        switch (this.d) {
            case 0:
                return ((a1) this.f1381b).G();
            default:
                return ((a1) this.f1381b).I();
        }
    }

    @Override // androidx.emoji2.text.f
    public final int l() {
        switch (this.d) {
            case 0:
                a1 a1Var = (a1) this.f1381b;
                return (a1Var.f1853n - a1Var.G()) - a1Var.H();
            default:
                a1 a1Var2 = (a1) this.f1381b;
                return (a1Var2.f1854o - a1Var2.I()) - a1Var2.F();
        }
    }

    @Override // androidx.emoji2.text.f
    public final int m(View view) {
        switch (this.d) {
            case 0:
                a1 a1Var = (a1) this.f1381b;
                Rect rect = (Rect) this.f1382c;
                a1Var.M(view, rect);
                return rect.right;
            default:
                a1 a1Var2 = (a1) this.f1381b;
                Rect rect2 = (Rect) this.f1382c;
                a1Var2.M(view, rect2);
                return rect2.bottom;
        }
    }

    @Override // androidx.emoji2.text.f
    public final int n(View view) {
        switch (this.d) {
            case 0:
                a1 a1Var = (a1) this.f1381b;
                Rect rect = (Rect) this.f1382c;
                a1Var.M(view, rect);
                return rect.left;
            default:
                a1 a1Var2 = (a1) this.f1381b;
                Rect rect2 = (Rect) this.f1382c;
                a1Var2.M(view, rect2);
                return rect2.top;
        }
    }

    @Override // androidx.emoji2.text.f
    public final void o(int i7) {
        switch (this.d) {
            case 0:
                ((a1) this.f1381b).Q(i7);
                break;
            default:
                ((a1) this.f1381b).R(i7);
                break;
        }
    }
}
