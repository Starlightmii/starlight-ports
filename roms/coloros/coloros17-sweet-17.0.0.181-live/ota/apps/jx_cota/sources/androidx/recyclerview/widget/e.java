package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* JADX INFO: loaded from: classes.dex */
public abstract class e extends o1 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final DisplayMetrics f1895k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final d f1896l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public PointF f1897m;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f1901q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public COUIRecyclerView f1902r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public a1 f1904t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f1905u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f1906v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public View f1907w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f1908x;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinearInterpolator f1894i = new LinearInterpolator();
    public final DecelerateInterpolator j = new DecelerateInterpolator();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1898n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f1899o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f1900p = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1903s = -1;

    public e(Context context) {
        d dVar = new d();
        dVar.f1883k = -1;
        dVar.f1885m = false;
        dVar.f1886n = 0;
        this.f1896l = dVar;
        this.f1895k = context.getResources().getDisplayMetrics();
    }

    @Override // androidx.recyclerview.widget.o1
    public final View b(int i7) {
        return this.f1902r.mLayout.q(i7);
    }

    @Override // androidx.recyclerview.widget.o1
    public final int c(View view) {
        return this.f1902r.getChildLayoutPosition(view);
    }

    @Override // androidx.recyclerview.widget.o1
    public final a1 d() {
        return this.f1904t;
    }

    @Override // androidx.recyclerview.widget.o1
    public final int e() {
        return this.f1903s;
    }

    @Override // androidx.recyclerview.widget.o1
    public final boolean f() {
        return this.f1905u;
    }

    @Override // androidx.recyclerview.widget.o1
    public final boolean g() {
        return this.f1906v;
    }

    @Override // androidx.recyclerview.widget.o1
    public final void h(int i7, int i10) {
        PointF pointFA;
        COUIRecyclerView cOUIRecyclerView = this.f1902r;
        int i11 = this.f1903s;
        if (i11 == -1 || cOUIRecyclerView == null) {
            s();
            return;
        }
        if (this.f1905u && this.f1907w == null && this.f1904t != null && (pointFA = a(i11)) != null) {
            float f2 = pointFA.x;
            if (f2 != 0.0f || pointFA.y != 0.0f) {
                cOUIRecyclerView.scrollStep((int) Math.signum(f2), (int) Math.signum(pointFA.y), null);
            }
        }
        this.f1905u = false;
        View view = this.f1907w;
        d dVar = this.f1896l;
        if (view != null) {
            if (this.f1902r.getChildLayoutPosition(view) == this.f1903s) {
                l(this.f1907w, dVar);
                dVar.b(cOUIRecyclerView);
                s();
            } else {
                Log.e("LinearSmoothScroller", "Passed over target position while smooth scrolling.");
                this.f1907w = null;
            }
        }
        if (this.f1906v) {
            j(i7, i10, dVar);
            boolean z10 = dVar.f1883k >= 0;
            dVar.b(cOUIRecyclerView);
            if (z10 && this.f1906v) {
                this.f1905u = true;
                cOUIRecyclerView.getViewFlinger().a();
            }
        }
    }

    @Override // androidx.recyclerview.widget.o1
    public final void i(View view) {
        if (this.f1902r.getChildLayoutPosition(view) == this.f1903s) {
            this.f1907w = view;
        }
    }

    @Override // androidx.recyclerview.widget.o1
    public final void j(int i7, int i10, m1 m1Var) {
        if (this.f1902r.mLayout.v() == 0) {
            o();
            return;
        }
        int i11 = this.f1898n;
        int i12 = i11 - i7;
        if (i11 * i12 <= 0) {
            i12 = 0;
        }
        this.f1898n = i12;
        int i13 = this.f1899o;
        int i14 = i13 - i10;
        int i15 = i13 * i14 > 0 ? i14 : 0;
        this.f1899o = i15;
        if (i12 == 0 && i15 == 0) {
            PointF pointFA = a(this.f1903s);
            if (pointFA != null) {
                float f2 = pointFA.x;
                if (f2 != 0.0f || pointFA.y != 0.0f) {
                    float f10 = pointFA.y;
                    float fSqrt = (float) Math.sqrt((f10 * f10) + (f2 * f2));
                    float f11 = pointFA.x / fSqrt;
                    pointFA.x = f11;
                    float f12 = pointFA.y / fSqrt;
                    pointFA.y = f12;
                    this.f1897m = pointFA;
                    this.f1898n = (int) (f11 * 10000.0f);
                    this.f1899o = (int) (f12 * 10000.0f);
                    m1Var.c((int) (this.f1898n * 1.2f), (int) (this.f1899o * 1.2f), this.f1894i, (int) (r(10000) * 1.2f));
                    return;
                }
            }
            m1Var.a(this.f1903s);
            o();
        }
    }

    @Override // androidx.recyclerview.widget.o1
    public final void k() {
        if (this.f1906v) {
            this.f1898n = 0;
            this.f1899o = 0;
            this.f1897m = null;
            this.f1906v = false;
            this.f1902r.mState.f2019a = -1;
            this.f1907w = null;
            this.f1903s = -1;
            this.f1905u = false;
            a1 a1Var = this.f1904t;
            if (a1Var.f1845e == this) {
                a1Var.f1845e = null;
            }
            this.f1904t = null;
            this.f1902r = null;
        }
    }

    @Override // androidx.recyclerview.widget.o1
    public final void m(int i7) {
        this.f1903s = i7;
    }

    @Override // androidx.recyclerview.widget.o1
    public final void n(RecyclerView recyclerView, a1 a1Var) {
        if (!(recyclerView instanceof COUIRecyclerView)) {
            super.n(recyclerView, a1Var);
            return;
        }
        COUIRecyclerView cOUIRecyclerView = (COUIRecyclerView) recyclerView;
        cOUIRecyclerView.getViewFlinger().c();
        if (this.f1908x) {
            Log.w("LinearSmoothScroller", "An instance of " + getClass().getSimpleName() + " was started more than once. Each instance of" + getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
        }
        this.f1902r = cOUIRecyclerView;
        this.f1904t = a1Var;
        int i7 = this.f1903s;
        if (i7 == -1) {
            throw new IllegalArgumentException("Invalid target position");
        }
        cOUIRecyclerView.mState.f2019a = i7;
        this.f1906v = true;
        this.f1905u = true;
        this.f1907w = b(i7);
        this.f1902r.getViewFlinger().a();
        this.f1908x = true;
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
        if (!this.f1900p) {
            this.f1901q = q(this.f1895k);
            this.f1900p = true;
        }
        return (int) Math.ceil(fAbs * this.f1901q);
    }

    public final void s() {
        if (this.f1906v) {
            this.f1906v = false;
            k();
            this.f1902r.mState.f2019a = -1;
            this.f1907w = null;
            this.f1903s = -1;
            this.f1905u = false;
            a1 a1Var = this.f1904t;
            if (a1Var.f1845e == this) {
                a1Var.f1845e = null;
            }
            this.f1904t = null;
            this.f1902r = null;
        }
    }
}
