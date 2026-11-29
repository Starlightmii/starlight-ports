package k2;

import android.os.SystemClock;
import android.util.Log;
import android.view.Choreographer;
import android.view.animation.AnimationUtils;
import com.allawn.cryptography.util.cbor.CborTagType;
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
    public com.coui.appcompat.animation.j K;
    public Method L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f10659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f10660b;
    public final h c;
    public final h d = new h();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f10661e = new h();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h f10662f = new h();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i f10663g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f10664h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public double f10665i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public double f10666j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f10667k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f10668l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f10669m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f10670n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f10671o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f10672p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f10673q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f10674r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f10675s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f10676t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f10677u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f10678v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f10679w;
    public long x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f10680y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f10681z;

    public j() {
        i iVar = new i();
        iVar.f10657a = 0.0d;
        iVar.f10658b = 0.0d;
        iVar.c = 0.0d;
        iVar.d = 0.0d;
        this.f10663g = iVar;
        float f3 = O;
        this.f10664h = f3;
        this.f10671o = 1;
        this.f10672p = false;
        this.f10675s = 0.83f;
        h hVar = new h(f3, 0.0d);
        this.f10660b = hVar;
        this.c = new h(12.1899995803833d, 16.0d);
        this.f10659a = hVar;
        this.I = true;
        if (b3.d.f2617b == -1) {
            b3.d.f2617b = b3.d.d();
        }
        int i9 = b3.d.f2617b;
        if (i9 == 2) {
            M = 3.799999952316284d;
            N = 3.4000000953674316d;
        } else if (i9 >= 3) {
            M = 4.5d;
            N = 4.0d;
            O = 0.24f;
        }
    }

    public static void e(i iVar, h hVar, double d, float f3) {
        double d10 = iVar.f10657a;
        double d11 = iVar.f10658b;
        double d12 = iVar.c;
        double d13 = hVar.f10656b;
        double d14 = hVar.f10655a;
        double d15 = (d - d12) * d13;
        double d16 = f3;
        double d17 = ((d15 * d16) / 2.0d) + d11;
        double d18 = ((d - (((d11 * d16) / 2.0d) + d10)) * d13) - (d14 * d17);
        double d19 = ((d18 * d16) / 2.0d) + d11;
        double d20 = ((d - (((d17 * d16) / 2.0d) + d10)) * d13) - (d14 * d19);
        double d21 = (d19 * d16) + d10;
        double d22 = (d20 * d16) + d11;
        double d23 = ((d18 + d20) * 2.0d) + d15;
        double d24 = ((((d17 + d19) * 2.0d) + d11 + d22) * 0.16699999570846558d * d16) + d10;
        double d25 = d11 + ((d23 + (((d - d21) * d13) - (d14 * d22))) * 0.16699999570846558d * d16);
        iVar.f10657a = d24;
        iVar.f10658b = d25;
        iVar.c = d21;
        iVar.d = d22;
        if (k.f10683m) {
            Log.d("SpringOverScroller", " calculateOnceWithRebound, position : " + d24 + ", mVelocity: " + d25 + ",tempPosition:" + d21 + ",tempVelocity:" + d22 + ",tension:" + d13 + ",friction:" + d14 + ",refreshTime:" + f3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x00fa  */
    /* JADX WARN: Instruction removed from duplicated block: B:19:0x00fa, please report this as an issue */
    public final void a(float f3) {
        float f10;
        float f11;
        double dAbs;
        double dAbs2;
        float interpolation = this.K.getInterpolation(f3);
        double d = ((double) (this.H * interpolation)) + this.f10665i;
        h hVar = this.d;
        hVar.f10655a = d;
        com.coui.appcompat.animation.j jVar = this.K;
        jVar.getClass();
        float f12 = f3 >= 0.0f ? f3 : 0.0f;
        float f13 = jVar.d;
        double d10 = -f13;
        double d11 = jVar.f3294b;
        double d12 = jVar.f3293a;
        double d13 = f12;
        double dExp = Math.exp(d10 * d11 * d12 * d13);
        double d14 = jVar.f3295e;
        if (d11 >= 1.0d) {
            f10 = interpolation;
            if (Double.compare(1.0d, d11) == 0) {
                double d15 = f13;
                dAbs2 = Math.abs(Math.exp(d10 * d12 * d13) * ((d14 - d12) - (((d14 * d15) * d12) * d13)) * d15);
            } else {
                double d16 = d11 * d11;
                double dSqrt = Math.sqrt(d16 - 1.0d) * d12;
                double d17 = f13;
                double d18 = dSqrt * dSqrt;
                double d19 = jVar.c;
                double d20 = ((((d19 * d11) * d12) + d18) - ((d16 * d12) * d12)) * d17;
                if (jVar.f3298h) {
                    f11 = f3;
                    double d21 = d17 * d11;
                    double d22 = (((d11 * d12) - d19) - (dSqrt * d12)) * d21;
                    double d23 = d21 * d13;
                    dAbs = Math.abs(((Math.cosh(d23) * d22) + (Math.sinh(d23) * d20)) * (dExp / dSqrt));
                } else {
                    f11 = f3;
                    double d24 = d17 * dSqrt * ((double) f11);
                    dAbs = Math.abs(((Math.cosh(d24) * d10 * d19 * dSqrt) + (Math.sinh(d24) * d20)) * (dExp / dSqrt));
                }
            }
            hVar.f10656b = ((((float) dAbs) * this.H) / this.F) * 1000.0f;
            if (k.f10683m) {
                Log.d("SpringOverScroller", " calculateCurStateWithInterpolator fraction:" + f11 + ", ratio: " + f10 + ", position : " + hVar.f10655a + ", mVelocity: " + hVar.f10656b);
            }
            this.f10671o++;
        }
        f10 = interpolation;
        double d25 = jVar.f3297g;
        double d26 = ((d14 * d11 * d12) + d25) * d10;
        double d27 = f13;
        double d28 = ((d14 * d25) - (d11 * d12)) * d27;
        double d29 = d27 * d25 * d13;
        dAbs2 = Math.abs(((Math.cos(d29) * d28) + (Math.sin(d29) * d26)) * dExp);
        dAbs = dAbs2;
        f11 = f3;
        hVar.f10656b = ((((float) dAbs) * this.H) / this.F) * 1000.0f;
        if (k.f10683m) {
            Log.d("SpringOverScroller", " calculateCurStateWithInterpolator fraction:" + f11 + ", ratio: " + f10 + ", position : " + hVar.f10655a + ", mVelocity: " + hVar.f10656b);
        }
        this.f10671o++;
    }

    public final int[] b(double d, boolean z10) {
        boolean z11;
        h hVar = this.d;
        int i9 = (int) hVar.f10655a;
        int i10 = (int) hVar.f10656b;
        int i11 = this.f10671o;
        boolean z12 = this.I;
        h hVar2 = this.f10662f;
        hVar2.f10655a = 0.0d;
        hVar2.f10656b = 0.0d;
        float f3 = 1000.0f;
        float fG = (g() / 1000000.0f) / 1000.0f;
        k.f10684n = fG;
        if (fG == 0.0f) {
            d();
        }
        if (k.f10683m) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this);
            sb2.append(" calculateFinalPosition finalValue ");
            sb2.append(d);
            sb2.append(" savedPosition ");
            androidx.view.e.A(sb2, i9, " savedVelocity ", i10, ", mRefreshTime: ");
            sb2.append(k.f10684n);
            Log.d("SpringOverScroller", sb2.toString());
        }
        this.f10671o = 1;
        boolean z13 = false;
        while (!this.I) {
            double d10 = hVar.f10655a;
            if (z10) {
                a(((this.f10671o * k.f10684n) * f3) / this.F);
            } else {
                c();
            }
            double d11 = hVar.f10655a;
            double dAbs = Math.abs(d11 - d10);
            if (j()) {
                if (k.f10683m) {
                    Log.d("SpringOverScroller", this + " calculateFinalPosition lostVelocity");
                }
                this.I = true;
            } else {
                z12 = z12;
                hVar2 = hVar2;
            }
            if (dAbs < this.C) {
                if (k.f10683m) {
                    Log.d("SpringOverScroller", this + " calculateFinalPosition deltaPosition < " + this.C);
                }
                z11 = true;
                this.I = true;
            } else {
                i10 = i10;
                i11 = i11;
                z11 = true;
            }
            if (d != -1.0d && !z13) {
                if ((d11 - d) * (d10 - d) <= 0.0d) {
                    hVar.f10655a = d;
                    if (z10) {
                        this.f10668l = (int) (this.f10671o * k.f10684n * 1000.0f);
                    } else {
                        this.D = (int) (this.f10671o * k.f10684n * 1000.0f);
                    }
                    if (k.f10683m) {
                        Log.d("SpringOverScroller", this + " calculateFinalPosition reaching edge" + d);
                    }
                    z13 = z11;
                }
            }
            i10 = i10;
            z12 = z12;
            hVar2 = hVar2;
            i11 = i11;
            f3 = 1000.0f;
        }
        h hVar3 = hVar2;
        int i12 = (int) hVar.f10655a;
        int i13 = (int) (this.f10671o * k.f10684n * 1000.0f);
        hVar.f10655a = i9;
        hVar.f10656b = i10;
        this.f10671o = i11;
        hVar3.f10655a = 0.0d;
        hVar3.f10656b = 0.0d;
        this.I = z12;
        return new int[]{i12, i13};
    }

    public final void c() {
        boolean z10 = this.f10673q;
        h hVar = this.d;
        if (!z10 && this.f10671o == 1) {
            if (Math.abs(hVar.f10656b) > 4000.0d && Math.abs(hVar.f10656b) < 10000.0d) {
                this.f10659a.f10655a = M;
            } else if (Math.abs(hVar.f10656b) <= 4000.0d) {
                this.f10659a.f10655a = N;
            }
        }
        double d = hVar.f10655a;
        i iVar = this.f10663g;
        iVar.f10657a = d;
        iVar.f10658b = hVar.f10656b;
        h hVar2 = this.f10662f;
        iVar.c = hVar2.f10655a;
        e(iVar, this.f10659a, this.f10666j, k.f10684n);
        this.f10671o++;
        hVar.f10655a = iVar.f10657a;
        hVar.f10656b = iVar.f10658b;
        hVar2.f10655a = iVar.c;
        hVar2.f10656b = iVar.d;
    }

    public final void d() {
        this.f10679w = SystemClock.elapsedRealtime();
        if (this.f10681z) {
            this.f10681z = false;
            if (k.f10683m) {
                Log.d("SpringOverScroller", "update if: " + ((this.f10680y - this.x) / 1.0E9f));
            }
            k.f10684n = Math.max(0.008f, (this.f10680y - this.x) / 1.0E9f);
        } else {
            if (k.f10683m) {
                Log.d("SpringOverScroller", "update else: " + ((this.f10679w - this.f10678v) / 1000.0f));
            }
            k.f10684n = Math.max(0.008f, (this.f10679w - this.f10678v) / 1000.0f);
        }
        if (k.f10684n > 0.025f) {
            if (k.f10683m) {
                Log.d("SpringOverScroller", "update: error mRefreshTime = " + k.f10684n);
            }
            k.f10684n = 0.008f;
        }
        if (k.f10683m) {
            Log.d("SpringOverScroller", "update: mRefreshTime = " + k.f10684n + " mLastComputeTime = " + this.f10678v);
        }
        this.f10678v = this.f10679w;
    }

    public void f(int i9, int i10) {
        double d;
        if (k.f10683m) {
            Log.d("SpringOverScroller", this + " fling start " + i9 + " min -2147483648 max 2147483647 velocity " + i10 + " over 0");
        }
        double dAbs = Math.abs(i10);
        if (dAbs <= 5000.0d) {
            d = 0.2d;
        } else {
            d = dAbs <= 8000.0d ? 0.3d : 0.35d;
        }
        this.C = d;
        this.I = false;
        h(i9, i10);
        this.E = 0;
        this.f10668l = 0;
        this.F = 0;
        this.D = 0;
        com.coui.appcompat.animation.j jVar = new com.coui.appcompat.animation.j(40.0d, 1.15d, i10);
        jVar.f3298h = true;
        this.K = jVar;
        h(i9, i10);
        float fAbs = Math.abs(i10);
        float f3 = 0.8f;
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
            f3 = 1.0f;
        } else if (fAbs2 <= 6000.0f) {
            f3 = 1.0f - (((fAbs2 - 2000.0f) / 4000.0f) * 0.19999999f);
        } else if (fAbs2 > 10000.0f) {
            f3 = fAbs2 <= 20000.0f ? 0.8f - (((fAbs2 - 10000.0f) / 10000.0f) * 0.4f) : 0.4f;
        }
        double d10 = i10 >= 0 ? CborTagType.MAX_VALUE : Integer.MIN_VALUE;
        int[] iArrB = b(d10, false);
        int i11 = iArrB[0];
        int i12 = i11 - i9;
        int i13 = iArrB[1];
        int i14 = this.D;
        if (i14 == 0) {
            i14 = i13;
        }
        this.D = i14;
        this.H = (int) (i12 * f3);
        this.F = (int) (i13 * f10);
        int[] iArrB2 = b(d10, true);
        int i15 = iArrB2[0];
        this.G = i15 - i9;
        int i16 = iArrB2[1];
        this.E = i16;
        int i17 = this.f10668l;
        if (i17 == 0) {
            i17 = i16;
        }
        this.f10668l = i17;
        this.J = i16 == i17;
        if (k.f10683m) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this);
            sb2.append(" fling mStartTime ");
            sb2.append(this.f10676t);
            sb2.append(" mStart ");
            sb2.append(this.f10665i);
            sb2.append(" edge ");
            sb2.append(d10);
            sb2.append(" distanceScale ");
            androidx.view.e.z(sb2, f3, " durationScale ", f10, " mWithSpring ");
            sb2.append(this.J);
            sb2.append(" [ Distance_old ");
            sb2.append(i12);
            sb2.append(" Distance_new ");
            androidx.view.e.A(sb2, this.G, " ] [ SplineDuration_old ", i13, " Duration_old ");
            sb2.append(this.D);
            sb2.append(" SplineDuration_new ");
            sb2.append(this.E);
            sb2.append(" mSimulateSplineDistance ");
            sb2.append(this.H);
            sb2.append(" Duration_new ");
            sb2.append(this.f10668l);
            sb2.append(" ]");
            Log.d("SpringOverScroller", sb2.toString());
        }
        if (this.J) {
            this.f10666j = Math.max(Math.min(i15, CborTagType.MAX_VALUE), Integer.MIN_VALUE);
            return;
        }
        this.G = i12;
        this.E = i13;
        this.f10668l = this.D;
        this.f10666j = Math.max(Math.min(i11, CborTagType.MAX_VALUE), Integer.MIN_VALUE);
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
        } catch (Exception e3) {
            if (!k.f10683m) {
                return 0L;
            }
            Log.e("SpringOverScroller", "getFrameIntervalNanos error" + e3);
            return 0L;
        }
    }

    public final void h(int i9, int i10) {
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        this.f10676t = jCurrentAnimationTimeMillis;
        this.f10677u = jCurrentAnimationTimeMillis;
        this.f10671o = 1;
        double d = this.f10664h;
        h hVar = this.f10660b;
        hVar.getClass();
        float f3 = (float) d;
        hVar.f10655a = f3 == 0.0f ? 0.0f : androidx.view.e.a(f3, 8.0f, 3.0f, 25.0f);
        float f10 = (float) 0.0d;
        hVar.f10656b = f10 == 0.0f ? 0.0d : androidx.view.e.a(f10, 30.0f, 3.62f, 194.0f);
        this.f10659a = hVar;
        double d10 = i9;
        this.f10665i = d10;
        if (!this.f10672p) {
            this.f10661e.f10655a = 0.0d;
            this.f10662f.f10655a = 0.0d;
        }
        this.d.f10655a = d10;
        k();
        double d11 = i10;
        h hVar2 = this.d;
        if (Math.abs(d11 - hVar2.f10656b) >= 1.0000000116860974E-7d) {
            hVar2.f10656b = d11;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.f10678v = jElapsedRealtime;
        this.f10679w = jElapsedRealtime;
    }

    public final boolean i() {
        h hVar = this.d;
        return Math.abs(hVar.f10656b) <= 20.0d && (Math.abs(this.f10666j - hVar.f10655a) <= 0.05d || this.f10659a.f10656b == 0.0d);
    }

    public final boolean j() {
        if (Math.abs(this.d.f10656b) >= 5.0f) {
            return false;
        }
        if (!k.f10683m) {
            return true;
        }
        Log.d("SpringOverScroller", this + " lostVelocity");
        return true;
    }

    public final void k() {
        h hVar = this.d;
        double d = hVar.f10655a;
        this.f10666j = d;
        this.f10662f.f10655a = d;
        hVar.f10656b = 0.0d;
        this.f10673q = false;
        this.A = true;
    }

    public final void l(double d) {
        if (this.f10666j == d) {
            return;
        }
        this.f10665i = this.d.f10655a;
        this.f10666j = d;
        this.I = false;
    }

    public final boolean m(int i9, int i10, int i11, boolean z10) {
        double d = i9;
        this.f10665i = d;
        if (!this.f10672p) {
            this.f10661e.f10655a = 0.0d;
            this.f10662f.f10655a = 0.0d;
        }
        this.d.f10655a = d;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.f10678v = jElapsedRealtime;
        this.f10679w = jElapsedRealtime;
        if (i9 <= i11 && i9 >= i10 && !z10) {
            this.f10659a = new h(this.f10664h, 0.0d);
            return false;
        }
        if (i9 > i11) {
            l(i11);
        } else if (i9 < i10) {
            l(i10);
        } else if (z10) {
            l(d);
        }
        this.f10673q = true;
        double d10 = k.f10682l;
        h hVar = this.c;
        hVar.getClass();
        float f3 = (float) d10;
        hVar.f10655a = f3 == 0.0f ? 0.0f : androidx.view.e.a(f3, 8.0f, 3.0f, 25.0f);
        float f10 = this.f10675s * 16.0f;
        hVar.f10656b = f10 != 0.0f ? androidx.view.e.a(f10, 30.0f, 3.62f, 194.0f) : 0.0d;
        this.f10659a = hVar;
        return true;
    }

    public final boolean n() {
        d();
        boolean z10 = this.f10673q;
        h hVar = this.d;
        if (z10) {
            if (i()) {
                return false;
            }
            double d = hVar.f10655a;
            double dAbs = Math.abs(this.f10666j - d);
            if (!this.f10674r && dAbs < 180.0d) {
                this.f10674r = true;
            } else if (dAbs < 0.25d) {
                hVar.f10655a = this.f10666j;
                this.f10674r = false;
                this.f10673q = false;
                this.A = true;
                return false;
            }
            do {
                double d10 = hVar.f10655a;
                i iVar = this.f10663g;
                iVar.f10657a = d10;
                iVar.f10658b = hVar.f10656b;
                h hVar2 = this.f10662f;
                iVar.c = hVar2.f10655a;
                e(iVar, this.f10659a, this.f10666j, k.f10684n);
                hVar2.f10656b = iVar.d;
                hVar2.f10655a = iVar.c;
                hVar.f10656b = iVar.f10658b;
                double d11 = iVar.f10657a;
                hVar.f10655a = d11;
                if (Math.abs(d - d11) > 0.5d || !this.f10673q) {
                    break;
                }
            } while (!i());
            this.f10671o++;
        } else {
            if (i()) {
                this.A = true;
                return false;
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float fG = g();
            if (fG != 0.0f) {
                k.f10684n = Math.min((fG / 1000.0f) / 1000000.0f, (jCurrentAnimationTimeMillis - this.f10677u) / 1000.0f);
            }
            this.f10677u = jCurrentAnimationTimeMillis;
            double d12 = hVar.f10655a;
            if (!this.J || this.f10673q) {
                c();
            } else {
                if (this.F <= 0) {
                    if (k.f10683m) {
                        Log.d("SpringOverScroller", this + " update end : SPLINE OSpring error duration");
                    }
                    return false;
                }
                a(Math.max(jCurrentAnimationTimeMillis - this.f10676t, 0.0f) / this.F);
            }
            double d13 = hVar.f10655a;
            double dAbs2 = Math.abs(d13 - d12);
            boolean z11 = this.J;
            if (!z11 && dAbs2 < this.C && k.f10684n != 0.0f) {
                if (k.f10683m) {
                    Log.d("SpringOverScroller", this + " update end : deltaPosition < 0.2");
                }
                return false;
            }
            if (z11 && j()) {
                if (k.f10683m) {
                    Log.d("SpringOverScroller", this + " update end : lostVelocity when BALLISTIC (or only SPLINE)");
                }
                return false;
            }
            double d14 = this.f10666j;
            if ((d13 - d14) * (d12 - d14) <= 0.0d) {
                hVar.f10655a = d14;
                if (k.f10683m) {
                    Log.d("SpringOverScroller", this + " update end : reaching final " + this.f10666j);
                }
                return false;
            }
            if (Double.isNaN(hVar.f10656b) || Double.isNaN(hVar.f10655a)) {
                if (k.f10683m) {
                    Log.d("SpringOverScroller", this + " update end : mVelocity or mPosition NaN ");
                }
                return false;
            }
        }
        if (k.f10683m) {
            Log.d("SpringOverScroller", this + " <<< FLING_MODE: update mSplineDuration:" + this.E + " ,elapsedInternalTime:" + (this.f10677u - this.f10676t) + " ,mFinal:" + this.f10666j + " ,position:" + hVar.f10655a + " ,velocity:" + hVar.f10656b + " ,tension: " + this.f10659a.f10656b + " ,friction: " + this.f10659a.f10655a + " ,mOplusCount:" + this.f10671o + " >>> ");
        }
        return true;
    }

    public final void o(float f3) {
        int i9 = this.f10667k;
        this.d.f10655a = Math.round(f3 * (this.f10669m - i9)) + i9;
    }
}
