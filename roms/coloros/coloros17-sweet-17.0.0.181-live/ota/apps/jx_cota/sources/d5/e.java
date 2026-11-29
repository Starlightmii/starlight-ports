package d5;

import android.content.Context;
import android.util.Log;
import android.view.ViewConfiguration;
import android.view.animation.AnimationUtils;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final float f5423r = (float) (Math.log(0.78d) / Math.log(0.9d));

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final float[] f5424s = new float[101];

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final float[] f5425t = new float[101];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5428c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f5429e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f5430f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f5431g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5432h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5434k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5435l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f5437n;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final float f5440q;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f5433i = 1.0f;
    public float j = 1.0f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f5438o = ViewConfiguration.getScrollFriction() * 2.5f;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f5439p = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f5436m = true;

    static {
        float f2;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        float f19 = 0.0f;
        int i7 = 0;
        float f20 = 0.0f;
        while (true) {
            float f21 = 1.0f;
            if (i7 >= 100) {
                f5424s[100] = 1.0f;
                f5425t[100] = 1.0f;
                return;
            }
            float f22 = i7 / 100.0f;
            float f23 = 1.0f;
            while (true) {
                f2 = ((f23 - f19) / 2.0f) + f19;
                f10 = f21 - f2;
                f11 = f2 * 3.0f * f10;
                f12 = f2 * f2 * f2;
                float f24 = (((f2 * 0.35000002f) + (f10 * 0.175f)) * f11) + f12;
                f13 = f21;
                f14 = f22;
                if (Math.abs(f24 - f22) < 1.0E-5d) {
                    break;
                }
                if (f24 > f14) {
                    f23 = f2;
                } else {
                    f19 = f2;
                }
                f21 = f13;
                f22 = f14;
            }
            f5424s[i7] = (((f10 * 0.5f) + f2) * f11) + f12;
            float f25 = f13;
            while (true) {
                f15 = ((f25 - f20) / 2.0f) + f20;
                f16 = f13 - f15;
                f17 = f15 * 3.0f * f16;
                f18 = f15 * f15 * f15;
                float f26 = (((f16 * 0.5f) + f15) * f17) + f18;
                if (Math.abs(f26 - f14) < 1.0E-5d) {
                    break;
                } else if (f26 > f14) {
                    f25 = f15;
                } else {
                    f20 = f15;
                }
            }
            f5425t[i7] = (((f15 * 0.35000002f) + (f16 * 0.175f)) * f17) + f18;
            i7++;
        }
    }

    public e(Context context) {
        this.f5440q = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
    }

    public final void a(int i7, int i10, int i11) {
        float fAbs = Math.abs((i11 - i7) / (i10 - i7));
        int i12 = (int) (fAbs * 100.0f);
        if (i12 >= 100 || i12 < 0) {
            return;
        }
        float f2 = i12 / 100.0f;
        int i13 = i12 + 1;
        float[] fArr = f5425t;
        float f10 = fArr[i12];
        this.f5432h = (int) (this.f5432h * okio.a.c(fArr[i13], f10, (fAbs - f2) / ((i13 / 100.0f) - f2), f10));
    }

    public final boolean b() {
        int i7 = this.f5439p;
        if (i7 == 0) {
            int i10 = this.f5432h;
            if (i10 >= this.f5434k) {
                return false;
            }
            int i11 = this.f5428c;
            this.f5427b = i11;
            this.f5426a = i11;
            int i12 = (int) this.f5429e;
            this.d = i12;
            this.f5430f = i12 > 0 ? -2000.0f : 2000.0f;
            this.f5431g += (long) i10;
            d();
        } else {
            if (i7 == 1) {
                return false;
            }
            if (i7 == 2) {
                this.f5431g += (long) this.f5432h;
                g(this.f5428c, this.f5426a);
            }
        }
        h();
        return true;
    }

    public final void c(int i7, int i10, int i11, int i12, int i13) {
        double dExp;
        this.f5437n = i13;
        this.f5436m = false;
        float f2 = i10;
        this.f5429e = f2;
        this.d = i10;
        this.f5432h = 0;
        this.f5434k = 0;
        this.f5431g = AnimationUtils.currentAnimationTimeMillis();
        this.f5427b = i7;
        this.f5426a = i7;
        if (i7 > i12 || i7 < i11) {
            f(i7, i11, i12, i10);
            return;
        }
        float f10 = this.j;
        if (f10 != 1.0f) {
            i10 = (int) (f2 * f10);
            float f11 = i10;
            this.f5429e = f11;
            this.d = Math.round(f11 * f10);
        }
        this.f5439p = 0;
        if (i10 != 0) {
            double dLog = Math.log((Math.abs(i10) * 0.35f) / (this.f5438o * this.f5440q));
            float f12 = f5423r;
            int iRound = Math.round(((int) (Math.exp(dLog / ((double) (f12 - 1.0f))) * 1000.0d)) * this.f5433i);
            this.f5432h = iRound;
            this.f5434k = iRound;
            double d = f12;
            dExp = Math.exp((d / (d - 1.0d)) * Math.log((Math.abs(i10) * 0.35f) / (this.f5438o * this.f5440q))) * ((double) (this.f5438o * this.f5440q));
        } else {
            dExp = 0.0d;
        }
        int iSignum = (int) (dExp * ((double) Math.signum(i10)));
        this.f5435l = iSignum;
        int i14 = i7 + iSignum;
        this.f5428c = i14;
        if (i14 < i11) {
            a(this.f5426a, i14, i11);
            this.f5428c = i11;
        }
        int i15 = this.f5428c;
        if (i15 > i12) {
            a(this.f5426a, i15, i12);
            this.f5428c = i12;
        }
    }

    public final void d() {
        int i7 = this.d;
        float f2 = i7 * i7;
        float fAbs = f2 / (Math.abs(this.f5430f) * 2.0f);
        float fSignum = Math.signum(this.d);
        int i10 = this.f5437n;
        if (fAbs > i10) {
            this.f5430f = ((-fSignum) * f2) / (i10 * 2.0f);
            fAbs = i10;
        }
        this.f5437n = (int) fAbs;
        this.f5439p = 2;
        int i11 = this.f5426a;
        int i12 = this.d;
        if (i12 <= 0) {
            fAbs = -fAbs;
        }
        this.f5428c = i11 + ((int) fAbs);
        this.f5432h = -((int) ((i12 * 1000.0f) / this.f5430f));
    }

    public final boolean e(int i7, int i10, int i11) {
        this.f5436m = true;
        this.f5427b = i7;
        this.f5426a = i7;
        this.f5428c = i7;
        this.d = 0;
        this.f5431g = AnimationUtils.currentAnimationTimeMillis();
        this.f5432h = 0;
        if (i7 < i10) {
            g(i7, i10);
        } else if (i7 > i11) {
            g(i7, i11);
        }
        return !this.f5436m;
    }

    public final void f(int i7, int i10, int i11, int i12) {
        if (i7 > i10 && i7 < i11) {
            Log.e("COUILocateOverScroller", "startAfterEdge called from a valid position");
            this.f5436m = true;
            return;
        }
        boolean z10 = i7 > i11;
        int i13 = z10 ? i11 : i10;
        int i14 = i7 - i13;
        if (i14 * i12 < 0) {
            double dLog = Math.log((Math.abs(i12) * 0.35f) / (this.f5438o * this.f5440q));
            double d = f5423r;
            if (Math.exp((d / (d - 1.0d)) * dLog) * ((double) (this.f5438o * this.f5440q)) > Math.abs(i14)) {
                c(i7, i12, z10 ? i10 : i7, z10 ? i7 : i11, this.f5437n);
                return;
            } else {
                g(i7, i13);
                return;
            }
        }
        if (i12 != 0) {
            i14 = i12;
        }
        float f2 = i14 > 0 ? -2000.0f : 2000.0f;
        this.f5430f = f2;
        float f10 = (-i12) / f2;
        float f11 = i12;
        float fSqrt = (float) Math.sqrt((((double) ((((f11 * f11) / 2.0f) / Math.abs(f2)) + Math.abs(i13 - i7))) * 2.0d) / ((double) Math.abs(this.f5430f)));
        this.f5431g -= (long) ((int) ((fSqrt - f10) * 1000.0f));
        this.f5427b = i13;
        this.f5426a = i13;
        this.d = (int) ((-this.f5430f) * fSqrt);
        d();
    }

    public final void g(int i7, int i10) {
        this.f5436m = false;
        this.f5439p = 1;
        this.f5427b = i7;
        this.f5426a = i7;
        this.f5428c = i10;
        int i11 = i7 - i10;
        this.f5430f = i11 > 0 ? -2000.0f : 2000.0f;
        this.d = -i11;
        this.f5437n = Math.abs(i11);
        this.f5432h = (int) (Math.sqrt((i11 * (-2.0f)) / this.f5430f) * 1000.0d);
    }

    public final boolean h() {
        float fC;
        float f2;
        double d;
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis() - this.f5431g;
        if (jCurrentAnimationTimeMillis == 0) {
            return this.f5432h > 0;
        }
        int i7 = this.f5432h;
        if (jCurrentAnimationTimeMillis > i7) {
            return false;
        }
        int i10 = this.f5439p;
        if (i10 == 0) {
            float f10 = this.f5434k;
            float f11 = jCurrentAnimationTimeMillis / f10;
            int i11 = (int) (f11 * 100.0f);
            if (i11 >= 100 || i11 < 0) {
                fC = 1.0f;
                f2 = 0.0f;
            } else {
                float f12 = i11 / 100.0f;
                int i12 = i11 + 1;
                float[] fArr = f5424s;
                float f13 = fArr[i11];
                f2 = (fArr[i12] - f13) / ((i12 / 100.0f) - f12);
                fC = okio.a.c(f11, f12, f2, f13);
            }
            float f14 = this.f5435l;
            this.f5429e = ((f2 * f14) / f10) * 1000.0f;
            d = fC * f14;
        } else if (i10 == 1) {
            float f15 = jCurrentAnimationTimeMillis / i7;
            float f16 = f15 * f15;
            float fSignum = Math.signum(this.d) * this.f5437n;
            this.f5429e = ((-f15) + f16) * fSignum * 6.0f;
            d = ((3.0f * f16) - ((2.0f * f15) * f16)) * fSignum;
        } else if (i10 != 2) {
            d = 0.0d;
        } else {
            float f17 = jCurrentAnimationTimeMillis / 1000.0f;
            float f18 = this.d;
            float f19 = this.f5430f * f17;
            this.f5429e = f19 + f18;
            d = ((f19 * f17) / 2.0f) + (f18 * f17);
        }
        this.f5427b = this.f5426a + ((int) Math.round(d));
        return true;
    }
}
