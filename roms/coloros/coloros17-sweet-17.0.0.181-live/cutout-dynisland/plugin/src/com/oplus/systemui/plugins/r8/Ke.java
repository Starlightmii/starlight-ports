package com.oplus.systemui.plugins.r8;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import com.oplus.utrace.lib.HLogConst;

/* JADX INFO: loaded from: classes2.dex */
public final class Ke implements View.OnTouchListener {
    public static final int s = ViewConfiguration.getTapTimeout();
    public final L2 b;
    public final AccelerateInterpolator c;
    public final ListView d;
    public M2 e;
    public final float[] f;
    public final float[] g;
    public final int h;
    public final int i;
    public final float[] j;
    public final float[] k;
    public final float[] l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public final C0340l9 r;

    public Ke(C0340l9 c0340l9) {
        L2 l2 = new L2();
        l2.e = Long.MIN_VALUE;
        l2.g = -1L;
        l2.f = 0L;
        this.b = l2;
        this.c = new AccelerateInterpolator();
        float[] fArr = {0.0f, 0.0f};
        this.f = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.g = fArr2;
        float[] fArr3 = {0.0f, 0.0f};
        this.j = fArr3;
        float[] fArr4 = {0.0f, 0.0f};
        this.k = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.l = fArr5;
        this.d = c0340l9;
        float f = Resources.getSystem().getDisplayMetrics().density;
        float f2 = ((int) ((1575.0f * f) + 0.5f)) / 1000.0f;
        fArr5[0] = f2;
        fArr5[1] = f2;
        float f3 = ((int) ((f * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f3;
        fArr4[1] = f3;
        this.h = 1;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.i = s;
        l2.a = HLogConst.DEFAULT_MAX_LOG_FILES_MB;
        l2.b = HLogConst.DEFAULT_MAX_LOG_FILES_MB;
        this.r = c0340l9;
    }

    public static float b(float f, float f2, float f3) {
        if (f > f3) {
            return f3;
        }
        return f < f2 ? f2 : f;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    /* JADX WARN: Code duplicated, block: B:15:0x004b  */
    /* JADX WARN: Code duplicated, block: B:17:0x0051  */
    public final float a(int i, float f, float f2, float f3) {
        float fB;
        float interpolation;
        float fB2 = b(this.f[i] * f2, 0.0f, this.g[i]);
        float fC = c(f2 - f, fB2) - c(f, fB2);
        AccelerateInterpolator accelerateInterpolator = this.c;
        if (fC >= 0.0f) {
            if (fC > 0.0f) {
                interpolation = accelerateInterpolator.getInterpolation(fC);
            } else {
                fB = 0.0f;
            }
            if (fB == 0.0f) {
                return 0.0f;
            }
            float f4 = this.j[i];
            float f5 = this.k[i];
            float f6 = this.l[i];
            float f7 = f4 * f3;
            return fB > 0.0f ? b(fB * f7, f5, f6) : -b((-fB) * f7, f5, f6);
        }
        interpolation = -accelerateInterpolator.getInterpolation(-fC);
        fB = b(interpolation, -1.0f, 1.0f);
        if (fB == 0.0f) {
            return 0.0f;
        }
        float f8 = this.j[i];
        float f9 = this.k[i];
        float f10 = this.l[i];
        float f11 = f8 * f3;
        if (fB > 0.0f) {
        }
    }

    public final float c(float f, float f2) {
        if (f2 != 0.0f) {
            int i = this.h;
            if (i == 0 || i == 1) {
                if (f < f2) {
                    if (f >= 0.0f) {
                        return 1.0f - (f / f2);
                    }
                    if (this.p && i == 1) {
                        return 1.0f;
                    }
                }
            } else if (i == 2 && f < 0.0f) {
                return f / (-f2);
            }
        }
        return 0.0f;
    }

    public final void d() {
        int i = 0;
        if (this.n) {
            this.p = false;
            return;
        }
        L2 l2 = this.b;
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        int i2 = (int) (jCurrentAnimationTimeMillis - l2.e);
        int i3 = l2.b;
        if (i2 > i3) {
            i = i3;
        } else if (i2 >= 0) {
            i = i2;
        }
        l2.i = i;
        l2.h = l2.a(jCurrentAnimationTimeMillis);
        l2.g = jCurrentAnimationTimeMillis;
    }

    public final boolean e() {
        C0340l9 c0340l9;
        int count;
        L2 l2 = this.b;
        float f = l2.d;
        int iAbs = (int) (f / Math.abs(f));
        Math.abs(l2.c);
        if (iAbs != 0 && (count = (c0340l9 = this.r).getCount()) != 0) {
            int childCount = c0340l9.getChildCount();
            int firstVisiblePosition = c0340l9.getFirstVisiblePosition();
            int i = firstVisiblePosition + childCount;
            if (iAbs <= 0 ? !(iAbs >= 0 || (firstVisiblePosition <= 0 && c0340l9.getChildAt(0).getTop() >= 0)) : !(i >= count && c0340l9.getChildAt(childCount - 1).getBottom() <= c0340l9.getHeight())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0014, code lost:
    
        if (r0 != 3) goto L30;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouch(android.view.View r8, android.view.MotionEvent r9) {
        /*
            r7 = this;
            boolean r0 = r7.q
            r1 = 0
            if (r0 != 0) goto L7
            goto L7c
        L7:
            int r0 = r9.getActionMasked()
            r2 = 1
            if (r0 == 0) goto L1b
            if (r0 == r2) goto L17
            r3 = 2
            if (r0 == r3) goto L1f
            r8 = 3
            if (r0 == r8) goto L17
            goto L7c
        L17:
            r7.d()
            return r1
        L1b:
            r7.o = r2
            r7.m = r1
        L1f:
            float r0 = r9.getX()
            int r3 = r8.getWidth()
            float r3 = (float) r3
            android.widget.ListView r4 = r7.d
            int r5 = r4.getWidth()
            float r5 = (float) r5
            float r0 = r7.a(r1, r0, r3, r5)
            float r9 = r9.getY()
            int r8 = r8.getHeight()
            float r8 = (float) r8
            int r3 = r4.getHeight()
            float r3 = (float) r3
            float r8 = r7.a(r2, r9, r8, r3)
            com.oplus.systemui.plugins.r8.L2 r9 = r7.b
            r9.c = r0
            r9.d = r8
            boolean r8 = r7.p
            if (r8 != 0) goto L7c
            boolean r8 = r7.e()
            if (r8 == 0) goto L7c
            com.oplus.systemui.plugins.r8.M2 r8 = r7.e
            if (r8 != 0) goto L60
            com.oplus.systemui.plugins.r8.M2 r8 = new com.oplus.systemui.plugins.r8.M2
            r8.<init>(r1, r7)
            r7.e = r8
        L60:
            r7.p = r2
            r7.n = r2
            boolean r8 = r7.m
            if (r8 != 0) goto L75
            int r8 = r7.i
            if (r8 <= 0) goto L75
            com.oplus.systemui.plugins.r8.M2 r9 = r7.e
            long r5 = (long) r8
            java.util.WeakHashMap r8 = com.oplus.systemui.plugins.r8.Yp.a
            r4.postOnAnimationDelayed(r9, r5)
            goto L7a
        L75:
            com.oplus.systemui.plugins.r8.M2 r8 = r7.e
            r8.run()
        L7a:
            r7.m = r2
        L7c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.r8.Ke.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
