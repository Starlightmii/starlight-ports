package k2;

import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import com.allawn.cryptography.util.cbor.CborTagType;

/* JADX INFO: loaded from: classes.dex */
public final class f extends OverScroller implements d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final androidx.customview.widget.f f10649f = new androidx.customview.widget.f(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f10650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e f10651b;
    public Interpolator c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public u8.a f10652e;

    @Override // k2.d
    public final float a() {
        return this.f10650a.f10636e;
    }

    @Override // android.widget.OverScroller, k2.d
    public final void abortAnimation() {
        e eVar = this.f10650a;
        eVar.f10635b = eVar.c;
        eVar.f10644m = true;
        e eVar2 = this.f10651b;
        eVar2.f10635b = eVar2.c;
        eVar2.f10644m = true;
        this.f10652e.e(false);
    }

    @Override // k2.d
    public final int b() {
        return this.f10650a.f10635b;
    }

    @Override // k2.d
    public final int c() {
        return this.f10651b.c;
    }

    @Override // android.widget.OverScroller, k2.d
    public final boolean computeScrollOffset() {
        if (g()) {
            return false;
        }
        int i9 = this.d;
        e eVar = this.f10651b;
        e eVar2 = this.f10650a;
        if (i9 == 0) {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis() - eVar2.f10638g;
            int i10 = eVar2.f10639h;
            if (jCurrentAnimationTimeMillis < i10) {
                float interpolation = this.c.getInterpolation(jCurrentAnimationTimeMillis / i10);
                int i11 = eVar2.f10634a;
                eVar2.f10635b = Math.round((eVar2.c - i11) * interpolation) + i11;
                int i12 = eVar.f10634a;
                eVar.f10635b = Math.round(interpolation * (eVar.c - i12)) + i12;
            } else {
                abortAnimation();
            }
        } else if (i9 == 1) {
            if (!eVar2.f10644m && !eVar2.h() && !eVar2.b()) {
                eVar2.f10635b = eVar2.c;
                eVar2.f10644m = true;
            }
            if (!eVar.f10644m && !eVar.h() && !eVar.b()) {
                eVar.f10635b = eVar.c;
                eVar.f10644m = true;
            }
        }
        return true;
    }

    @Override // k2.d
    public final void d(Interpolator interpolator) {
        if (interpolator == null) {
            this.c = f10649f;
        } else {
            this.c = interpolator;
        }
    }

    @Override // k2.d
    public final void e(float f3) {
        this.f10650a.f10636e = f3;
    }

    @Override // k2.d
    public final float f() {
        return this.f10651b.f10636e;
    }

    @Override // android.widget.OverScroller, k2.d
    public final void fling(int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        fling(i9, i10, i11, i12, i13, i14, i15, i16, 0, 0);
    }

    @Override // k2.d
    public final boolean g() {
        return this.f10650a.f10644m && this.f10651b.f10644m;
    }

    @Override // android.widget.OverScroller
    public final float getCurrVelocity() {
        return (float) Math.hypot(this.f10650a.f10636e, this.f10651b.f10636e);
    }

    @Override // k2.d
    public final int h() {
        return this.f10650a.c;
    }

    @Override // k2.d
    public final int i() {
        return this.f10651b.f10635b;
    }

    public final boolean isScrollingInDirection(float f3, float f10) {
        e eVar = this.f10650a;
        int i9 = eVar.c - eVar.f10634a;
        e eVar2 = this.f10651b;
        return !isFinished() && Math.signum(f3) == Math.signum((float) i9) && Math.signum(f10) == Math.signum((float) (eVar2.c - eVar2.f10634a));
    }

    @Override // k2.d
    public final void j(float f3) {
        this.f10651b.f10636e = f3;
    }

    @Override // android.widget.OverScroller, k2.d
    public final void notifyHorizontalEdgeReached(int i9, int i10, int i11) {
        e eVar = this.f10650a;
        if (eVar.f10647p == 0) {
            eVar.f10645n = i11;
            eVar.f10638g = AnimationUtils.currentAnimationTimeMillis();
            eVar.f(i9, i10, i10, (int) eVar.f10636e);
        }
        springBack(i9, 0, 0, 0, 0, 0);
    }

    @Override // android.widget.OverScroller, k2.d
    public final void notifyVerticalEdgeReached(int i9, int i10, int i11) {
        e eVar = this.f10651b;
        if (eVar.f10647p == 0) {
            eVar.f10645n = i11;
            eVar.f10638g = AnimationUtils.currentAnimationTimeMillis();
            eVar.f(i9, i10, i10, (int) eVar.f10636e);
        }
        springBack(0, i9, 0, 0, 0, 0);
    }

    @Override // k2.d
    public final void setFinalX(int i9) {
        if (i9 == -1) {
            return;
        }
        e eVar = this.f10650a;
        eVar.c = i9;
        eVar.f10643l = i9 - eVar.f10634a;
        eVar.f10644m = false;
    }

    public final void setFinalY(int i9) {
        if (i9 == -1) {
            return;
        }
        e eVar = this.f10651b;
        eVar.c = i9;
        eVar.f10643l = i9 - eVar.f10634a;
        eVar.f10644m = false;
    }

    @Override // android.widget.OverScroller
    public final boolean springBack(int i9, int i10, int i11, int i12, int i13, int i14) {
        boolean zE = this.f10650a.e(i9, i11, i12);
        boolean zE2 = this.f10651b.e(i10, i13, i14);
        if (zE || zE2) {
            this.d = 1;
        }
        return zE || zE2;
    }

    @Override // android.widget.OverScroller
    public final void startScroll(int i9, int i10, int i11, int i12) {
        startScroll(i9, i10, i11, i12, 250);
    }

    @Override // android.widget.OverScroller
    public final void fling(int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        if (i10 > i16 || i10 < i15) {
            springBack(i9, i10, i13, i14, i15, i16);
            return;
        }
        this.d = 1;
        this.f10650a.c(i9, i11, Integer.MIN_VALUE, CborTagType.MAX_VALUE, 0);
        this.f10651b.c(i10, i12, Integer.MIN_VALUE, CborTagType.MAX_VALUE, 0);
        this.f10652e.e(true);
    }

    @Override // android.widget.OverScroller, k2.d
    public final void startScroll(int i9, int i10, int i11, int i12, int i13) {
        this.d = 0;
        e eVar = this.f10650a;
        eVar.f10644m = false;
        eVar.f10635b = i9;
        eVar.f10634a = i9;
        eVar.c = i9 + i11;
        eVar.f10638g = AnimationUtils.currentAnimationTimeMillis();
        eVar.f10639h = i13;
        eVar.f10637f = 0.0f;
        eVar.d = 0;
        e eVar2 = this.f10651b;
        eVar2.f10644m = false;
        eVar2.f10635b = i10;
        eVar2.f10634a = i10;
        eVar2.c = i10 + i12;
        eVar2.f10638g = AnimationUtils.currentAnimationTimeMillis();
        eVar2.f10639h = i13;
        eVar2.f10637f = 0.0f;
        eVar2.d = 0;
        this.f10652e.e(true);
    }
}
