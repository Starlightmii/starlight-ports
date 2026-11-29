package androidx.recyclerview.widget;

import android.util.Log;
import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
public class q1 {
    public int d = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2189f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2190g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2186a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2187b = 0;
    public int c = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Interpolator f2188e = null;

    public void a(int i9) {
        this.d = i9;
    }

    public void b(RecyclerView recyclerView) {
        int i9 = this.d;
        if (i9 >= 0) {
            this.d = -1;
            recyclerView.jumpToPositionForSmoothScroller(i9);
            this.f2189f = false;
            return;
        }
        if (!this.f2189f) {
            this.f2190g = 0;
            return;
        }
        Interpolator interpolator = this.f2188e;
        if (interpolator != null && this.c < 1) {
            throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
        }
        int i10 = this.c;
        if (i10 < 1) {
            throw new IllegalStateException("Scroll duration must be a positive number");
        }
        recyclerView.mViewFlinger.b(this.f2186a, this.f2187b, interpolator, i10);
        int i11 = this.f2190g + 1;
        this.f2190g = i11;
        if (i11 > 10) {
            Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
        }
        this.f2189f = false;
    }

    public void c(int i9, int i10, Interpolator interpolator, int i11) {
        this.f2186a = i9;
        this.f2187b = i10;
        this.c = i11;
        this.f2188e = interpolator;
        this.f2189f = true;
    }
}
