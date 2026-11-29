package l;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final double[] f11267s = new double[91];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double[] f11268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f11269b;
    public double c;
    public double d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f11270e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f11271f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public double f11272g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public double f11273h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public double f11274i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public double f11275j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public double f11276k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public double f11277l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public double f11278m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public double f11279n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public double f11280o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public double f11281p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f11282q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f11283r;

    public final double a() {
        double d = this.f11275j * this.f11281p;
        double dHypot = this.f11279n / Math.hypot(d, (-this.f11276k) * this.f11280o);
        if (this.f11282q) {
            d = -d;
        }
        return d * dHypot;
    }

    public final double b(double d) {
        double d10 = (d - this.c) * this.f11274i;
        double d11 = this.f11271f;
        double d12 = this.f11270e;
        return ((d11 - d12) * d10) + d12;
    }

    public final double c(double d) {
        double d10 = (d - this.c) * this.f11274i;
        double d11 = this.f11273h;
        double d12 = this.f11272g;
        return ((d11 - d12) * d10) + d12;
    }

    public final void d(double d) {
        double d10 = (this.f11282q ? this.d - d : d - this.c) * this.f11274i;
        double d11 = 0.0d;
        if (d10 > 0.0d) {
            d11 = 1.0d;
            if (d10 < 1.0d) {
                double[] dArr = this.f11268a;
                double length = d10 * ((double) (dArr.length - 1));
                int i9 = (int) length;
                double d12 = dArr[i9];
                d11 = ((dArr[i9 + 1] - d12) * (length - ((double) i9))) + d12;
            }
        }
        double d13 = d11 * 1.5707963267948966d;
        this.f11280o = Math.sin(d13);
        this.f11281p = Math.cos(d13);
    }
}
