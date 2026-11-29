package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* JADX INFO: loaded from: classes.dex */
public class h0 extends o1 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public PointF f1941k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final DisplayMetrics f1942l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f1944n;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinearInterpolator f1940i = new LinearInterpolator();
    public final DecelerateInterpolator j = new DecelerateInterpolator();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1943m = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f1945o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1946p = 0;

    public h0(Context context) {
        this.f1942l = context.getResources().getDisplayMetrics();
    }

    @Override // androidx.recyclerview.widget.o1
    public final void j(int i7, int i10, m1 m1Var) {
        if (this.f2001b.mLayout.v() == 0) {
            o();
            return;
        }
        int i11 = this.f1945o;
        int i12 = i11 - i7;
        if (i11 * i12 <= 0) {
            i12 = 0;
        }
        this.f1945o = i12;
        int i13 = this.f1946p;
        int i14 = i13 - i10;
        int i15 = i13 * i14 > 0 ? i14 : 0;
        this.f1946p = i15;
        if (i12 == 0 && i15 == 0) {
            PointF pointFA = a(this.f2000a);
            if (pointFA != null) {
                float f2 = pointFA.x;
                if (f2 != 0.0f || pointFA.y != 0.0f) {
                    float f10 = pointFA.y;
                    float fSqrt = (float) Math.sqrt((f10 * f10) + (f2 * f2));
                    float f11 = pointFA.x / fSqrt;
                    pointFA.x = f11;
                    float f12 = pointFA.y / fSqrt;
                    pointFA.y = f12;
                    this.f1941k = pointFA;
                    this.f1945o = (int) (f11 * 10000.0f);
                    this.f1946p = (int) (f12 * 10000.0f);
                    m1Var.c((int) (this.f1945o * 1.2f), (int) (this.f1946p * 1.2f), this.f1940i, (int) (r(10000) * 1.2f));
                    return;
                }
            }
            m1Var.d = this.f2000a;
            o();
        }
    }

    @Override // androidx.recyclerview.widget.o1
    public final void k() {
        this.f1946p = 0;
        this.f1945o = 0;
        this.f1941k = null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0015  */
    /* JADX WARN: Code duplicated, block: B:26:0x005a  */
    @Override // androidx.recyclerview.widget.o1
    public void l(View view, m1 m1Var) {
        int i7;
        h0 h0Var;
        int iP;
        int i10;
        PointF pointF = this.f1941k;
        int iP2 = 0;
        if (pointF != null) {
            float f2 = pointF.x;
            if (f2 == 0.0f) {
                i7 = 0;
            } else {
                i7 = f2 > 0.0f ? 1 : -1;
            }
        } else {
            i7 = 0;
        }
        a1 a1Var = this.f2002c;
        if (a1Var == null || !a1Var.d()) {
            h0Var = this;
            iP = 0;
        } else {
            b1 b1Var = (b1) view.getLayoutParams();
            h0Var = this;
            iP = h0Var.p(a1.z(view) - ((ViewGroup.MarginLayoutParams) b1Var).leftMargin, a1.B(view) + ((ViewGroup.MarginLayoutParams) b1Var).rightMargin, a1Var.G(), a1Var.f1853n - a1Var.H(), i7);
        }
        PointF pointF2 = h0Var.f1941k;
        if (pointF2 != null) {
            float f10 = pointF2.y;
            if (f10 == 0.0f) {
                i10 = 0;
            } else {
                i10 = f10 > 0.0f ? 1 : -1;
            }
        } else {
            i10 = 0;
        }
        a1 a1Var2 = h0Var.f2002c;
        if (a1Var2 != null && a1Var2.e()) {
            b1 b1Var2 = (b1) view.getLayoutParams();
            iP2 = h0Var.p(a1.C(view) - ((ViewGroup.MarginLayoutParams) b1Var2).topMargin, a1.y(view) + ((ViewGroup.MarginLayoutParams) b1Var2).bottomMargin, a1Var2.I(), a1Var2.f1854o - a1Var2.F(), i10);
        }
        int iCeil = (int) Math.ceil(((double) h0Var.r((int) Math.sqrt((iP2 * iP2) + (iP * iP)))) / 0.3356d);
        if (iCeil > 0) {
            m1Var.c(-iP, -iP2, h0Var.j, iCeil);
        }
    }

    public final int p(int i7, int i10, int i11, int i12, int i13) {
        if (i13 == -1) {
            return i11 - i7;
        }
        if (i13 != 0) {
            if (i13 == 1) {
                return i12 - i10;
            }
            throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
        int i14 = i11 - i7;
        if (i14 > 0) {
            return i14;
        }
        int i15 = i12 - i10;
        if (i15 < 0) {
            return i15;
        }
        return 0;
    }

    public float q(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    public int r(int i7) {
        float fAbs = Math.abs(i7);
        if (!this.f1943m) {
            this.f1944n = q(this.f1942l);
            this.f1943m = true;
        }
        return (int) Math.ceil(fAbs * this.f1944n);
    }
}
