package com.oplus.systemui.plugins.r8;

import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.recyclerview.widget.ItemTouchHelper;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.t4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0558t4 extends OverScroller implements InterfaceC0252i4 {
    public static final InterpolatorC0502r4 f = new InterpolatorC0502r4();
    public C0530s4 a;
    public C0530s4 b;
    public Interpolator c;
    public int d;
    public C0643w5 e;

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0252i4
    public final float a() {
        return this.a.e;
    }

    @Override // android.widget.OverScroller, com.oplus.systemui.plugins.r8.InterfaceC0252i4
    public final void abortAnimation() {
        C0530s4 c0530s4 = this.a;
        c0530s4.b = c0530s4.c;
        c0530s4.m = true;
        C0530s4 c0530s5 = this.b;
        c0530s5.b = c0530s5.c;
        c0530s5.m = true;
        this.e.b(false);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0252i4
    public final int b() {
        return this.a.b;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0252i4
    public final int c() {
        return this.b.c;
    }

    @Override // android.widget.OverScroller, com.oplus.systemui.plugins.r8.InterfaceC0252i4
    public final boolean computeScrollOffset() {
        if (g()) {
            return false;
        }
        int i = this.d;
        C0530s4 c0530s4 = this.b;
        C0530s4 c0530s5 = this.a;
        if (i == 0) {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis() - c0530s5.g;
            int i2 = c0530s5.h;
            if (jCurrentAnimationTimeMillis >= i2) {
                abortAnimation();
                return true;
            }
            float interpolation = this.c.getInterpolation(jCurrentAnimationTimeMillis / i2);
            int i3 = c0530s5.a;
            c0530s5.b = Math.round((c0530s5.c - i3) * interpolation) + i3;
            int i4 = c0530s4.a;
            c0530s4.b = Math.round(interpolation * (c0530s4.c - i4)) + i4;
            return true;
        }
        if (i == 1) {
            if (!c0530s5.m && !c0530s5.h() && !c0530s5.b()) {
                c0530s5.b = c0530s5.c;
                c0530s5.m = true;
            }
            if (!c0530s4.m && !c0530s4.h() && !c0530s4.b()) {
                c0530s4.b = c0530s4.c;
                c0530s4.m = true;
            }
        }
        return true;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0252i4
    public final void d(Interpolator interpolator) {
        if (interpolator == null) {
            this.c = f;
        } else {
            this.c = interpolator;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0252i4
    public final void e(float f2) {
        this.a.e = f2;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0252i4
    public final float f() {
        return this.b.e;
    }

    @Override // android.widget.OverScroller, com.oplus.systemui.plugins.r8.InterfaceC0252i4
    public final void fling(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        fling(i, i2, i3, i4, i5, i6, i7, i8, 0, 0);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0252i4
    public final boolean g() {
        return this.a.m && this.b.m;
    }

    @Override // android.widget.OverScroller
    public final float getCurrVelocity() {
        return (float) Math.hypot(this.a.e, this.b.e);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0252i4
    public final int h() {
        return this.a.c;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0252i4
    public final int i() {
        return this.b.b;
    }

    public final boolean isScrollingInDirection(float f2, float f3) {
        C0530s4 c0530s4 = this.a;
        int i = c0530s4.c - c0530s4.a;
        C0530s4 c0530s5 = this.b;
        return !isFinished() && Math.signum(f2) == Math.signum((float) i) && Math.signum(f3) == Math.signum((float) (c0530s5.c - c0530s5.a));
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0252i4
    public final void j(float f2) {
        this.b.e = f2;
    }

    @Override // android.widget.OverScroller, com.oplus.systemui.plugins.r8.InterfaceC0252i4
    public final void notifyHorizontalEdgeReached(int i, int i2, int i3) {
        C0530s4 c0530s4 = this.a;
        if (c0530s4.p == 0) {
            c0530s4.n = i3;
            c0530s4.g = AnimationUtils.currentAnimationTimeMillis();
            c0530s4.f(i, i2, i2, (int) c0530s4.e);
        }
        springBack(i, 0, 0, 0, 0, 0);
    }

    @Override // android.widget.OverScroller, com.oplus.systemui.plugins.r8.InterfaceC0252i4
    public final void notifyVerticalEdgeReached(int i, int i2, int i3) {
        C0530s4 c0530s4 = this.b;
        if (c0530s4.p == 0) {
            c0530s4.n = i3;
            c0530s4.g = AnimationUtils.currentAnimationTimeMillis();
            c0530s4.f(i, i2, i2, (int) c0530s4.e);
        }
        springBack(0, i, 0, 0, 0, 0);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0252i4
    public final void setFinalX(int i) {
        if (i == -1) {
            return;
        }
        C0530s4 c0530s4 = this.a;
        c0530s4.c = i;
        c0530s4.l = i - c0530s4.a;
        c0530s4.m = false;
    }

    public final void setFinalY(int i) {
        if (i == -1) {
            return;
        }
        C0530s4 c0530s4 = this.b;
        c0530s4.c = i;
        c0530s4.l = i - c0530s4.a;
        c0530s4.m = false;
    }

    @Override // android.widget.OverScroller
    public final boolean springBack(int i, int i2, int i3, int i4, int i5, int i6) {
        boolean zE = this.a.e(i, i3, i4);
        boolean zE2 = this.b.e(i2, i5, i6);
        if (zE || zE2) {
            this.d = 1;
        }
        return zE || zE2;
    }

    @Override // android.widget.OverScroller
    public final void startScroll(int i, int i2, int i3, int i4) {
        startScroll(i, i2, i3, i4, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION);
    }

    @Override // android.widget.OverScroller
    public final void fling(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        if (i2 > i8 || i2 < i7) {
            springBack(i, i2, i5, i6, i7, i8);
            return;
        }
        this.d = 1;
        this.a.c(i, i3, Integer.MIN_VALUE, IntCompanionObject.MAX_VALUE, 0);
        this.b.c(i2, i4, Integer.MIN_VALUE, IntCompanionObject.MAX_VALUE, 0);
        this.e.b(true);
    }

    @Override // android.widget.OverScroller, com.oplus.systemui.plugins.r8.InterfaceC0252i4
    public final void startScroll(int i, int i2, int i3, int i4, int i5) {
        this.d = 0;
        C0530s4 c0530s4 = this.a;
        c0530s4.m = false;
        c0530s4.b = i;
        c0530s4.a = i;
        c0530s4.c = i + i3;
        c0530s4.g = AnimationUtils.currentAnimationTimeMillis();
        c0530s4.h = i5;
        c0530s4.f = 0.0f;
        c0530s4.d = 0;
        C0530s4 c0530s5 = this.b;
        c0530s5.m = false;
        c0530s5.b = i2;
        c0530s5.a = i2;
        c0530s5.c = i2 + i4;
        c0530s5.g = AnimationUtils.currentAnimationTimeMillis();
        c0530s5.h = i5;
        c0530s5.f = 0.0f;
        c0530s5.d = 0;
        this.e.b(true);
    }
}
