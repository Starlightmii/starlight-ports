package com.oplus.systemui.plugins.r8;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.Choreographer;
import android.view.animation.AnimationUtils;
import java.lang.reflect.Method;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.um, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0604um {
    public static double L = 2.5d;
    public static double M = 2.5d;
    public static float N = 0.2f;
    public Choreographer A;
    public double B;
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;
    public boolean H;
    public boolean I;
    public C0280j5 J;
    public Method K;
    public C0381mm a;
    public final C0381mm b;
    public final C0381mm c;
    public final C0381mm d = new C0381mm();
    public final C0381mm e = new C0381mm();
    public final C0381mm f = new C0381mm();
    public final C0576tm g;
    public final float h;
    public double i;
    public double j;
    public int k;
    public int l;
    public int m;
    public long n;
    public int o;
    public boolean p;
    public boolean q;
    public float r;
    public long s;
    public long t;
    public long u;
    public long v;
    public long w;
    public long x;
    public boolean y;
    public boolean z;

    public C0604um() {
        C0576tm c0576tm = new C0576tm();
        c0576tm.a = 0.0d;
        c0576tm.b = 0.0d;
        c0576tm.c = 0.0d;
        c0576tm.d = 0.0d;
        this.g = c0576tm;
        float f = N;
        this.h = f;
        this.o = 1;
        this.r = 0.83f;
        C0381mm c0381mm = new C0381mm(f, 0.0d);
        this.b = c0381mm;
        this.c = new C0381mm(12.1899995803833d, 16.0d);
        this.a = c0381mm;
        this.H = true;
        int i = -1;
        if (AbstractC0324kl.t == -1) {
            try {
                String str = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, "persist.sys.oplus.anim_level");
                if (!TextUtils.isEmpty(str)) {
                    i = Integer.parseInt(str.trim());
                }
            } catch (Exception e) {
                AbstractC0586u4.c("UIUtil", "getAnimLevelVersion e: " + e);
            }
            AbstractC0324kl.t = i;
        }
        int i2 = AbstractC0324kl.t;
        if (i2 == 2) {
            L = 3.799999952316284d;
            M = 3.4000000953674316d;
        } else if (i2 >= 3) {
            L = 4.5d;
            M = 4.0d;
            N = 0.24f;
        }
    }

    public static void f(C0576tm c0576tm, C0381mm c0381mm, double d, float f) {
        double d2 = c0576tm.a;
        double d3 = c0576tm.b;
        double d4 = c0576tm.c;
        double d5 = c0381mm.b;
        double d6 = c0381mm.a;
        double d7 = (d - d4) * d5;
        double d8 = f;
        double d9 = ((d7 * d8) / 2.0d) + d3;
        double d10 = ((d - (((d3 * d8) / 2.0d) + d2)) * d5) - (d6 * d9);
        double d11 = ((d10 * d8) / 2.0d) + d3;
        double d12 = ((d - (((d9 * d8) / 2.0d) + d2)) * d5) - (d6 * d11);
        double d13 = (d11 * d8) + d2;
        double d14 = (d12 * d8) + d3;
        double d15 = ((d10 + d12) * 2.0d) + d7;
        double d16 = ((((d9 + d11) * 2.0d) + d3 + d14) * 0.16699999570846558d * d8) + d2;
        double d17 = ((d15 + (((d - d13) * d5) - (d6 * d14))) * 0.16699999570846558d * d8) + d3;
        c0576tm.a = d16;
        c0576tm.b = d17;
        c0576tm.c = d13;
        c0576tm.d = d14;
        if (C0632vm.m) {
            Log.d("SpringOverScroller", " calculateOnceWithRebound, position : " + d16 + ", mVelocity: " + d17 + ",tempPosition:" + d13 + ",tempVelocity:" + d14 + ",tension:" + d5 + ",friction:" + d6 + ",refreshTime:" + f);
        }
    }

    public final void a(float f) {
        int i = (int) f;
        this.G = i;
        this.j = this.i + ((double) i);
        if (C0632vm.m) {
            Log.d("SpringOverScroller", "adjustSimulateSplineDistance: StartValue = " + this.i + " EndValue = " + this.j + " SimulateSplineDistance = " + this.G);
        }
    }

    public final void b(float f) {
        double dAbs;
        float interpolation = this.J.getInterpolation(f);
        double d = ((double) (this.G * interpolation)) + this.i;
        C0381mm c0381mm = this.d;
        c0381mm.a = d;
        C0280j5 c0280j5 = this.J;
        c0280j5.getClass();
        float f2 = f >= 0.0f ? f : 0.0f;
        float f3 = c0280j5.d;
        double d2 = -f3;
        double d3 = c0280j5.b;
        double d4 = c0280j5.a;
        double d5 = d2 * d3 * d4;
        double d6 = f2;
        double dExp = Math.exp(d5 * d6);
        double d7 = c0280j5.e;
        if (d3 < 1.0d) {
            double d8 = c0280j5.g;
            double d9 = ((d7 * d3 * d4) + d8) * d2;
            double d10 = f3;
            double d11 = ((d7 * d8) - (d3 * d4)) * d10;
            double d12 = d10 * d8 * d6;
            dAbs = Math.abs(((Math.cos(d12) * d11) + (Math.sin(d12) * d9)) * dExp);
        } else if (Double.compare(1.0d, d3) == 0) {
            double d13 = f3;
            dAbs = Math.abs(Math.exp(d2 * d4 * d6) * ((d7 - d4) - (((d7 * d13) * d4) * d6)) * d13);
        } else {
            double d14 = d3 * d3;
            double dSqrt = Math.sqrt(d14 - 1.0d) * d4;
            double d15 = f3;
            double d16 = c0280j5.c;
            double d17 = ((((d16 * d3) * d4) + (dSqrt * dSqrt)) - ((d14 * d4) * d4)) * d15;
            if (c0280j5.h) {
                double d18 = d15 * d3;
                double d19 = (((d3 * d4) - d16) - (d4 * dSqrt)) * d18;
                double d20 = d18 * d6;
                dAbs = Math.abs(((Math.cosh(d20) * d19) + (Math.sinh(d20) * d17)) * (dExp / dSqrt));
            } else {
                double d21 = d15 * dSqrt * ((double) f);
                dAbs = Math.abs(((Math.cosh(d21) * d2 * d16 * dSqrt) + (Math.sinh(d21) * d17)) * (dExp / dSqrt));
            }
        }
        c0381mm.b = ((((float) dAbs) * this.G) / this.E) * 1000.0f;
        if (C0632vm.m) {
            Log.d("SpringOverScroller", " calculateCurStateWithInterpolator fraction:" + f + ", ratio: " + interpolation + ", position : " + c0381mm.a + ", mVelocity: " + c0381mm.b);
        }
        this.o++;
    }

    public final int[] c(double d, boolean z) {
        float f;
        boolean z2;
        C0381mm c0381mm = this.d;
        int i = (int) c0381mm.a;
        int i2 = (int) c0381mm.b;
        int i3 = this.o;
        boolean z3 = this.H;
        C0381mm c0381mm2 = this.f;
        double d2 = 0.0d;
        c0381mm2.a = 0.0d;
        c0381mm2.b = 0.0d;
        float f2 = 1000.0f;
        float fI = (i() / 1000000.0f) / 1000.0f;
        C0632vm.n = fI;
        if (fI == 0.0f) {
            e();
        }
        if (C0632vm.m) {
            StringBuilder sb = new StringBuilder();
            sb.append(this);
            sb.append(" calculateFinalPosition finalValue ");
            sb.append(d);
            sb.append(" savedPosition ");
            com.heytap.log.a.x(sb, i, " savedVelocity ", i2, ", mRefreshTime: ");
            sb.append(C0632vm.n);
            Log.d("SpringOverScroller", sb.toString());
        }
        this.o = 1;
        boolean z4 = false;
        while (!this.H) {
            double d3 = d2;
            double d4 = c0381mm.a;
            if (z) {
                f = f2;
                b(((this.o * C0632vm.n) * f) / this.E);
            } else {
                f = f2;
                d();
            }
            double d5 = c0381mm.a;
            double dAbs = Math.abs(d5 - d4);
            if (n()) {
                if (C0632vm.m) {
                    Log.d("SpringOverScroller", this + " calculateFinalPosition lostVelocity");
                }
                this.H = true;
            } else {
                d4 = d4;
            }
            if (dAbs < this.B) {
                if (C0632vm.m) {
                    Log.d("SpringOverScroller", this + " calculateFinalPosition deltaPosition < " + this.B);
                }
                z2 = true;
                this.H = true;
            } else {
                d5 = d5;
                z2 = true;
            }
            if (d != -1.0d && !z4) {
                if ((d5 - d) * (d4 - d) <= d3) {
                    c0381mm.a = d;
                    if (z) {
                        this.l = (int) (this.o * C0632vm.n * f);
                    } else {
                        this.C = (int) (this.o * C0632vm.n * f);
                    }
                    if (C0632vm.m) {
                        Log.d("SpringOverScroller", this + " calculateFinalPosition reaching edge" + d);
                    }
                    z4 = z2;
                }
            }
            f2 = f;
            d2 = d3;
        }
        double d6 = d2;
        int i4 = (int) c0381mm.a;
        float f3 = this.o * C0632vm.n;
        c0381mm.a = i;
        c0381mm.b = i2;
        this.o = i3;
        c0381mm2.a = d6;
        c0381mm2.b = d6;
        this.H = z3;
        return new int[]{i4, (int) (f3 * f2)};
    }

    public final void d() {
        boolean z = this.p;
        C0381mm c0381mm = this.d;
        if (!z && this.o == 1) {
            if (Math.abs(c0381mm.b) > 4000.0d && Math.abs(c0381mm.b) < 10000.0d) {
                this.a.a = L;
            } else if (Math.abs(c0381mm.b) <= 4000.0d) {
                this.a.a = M;
            }
        }
        double d = c0381mm.a;
        C0576tm c0576tm = this.g;
        c0576tm.a = d;
        c0576tm.b = c0381mm.b;
        C0381mm c0381mm2 = this.f;
        c0576tm.c = c0381mm2.a;
        f(c0576tm, this.a, this.j, C0632vm.n);
        this.o++;
        c0381mm.a = c0576tm.a;
        c0381mm.b = c0576tm.b;
        c0381mm2.a = c0576tm.c;
        c0381mm2.b = c0576tm.d;
    }

    public final void e() {
        this.v = SystemClock.elapsedRealtime();
        if (this.y) {
            this.y = false;
            if (C0632vm.m) {
                Log.d("SpringOverScroller", "update if: " + ((this.x - this.w) / 1.0E9f));
            }
            C0632vm.n = Math.max(0.008f, (this.x - this.w) / 1.0E9f);
        } else {
            if (C0632vm.m) {
                Log.d("SpringOverScroller", "update else: " + ((this.v - this.u) / 1000.0f));
            }
            C0632vm.n = Math.max(0.008f, (this.v - this.u) / 1000.0f);
        }
        if (C0632vm.n > 0.025f) {
            if (C0632vm.m) {
                Log.d("SpringOverScroller", "update: error mRefreshTime = " + C0632vm.n);
            }
            C0632vm.n = 0.008f;
        }
        if (C0632vm.m) {
            Log.d("SpringOverScroller", "update: mRefreshTime = " + C0632vm.n + " mLastComputeTime = " + this.u);
        }
        this.u = this.v;
    }

    public void g(int i, int i2) {
        if (C0632vm.m) {
            Log.d("SpringOverScroller", this + " fling start " + i + " min -2147483648 max 2147483647 velocity " + i2 + " over 0");
        }
        this.B = k(Math.abs(i2));
        this.H = false;
        l(i, i2);
        this.D = 0;
        this.l = 0;
        this.E = 0;
        this.C = 0;
        C0280j5 c0280j5 = new C0280j5(40.0d, 1.15d, i2);
        c0280j5.h = true;
        this.J = c0280j5;
        l(i, i2);
        float fAbs = Math.abs(i2);
        float f = 0.8f;
        float f2 = 1.3f;
        if (fAbs > 2000.0f) {
            if (fAbs <= 6000.0f) {
                f2 = 1.3f - (((fAbs - 2000.0f) / 4000.0f) * 0.49999994f);
            } else if (fAbs <= 10000.0f) {
                f2 = 0.8f;
            } else {
                f2 = fAbs <= 20000.0f ? 0.8f - (((fAbs - 10000.0f) / 10000.0f) * 0.3f) : 0.5f;
            }
        }
        float fAbs2 = Math.abs(i2);
        if (fAbs2 <= 2000.0f) {
            f = 1.0f;
        } else if (fAbs2 <= 6000.0f) {
            f = 1.0f - (((fAbs2 - 2000.0f) / 4000.0f) * 0.19999999f);
        } else if (fAbs2 > 10000.0f) {
            f = fAbs2 <= 20000.0f ? 0.8f - (((fAbs2 - 10000.0f) / 10000.0f) * 0.4f) : 0.4f;
        }
        double d = i2 >= 0 ? IntCompanionObject.MAX_VALUE : Integer.MIN_VALUE;
        int[] iArrC = c(d, false);
        int i3 = iArrC[0];
        int i4 = i3 - i;
        int i5 = iArrC[1];
        int i6 = this.C;
        if (i6 == 0) {
            i6 = i5;
        }
        this.C = i6;
        this.G = (int) (i4 * f);
        this.E = (int) (i5 * f2);
        int[] iArrC2 = c(d, true);
        int i7 = iArrC2[0];
        this.F = i7 - i;
        int i8 = iArrC2[1];
        this.D = i8;
        int i9 = this.l;
        if (i9 == 0) {
            i9 = i8;
        }
        this.l = i9;
        this.I = i8 == i9;
        if (C0632vm.m) {
            StringBuilder sb = new StringBuilder();
            sb.append(this);
            sb.append(" fling mStartTime ");
            sb.append(this.s);
            sb.append(" mStart ");
            sb.append(this.i);
            sb.append(" edge ");
            sb.append(d);
            sb.append(" distanceScale ");
            com.heytap.log.a.w(sb, f, " durationScale ", f2, " mWithSpring ");
            sb.append(this.I);
            sb.append(" [ Distance_old ");
            sb.append(i4);
            sb.append(" Distance_new ");
            com.heytap.log.a.x(sb, this.F, " ] [ SplineDuration_old ", i5, " Duration_old ");
            sb.append(this.C);
            sb.append(" SplineDuration_new ");
            sb.append(this.D);
            sb.append(" mSimulateSplineDistance ");
            sb.append(this.G);
            sb.append(" Duration_new ");
            sb.append(this.l);
            sb.append(" ]");
            Log.d("SpringOverScroller", sb.toString());
        }
        if (this.I) {
            this.j = Math.max(Math.min(i7, IntCompanionObject.MAX_VALUE), Integer.MIN_VALUE);
            return;
        }
        this.F = i4;
        this.D = i5;
        this.l = this.C;
        this.j = Math.max(Math.min(i3, IntCompanionObject.MAX_VALUE), Integer.MIN_VALUE);
    }

    public double h() {
        return 0.05d;
    }

    public final long i() {
        try {
            if (this.A == null) {
                this.A = Choreographer.getInstance();
            }
            if (this.K == null) {
                Method declaredMethod = Class.forName("android.view.Choreographer").getDeclaredMethod("getFrameIntervalNanos", null);
                this.K = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            return ((Long) this.K.invoke(this.A, null)).longValue();
        } catch (Exception e) {
            if (!C0632vm.m) {
                return 0L;
            }
            Log.e("SpringOverScroller", "getFrameIntervalNanos error" + e);
            return 0L;
        }
    }

    public double j() {
        return 20.0d;
    }

    public double k(float f) {
        double d = f;
        if (d <= 5000.0d) {
            return 0.2d;
        }
        return d <= 8000.0d ? 0.3d : 0.35d;
    }

    public final void l(int i, int i2) {
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        this.s = jCurrentAnimationTimeMillis;
        this.t = jCurrentAnimationTimeMillis;
        this.o = 1;
        double d = this.h;
        C0381mm c0381mm = this.b;
        c0381mm.getClass();
        float f = (float) d;
        c0381mm.a = f == 0.0f ? 0.0f : com.heytap.log.a.a(f, 8.0f, 3.0f, 25.0f);
        float f2 = (float) 0.0d;
        c0381mm.b = f2 == 0.0f ? 0.0d : com.heytap.log.a.a(f2, 30.0f, 3.62f, 194.0f);
        this.a = c0381mm;
        double d2 = i;
        this.i = d2;
        this.e.a = 0.0d;
        this.f.a = 0.0d;
        this.d.a = d2;
        o();
        double d3 = i2;
        C0381mm c0381mm2 = this.d;
        if (Math.abs(d3 - c0381mm2.b) >= 1.0000000116860974E-7d) {
            c0381mm2.b = d3;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.u = jElapsedRealtime;
        this.v = jElapsedRealtime;
    }

    public final boolean m() {
        C0381mm c0381mm = this.d;
        if (Math.abs(c0381mm.b) <= j()) {
            return Math.abs(this.j - c0381mm.a) <= h() || this.a.b == 0.0d;
        }
        return false;
    }

    public final boolean n() {
        if (Math.abs(this.d.b) >= 5.0f) {
            return false;
        }
        if (!C0632vm.m) {
            return true;
        }
        Log.d("SpringOverScroller", this + " lostVelocity");
        return true;
    }

    public final void o() {
        C0381mm c0381mm = this.d;
        double d = c0381mm.a;
        this.j = d;
        this.f.a = d;
        c0381mm.b = 0.0d;
        this.p = false;
        this.z = true;
    }

    public final void p(double d) {
        if (this.j == d) {
            return;
        }
        this.i = this.d.a;
        this.j = d;
        this.H = false;
    }

    public final boolean q(int i, int i2, int i3, boolean z) {
        double d = i;
        this.i = d;
        this.e.a = 0.0d;
        this.f.a = 0.0d;
        this.d.a = d;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.u = jElapsedRealtime;
        this.v = jElapsedRealtime;
        if (i <= i3 && i >= i2 && !z) {
            this.a = new C0381mm(this.h, 0.0d);
            return false;
        }
        if (i > i3) {
            p(i3);
        } else if (i < i2) {
            p(i2);
        } else if (z) {
            p(d);
        }
        this.p = true;
        double d2 = C0632vm.l;
        C0381mm c0381mm = this.c;
        c0381mm.getClass();
        float f = (float) d2;
        c0381mm.a = f == 0.0f ? 0.0f : com.heytap.log.a.a(f, 8.0f, 3.0f, 25.0f);
        float f2 = this.r * 16.0f;
        c0381mm.b = f2 != 0.0f ? com.heytap.log.a.a(f2, 30.0f, 3.62f, 194.0f) : 0.0d;
        this.a = c0381mm;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:75:0x0192  */
    /* JADX WARN: Instruction removed from duplicated block: B:75:0x0192, please report this as an issue */
    public final boolean r() {
        e();
        boolean z = this.p;
        C0381mm c0381mm = this.d;
        if (z) {
            if (!m()) {
                double d = c0381mm.a;
                double dAbs = Math.abs(this.j - d);
                if (!this.q && dAbs < 180.0d) {
                    this.q = true;
                } else if (dAbs < 0.25d) {
                    c0381mm.a = this.j;
                    this.q = false;
                    this.p = false;
                    this.z = true;
                    return false;
                }
                do {
                    double d2 = c0381mm.a;
                    C0576tm c0576tm = this.g;
                    c0576tm.a = d2;
                    c0576tm.b = c0381mm.b;
                    C0381mm c0381mm2 = this.f;
                    c0576tm.c = c0381mm2.a;
                    f(c0576tm, this.a, this.j, C0632vm.n);
                    c0381mm2.b = c0576tm.d;
                    c0381mm2.a = c0576tm.c;
                    c0381mm.b = c0576tm.b;
                    double d3 = c0576tm.a;
                    c0381mm.a = d3;
                    if (Math.abs(d - d3) > 0.5d || !this.p) {
                        break;
                    }
                } while (!m());
                this.o++;
                if (C0632vm.m) {
                    Log.d("SpringOverScroller", this + " <<< FLING_MODE: update mSplineDuration:" + this.D + " ,elapsedInternalTime:" + (this.t - this.s) + " ,mFinal:" + this.j + " ,position:" + c0381mm.a + " ,velocity:" + c0381mm.b + " ,tension: " + this.a.b + " ,friction: " + this.a.a + " ,mOplusCount:" + this.o + " >>> ");
                }
                return true;
            }
            return false;
        }
        if (m()) {
            this.z = true;
            return false;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        float fI = i();
        if (fI != 0.0f) {
            C0632vm.n = Math.min((fI / 1000.0f) / 1000000.0f, (jCurrentAnimationTimeMillis - this.t) / 1000.0f);
        }
        this.t = jCurrentAnimationTimeMillis;
        double d4 = c0381mm.a;
        if (this.I && !this.p) {
            if (this.E > 0) {
                b(Math.max(jCurrentAnimationTimeMillis - this.s, 0.0f) / this.E);
            } else if (C0632vm.m) {
                Log.d("SpringOverScroller", this + " update end : SPLINE OSpring error duration");
                return false;
            }
            return false;
        }
        d();
        double d5 = c0381mm.a;
        double dAbs2 = Math.abs(d5 - d4);
        boolean z2 = this.I;
        if (z2 || dAbs2 >= this.B || C0632vm.n == 0.0f) {
            if (!z2 || !n()) {
                double d6 = this.j;
                if ((d5 - d6) * (d4 - d6) > 0.0d) {
                    if (Double.isNaN(c0381mm.b) || Double.isNaN(c0381mm.a)) {
                        if (C0632vm.m) {
                            Log.d("SpringOverScroller", this + " update end : mVelocity or mPosition NaN ");
                            return false;
                        }
                    }
                    if (C0632vm.m) {
                        Log.d("SpringOverScroller", this + " <<< FLING_MODE: update mSplineDuration:" + this.D + " ,elapsedInternalTime:" + (this.t - this.s) + " ,mFinal:" + this.j + " ,position:" + c0381mm.a + " ,velocity:" + c0381mm.b + " ,tension: " + this.a.b + " ,friction: " + this.a.a + " ,mOplusCount:" + this.o + " >>> ");
                    }
                    return true;
                }
                c0381mm.a = d6;
                if (C0632vm.m) {
                    Log.d("SpringOverScroller", this + " update end : reaching final " + this.j);
                    return false;
                }
            } else if (C0632vm.m) {
                Log.d("SpringOverScroller", this + " update end : lostVelocity when BALLISTIC (or only SPLINE)");
                return false;
            }
        } else if (C0632vm.m) {
            Log.d("SpringOverScroller", this + " update end : deltaPosition < 0.2");
            return false;
        }
        return false;
    }

    public final void s(float f) {
        int i = this.k;
        this.d.a = Math.round(f * (this.m - i)) + i;
    }
}
