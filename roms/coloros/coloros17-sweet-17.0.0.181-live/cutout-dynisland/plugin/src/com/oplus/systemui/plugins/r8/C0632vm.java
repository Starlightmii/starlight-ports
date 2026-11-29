package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.recyclerview.widget.ItemTouchHelper;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.vm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0632vm extends OverScroller implements InterfaceC0252i4 {
    public static float l = 12.19f;
    public static boolean m;
    public static float n;
    public C0604um a;
    public C0604um b;
    public Interpolator c;
    public int d;
    public boolean e;
    public int f;
    public long g;
    public float h;
    public boolean i;
    public final C0643w5 j;
    public final A0 k;

    static {
        m = AbstractC0586u4.a || Log.isLoggable("SpringOverScroller", 3);
    }

    public C0632vm(Context context) {
        super(context, null);
        this.d = 2;
        this.e = true;
        this.h = 1.0f;
        this.k = new A0(4, this);
        this.a = new C0604um();
        this.b = new C0604um();
        this.c = new InterpolatorC0548sm();
        n = 0.016f;
        this.j = new C0643w5();
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0252i4
    public final float a() {
        return (float) this.a.d.b;
    }

    @Override // android.widget.OverScroller, com.oplus.systemui.plugins.r8.InterfaceC0252i4
    public final void abortAnimation() {
        if (m) {
            Log.d("SpringOverScroller", "abortAnimation", new Throwable());
        }
        this.d = 2;
        this.a.o();
        this.b.o();
        this.i = true;
        this.j.b(false);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0252i4
    public final int b() {
        return (int) Math.round(this.a.d.a);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0252i4
    public final int c() {
        return (int) this.b.j;
    }

    @Override // android.widget.OverScroller, com.oplus.systemui.plugins.r8.InterfaceC0252i4
    public final boolean computeScrollOffset() {
        if (g()) {
            this.i = this.a.z && this.b.z;
            return false;
        }
        int i = this.d;
        if (i != 0) {
            if (i == 1 && !this.a.r() && !this.b.r()) {
                abortAnimation();
            }
            return true;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        C0604um c0604um = this.a;
        long j = jCurrentAnimationTimeMillis - c0604um.n;
        int i2 = c0604um.l;
        if (j < i2) {
            float interpolation = this.c.getInterpolation(j / i2);
            this.a.s(interpolation);
            this.b.s(interpolation);
            return true;
        }
        c0604um.s(1.0f);
        this.b.s(1.0f);
        abortAnimation();
        return true;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0252i4
    public final void d(Interpolator interpolator) {
        if (interpolator == null) {
            this.c = new InterpolatorC0548sm();
        } else {
            this.c = interpolator;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0252i4
    public final void e(float f) {
        this.a.d.b = f;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0252i4
    public final float f() {
        return (float) this.b.d.b;
    }

    @Override // android.widget.OverScroller, com.oplus.systemui.plugins.r8.InterfaceC0252i4
    public final void fling(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        k(i, i2, i3, i4);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0252i4
    public final boolean g() {
        boolean zM = this.a.m();
        boolean zM2 = this.b.m();
        if (m) {
            Log.d("SpringOverScroller", "scrollX is rest: " + this.a.m() + "  scrollY is rest: " + this.b.m() + "  mMode = " + this.d);
        }
        return zM && zM2 && this.d != 0;
    }

    @Override // android.widget.OverScroller
    public final float getCurrVelocity() {
        double d = this.a.d.b;
        double d2 = this.b.d.b;
        return (int) Math.sqrt((d2 * d2) + (d * d));
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0252i4
    public final int h() {
        return (int) this.a.j;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0252i4
    public final int i() {
        return (int) Math.round(this.b.d.a);
    }

    public final boolean isScrollingInDirection(float f, float f2) {
        C0604um c0604um = this.a;
        int i = (int) (c0604um.j - c0604um.i);
        C0604um c0604um2 = this.b;
        return !isFinished() && Math.signum(f) == Math.signum((float) i) && Math.signum(f2) == Math.signum((float) ((int) (c0604um2.j - c0604um2.i)));
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0252i4
    public final void j(float f) {
        this.b.d.b = f;
    }

    public final void k(int i, int i2, int i3, int i4) {
        if (m) {
            Log.d("SpringOverScroller", AbstractC0517rj.k(com.heytap.log.a.n("fling startX = ", i, i2, " startY = ", " velocityX = "), i3, i4, " velocityY = "), new Throwable());
        }
        this.d = 1;
        this.a.g(i, l(i3));
        this.b.g(i2, l(i4));
        this.j.b(true);
    }

    public final int l(int i) {
        if (this.e) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i2 = this.f;
            if (i2 > 0) {
                if (jCurrentTimeMillis - this.g > 500 || i < 8000) {
                    this.g = 0L;
                    this.f = 0;
                    this.h = 1.0f;
                    return i;
                }
                this.g = jCurrentTimeMillis;
                int i3 = i2 + 1;
                this.f = i3;
                if (i3 > 4) {
                    float f = this.h * 1.4f;
                    this.h = f;
                    return Math.max(-70000, Math.min((int) (i * f), 70000));
                }
            } else if (i2 == 0) {
                this.f = i2 + 1;
                this.g = jCurrentTimeMillis;
            }
        }
        return i;
    }

    @Override // android.widget.OverScroller, com.oplus.systemui.plugins.r8.InterfaceC0252i4
    public final void notifyHorizontalEdgeReached(int i, int i2, int i3) {
        C0604um c0604um = this.a;
        C0381mm c0381mm = c0604um.d;
        c0381mm.a = i;
        C0381mm c0381mm2 = c0604um.e;
        c0381mm2.a = 0.0d;
        c0381mm2.b = 0.0d;
        C0381mm c0381mm3 = c0604um.f;
        c0381mm3.a = i2;
        c0381mm3.b = c0381mm.b;
        springBack(i, 0, 0, i2, 0, 0);
    }

    @Override // android.widget.OverScroller, com.oplus.systemui.plugins.r8.InterfaceC0252i4
    public final void notifyVerticalEdgeReached(int i, int i2, int i3) {
        C0604um c0604um = this.b;
        C0381mm c0381mm = c0604um.d;
        c0381mm.a = i;
        C0381mm c0381mm2 = c0604um.e;
        c0381mm2.a = 0.0d;
        c0381mm2.b = 0.0d;
        C0381mm c0381mm3 = c0604um.f;
        c0381mm3.a = i2;
        c0381mm3.b = c0381mm.b;
        springBack(0, i, 0, 0, 0, i2);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0252i4
    public final void setFinalX(int i) {
    }

    public final void setFinalY(int i) {
    }

    @Override // android.widget.OverScroller
    public final boolean springBack(int i, int i2, int i3, int i4, int i5, int i6) {
        if (m) {
            StringBuilder sbN = com.heytap.log.a.n("springBack startX = ", i, i2, " startY = ", " minX = ");
            com.heytap.log.a.x(sbN, i3, " minY = ", i5, " maxY = ");
            sbN.append(i6);
            Log.d("SpringOverScroller", sbN.toString(), new Throwable());
        }
        boolean zQ = this.a.q(i, i3, i4, false);
        boolean zQ2 = this.b.q(i2, i5, i6, false);
        if (zQ || zQ2) {
            this.d = 1;
        }
        return zQ || zQ2;
    }

    @Override // android.widget.OverScroller
    public final void startScroll(int i, int i2, int i3, int i4) {
        startScroll(i, i2, i3, i4, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION);
    }

    @Override // android.widget.OverScroller
    public final void fling(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        k(i, i2, i3, i4);
    }

    @Override // android.widget.OverScroller, com.oplus.systemui.plugins.r8.InterfaceC0252i4
    public final void startScroll(int i, int i2, int i3, int i4, int i5) {
        if (m) {
            StringBuilder sbN = com.heytap.log.a.n("startScroll startX = ", i, i2, " startY = ", " dx = ");
            com.heytap.log.a.x(sbN, i3, " dy = ", i4, " duration = ");
            sbN.append(i5);
            Log.d("SpringOverScroller", sbN.toString(), new Throwable());
        }
        this.d = 0;
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        C0604um c0604um = this.a;
        c0604um.k = i;
        int i6 = i + i3;
        c0604um.m = i6;
        c0604um.j = i6;
        c0604um.l = i5;
        c0604um.n = jCurrentAnimationTimeMillis;
        C0381mm c0381mm = c0604um.b;
        if (c0381mm == null) {
            throw new IllegalArgumentException("springConfig is required");
        }
        c0604um.a = c0381mm;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        c0604um.u = jElapsedRealtime;
        c0604um.v = jElapsedRealtime;
        C0604um c0604um2 = this.b;
        c0604um2.k = i2;
        int i7 = i2 + i4;
        c0604um2.m = i7;
        c0604um2.j = i7;
        c0604um2.l = i5;
        c0604um2.n = jCurrentAnimationTimeMillis;
        C0381mm c0381mm2 = c0604um2.b;
        if (c0381mm2 == null) {
            throw new IllegalArgumentException("springConfig is required");
        }
        c0604um2.a = c0381mm2;
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        c0604um2.u = jElapsedRealtime2;
        c0604um2.v = jElapsedRealtime2;
        this.j.b(true);
    }
}
