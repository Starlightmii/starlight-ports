package o;

/* JADX INFO: loaded from: classes.dex */
public final class i extends e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f7410e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f7411f;

    @Override // o.e
    public final double a(double d) {
        double d2 = this.f7411f;
        double d9 = this.f7410e;
        if (d < d2) {
            return (d2 * d) / (((d2 - d) * d9) + d);
        }
        return ((d - 1.0d) * (1.0d - d2)) / ((1.0d - d) - ((d2 - d) * d9));
    }

    @Override // o.e
    public final double b(double d) {
        double d2 = this.f7411f;
        double d9 = this.f7410e;
        if (d < d2) {
            double d10 = d9 * d2 * d2;
            double d11 = ((d2 - d) * d9) + d;
            return d10 / (d11 * d11);
        }
        double d12 = d2 - 1.0d;
        double d13 = (((d2 - d) * (-d9)) - d) + 1.0d;
        return ((d12 * d9) * d12) / (d13 * d13);
    }
}
