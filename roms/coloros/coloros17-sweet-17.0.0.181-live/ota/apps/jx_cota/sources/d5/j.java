package d5;

import android.os.SystemClock;
import android.util.Log;
import android.view.Choreographer;
import android.view.animation.AnimationUtils;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class j {
    public static double M = 2.5d;
    public static double N = 2.5d;
    public static float O = 0.2f;
    public boolean A;
    public Choreographer B;
    public double C;
    public int D;
    public int E;
    public int F;
    public int G;
    public int H;
    public boolean I;
    public boolean J;
    public x3.k K;
    public Method L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a6.c f5453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a6.c f5454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a6.c f5455c;
    public final a6.c d = new a6.c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a6.c f5456e = new a6.c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a6.c f5457f = new a6.c();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i f5458g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f5459h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public double f5460i;
    public double j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5461k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5462l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f5463m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f5464n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f5465o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f5466p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f5467q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f5468r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f5469s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f5470t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f5471u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f5472v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f5473w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f5474x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f5475y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f5476z;

    public j() {
        i iVar = new i();
        iVar.f5450a = 0.0d;
        iVar.f5451b = 0.0d;
        iVar.f5452c = 0.0d;
        iVar.d = 0.0d;
        this.f5458g = iVar;
        float f2 = O;
        this.f5459h = f2;
        this.f5465o = 1;
        this.f5466p = false;
        this.f5469s = 0.83f;
        a6.c cVar = new a6.c(f2, 0.0d);
        this.f5454b = cVar;
        this.f5455c = new a6.c(12.1899995803833d, 16.0d);
        this.f5453a = cVar;
        this.I = true;
        if (v5.f.f9846a == -1) {
            v5.f.f9846a = v5.f.f();
        }
        int i7 = v5.f.f9846a;
        if (i7 == 2) {
            M = 3.799999952316284d;
            N = 3.4000000953674316d;
        } else if (i7 >= 3) {
            M = 4.5d;
            N = 4.0d;
            O = 0.24f;
        }
    }

    public static void e(i iVar, a6.c cVar, double d, float f2) {
        double d2 = iVar.f5450a;
        double d9 = iVar.f5451b;
        double d10 = iVar.f5452c;
        double d11 = cVar.f106b;
        double d12 = cVar.f105a;
        double d13 = (d - d10) * d11;
        double d14 = f2;
        double d15 = ((d13 * d14) / 2.0d) + d9;
        double d16 = ((d - (((d9 * d14) / 2.0d) + d2)) * d11) - (d12 * d15);
        double d17 = ((d16 * d14) / 2.0d) + d9;
        double d18 = ((d - (((d15 * d14) / 2.0d) + d2)) * d11) - (d12 * d17);
        double d19 = (d17 * d14) + d2;
        double d20 = (d18 * d14) + d9;
        double d21 = ((d16 + d18) * 2.0d) + d13;
        double d22 = ((((d15 + d17) * 2.0d) + d9 + d20) * 0.16699999570846558d * d14) + d2;
        double d23 = ((d21 + (((d - d19) * d11) - (d12 * d20))) * 0.16699999570846558d * d14) + d9;
        iVar.f5450a = d22;
        iVar.f5451b = d23;
        iVar.f5452c = d19;
        iVar.d = d20;
        if (k.f5478m) {
            Log.d("SpringOverScroller", " calculateOnceWithRebound, position : " + d22 + ", mVelocity: " + d23 + ",tempPosition:" + d19 + ",tempVelocity:" + d20 + ",tension:" + d11 + ",friction:" + d12 + ",refreshTime:" + f2);
        }
    }

    public final void a(float f2) {
        double dAbs;
        float interpolation = this.K.getInterpolation(f2);
        double d = ((double) (this.H * interpolation)) + this.f5460i;
        a6.c cVar = this.d;
        cVar.f105a = d;
        x3.k kVar = this.K;
        kVar.getClass();
        float f10 = f2 >= 0.0f ? f2 : 0.0f;
        float f11 = kVar.d;
        double d2 = -f11;
        double d9 = kVar.f10449b;
        double d10 = kVar.f10448a;
        double d11 = d2 * d9 * d10;
        double d12 = f10;
        double dExp = Math.exp(d11 * d12);
        double d13 = kVar.f10451e;
        if (d9 < 1.0d) {
            double d14 = kVar.f10453g;
            double d15 = ((d13 * d9 * d10) + d14) * d2;
            double d16 = f11;
            double d17 = ((d13 * d14) - (d9 * d10)) * d16;
            double d18 = d16 * d14 * d12;
            dAbs = Math.abs(((Math.cos(d18) * d17) + (Math.sin(d18) * d15)) * dExp);
        } else if (Double.compare(1.0d, d9) == 0) {
            double d19 = f11;
            dAbs = Math.abs(Math.exp(d2 * d10 * d12) * ((d13 - d10) - (((d13 * d19) * d10) * d12)) * d19);
        } else {
            double d20 = d9 * d9;
            double dSqrt = Math.sqrt(d20 - 1.0d) * d10;
            double d21 = f11;
            double d22 = kVar.f10450c;
            double d23 = ((((d22 * d9) * d10) + (dSqrt * dSqrt)) - ((d20 * d10) * d10)) * d21;
            if (kVar.f10454h) {
                double d24 = d21 * d9;
                double d25 = (((d9 * d10) - d22) - (d10 * dSqrt)) * d24;
                double d26 = d24 * d12;
                dAbs = Math.abs(((Math.cosh(d26) * d25) + (Math.sinh(d26) * d23)) * (dExp / dSqrt));
            } else {
                double d27 = d21 * dSqrt * ((double) f2);
                dAbs = Math.abs(((Math.cosh(d27) * d2 * d22 * dSqrt) + (Math.sinh(d27) * d23)) * (dExp / dSqrt));
            }
        }
        cVar.f106b = ((((float) dAbs) * this.H) / this.F) * 1000.0f;
        if (k.f5478m) {
            Log.d("SpringOverScroller", " calculateCurStateWithInterpolator fraction:" + f2 + ", ratio: " + interpolation + ", position : " + cVar.f105a + ", mVelocity: " + cVar.f106b);
        }
        this.f5465o++;
    }

    public final int[] b(double d, boolean z10) {
        float f2;
        boolean z11;
        a6.c cVar = this.d;
        int i7 = (int) cVar.f105a;
        int i10 = (int) cVar.f106b;
        int i11 = this.f5465o;
        boolean z12 = this.I;
        a6.c cVar2 = this.f5457f;
        double d2 = 0.0d;
        cVar2.f105a = 0.0d;
        cVar2.f106b = 0.0d;
        float f10 = 1000.0f;
        float fG = (g() / 1000000.0f) / 1000.0f;
        k.f5479n = fG;
        if (fG == 0.0f) {
            d();
        }
        if (k.f5478m) {
            StringBuilder sb = new StringBuilder();
            sb.append(this);
            sb.append(" calculateFinalPosition finalValue ");
            sb.append(d);
            sb.append(" savedPosition ");
            okio.a.t(sb, i7, " savedVelocity ", i10, ", mRefreshTime: ");
            sb.append(k.f5479n);
            Log.d("SpringOverScroller", sb.toString());
        }
        this.f5465o = 1;
        boolean z13 = false;
        while (!this.I) {
            double d9 = d2;
            double d10 = cVar.f105a;
            if (z10) {
                f2 = f10;
                a(((this.f5465o * k.f5479n) * f2) / this.F);
            } else {
                f2 = f10;
                c();
            }
            double d11 = cVar.f105a;
            double dAbs = Math.abs(d11 - d10);
            if (j()) {
                if (k.f5478m) {
                    Log.d("SpringOverScroller", this + " calculateFinalPosition lostVelocity");
                }
                this.I = true;
            } else {
                d10 = d10;
            }
            if (dAbs < this.C) {
                if (k.f5478m) {
                    Log.d("SpringOverScroller", this + " calculateFinalPosition deltaPosition < " + this.C);
                }
                z11 = true;
                this.I = true;
            } else {
                d11 = d11;
                z11 = true;
            }
            if (d != -1.0d && !z13) {
                if ((d11 - d) * (d10 - d) <= d9) {
                    cVar.f105a = d;
                    if (z10) {
                        this.f5462l = (int) (this.f5465o * k.f5479n * f2);
                    } else {
                        this.D = (int) (this.f5465o * k.f5479n * f2);
                    }
                    if (k.f5478m) {
                        Log.d("SpringOverScroller", this + " calculateFinalPosition reaching edge" + d);
                    }
                    z13 = z11;
                }
            }
            f10 = f2;
            d2 = d9;
        }
        double d12 = d2;
        int i12 = (int) cVar.f105a;
        float f11 = this.f5465o * k.f5479n;
        cVar.f105a = i7;
        cVar.f106b = i10;
        this.f5465o = i11;
        cVar2.f105a = d12;
        cVar2.f106b = d12;
        this.I = z12;
        return new int[]{i12, (int) (f11 * f10)};
    }

    public final void c() {
        boolean z10 = this.f5467q;
        a6.c cVar = this.d;
        if (!z10 && this.f5465o == 1) {
            if (Math.abs(cVar.f106b) > 4000.0d && Math.abs(cVar.f106b) < 10000.0d) {
                this.f5453a.f105a = M;
            } else if (Math.abs(cVar.f106b) <= 4000.0d) {
                this.f5453a.f105a = N;
            }
        }
        double d = cVar.f105a;
        i iVar = this.f5458g;
        iVar.f5450a = d;
        iVar.f5451b = cVar.f106b;
        a6.c cVar2 = this.f5457f;
        iVar.f5452c = cVar2.f105a;
        e(iVar, this.f5453a, this.j, k.f5479n);
        this.f5465o++;
        cVar.f105a = iVar.f5450a;
        cVar.f106b = iVar.f5451b;
        cVar2.f105a = iVar.f5452c;
        cVar2.f106b = iVar.d;
    }

    public final void d() {
        this.f5473w = SystemClock.elapsedRealtime();
        if (this.f5476z) {
            this.f5476z = false;
            if (k.f5478m) {
                Log.d("SpringOverScroller", "update if: " + ((this.f5475y - this.f5474x) / 1.0E9f));
            }
            k.f5479n = Math.max(0.008f, (this.f5475y - this.f5474x) / 1.0E9f);
        } else {
            if (k.f5478m) {
                Log.d("SpringOverScroller", "update else: " + ((this.f5473w - this.f5472v) / 1000.0f));
            }
            k.f5479n = Math.max(0.008f, (this.f5473w - this.f5472v) / 1000.0f);
        }
        if (k.f5479n > 0.025f) {
            if (k.f5478m) {
                Log.d("SpringOverScroller", "update: error mRefreshTime = " + k.f5479n);
            }
            k.f5479n = 0.008f;
        }
        if (k.f5478m) {
            Log.d("SpringOverScroller", "update: mRefreshTime = " + k.f5479n + " mLastComputeTime = " + this.f5472v);
        }
        this.f5472v = this.f5473w;
    }

    public void f(int i7, int i10) {
        double d;
        if (k.f5478m) {
            Log.d("SpringOverScroller", this + " fling start " + i7 + " min -2147483648 max 2147483647 velocity " + i10 + " over 0");
        }
        double dAbs = Math.abs(i10);
        if (dAbs <= 5000.0d) {
            d = 0.2d;
        } else {
            d = dAbs <= 8000.0d ? 0.3d : 0.35d;
        }
        this.C = d;
        this.I = false;
        h(i7, i10);
        this.E = 0;
        this.f5462l = 0;
        this.F = 0;
        this.D = 0;
        x3.k kVar = new x3.k(40.0d, 1.15d, i10);
        kVar.f10454h = true;
        this.K = kVar;
        h(i7, i10);
        float fAbs = Math.abs(i10);
        float f2 = 0.8f;
        float f10 = 1.3f;
        if (fAbs > 2000.0f) {
            if (fAbs <= 6000.0f) {
                f10 = 1.3f - (((fAbs - 2000.0f) / 4000.0f) * 0.49999994f);
            } else if (fAbs <= 10000.0f) {
                f10 = 0.8f;
            } else {
                f10 = fAbs <= 20000.0f ? 0.8f - (((fAbs - 10000.0f) / 10000.0f) * 0.3f) : 0.5f;
            }
        }
        float fAbs2 = Math.abs(i10);
        if (fAbs2 <= 2000.0f) {
            f2 = 1.0f;
        } else if (fAbs2 <= 6000.0f) {
            f2 = 1.0f - (((fAbs2 - 2000.0f) / 4000.0f) * 0.19999999f);
        } else if (fAbs2 > 10000.0f) {
            f2 = fAbs2 <= 20000.0f ? 0.8f - (((fAbs2 - 10000.0f) / 10000.0f) * 0.4f) : 0.4f;
        }
        double d2 = i10 >= 0 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
        int[] iArrB = b(d2, false);
        int i11 = iArrB[0];
        int i12 = i11 - i7;
        int i13 = iArrB[1];
        int i14 = this.D;
        if (i14 == 0) {
            i14 = i13;
        }
        this.D = i14;
        this.H = (int) (i12 * f2);
        this.F = (int) (i13 * f10);
        int[] iArrB2 = b(d2, true);
        int i15 = iArrB2[0];
        this.G = i15 - i7;
        int i16 = iArrB2[1];
        this.E = i16;
        int i17 = this.f5462l;
        if (i17 == 0) {
            i17 = i16;
        }
        this.f5462l = i17;
        this.J = i16 == i17;
        if (k.f5478m) {
            StringBuilder sb = new StringBuilder();
            sb.append(this);
            sb.append(" fling mStartTime ");
            sb.append(this.f5470t);
            sb.append(" mStart ");
            sb.append(this.f5460i);
            sb.append(" edge ");
            sb.append(d2);
            sb.append(" distanceScale ");
            sb.append(f2);
            sb.append(" durationScale ");
            sb.append(f10);
            sb.append(" mWithSpring ");
            sb.append(this.J);
            sb.append(" [ Distance_old ");
            sb.append(i12);
            sb.append(" Distance_new ");
            okio.a.t(sb, this.G, " ] [ SplineDuration_old ", i13, " Duration_old ");
            sb.append(this.D);
            sb.append(" SplineDuration_new ");
            sb.append(this.E);
            sb.append(" mSimulateSplineDistance ");
            sb.append(this.H);
            sb.append(" Duration_new ");
            sb.append(this.f5462l);
            sb.append(" ]");
            Log.d("SpringOverScroller", sb.toString());
        }
        if (this.J) {
            this.j = Math.max(Math.min(i15, Integer.MAX_VALUE), Integer.MIN_VALUE);
            return;
        }
        this.G = i12;
        this.E = i13;
        this.f5462l = this.D;
        this.j = Math.max(Math.min(i11, Integer.MAX_VALUE), Integer.MIN_VALUE);
    }

    public final long g() {
        try {
            if (this.B == null) {
                this.B = Choreographer.getInstance();
            }
            if (this.L == null) {
                Method declaredMethod = Class.forName("android.view.Choreographer").getDeclaredMethod("getFrameIntervalNanos", null);
                this.L = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            return ((Long) this.L.invoke(this.B, null)).longValue();
        } catch (Exception e10) {
            if (!k.f5478m) {
                return 0L;
            }
            Log.e("SpringOverScroller", "getFrameIntervalNanos error" + e10);
            return 0L;
        }
    }

    public final void h(int i7, int i10) {
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        this.f5470t = jCurrentAnimationTimeMillis;
        this.f5471u = jCurrentAnimationTimeMillis;
        this.f5465o = 1;
        double d = this.f5459h;
        a6.c cVar = this.f5454b;
        cVar.getClass();
        float f2 = (float) d;
        cVar.f105a = f2 == 0.0f ? 0.0f : okio.a.c(f2, 8.0f, 3.0f, 25.0f);
        float f10 = (float) 0.0d;
        cVar.f106b = f10 == 0.0f ? 0.0d : okio.a.c(f10, 30.0f, 3.62f, 194.0f);
        this.f5453a = cVar;
        double d2 = i7;
        this.f5460i = d2;
        if (!this.f5466p) {
            this.f5456e.f105a = 0.0d;
            this.f5457f.f105a = 0.0d;
        }
        this.d.f105a = d2;
        k();
        double d9 = i10;
        a6.c cVar2 = this.d;
        if (Math.abs(d9 - cVar2.f106b) >= 1.0000000116860974E-7d) {
            cVar2.f106b = d9;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.f5472v = jElapsedRealtime;
        this.f5473w = jElapsedRealtime;
    }

    public final boolean i() {
        a6.c cVar = this.d;
        if (Math.abs(cVar.f106b) <= 20.0d) {
            return Math.abs(this.j - cVar.f105a) <= 0.05d || this.f5453a.f106b == 0.0d;
        }
        return false;
    }

    public final boolean j() {
        if (Math.abs(this.d.f106b) >= 5.0f) {
            return false;
        }
        if (!k.f5478m) {
            return true;
        }
        Log.d("SpringOverScroller", this + " lostVelocity");
        return true;
    }

    public final void k() {
        a6.c cVar = this.d;
        double d = cVar.f105a;
        this.j = d;
        this.f5457f.f105a = d;
        cVar.f106b = 0.0d;
        this.f5467q = false;
        this.A = true;
    }

    public final void l(double d) {
        if (this.j == d) {
            return;
        }
        this.f5460i = this.d.f105a;
        this.j = d;
        this.I = false;
    }

    public final boolean m(int i7, int i10, int i11, boolean z10) {
        double d = i7;
        this.f5460i = d;
        if (!this.f5466p) {
            this.f5456e.f105a = 0.0d;
            this.f5457f.f105a = 0.0d;
        }
        this.d.f105a = d;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.f5472v = jElapsedRealtime;
        this.f5473w = jElapsedRealtime;
        if (i7 <= i11 && i7 >= i10 && !z10) {
            this.f5453a = new a6.c(this.f5459h, 0.0d);
            return false;
        }
        if (i7 > i11) {
            l(i11);
        } else if (i7 < i10) {
            l(i10);
        } else if (z10) {
            l(d);
        }
        this.f5467q = true;
        double d2 = k.f5477l;
        a6.c cVar = this.f5455c;
        cVar.getClass();
        float f2 = (float) d2;
        cVar.f105a = f2 == 0.0f ? 0.0f : okio.a.c(f2, 8.0f, 3.0f, 25.0f);
        float f10 = this.f5469s * 16.0f;
        cVar.f106b = f10 != 0.0f ? okio.a.c(f10, 30.0f, 3.62f, 194.0f) : 0.0d;
        this.f5453a = cVar;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:75:0x0192  */
    /* JADX WARN: Instruction removed from duplicated block: B:75:0x0192, please report this as an issue */
    public final boolean n() {
        d();
        boolean z10 = this.f5467q;
        a6.c cVar = this.d;
        if (z10) {
            if (!i()) {
                double d = cVar.f105a;
                double dAbs = Math.abs(this.j - d);
                if (!this.f5468r && dAbs < 180.0d) {
                    this.f5468r = true;
                } else if (dAbs < 0.25d) {
                    cVar.f105a = this.j;
                    this.f5468r = false;
                    this.f5467q = false;
                    this.A = true;
                    return false;
                }
                do {
                    double d2 = cVar.f105a;
                    i iVar = this.f5458g;
                    iVar.f5450a = d2;
                    iVar.f5451b = cVar.f106b;
                    a6.c cVar2 = this.f5457f;
                    iVar.f5452c = cVar2.f105a;
                    e(iVar, this.f5453a, this.j, k.f5479n);
                    cVar2.f106b = iVar.d;
                    cVar2.f105a = iVar.f5452c;
                    cVar.f106b = iVar.f5451b;
                    double d9 = iVar.f5450a;
                    cVar.f105a = d9;
                    if (Math.abs(d - d9) > 0.5d || !this.f5467q) {
                        break;
                    }
                } while (!i());
                this.f5465o++;
                if (k.f5478m) {
                    Log.d("SpringOverScroller", this + " <<< FLING_MODE: update mSplineDuration:" + this.E + " ,elapsedInternalTime:" + (this.f5471u - this.f5470t) + " ,mFinal:" + this.j + " ,position:" + cVar.f105a + " ,velocity:" + cVar.f106b + " ,tension: " + this.f5453a.f106b + " ,friction: " + this.f5453a.f105a + " ,mOplusCount:" + this.f5465o + " >>> ");
                }
                return true;
            }
            return false;
        }
        if (i()) {
            this.A = true;
            return false;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        float fG = g();
        if (fG != 0.0f) {
            k.f5479n = Math.min((fG / 1000.0f) / 1000000.0f, (jCurrentAnimationTimeMillis - this.f5471u) / 1000.0f);
        }
        this.f5471u = jCurrentAnimationTimeMillis;
        double d10 = cVar.f105a;
        if (this.J && !this.f5467q) {
            if (this.F > 0) {
                a(Math.max(jCurrentAnimationTimeMillis - this.f5470t, 0.0f) / this.F);
            } else if (k.f5478m) {
                Log.d("SpringOverScroller", this + " update end : SPLINE OSpring error duration");
                return false;
            }
            return false;
        }
        c();
        double d11 = cVar.f105a;
        double dAbs2 = Math.abs(d11 - d10);
        boolean z11 = this.J;
        if (z11 || dAbs2 >= this.C || k.f5479n == 0.0f) {
            if (!z11 || !j()) {
                double d12 = this.j;
                if ((d11 - d12) * (d10 - d12) > 0.0d) {
                    if (Double.isNaN(cVar.f106b) || Double.isNaN(cVar.f105a)) {
                        if (k.f5478m) {
                            Log.d("SpringOverScroller", this + " update end : mVelocity or mPosition NaN ");
                            return false;
                        }
                    }
                    if (k.f5478m) {
                        Log.d("SpringOverScroller", this + " <<< FLING_MODE: update mSplineDuration:" + this.E + " ,elapsedInternalTime:" + (this.f5471u - this.f5470t) + " ,mFinal:" + this.j + " ,position:" + cVar.f105a + " ,velocity:" + cVar.f106b + " ,tension: " + this.f5453a.f106b + " ,friction: " + this.f5453a.f105a + " ,mOplusCount:" + this.f5465o + " >>> ");
                    }
                    return true;
                }
                cVar.f105a = d12;
                if (k.f5478m) {
                    Log.d("SpringOverScroller", this + " update end : reaching final " + this.j);
                    return false;
                }
            } else if (k.f5478m) {
                Log.d("SpringOverScroller", this + " update end : lostVelocity when BALLISTIC (or only SPLINE)");
                return false;
            }
        } else if (k.f5478m) {
            Log.d("SpringOverScroller", this + " update end : deltaPosition < 0.2");
            return false;
        }
        return false;
    }

    public final void o(float f2) {
        int i7 = this.f5461k;
        this.d.f105a = Math.round(f2 * (this.f5463m - i7)) + i7;
    }
}
