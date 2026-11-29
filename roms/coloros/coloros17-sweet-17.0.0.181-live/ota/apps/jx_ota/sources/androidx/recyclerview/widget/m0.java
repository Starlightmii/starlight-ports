package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class m0 extends androidx.emoji2.text.f {
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m0(e1 e1Var, int i9) {
        super(e1Var);
        this.d = i9;
    }

    @Override // androidx.emoji2.text.f
    public final int b(View view) {
        switch (this.d) {
            case 0:
                f1 f1Var = (f1) view.getLayoutParams();
                ((e1) this.f1554b).getClass();
                return e1.B(view) + ((ViewGroup.MarginLayoutParams) f1Var).rightMargin;
            default:
                f1 f1Var2 = (f1) view.getLayoutParams();
                ((e1) this.f1554b).getClass();
                return e1.y(view) + ((ViewGroup.MarginLayoutParams) f1Var2).bottomMargin;
        }
    }

    @Override // androidx.emoji2.text.f
    public final int c(View view) {
        switch (this.d) {
            case 0:
                f1 f1Var = (f1) view.getLayoutParams();
                ((e1) this.f1554b).getClass();
                return e1.A(view) + ((ViewGroup.MarginLayoutParams) f1Var).leftMargin + ((ViewGroup.MarginLayoutParams) f1Var).rightMargin;
            default:
                f1 f1Var2 = (f1) view.getLayoutParams();
                ((e1) this.f1554b).getClass();
                Rect rect = ((f1) view.getLayoutParams()).f2096b;
                return view.getMeasuredHeight() + rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) f1Var2).topMargin + ((ViewGroup.MarginLayoutParams) f1Var2).bottomMargin;
        }
    }

    @Override // androidx.emoji2.text.f
    public final int d(View view) {
        switch (this.d) {
            case 0:
                f1 f1Var = (f1) view.getLayoutParams();
                ((e1) this.f1554b).getClass();
                Rect rect = ((f1) view.getLayoutParams()).f2096b;
                return view.getMeasuredHeight() + rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) f1Var).topMargin + ((ViewGroup.MarginLayoutParams) f1Var).bottomMargin;
            default:
                f1 f1Var2 = (f1) view.getLayoutParams();
                ((e1) this.f1554b).getClass();
                return e1.A(view) + ((ViewGroup.MarginLayoutParams) f1Var2).leftMargin + ((ViewGroup.MarginLayoutParams) f1Var2).rightMargin;
        }
    }

    @Override // androidx.emoji2.text.f
    public final int e(View view) {
        switch (this.d) {
            case 0:
                f1 f1Var = (f1) view.getLayoutParams();
                ((e1) this.f1554b).getClass();
                return e1.z(view) - ((ViewGroup.MarginLayoutParams) f1Var).leftMargin;
            default:
                f1 f1Var2 = (f1) view.getLayoutParams();
                ((e1) this.f1554b).getClass();
                return e1.C(view) - ((ViewGroup.MarginLayoutParams) f1Var2).topMargin;
        }
    }

    @Override // androidx.emoji2.text.f
    public final int f() {
        switch (this.d) {
            case 0:
                return ((e1) this.f1554b).f2091n;
            default:
                return ((e1) this.f1554b).f2092o;
        }
    }

    @Override // androidx.emoji2.text.f
    public final int g() {
        switch (this.d) {
            case 0:
                e1 e1Var = (e1) this.f1554b;
                return e1Var.f2091n - e1Var.H();
            default:
                e1 e1Var2 = (e1) this.f1554b;
                return e1Var2.f2092o - e1Var2.F();
        }
    }

    @Override // androidx.emoji2.text.f
    public final int h() {
        switch (this.d) {
            case 0:
                return ((e1) this.f1554b).H();
            default:
                return ((e1) this.f1554b).F();
        }
    }

    @Override // androidx.emoji2.text.f
    public final int i() {
        switch (this.d) {
            case 0:
                return ((e1) this.f1554b).f2089l;
            default:
                return ((e1) this.f1554b).f2090m;
        }
    }

    @Override // androidx.emoji2.text.f
    public final int j() {
        switch (this.d) {
            case 0:
                return ((e1) this.f1554b).f2090m;
            default:
                return ((e1) this.f1554b).f2089l;
        }
    }

    @Override // androidx.emoji2.text.f
    public final int k() {
        switch (this.d) {
            case 0:
                return ((e1) this.f1554b).G();
            default:
                return ((e1) this.f1554b).I();
        }
    }

    @Override // androidx.emoji2.text.f
    public final int l() {
        switch (this.d) {
            case 0:
                e1 e1Var = (e1) this.f1554b;
                return (e1Var.f2091n - e1Var.G()) - e1Var.H();
            default:
                e1 e1Var2 = (e1) this.f1554b;
                return (e1Var2.f2092o - e1Var2.I()) - e1Var2.F();
        }
    }

    @Override // androidx.emoji2.text.f
    public final int n(View view) {
        switch (this.d) {
            case 0:
                e1 e1Var = (e1) this.f1554b;
                Rect rect = (Rect) this.c;
                e1Var.M(view, rect);
                return rect.right;
            default:
                e1 e1Var2 = (e1) this.f1554b;
                Rect rect2 = (Rect) this.c;
                e1Var2.M(view, rect2);
                return rect2.bottom;
        }
    }

    @Override // androidx.emoji2.text.f
    public final int o(View view) {
        switch (this.d) {
            case 0:
                e1 e1Var = (e1) this.f1554b;
                Rect rect = (Rect) this.c;
                e1Var.M(view, rect);
                return rect.left;
            default:
                e1 e1Var2 = (e1) this.f1554b;
                Rect rect2 = (Rect) this.c;
                e1Var2.M(view, rect2);
                return rect2.top;
        }
    }

    @Override // androidx.emoji2.text.f
    public final void p(int i9) {
        switch (this.d) {
            case 0:
                ((e1) this.f1554b).Q(i9);
                break;
            default:
                ((e1) this.f1554b).R(i9);
                break;
        }
    }
}
