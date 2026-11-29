package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.util.Log;
import android.view.ViewConfiguration;
import android.view.animation.AnimationUtils;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.s4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0530s4 {
    public static final float r = (float) (Math.log(0.78d) / Math.log(0.9d));
    public static final float[] s = new float[101];
    public static final float[] t = new float[101];
    public int a;
    public int b;
    public int c;
    public int d;
    public float e;
    public float f;
    public long g;
    public int h;
    public int k;
    public int l;
    public int n;
    public final float q;
    public float i = 1.0f;
    public float j = 1.0f;
    public float o = ViewConfiguration.getScrollFriction() * 2.5f;
    public int p = 0;
    public boolean m = true;

    static {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11 = 0.0f;
        int i = 0;
        float f12 = 0.0f;
        while (true) {
            float f13 = 1.0f;
            if (i >= 100) {
                s[100] = 1.0f;
                t[100] = 1.0f;
                return;
            }
            float f14 = i / 100.0f;
            float f15 = 1.0f;
            while (true) {
                f = ((f15 - f11) / 2.0f) + f11;
                f2 = f13 - f;
                f3 = f * 3.0f * f2;
                f4 = f * f * f;
                float f16 = (((f * 0.35000002f) + (f2 * 0.175f)) * f3) + f4;
                f5 = f13;
                f6 = f14;
                if (Math.abs(f16 - f14) < 1.0E-5d) {
                    break;
                }
                if (f16 > f6) {
                    f15 = f;
                } else {
                    f11 = f;
                }
                f13 = f5;
                f14 = f6;
            }
            s[i] = (((f2 * 0.5f) + f) * f3) + f4;
            float f17 = f5;
            while (true) {
                f7 = ((f17 - f12) / 2.0f) + f12;
                f8 = f5 - f7;
                f9 = f7 * 3.0f * f8;
                f10 = f7 * f7 * f7;
                float f18 = (((f8 * 0.5f) + f7) * f9) + f10;
                if (Math.abs(f18 - f6) < 1.0E-5d) {
                    break;
                } else if (f18 > f6) {
                    f17 = f7;
                } else {
                    f12 = f7;
                }
            }
            t[i] = (((f7 * 0.35000002f) + (f8 * 0.175f)) * f9) + f10;
            i++;
        }
    }

    public C0530s4(Context context) {
        this.q = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
    }

    public final void a(int i, int i2, int i3) {
        float fAbs = Math.abs((i3 - i) / (i2 - i));
        int i4 = (int) (fAbs * 100.0f);
        if (i4 >= 100 || i4 < 0) {
            return;
        }
        float f = i4 / 100.0f;
        int i5 = i4 + 1;
        float[] fArr = t;
        float f2 = fArr[i4];
        this.h = (int) (this.h * com.heytap.log.a.a(fArr[i5], f2, (fAbs - f) / ((i5 / 100.0f) - f), f2));
    }

    public final boolean b() {
        int i = this.p;
        if (i == 0) {
            int i2 = this.h;
            if (i2 >= this.k) {
                return false;
            }
            int i3 = this.c;
            this.b = i3;
            this.a = i3;
            int i4 = (int) this.e;
            this.d = i4;
            this.f = i4 > 0 ? -2000.0f : 2000.0f;
            this.g += (long) i2;
            d();
        } else {
            if (i == 1) {
                return false;
            }
            if (i == 2) {
                this.g += (long) this.h;
                g(this.c, this.a);
            }
        }
        h();
        return true;
    }

    public final void c(int i, int i2, int i3, int i4, int i5) {
        double dExp;
        this.n = i5;
        this.m = false;
        float f = i2;
        this.e = f;
        this.d = i2;
        this.h = 0;
        this.k = 0;
        this.g = AnimationUtils.currentAnimationTimeMillis();
        this.b = i;
        this.a = i;
        if (i > i4 || i < i3) {
            f(i, i3, i4, i2);
            return;
        }
        float f2 = this.j;
        if (f2 != 1.0f) {
            i2 = (int) (f * f2);
            float f3 = i2;
            this.e = f3;
            this.d = Math.round(f3 * f2);
        }
        this.p = 0;
        if (i2 != 0) {
            double dLog = Math.log((Math.abs(i2) * 0.35f) / (this.o * this.q));
            float f4 = r;
            int iRound = Math.round(((int) (Math.exp(dLog / ((double) (f4 - 1.0f))) * 1000.0d)) * this.i);
            this.h = iRound;
            this.k = iRound;
            double d = f4;
            dExp = Math.exp((d / (d - 1.0d)) * Math.log((Math.abs(i2) * 0.35f) / (this.o * this.q))) * ((double) (this.o * this.q));
        } else {
            dExp = 0.0d;
        }
        int iSignum = (int) (dExp * ((double) Math.signum(i2)));
        this.l = iSignum;
        int i6 = i + iSignum;
        this.c = i6;
        if (i6 < i3) {
            a(this.a, i6, i3);
            this.c = i3;
        }
        int i7 = this.c;
        if (i7 > i4) {
            a(this.a, i7, i4);
            this.c = i4;
        }
    }

    public final void d() {
        int i = this.d;
        float f = i * i;
        float fAbs = f / (Math.abs(this.f) * 2.0f);
        float fSignum = Math.signum(this.d);
        int i2 = this.n;
        if (fAbs > i2) {
            this.f = ((-fSignum) * f) / (i2 * 2.0f);
            fAbs = i2;
        }
        this.n = (int) fAbs;
        this.p = 2;
        int i3 = this.a;
        int i4 = this.d;
        if (i4 <= 0) {
            fAbs = -fAbs;
        }
        this.c = i3 + ((int) fAbs);
        this.h = -((int) ((i4 * 1000.0f) / this.f));
    }

    public final boolean e(int i, int i2, int i3) {
        this.m = true;
        this.b = i;
        this.a = i;
        this.c = i;
        this.d = 0;
        this.g = AnimationUtils.currentAnimationTimeMillis();
        this.h = 0;
        if (i < i2) {
            g(i, i2);
        } else if (i > i3) {
            g(i, i3);
        }
        return !this.m;
    }

    public final void f(int i, int i2, int i3, int i4) {
        if (i > i2 && i < i3) {
            Log.e("COUILocateOverScroller", "startAfterEdge called from a valid position");
            this.m = true;
            return;
        }
        boolean z = i > i3;
        int i5 = z ? i3 : i2;
        int i6 = i - i5;
        if (i6 * i4 < 0) {
            double dLog = Math.log((Math.abs(i4) * 0.35f) / (this.o * this.q));
            double d = r;
            if (Math.exp((d / (d - 1.0d)) * dLog) * ((double) (this.o * this.q)) > Math.abs(i6)) {
                c(i, i4, z ? i2 : i, z ? i : i3, this.n);
                return;
            } else {
                g(i, i5);
                return;
            }
        }
        if (i4 != 0) {
            i6 = i4;
        }
        float f = i6 > 0 ? -2000.0f : 2000.0f;
        this.f = f;
        float f2 = (-i4) / f;
        float f3 = i4;
        float fSqrt = (float) Math.sqrt((((double) ((((f3 * f3) / 2.0f) / Math.abs(f)) + Math.abs(i5 - i))) * 2.0d) / ((double) Math.abs(this.f)));
        this.g -= (long) ((int) ((fSqrt - f2) * 1000.0f));
        this.b = i5;
        this.a = i5;
        this.d = (int) ((-this.f) * fSqrt);
        d();
    }

    public final void g(int i, int i2) {
        this.m = false;
        this.p = 1;
        this.b = i;
        this.a = i;
        this.c = i2;
        int i3 = i - i2;
        this.f = i3 > 0 ? -2000.0f : 2000.0f;
        this.d = -i3;
        this.n = Math.abs(i3);
        this.h = (int) (Math.sqrt((i3 * (-2.0f)) / this.f) * 1000.0d);
    }

    public final boolean h() {
        float fA;
        float f;
        double d;
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis() - this.g;
        if (jCurrentAnimationTimeMillis == 0) {
            return this.h > 0;
        }
        int i = this.h;
        if (jCurrentAnimationTimeMillis > i) {
            return false;
        }
        int i2 = this.p;
        if (i2 == 0) {
            float f2 = this.k;
            float f3 = jCurrentAnimationTimeMillis / f2;
            int i3 = (int) (f3 * 100.0f);
            if (i3 >= 100 || i3 < 0) {
                fA = 1.0f;
                f = 0.0f;
            } else {
                float f4 = i3 / 100.0f;
                int i4 = i3 + 1;
                float[] fArr = s;
                float f5 = fArr[i3];
                f = (fArr[i4] - f5) / ((i4 / 100.0f) - f4);
                fA = com.heytap.log.a.a(f3, f4, f, f5);
            }
            float f6 = this.l;
            this.e = ((f * f6) / f2) * 1000.0f;
            d = fA * f6;
        } else if (i2 == 1) {
            float f7 = jCurrentAnimationTimeMillis / i;
            float f8 = f7 * f7;
            float fSignum = Math.signum(this.d) * this.n;
            this.e = ((-f7) + f8) * fSignum * 6.0f;
            d = ((3.0f * f8) - ((2.0f * f7) * f8)) * fSignum;
        } else if (i2 != 2) {
            d = 0.0d;
        } else {
            float f9 = jCurrentAnimationTimeMillis / 1000.0f;
            float f10 = this.d;
            float f11 = this.f * f9;
            this.e = f11 + f10;
            d = ((f11 * f9) / 2.0f) + (f10 * f9);
        }
        this.b = this.a + ((int) Math.round(d));
        return true;
    }
}
