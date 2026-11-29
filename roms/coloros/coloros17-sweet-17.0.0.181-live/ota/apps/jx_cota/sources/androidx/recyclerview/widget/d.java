package androidx.recyclerview.widget;

import android.util.Log;
import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
public final class d extends m1 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1881h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1882i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1883k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Interpolator f1884l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1885m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1886n;

    @Override // androidx.recyclerview.widget.m1
    public final void a(int i7) {
        this.d = i7;
        this.f1883k = i7;
    }

    @Override // androidx.recyclerview.widget.m1
    public final void b(RecyclerView recyclerView) {
        if (!(recyclerView instanceof COUIRecyclerView)) {
            super.b(recyclerView);
            return;
        }
        int i7 = this.f1883k;
        if (i7 >= 0) {
            this.f1883k = -1;
            recyclerView.jumpToPositionForSmoothScroller(i7);
            this.f1885m = false;
            return;
        }
        if (!this.f1885m) {
            this.f1886n = 0;
            return;
        }
        if (this.f1884l != null && this.j < 1) {
            throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
        }
        if (this.j < 1) {
            throw new IllegalStateException("Scroll duration must be a positive number");
        }
        ((COUIRecyclerView) recyclerView).getViewFlinger().b(this.f1881h, this.f1882i, this.f1884l, this.j);
        int i10 = this.f1886n + 1;
        this.f1886n = i10;
        if (i10 > 10) {
            Log.e("LinearSmoothScroller", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
        }
        this.f1885m = false;
    }

    @Override // androidx.recyclerview.widget.m1
    public final void c(int i7, int i10, Interpolator interpolator, int i11) {
        super.c(i7, i10, interpolator, i11);
        this.f1881h = i7;
        this.f1882i = i10;
        this.j = i11;
        this.f1884l = interpolator;
        this.f1885m = true;
    }
}
