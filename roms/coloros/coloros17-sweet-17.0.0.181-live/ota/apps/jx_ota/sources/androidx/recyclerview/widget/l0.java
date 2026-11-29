package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import com.allawn.cryptography.entity.ExceptionCode;

/* JADX INFO: loaded from: classes.dex */
public class l0 extends s1 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public PointF f2152k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final DisplayMetrics f2153l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f2155n;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinearInterpolator f2150i = new LinearInterpolator();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final DecelerateInterpolator f2151j = new DecelerateInterpolator();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f2154m = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f2156o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f2157p = 0;

    public l0(Context context) {
        this.f2153l = context.getResources().getDisplayMetrics();
    }

    @Override // androidx.recyclerview.widget.s1
    public final void j(int i9, int i10, q1 q1Var) {
        if (this.f2201b.mLayout.v() == 0) {
            o();
            return;
        }
        int i11 = this.f2156o;
        int i12 = i11 - i9;
        if (i11 * i12 <= 0) {
            i12 = 0;
        }
        this.f2156o = i12;
        int i13 = this.f2157p;
        int i14 = i13 - i10;
        int i15 = i13 * i14 > 0 ? i14 : 0;
        this.f2157p = i15;
        if (i12 == 0 && i15 == 0) {
            PointF pointFA = a(this.f2200a);
            if (pointFA != null) {
                float f3 = pointFA.x;
                if (f3 != 0.0f || pointFA.y != 0.0f) {
                    float f10 = pointFA.y;
                    float fSqrt = (float) Math.sqrt((f10 * f10) + (f3 * f3));
                    float f11 = pointFA.x / fSqrt;
                    pointFA.x = f11;
                    float f12 = pointFA.y / fSqrt;
                    pointFA.y = f12;
                    this.f2152k = pointFA;
                    this.f2156o = (int) (f11 * 10000.0f);
                    this.f2157p = (int) (f12 * 10000.0f);
                    q1Var.c((int) (this.f2156o * 1.2f), (int) (this.f2157p * 1.2f), this.f2150i, (int) (r(ExceptionCode.ACCESS_ID_INCONSISTENT_ERROR) * 1.2f));
                    return;
                }
            }
            q1Var.d = this.f2200a;
            o();
        }
    }

    @Override // androidx.recyclerview.widget.s1
    public final void k() {
        this.f2157p = 0;
        this.f2156o = 0;
        this.f2152k = null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0015  */
    /* JADX WARN: Code duplicated, block: B:26:0x0059  */
    @Override // androidx.recyclerview.widget.s1
    public void l(View view, q1 q1Var) {
        int i9;
        int iP;
        int i10;
        PointF pointF = this.f2152k;
        int iP2 = 0;
        if (pointF != null) {
            float f3 = pointF.x;
            if (f3 == 0.0f) {
                i9 = 0;
            } else {
                i9 = f3 > 0.0f ? 1 : -1;
            }
        } else {
            i9 = 0;
        }
        e1 e1Var = this.c;
        if (e1Var == null || !e1Var.d()) {
            iP = 0;
        } else {
            f1 f1Var = (f1) view.getLayoutParams();
            iP = p(e1.z(view) - ((ViewGroup.MarginLayoutParams) f1Var).leftMargin, e1.B(view) + ((ViewGroup.MarginLayoutParams) f1Var).rightMargin, e1Var.G(), e1Var.f2091n - e1Var.H(), i9);
        }
        PointF pointF2 = this.f2152k;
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
        e1 e1Var2 = this.c;
        if (e1Var2 != null && e1Var2.e()) {
            f1 f1Var2 = (f1) view.getLayoutParams();
            iP2 = p(e1.C(view) - ((ViewGroup.MarginLayoutParams) f1Var2).topMargin, e1.y(view) + ((ViewGroup.MarginLayoutParams) f1Var2).bottomMargin, e1Var2.I(), e1Var2.f2092o - e1Var2.F(), i10);
        }
        int iCeil = (int) Math.ceil(((double) r((int) Math.sqrt((iP2 * iP2) + (iP * iP)))) / 0.3356d);
        if (iCeil > 0) {
            q1Var.c(-iP, -iP2, this.f2151j, iCeil);
        }
    }

    public final int p(int i9, int i10, int i11, int i12, int i13) {
        if (i13 == -1) {
            return i11 - i9;
        }
        if (i13 != 0) {
            if (i13 == 1) {
                return i12 - i10;
            }
            throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
        int i14 = i11 - i9;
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

    public int r(int i9) {
        float fAbs = Math.abs(i9);
        if (!this.f2154m) {
            this.f2155n = q(this.f2153l);
            this.f2154m = true;
        }
        return (int) Math.ceil(fAbs * this.f2155n);
    }
}
