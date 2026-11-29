package d5;

import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.OverScroller;

/* JADX INFO: loaded from: classes.dex */
public final class f extends OverScroller implements c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final d f5441f = new d(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f5442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e f5443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Interpolator f5444c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g f5445e;

    @Override // d5.c
    public final void a(int i7) {
        if (i7 == -1) {
            return;
        }
        e eVar = this.f5442a;
        eVar.f5428c = i7;
        eVar.f5435l = i7 - eVar.f5426a;
        eVar.f5436m = false;
    }

    @Override // android.widget.OverScroller, d5.c
    public final void abortAnimation() {
        e eVar = this.f5442a;
        eVar.f5427b = eVar.f5428c;
        eVar.f5436m = true;
        e eVar2 = this.f5443b;
        eVar2.f5427b = eVar2.f5428c;
        eVar2.f5436m = true;
        this.f5445e.b(false);
    }

    @Override // d5.c
    public final float b() {
        return this.f5442a.f5429e;
    }

    @Override // d5.c
    public final int c() {
        return this.f5442a.f5427b;
    }

    @Override // android.widget.OverScroller, d5.c
    public final boolean computeScrollOffset() {
        if (h()) {
            return false;
        }
        int i7 = this.d;
        e eVar = this.f5443b;
        e eVar2 = this.f5442a;
        if (i7 == 0) {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis() - eVar2.f5431g;
            int i10 = eVar2.f5432h;
            if (jCurrentAnimationTimeMillis >= i10) {
                abortAnimation();
                return true;
            }
            float interpolation = this.f5444c.getInterpolation(jCurrentAnimationTimeMillis / i10);
            int i11 = eVar2.f5426a;
            eVar2.f5427b = Math.round((eVar2.f5428c - i11) * interpolation) + i11;
            int i12 = eVar.f5426a;
            eVar.f5427b = Math.round(interpolation * (eVar.f5428c - i12)) + i12;
            return true;
        }
        if (i7 == 1) {
            if (!eVar2.f5436m && !eVar2.h() && !eVar2.b()) {
                eVar2.f5427b = eVar2.f5428c;
                eVar2.f5436m = true;
            }
            if (!eVar.f5436m && !eVar.h() && !eVar.b()) {
                eVar.f5427b = eVar.f5428c;
                eVar.f5436m = true;
            }
        }
        return true;
    }

    @Override // d5.c
    public final int d() {
        return this.f5443b.f5428c;
    }

    @Override // d5.c
    public final void e(Interpolator interpolator) {
        if (interpolator == null) {
            this.f5444c = f5441f;
        } else {
            this.f5444c = interpolator;
        }
    }

    @Override // d5.c
    public final void f(float f2) {
        this.f5442a.f5429e = f2;
    }

    @Override // android.widget.OverScroller, d5.c
    public final void fling(int i7, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        fling(i7, i10, i11, i12, i13, i14, i15, i16, 0, 0);
    }

    @Override // d5.c
    public final float g() {
        return this.f5443b.f5429e;
    }

    @Override // android.widget.OverScroller
    public final float getCurrVelocity() {
        return (float) Math.hypot(this.f5442a.f5429e, this.f5443b.f5429e);
    }

    @Override // d5.c
    public final boolean h() {
        return this.f5442a.f5436m && this.f5443b.f5436m;
    }

    @Override // d5.c
    public final int i() {
        return this.f5442a.f5428c;
    }

    @Override // d5.c
    public final int j() {
        return this.f5443b.f5427b;
    }

    @Override // d5.c
    public final void k(float f2) {
        this.f5443b.f5429e = f2;
    }

    @Override // android.widget.OverScroller, d5.c
    public final void notifyHorizontalEdgeReached(int i7, int i10, int i11) {
        e eVar = this.f5442a;
        if (eVar.f5439p == 0) {
            eVar.f5437n = i11;
            eVar.f5431g = AnimationUtils.currentAnimationTimeMillis();
            eVar.f(i7, i10, i10, (int) eVar.f5429e);
        }
        springBack(i7, 0, 0, 0, 0, 0);
    }

    @Override // android.widget.OverScroller, d5.c
    public final void notifyVerticalEdgeReached(int i7, int i10, int i11) {
        e eVar = this.f5443b;
        if (eVar.f5439p == 0) {
            eVar.f5437n = i11;
            eVar.f5431g = AnimationUtils.currentAnimationTimeMillis();
            eVar.f(i7, i10, i10, (int) eVar.f5429e);
        }
        springBack(0, i7, 0, 0, 0, 0);
    }

    @Override // android.widget.OverScroller
    public final boolean springBack(int i7, int i10, int i11, int i12, int i13, int i14) {
        boolean zE = this.f5442a.e(i7, i11, i12);
        boolean zE2 = this.f5443b.e(i10, i13, i14);
        if (zE || zE2) {
            this.d = 1;
        }
        return zE || zE2;
    }

    @Override // android.widget.OverScroller
    public final void startScroll(int i7, int i10, int i11, int i12) {
        startScroll(i7, i10, i11, i12, 250);
    }

    @Override // android.widget.OverScroller
    public final void fling(int i7, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        if (i10 > i16 || i10 < i15) {
            springBack(i7, i10, i13, i14, i15, i16);
            return;
        }
        this.d = 1;
        this.f5442a.c(i7, i11, Integer.MIN_VALUE, Integer.MAX_VALUE, 0);
        this.f5443b.c(i10, i12, Integer.MIN_VALUE, Integer.MAX_VALUE, 0);
        this.f5445e.b(true);
    }

    @Override // android.widget.OverScroller, d5.c
    public final void startScroll(int i7, int i10, int i11, int i12, int i13) {
        this.d = 0;
        e eVar = this.f5442a;
        eVar.f5436m = false;
        eVar.f5427b = i7;
        eVar.f5426a = i7;
        eVar.f5428c = i7 + i11;
        eVar.f5431g = AnimationUtils.currentAnimationTimeMillis();
        eVar.f5432h = i13;
        eVar.f5430f = 0.0f;
        eVar.d = 0;
        e eVar2 = this.f5443b;
        eVar2.f5436m = false;
        eVar2.f5427b = i10;
        eVar2.f5426a = i10;
        eVar2.f5428c = i10 + i12;
        eVar2.f5431g = AnimationUtils.currentAnimationTimeMillis();
        eVar2.f5432h = i13;
        eVar2.f5430f = 0.0f;
        eVar2.d = 0;
        this.f5445e.b(true);
    }
}
