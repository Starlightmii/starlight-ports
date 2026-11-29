package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import com.allawn.cryptography.entity.ExceptionCode;

/* JADX INFO: loaded from: classes.dex */
public abstract class e extends s1 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final DisplayMetrics f2065k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final d f2066l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public PointF f2067m;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f2071q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public COUIRecyclerView f2072r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public e1 f2074t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f2075u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f2076v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public View f2077w;
    public boolean x;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinearInterpolator f2063i = new LinearInterpolator();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final DecelerateInterpolator f2064j = new DecelerateInterpolator();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f2068n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f2069o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f2070p = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f2073s = -1;

    public e(Context context) {
        d dVar = new d();
        dVar.f2053k = -1;
        dVar.f2055m = false;
        dVar.f2056n = 0;
        this.f2066l = dVar;
        this.f2065k = context.getResources().getDisplayMetrics();
    }

    @Override // androidx.recyclerview.widget.s1
    public final View b(int i9) {
        return this.f2072r.mLayout.q(i9);
    }

    @Override // androidx.recyclerview.widget.s1
    public final int c(View view) {
        return this.f2072r.getChildLayoutPosition(view);
    }

    @Override // androidx.recyclerview.widget.s1
    public final e1 d() {
        return this.f2074t;
    }

    @Override // androidx.recyclerview.widget.s1
    public final int e() {
        return this.f2073s;
    }

    @Override // androidx.recyclerview.widget.s1
    public final boolean f() {
        return this.f2075u;
    }

    @Override // androidx.recyclerview.widget.s1
    public final boolean g() {
        return this.f2076v;
    }

    @Override // androidx.recyclerview.widget.s1
    public final void h(int i9, int i10) {
        PointF pointFA;
        COUIRecyclerView cOUIRecyclerView = this.f2072r;
        int i11 = this.f2073s;
        if (i11 == -1 || cOUIRecyclerView == null) {
            s();
            return;
        }
        if (this.f2075u && this.f2077w == null && this.f2074t != null && (pointFA = a(i11)) != null) {
            float f3 = pointFA.x;
            if (f3 != 0.0f || pointFA.y != 0.0f) {
                cOUIRecyclerView.scrollStep((int) Math.signum(f3), (int) Math.signum(pointFA.y), null);
            }
        }
        this.f2075u = false;
        View view = this.f2077w;
        d dVar = this.f2066l;
        if (view != null) {
            if (this.f2072r.getChildLayoutPosition(view) == this.f2073s) {
                l(this.f2077w, dVar);
                dVar.b(cOUIRecyclerView);
                s();
            } else {
                Log.e("LinearSmoothScroller", "Passed over target position while smooth scrolling.");
                this.f2077w = null;
            }
        }
        if (this.f2076v) {
            j(i9, i10, dVar);
            boolean z10 = dVar.f2053k >= 0;
            dVar.b(cOUIRecyclerView);
            if (z10 && this.f2076v) {
                this.f2075u = true;
                cOUIRecyclerView.getViewFlinger().a();
            }
        }
    }

    @Override // androidx.recyclerview.widget.s1
    public final void i(View view) {
        if (this.f2072r.getChildLayoutPosition(view) == this.f2073s) {
            this.f2077w = view;
        }
    }

    @Override // androidx.recyclerview.widget.s1
    public final void j(int i9, int i10, q1 q1Var) {
        if (this.f2072r.mLayout.v() == 0) {
            o();
            return;
        }
        int i11 = this.f2068n;
        int i12 = i11 - i9;
        if (i11 * i12 <= 0) {
            i12 = 0;
        }
        this.f2068n = i12;
        int i13 = this.f2069o;
        int i14 = i13 - i10;
        int i15 = i13 * i14 > 0 ? i14 : 0;
        this.f2069o = i15;
        if (i12 == 0 && i15 == 0) {
            PointF pointFA = a(this.f2073s);
            if (pointFA != null) {
                float f3 = pointFA.x;
                if (f3 != 0.0f || pointFA.y != 0.0f) {
                    float f10 = pointFA.y;
                    float fSqrt = (float) Math.sqrt((f10 * f10) + (f3 * f3));
                    float f11 = pointFA.x / fSqrt;
                    pointFA.x = f11;
                    float f12 = pointFA.y / fSqrt;
                    pointFA.y = f12;
                    this.f2067m = pointFA;
                    this.f2068n = (int) (f11 * 10000.0f);
                    this.f2069o = (int) (f12 * 10000.0f);
                    q1Var.c((int) (this.f2068n * 1.2f), (int) (this.f2069o * 1.2f), this.f2063i, (int) (r(ExceptionCode.ACCESS_ID_INCONSISTENT_ERROR) * 1.2f));
                    return;
                }
            }
            q1Var.a(this.f2073s);
            o();
        }
    }

    @Override // androidx.recyclerview.widget.s1
    public final void k() {
        if (this.f2076v) {
            this.f2068n = 0;
            this.f2069o = 0;
            this.f2067m = null;
            this.f2076v = false;
            this.f2072r.mState.f2219a = -1;
            this.f2077w = null;
            this.f2073s = -1;
            this.f2075u = false;
            e1 e1Var = this.f2074t;
            if (e1Var.f2082e == this) {
                e1Var.f2082e = null;
            }
            this.f2074t = null;
            this.f2072r = null;
        }
    }

    @Override // androidx.recyclerview.widget.s1
    public final void m(int i9) {
        this.f2073s = i9;
    }

    @Override // androidx.recyclerview.widget.s1
    public final void n(RecyclerView recyclerView, e1 e1Var) {
        if (!(recyclerView instanceof COUIRecyclerView)) {
            super.n(recyclerView, e1Var);
            return;
        }
        COUIRecyclerView cOUIRecyclerView = (COUIRecyclerView) recyclerView;
        cOUIRecyclerView.getViewFlinger().c();
        if (this.x) {
            Log.w("LinearSmoothScroller", "An instance of " + getClass().getSimpleName() + " was started more than once. Each instance of" + getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
        }
        this.f2072r = cOUIRecyclerView;
        this.f2074t = e1Var;
        int i9 = this.f2073s;
        if (i9 == -1) {
            throw new IllegalArgumentException("Invalid target position");
        }
        cOUIRecyclerView.mState.f2219a = i9;
        this.f2076v = true;
        this.f2075u = true;
        this.f2077w = b(i9);
        this.f2072r.getViewFlinger().a();
        this.x = true;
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
        if (!this.f2070p) {
            this.f2071q = q(this.f2065k);
            this.f2070p = true;
        }
        return (int) Math.ceil(fAbs * this.f2071q);
    }

    public final void s() {
        if (this.f2076v) {
            this.f2076v = false;
            k();
            this.f2072r.mState.f2219a = -1;
            this.f2077w = null;
            this.f2073s = -1;
            this.f2075u = false;
            e1 e1Var = this.f2074t;
            if (e1Var.f2082e == this) {
                e1Var.f2082e = null;
            }
            this.f2074t = null;
            this.f2072r = null;
        }
    }
}
