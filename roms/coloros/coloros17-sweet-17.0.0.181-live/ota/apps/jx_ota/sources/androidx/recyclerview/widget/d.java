package androidx.recyclerview.widget;

import android.util.Log;
import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
public final class d extends q1 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2050h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2051i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2052j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2053k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Interpolator f2054l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f2055m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f2056n;

    @Override // androidx.recyclerview.widget.q1
    public final void a(int i9) {
        this.d = i9;
        this.f2053k = i9;
    }

    @Override // androidx.recyclerview.widget.q1
    public final void b(RecyclerView recyclerView) {
        if (!(recyclerView instanceof COUIRecyclerView)) {
            super.b(recyclerView);
            return;
        }
        int i9 = this.f2053k;
        if (i9 >= 0) {
            this.f2053k = -1;
            recyclerView.jumpToPositionForSmoothScroller(i9);
            this.f2055m = false;
            return;
        }
        if (!this.f2055m) {
            this.f2056n = 0;
            return;
        }
        if (this.f2054l != null && this.f2052j < 1) {
            throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
        }
        if (this.f2052j < 1) {
            throw new IllegalStateException("Scroll duration must be a positive number");
        }
        ((COUIRecyclerView) recyclerView).getViewFlinger().b(this.f2050h, this.f2051i, this.f2054l, this.f2052j);
        int i10 = this.f2056n + 1;
        this.f2056n = i10;
        if (i10 > 10) {
            Log.e("LinearSmoothScroller", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
        }
        this.f2055m = false;
    }

    @Override // androidx.recyclerview.widget.q1
    public final void c(int i9, int i10, Interpolator interpolator, int i11) {
        super.c(i9, i10, interpolator, i11);
        this.f2050h = i9;
        this.f2051i = i10;
        this.f2052j = i11;
        this.f2054l = interpolator;
        this.f2055m = true;
    }
}
