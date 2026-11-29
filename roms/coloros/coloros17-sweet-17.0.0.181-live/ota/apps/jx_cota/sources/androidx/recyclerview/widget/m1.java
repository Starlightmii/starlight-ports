package androidx.recyclerview.widget;

import android.util.Log;
import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
public class m1 {
    public int d = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1986f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1987g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1982a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1983b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1984c = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Interpolator f1985e = null;

    public void a(int i7) {
        this.d = i7;
    }

    public void b(RecyclerView recyclerView) {
        int i7 = this.d;
        if (i7 >= 0) {
            this.d = -1;
            recyclerView.jumpToPositionForSmoothScroller(i7);
            this.f1986f = false;
            return;
        }
        if (!this.f1986f) {
            this.f1987g = 0;
            return;
        }
        Interpolator interpolator = this.f1985e;
        if (interpolator != null && this.f1984c < 1) {
            throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
        }
        int i10 = this.f1984c;
        if (i10 < 1) {
            throw new IllegalStateException("Scroll duration must be a positive number");
        }
        recyclerView.mViewFlinger.b(this.f1982a, this.f1983b, interpolator, i10);
        int i11 = this.f1987g + 1;
        this.f1987g = i11;
        if (i11 > 10) {
            Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
        }
        this.f1986f = false;
    }

    public void c(int i7, int i10, Interpolator interpolator, int i11) {
        this.f1982a = i7;
        this.f1983b = i10;
        this.f1984c = i11;
        this.f1985e = interpolator;
        this.f1986f = true;
    }
}
