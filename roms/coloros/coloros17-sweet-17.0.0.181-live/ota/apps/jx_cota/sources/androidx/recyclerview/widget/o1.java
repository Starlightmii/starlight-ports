package androidx.recyclerview.widget;

import android.graphics.PointF;
import android.util.Log;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class o1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public RecyclerView f2001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a1 f2002c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2003e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f2004f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2006h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2000a = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final m1 f2005g = new m1();

    public final PointF a(int i7) {
        Object objD = d();
        if (objD instanceof n1) {
            return ((n1) objD).a(i7);
        }
        Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + n1.class.getCanonicalName());
        return null;
    }

    public View b(int i7) {
        return this.f2001b.mLayout.q(i7);
    }

    public int c(View view) {
        return this.f2001b.getChildLayoutPosition(view);
    }

    public a1 d() {
        return this.f2002c;
    }

    public int e() {
        return this.f2000a;
    }

    public boolean f() {
        return this.d;
    }

    public boolean g() {
        return this.f2003e;
    }

    public void h(int i7, int i10) {
        PointF pointFA;
        RecyclerView recyclerView = this.f2001b;
        if (this.f2000a == -1 || recyclerView == null) {
            o();
        }
        if (this.d && this.f2004f == null && this.f2002c != null && (pointFA = a(this.f2000a)) != null) {
            float f2 = pointFA.x;
            if (f2 != 0.0f || pointFA.y != 0.0f) {
                recyclerView.scrollStep((int) Math.signum(f2), (int) Math.signum(pointFA.y), null);
            }
        }
        this.d = false;
        View view = this.f2004f;
        m1 m1Var = this.f2005g;
        if (view != null) {
            if (c(view) == this.f2000a) {
                View view2 = this.f2004f;
                p1 p1Var = recyclerView.mState;
                l(view2, m1Var);
                m1Var.b(recyclerView);
                o();
            } else {
                Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                this.f2004f = null;
            }
        }
        if (this.f2003e) {
            p1 p1Var2 = recyclerView.mState;
            j(i7, i10, m1Var);
            boolean z10 = m1Var.d >= 0;
            m1Var.b(recyclerView);
            if (z10 && this.f2003e) {
                this.d = true;
                recyclerView.mViewFlinger.a();
            }
        }
    }

    public void i(View view) {
        if (c(view) == e()) {
            this.f2004f = view;
        }
    }

    public abstract void j(int i7, int i10, m1 m1Var);

    public abstract void k();

    public abstract void l(View view, m1 m1Var);

    public void m(int i7) {
        this.f2000a = i7;
    }

    public void n(RecyclerView recyclerView, a1 a1Var) {
        r1 r1Var = recyclerView.mViewFlinger;
        r1Var.f2039g.removeCallbacks(r1Var);
        r1Var.f2036c.abortAnimation();
        if (this.f2006h) {
            Log.w("RecyclerView", "An instance of " + getClass().getSimpleName() + " was started more than once. Each instance of" + getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
        }
        this.f2001b = recyclerView;
        this.f2002c = a1Var;
        int i7 = this.f2000a;
        if (i7 == -1) {
            throw new IllegalArgumentException("Invalid target position");
        }
        recyclerView.mState.f2019a = i7;
        this.f2003e = true;
        this.d = true;
        this.f2004f = b(e());
        this.f2001b.mViewFlinger.a();
        this.f2006h = true;
    }

    public final void o() {
        if (this.f2003e) {
            this.f2003e = false;
            k();
            this.f2001b.mState.f2019a = -1;
            this.f2004f = null;
            this.f2000a = -1;
            this.d = false;
            a1 a1Var = this.f2002c;
            if (a1Var.f1845e == this) {
                a1Var.f1845e = null;
            }
            this.f2002c = null;
            this.f2001b = null;
        }
    }
}
