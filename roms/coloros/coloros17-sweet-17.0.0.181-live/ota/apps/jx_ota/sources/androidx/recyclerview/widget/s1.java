package androidx.recyclerview.widget;

import android.graphics.PointF;
import android.util.Log;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class s1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public RecyclerView f2201b;
    public e1 c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2202e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f2203f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2205h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2200a = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q1 f2204g = new q1();

    public final PointF a(int i9) {
        Object objD = d();
        if (objD instanceof r1) {
            return ((r1) objD).a(i9);
        }
        Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + r1.class.getCanonicalName());
        return null;
    }

    public View b(int i9) {
        return this.f2201b.mLayout.q(i9);
    }

    public int c(View view) {
        return this.f2201b.getChildLayoutPosition(view);
    }

    public e1 d() {
        return this.c;
    }

    public int e() {
        return this.f2200a;
    }

    public boolean f() {
        return this.d;
    }

    public boolean g() {
        return this.f2202e;
    }

    public void h(int i9, int i10) {
        PointF pointFA;
        RecyclerView recyclerView = this.f2201b;
        if (this.f2200a == -1 || recyclerView == null) {
            o();
        }
        if (this.d && this.f2203f == null && this.c != null && (pointFA = a(this.f2200a)) != null) {
            float f3 = pointFA.x;
            if (f3 != 0.0f || pointFA.y != 0.0f) {
                recyclerView.scrollStep((int) Math.signum(f3), (int) Math.signum(pointFA.y), null);
            }
        }
        this.d = false;
        View view = this.f2203f;
        q1 q1Var = this.f2204g;
        if (view != null) {
            if (c(view) == this.f2200a) {
                View view2 = this.f2203f;
                t1 t1Var = recyclerView.mState;
                l(view2, q1Var);
                q1Var.b(recyclerView);
                o();
            } else {
                Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                this.f2203f = null;
            }
        }
        if (this.f2202e) {
            t1 t1Var2 = recyclerView.mState;
            j(i9, i10, q1Var);
            boolean z10 = q1Var.d >= 0;
            q1Var.b(recyclerView);
            if (z10 && this.f2202e) {
                this.d = true;
                recyclerView.mViewFlinger.a();
            }
        }
    }

    public void i(View view) {
        if (c(view) == e()) {
            this.f2203f = view;
        }
    }

    public abstract void j(int i9, int i10, q1 q1Var);

    public abstract void k();

    public abstract void l(View view, q1 q1Var);

    public void m(int i9) {
        this.f2200a = i9;
    }

    public void n(RecyclerView recyclerView, e1 e1Var) {
        v1 v1Var = recyclerView.mViewFlinger;
        v1Var.f2238g.removeCallbacks(v1Var);
        v1Var.c.abortAnimation();
        if (this.f2205h) {
            Log.w("RecyclerView", "An instance of " + getClass().getSimpleName() + " was started more than once. Each instance of" + getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
        }
        this.f2201b = recyclerView;
        this.c = e1Var;
        int i9 = this.f2200a;
        if (i9 == -1) {
            throw new IllegalArgumentException("Invalid target position");
        }
        recyclerView.mState.f2219a = i9;
        this.f2202e = true;
        this.d = true;
        this.f2203f = b(e());
        this.f2201b.mViewFlinger.a();
        this.f2205h = true;
    }

    public final void o() {
        if (this.f2202e) {
            this.f2202e = false;
            k();
            this.f2201b.mState.f2219a = -1;
            this.f2203f = null;
            this.f2200a = -1;
            this.d = false;
            e1 e1Var = this.c;
            if (e1Var.f2082e == this) {
                e1Var.f2082e = null;
            }
            this.c = null;
            this.f2201b = null;
        }
    }
}
