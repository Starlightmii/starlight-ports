package k2;

import android.content.Context;
import android.util.Log;
import android.view.ViewConfiguration;
import android.view.animation.AnimationUtils;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final float f10631r = (float) (Math.log(0.78d) / Math.log(0.9d));

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final float[] f10632s = new float[101];

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final float[] f10633t = new float[101];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10635b;
    public int c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f10636e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f10637f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f10638g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10639h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f10642k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f10643l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f10645n;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final float f10648q;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f10640i = 1.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f10641j = 1.0f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f10646o = ViewConfiguration.getScrollFriction() * 2.5f;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f10647p = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f10644m = true;

    static {
        float f3;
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
        float f20 = 0.0f;
        for (int i9 = 0; i9 < 100; i9++) {
            float f21 = i9 / 100.0f;
            float f22 = 1.0f;
            while (true) {
                f3 = 2.0f;
                f10 = ((f22 - f19) / 2.0f) + f19;
                f11 = 3.0f;
                f12 = 1.0f - f10;
                f13 = f10 * 3.0f * f12;
                f14 = f10 * f10 * f10;
                float f23 = (((f10 * 0.35000002f) + (f12 * 0.175f)) * f13) + f14;
                if (Math.abs(f23 - f21) < 1.0E-5d) {
                    break;
                } else if (f23 > f21) {
                    f22 = f10;
                } else {
                    f19 = f10;
                }
            }
            f10632s[i9] = (((f12 * 0.5f) + f10) * f13) + f14;
            float f24 = 1.0f;
            while (true) {
                f15 = ((f24 - f20) / f3) + f20;
                f16 = 1.0f - f15;
                f17 = f15 * f11 * f16;
                f18 = f15 * f15 * f15;
                float f25 = (((f16 * 0.5f) + f15) * f17) + f18;
                if (Math.abs(f25 - f21) < 1.0E-5d) {
                    break;
                }
                if (f25 > f21) {
                    f24 = f15;
                } else {
                    f20 = f15;
                }
                f3 = 2.0f;
                f11 = 3.0f;
            }
            f10633t[i9] = (((f15 * 0.35000002f) + (f16 * 0.175f)) * f17) + f18;
        }
        f10632s[100] = 1.0f;
        f10633t[100] = 1.0f;
    }

    public e(Context context) {
        this.f10648q = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
    }

    public final void a(int i9, int i10, int i11) {
        float fAbs = Math.abs((i11 - i9) / (i10 - i9));
        int i12 = (int) (fAbs * 100.0f);
        if (i12 >= 100 || i12 < 0) {
            return;
        }
        float f3 = i12 / 100.0f;
        int i13 = i12 + 1;
        float[] fArr = f10633t;
        float f10 = fArr[i12];
        this.f10639h = (int) (this.f10639h * androidx.view.e.a(fArr[i13], f10, (fAbs - f3) / ((i13 / 100.0f) - f3), f10));
    }

    public final boolean b() {
        int i9 = this.f10647p;
        if (i9 == 0) {
            int i10 = this.f10639h;
            if (i10 >= this.f10642k) {
                return false;
            }
            int i11 = this.c;
            this.f10635b = i11;
            this.f10634a = i11;
            int i12 = (int) this.f10636e;
            this.d = i12;
            this.f10637f = i12 > 0 ? -2000.0f : 2000.0f;
            this.f10638g += (long) i10;
            d();
        } else {
            if (i9 == 1) {
                return false;
            }
            if (i9 == 2) {
                this.f10638g += (long) this.f10639h;
                g(this.c, this.f10634a);
            }
        }
        h();
        return true;
    }

    public final void c(int i9, int i10, int i11, int i12, int i13) {
        double dExp;
        this.f10645n = i13;
        this.f10644m = false;
        float f3 = i10;
        this.f10636e = f3;
        this.d = i10;
        this.f10639h = 0;
        this.f10642k = 0;
        this.f10638g = AnimationUtils.currentAnimationTimeMillis();
        this.f10635b = i9;
        this.f10634a = i9;
        if (i9 > i12 || i9 < i11) {
            f(i9, i11, i12, i10);
            return;
        }
        float f10 = this.f10641j;
        if (f10 != 1.0f) {
            i10 = (int) (f3 * f10);
            float f11 = i10;
            this.f10636e = f11;
            this.d = Math.round(f11 * f10);
        }
        this.f10647p = 0;
        if (i10 != 0) {
            double dLog = Math.log((Math.abs(i10) * 0.35f) / (this.f10646o * this.f10648q));
            float f12 = f10631r;
            int iRound = Math.round(((int) (Math.exp(dLog / ((double) (f12 - 1.0f))) * 1000.0d)) * this.f10640i);
            this.f10639h = iRound;
            this.f10642k = iRound;
            double d = f12;
            dExp = Math.exp((d / (d - 1.0d)) * Math.log((Math.abs(i10) * 0.35f) / (this.f10646o * this.f10648q))) * ((double) (this.f10646o * this.f10648q));
        } else {
            dExp = 0.0d;
        }
        int iSignum = (int) (dExp * ((double) Math.signum(i10)));
        this.f10643l = iSignum;
        int i14 = i9 + iSignum;
        this.c = i14;
        if (i14 < i11) {
            a(this.f10634a, i14, i11);
            this.c = i11;
        }
        int i15 = this.c;
        if (i15 > i12) {
            a(this.f10634a, i15, i12);
            this.c = i12;
        }
    }

    public final void d() {
        int i9 = this.d;
        float f3 = i9 * i9;
        float fAbs = f3 / (Math.abs(this.f10637f) * 2.0f);
        float fSignum = Math.signum(this.d);
        int i10 = this.f10645n;
        if (fAbs > i10) {
            this.f10637f = ((-fSignum) * f3) / (i10 * 2.0f);
            fAbs = i10;
        }
        this.f10645n = (int) fAbs;
        this.f10647p = 2;
        int i11 = this.f10634a;
        int i12 = this.d;
        if (i12 <= 0) {
            fAbs = -fAbs;
        }
        this.c = i11 + ((int) fAbs);
        this.f10639h = -((int) ((i12 * 1000.0f) / this.f10637f));
    }

    public final boolean e(int i9, int i10, int i11) {
        this.f10644m = true;
        this.f10635b = i9;
        this.f10634a = i9;
        this.c = i9;
        this.d = 0;
        this.f10638g = AnimationUtils.currentAnimationTimeMillis();
        this.f10639h = 0;
        if (i9 < i10) {
            g(i9, i10);
        } else if (i9 > i11) {
            g(i9, i11);
        }
        return !this.f10644m;
    }

    public final void f(int i9, int i10, int i11, int i12) {
        if (i9 > i10 && i9 < i11) {
            Log.e("COUILocateOverScroller", "startAfterEdge called from a valid position");
            this.f10644m = true;
            return;
        }
        boolean z10 = i9 > i11;
        int i13 = z10 ? i11 : i10;
        int i14 = i9 - i13;
        if (i14 * i12 < 0) {
            double dLog = Math.log((Math.abs(i12) * 0.35f) / (this.f10646o * this.f10648q));
            double d = f10631r;
            if (Math.exp((d / (d - 1.0d)) * dLog) * ((double) (this.f10646o * this.f10648q)) > Math.abs(i14)) {
                c(i9, i12, z10 ? i10 : i9, z10 ? i9 : i11, this.f10645n);
                return;
            } else {
                g(i9, i13);
                return;
            }
        }
        if (i12 != 0) {
            i14 = i12;
        }
        float f3 = i14 > 0 ? -2000.0f : 2000.0f;
        this.f10637f = f3;
        float f10 = (-i12) / f3;
        float f11 = i12;
        float fSqrt = (float) Math.sqrt((((double) ((((f11 * f11) / 2.0f) / Math.abs(f3)) + Math.abs(i13 - i9))) * 2.0d) / ((double) Math.abs(this.f10637f)));
        this.f10638g -= (long) ((int) ((fSqrt - f10) * 1000.0f));
        this.f10635b = i13;
        this.f10634a = i13;
        this.d = (int) ((-this.f10637f) * fSqrt);
        d();
    }

    public final void g(int i9, int i10) {
        this.f10644m = false;
        this.f10647p = 1;
        this.f10635b = i9;
        this.f10634a = i9;
        this.c = i10;
        int i11 = i9 - i10;
        this.f10637f = i11 > 0 ? -2000.0f : 2000.0f;
        this.d = -i11;
        this.f10645n = Math.abs(i11);
        this.f10639h = (int) (Math.sqrt((i11 * (-2.0f)) / this.f10637f) * 1000.0d);
    }

    public final boolean h() {
        float fA;
        float f3;
        double d;
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis() - this.f10638g;
        if (jCurrentAnimationTimeMillis == 0) {
            return this.f10639h > 0;
        }
        int i9 = this.f10639h;
        if (jCurrentAnimationTimeMillis > i9) {
            return false;
        }
        int i10 = this.f10647p;
        if (i10 == 0) {
            float f10 = this.f10642k;
            float f11 = jCurrentAnimationTimeMillis / f10;
            int i11 = (int) (f11 * 100.0f);
            if (i11 >= 100 || i11 < 0) {
                fA = 1.0f;
                f3 = 0.0f;
            } else {
                float f12 = i11 / 100.0f;
                int i12 = i11 + 1;
                float[] fArr = f10632s;
                float f13 = fArr[i11];
                f3 = (fArr[i12] - f13) / ((i12 / 100.0f) - f12);
                fA = androidx.view.e.a(f11, f12, f3, f13);
            }
            float f14 = this.f10643l;
            this.f10636e = ((f3 * f14) / f10) * 1000.0f;
            d = fA * f14;
        } else if (i10 == 1) {
            float f15 = jCurrentAnimationTimeMillis / i9;
            float f16 = f15 * f15;
            float fSignum = Math.signum(this.d) * this.f10645n;
            this.f10636e = ((-f15) + f16) * fSignum * 6.0f;
            d = ((3.0f * f16) - ((2.0f * f15) * f16)) * fSignum;
        } else if (i10 != 2) {
            d = 0.0d;
        } else {
            float f17 = jCurrentAnimationTimeMillis / 1000.0f;
            float f18 = this.d;
            float f19 = this.f10637f * f17;
            this.f10636e = f19 + f18;
            d = ((f19 * f17) / 2.0f) + (f18 * f17);
        }
        this.f10635b = this.f10634a + ((int) Math.round(d));
        return true;
    }
}
