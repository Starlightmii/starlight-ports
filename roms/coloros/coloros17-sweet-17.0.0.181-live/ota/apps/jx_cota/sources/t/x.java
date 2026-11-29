package t;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class x implements Comparable {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String[] f9287r = {"position", "x", "y", "width", "height", "pathRotate"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public o.e f9288a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f9290c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f9291e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f9292f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f9293g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f9294h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9289b = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f9295i = Float.NaN;
    public int j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f9296k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f9297l = Float.NaN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public n f9298m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public LinkedHashMap f9299n = new LinkedHashMap();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f9300o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public double[] f9301p = new double[18];

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public double[] f9302q = new double[18];

    public static boolean b(float f2, float f10) {
        if (Float.isNaN(f2) || Float.isNaN(f10)) {
            return Float.isNaN(f2) != Float.isNaN(f10);
        }
        return Math.abs(f2 - f10) > 1.0E-6f;
    }

    public static void e(float f2, float f10, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
        float f11 = 0.0f;
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        for (int i7 = 0; i7 < iArr.length; i7++) {
            float f15 = (float) dArr[i7];
            double d = dArr2[i7];
            int i10 = iArr[i7];
            if (i10 == 1) {
                f11 = f15;
            } else if (i10 == 2) {
                f13 = f15;
            } else if (i10 == 3) {
                f12 = f15;
            } else if (i10 == 4) {
                f14 = f15;
            }
        }
        float f16 = f11 - ((0.0f * f12) / 2.0f);
        float f17 = f13 - ((0.0f * f14) / 2.0f);
        fArr[0] = (((f12 * 1.0f) + f16) * f2) + ((1.0f - f2) * f16) + 0.0f;
        fArr[1] = (((f14 * 1.0f) + f17) * f10) + ((1.0f - f10) * f17) + 0.0f;
    }

    public final void a(androidx.constraintlayout.widget.i iVar) {
        int iC;
        this.f9288a = o.e.d(iVar.d.d);
        androidx.constraintlayout.widget.k kVar = iVar.d;
        this.j = kVar.f1180e;
        this.f9296k = kVar.f1178b;
        this.f9295i = kVar.f1183h;
        this.f9289b = kVar.f1181f;
        this.f9297l = iVar.f1132e.C;
        for (String str : iVar.f1134g.keySet()) {
            androidx.constraintlayout.widget.a aVar = (androidx.constraintlayout.widget.a) iVar.f1134g.get(str);
            if (aVar != null && (iC = n.f.c(aVar.f1094c)) != 4 && iC != 5 && iC != 7) {
                this.f9299n.put(str, aVar);
            }
        }
    }

    public final void c(double d, int[] iArr, double[] dArr, float[] fArr, int i7) {
        float f2 = this.f9291e;
        float fCos = this.f9292f;
        float f10 = this.f9293g;
        float f11 = this.f9294h;
        for (int i10 = 0; i10 < iArr.length; i10++) {
            float f12 = (float) dArr[i10];
            int i11 = iArr[i10];
            if (i11 == 1) {
                f2 = f12;
            } else if (i11 == 2) {
                fCos = f12;
            } else if (i11 == 3) {
                f10 = f12;
            } else if (i11 == 4) {
                f11 = f12;
            }
        }
        n nVar = this.f9298m;
        if (nVar != null) {
            float[] fArr2 = new float[2];
            nVar.c(d, fArr2, new float[2]);
            float f13 = fArr2[0];
            float f14 = fArr2[1];
            double d2 = f2;
            double d9 = fCos;
            double dSin = Math.sin(d9) * d2;
            fCos = (float) ((((double) f14) - (Math.cos(d9) * d2)) - ((double) (f11 / 2.0f)));
            f2 = (float) ((dSin + ((double) f13)) - ((double) (f10 / 2.0f)));
        }
        fArr[i7] = (f10 / 2.0f) + f2 + 0.0f;
        fArr[i7 + 1] = (f11 / 2.0f) + fCos + 0.0f;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Float.compare(this.d, ((x) obj).d);
    }

    public final void d(float f2, float f10, float f11, float f12) {
        this.f9291e = f2;
        this.f9292f = f10;
        this.f9293g = f11;
        this.f9294h = f12;
    }

    public final void f(n nVar, x xVar) {
        double d = (((this.f9293g / 2.0f) + this.f9291e) - xVar.f9291e) - (xVar.f9293g / 2.0f);
        double d2 = (((this.f9294h / 2.0f) + this.f9292f) - xVar.f9292f) - (xVar.f9294h / 2.0f);
        this.f9298m = nVar;
        this.f9291e = (float) Math.hypot(d2, d);
        if (Float.isNaN(this.f9297l)) {
            this.f9292f = (float) (Math.atan2(d2, d) + 1.5707963267948966d);
        } else {
            this.f9292f = (float) Math.toRadians(this.f9297l);
        }
    }
}
