package defpackage;

import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class n9 implements View.OnTouchListener {
    public static final int r = ViewConfiguration.getTapTimeout();
    public v3 a;
    public AccelerateInterpolator b;
    public j6 c;
    public w3 d;
    public float[] e;
    public float[] f;
    public int g;
    public int h;
    public float[] i;
    public float[] j;
    public float[] k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public j6 q;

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
        float f4 = this.e[i];
        float f5 = this.f[i];
        AccelerateInterpolator accelerateInterpolator = this.b;
        float fB2 = b(f4 * f2, 0.0f, f5);
        float fC = c(f2 - f, fB2) - c(f, fB2);
        if (fC >= 0.0f) {
            if (fC > 0.0f) {
                interpolation = accelerateInterpolator.getInterpolation(fC);
            } else {
                fB = 0.0f;
            }
            if (fB == 0.0f) {
                return 0.0f;
            }
            float f6 = this.i[i];
            float f7 = this.j[i];
            float f8 = this.k[i];
            float f9 = f6 * f3;
            return fB > 0.0f ? b(fB * f9, f7, f8) : -b((-fB) * f9, f7, f8);
        }
        interpolation = -accelerateInterpolator.getInterpolation(-fC);
        fB = b(interpolation, -1.0f, 1.0f);
        if (fB == 0.0f) {
            return 0.0f;
        }
        float f10 = this.i[i];
        float f11 = this.j[i];
        float f12 = this.k[i];
        float f13 = f10 * f3;
        if (fB > 0.0f) {
        }
    }

    public final float c(float f, float f2) {
        if (f2 != 0.0f) {
            int i = this.g;
            if (i == 0 || i == 1) {
                if (f < f2) {
                    if (f >= 0.0f) {
                        return 1.0f - (f / f2);
                    }
                    if (this.o && i == 1) {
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
        if (this.m) {
            this.o = false;
            return;
        }
        v3 v3Var = this.a;
        v3Var.getClass();
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        int i2 = (int) (jCurrentAnimationTimeMillis - v3Var.e);
        int i3 = v3Var.b;
        if (i2 > i3) {
            i = i3;
        } else if (i2 >= 0) {
            i = i2;
        }
        v3Var.i = i;
        v3Var.h = v3Var.a(jCurrentAnimationTimeMillis);
        v3Var.g = jCurrentAnimationTimeMillis;
    }

    public final boolean e() {
        j6 j6Var;
        int count;
        v3 v3Var = this.a;
        float f = v3Var.d;
        int iAbs = (int) (f / Math.abs(f));
        Math.abs(v3Var.c);
        if (iAbs != 0 && (count = (j6Var = this.q).getCount()) != 0) {
            int childCount = j6Var.getChildCount();
            int firstVisiblePosition = j6Var.getFirstVisiblePosition();
            int i = firstVisiblePosition + childCount;
            if (iAbs <= 0 ? !(iAbs >= 0 || (firstVisiblePosition <= 0 && j6Var.getChildAt(0).getTop() >= 0)) : !(i >= count && j6Var.getChildAt(childCount - 1).getBottom() <= j6Var.getHeight())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0016, code lost:
    
        if (r1 != 3) goto L30;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouch(android.view.View r7, android.view.MotionEvent r8) {
        /*
            r6 = this;
            j6 r0 = r6.c
            boolean r1 = r6.p
            r2 = 0
            if (r1 != 0) goto L9
            goto L81
        L9:
            int r1 = r8.getActionMasked()
            r3 = 1
            if (r1 == 0) goto L1d
            if (r1 == r3) goto L19
            r4 = 2
            if (r1 == r4) goto L21
            r7 = 3
            if (r1 == r7) goto L19
            goto L81
        L19:
            r6.d()
            return r2
        L1d:
            r6.n = r3
            r6.l = r2
        L21:
            float r1 = r8.getX()
            int r4 = r7.getWidth()
            float r4 = (float) r4
            int r5 = r0.getWidth()
            float r5 = (float) r5
            float r1 = r6.a(r2, r1, r4, r5)
            float r8 = r8.getY()
            int r7 = r7.getHeight()
            float r7 = (float) r7
            int r4 = r0.getHeight()
            float r4 = (float) r4
            float r7 = r6.a(r3, r8, r7, r4)
            v3 r8 = r6.a
            r8.c = r1
            r8.d = r7
            boolean r7 = r6.o
            if (r7 != 0) goto L81
            boolean r7 = r6.e()
            if (r7 == 0) goto L81
            w3 r7 = r6.d
            if (r7 != 0) goto L65
            w3 r7 = new w3
            r7.<init>(r2)
            r7.b = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            r6.d = r7
        L65:
            r6.o = r3
            r6.m = r3
            boolean r7 = r6.l
            if (r7 != 0) goto L7a
            int r7 = r6.h
            if (r7 <= 0) goto L7a
            w3 r8 = r6.d
            long r4 = (long) r7
            java.util.WeakHashMap r7 = defpackage.ng.a
            r0.postOnAnimationDelayed(r8, r4)
            goto L7f
        L7a:
            w3 r7 = r6.d
            r7.run()
        L7f:
            r6.l = r3
        L81:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n9.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
