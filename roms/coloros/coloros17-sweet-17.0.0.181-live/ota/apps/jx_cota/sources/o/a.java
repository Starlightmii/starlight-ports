package o;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final double[] f7368s = new double[91];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double[] f7369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f7370b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f7371c;
    public double d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f7372e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f7373f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public double f7374g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public double f7375h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public double f7376i;
    public double j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public double f7377k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public double f7378l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public double f7379m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public double f7380n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public double f7381o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public double f7382p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f7383q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f7384r;

    public final double a() {
        double d = this.j * this.f7382p;
        double dHypot = this.f7380n / Math.hypot(d, (-this.f7377k) * this.f7381o);
        return this.f7383q ? (-d) * dHypot : d * dHypot;
    }

    public final double b() {
        double d = this.j * this.f7382p;
        double d2 = (-this.f7377k) * this.f7381o;
        double dHypot = this.f7380n / Math.hypot(d, d2);
        return this.f7383q ? (-d2) * dHypot : d2 * dHypot;
    }

    public final double c(double d) {
        double d2 = (d - this.f7371c) * this.f7376i;
        double d9 = this.f7373f;
        double d10 = this.f7372e;
        return ((d9 - d10) * d2) + d10;
    }

    public final double d(double d) {
        double d2 = (d - this.f7371c) * this.f7376i;
        double d9 = this.f7375h;
        double d10 = this.f7374g;
        return ((d9 - d10) * d2) + d10;
    }

    public final double e() {
        return (this.j * this.f7381o) + this.f7378l;
    }

    public final double f() {
        return (this.f7377k * this.f7382p) + this.f7379m;
    }

    public final void g(double d) {
        double d2 = (this.f7383q ? this.d - d : d - this.f7371c) * this.f7376i;
        double d9 = 0.0d;
        if (d2 > 0.0d) {
            d9 = 1.0d;
            if (d2 < 1.0d) {
                double[] dArr = this.f7369a;
                double length = d2 * ((double) (dArr.length - 1));
                int i7 = (int) length;
                double d10 = dArr[i7];
                d9 = ((dArr[i7 + 1] - d10) * (length - ((double) i7))) + d10;
            }
        }
        double d11 = d9 * 1.5707963267948966d;
        this.f7381o = Math.sin(d11);
        this.f7382p = Math.cos(d11);
    }
}
