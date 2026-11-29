package o;

/* JADX INFO: loaded from: classes.dex */
public final class d extends e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double f7389e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final double f7390f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final double f7391g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final double f7392h;

    public d(String str) {
        super(0);
        this.f7395b = str;
        int iIndexOf = str.indexOf(40);
        int iIndexOf2 = str.indexOf(44, iIndexOf);
        this.f7389e = Double.parseDouble(str.substring(iIndexOf + 1, iIndexOf2).trim());
        int i7 = iIndexOf2 + 1;
        int iIndexOf3 = str.indexOf(44, i7);
        this.f7390f = Double.parseDouble(str.substring(i7, iIndexOf3).trim());
        int i10 = iIndexOf3 + 1;
        int iIndexOf4 = str.indexOf(44, i10);
        this.f7391g = Double.parseDouble(str.substring(i10, iIndexOf4).trim());
        int i11 = iIndexOf4 + 1;
        this.f7392h = Double.parseDouble(str.substring(i11, str.indexOf(41, i11)).trim());
    }

    @Override // o.e
    public final double a(double d) {
        if (d <= 0.0d) {
            return 0.0d;
        }
        if (d >= 1.0d) {
            return 1.0d;
        }
        double d2 = 0.5d;
        double d9 = 0.5d;
        while (d2 > 0.01d) {
            d2 *= 0.5d;
            d9 = e(d9) < d ? d9 + d2 : d9 - d2;
        }
        double d10 = d9 - d2;
        double dE = e(d10);
        double d11 = d9 + d2;
        double dE2 = e(d11);
        double dF = f(d10);
        return (((d - dE) * (f(d11) - dF)) / (dE2 - dE)) + dF;
    }

    @Override // o.e
    public final double b(double d) {
        double d2 = 0.5d;
        double d9 = 0.5d;
        while (d2 > 1.0E-4d) {
            d2 *= 0.5d;
            d9 = e(d9) < d ? d9 + d2 : d9 - d2;
        }
        double d10 = d9 - d2;
        double d11 = d9 + d2;
        return (f(d11) - f(d10)) / (e(d11) - e(d10));
    }

    public final double e(double d) {
        double d2 = 1.0d - d;
        double d9 = 3.0d * d2;
        double d10 = d2 * d9 * d;
        double d11 = d9 * d * d;
        return (this.f7391g * d11) + (this.f7389e * d10) + (d * d * d);
    }

    public final double f(double d) {
        double d2 = 1.0d - d;
        double d9 = 3.0d * d2;
        double d10 = d2 * d9 * d;
        double d11 = d9 * d * d;
        return (this.f7392h * d11) + (this.f7390f * d10) + (d * d * d);
    }
}
