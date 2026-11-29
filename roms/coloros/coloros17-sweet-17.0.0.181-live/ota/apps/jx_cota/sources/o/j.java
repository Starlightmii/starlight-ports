package o;

/* JADX INFO: loaded from: classes.dex */
public final class j implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f7412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f7413b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f7414c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f7415e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f7416f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f7417g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f7418h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f7419i;

    @Override // o.l
    public final boolean a() {
        double d = ((double) this.f7415e) - this.f7414c;
        double d2 = this.f7413b;
        double d9 = this.f7416f;
        return Math.sqrt((((d2 * d) * d) + ((d9 * d9) * ((double) this.f7417g))) / d2) <= ((double) this.f7418h);
    }

    @Override // o.l
    public final float b() {
        return 0.0f;
    }

    @Override // o.l
    public final float getInterpolation(float f2) {
        double d = f2 - this.d;
        double d2 = this.f7413b;
        double d9 = this.f7412a;
        int iSqrt = (int) ((9.0d / ((Math.sqrt(d2 / ((double) this.f7417g)) * d) * 4.0d)) + 1.0d);
        double d10 = d / ((double) iSqrt);
        int i7 = 0;
        while (i7 < iSqrt) {
            double d11 = this.f7415e;
            double d12 = this.f7414c;
            double d13 = d10;
            double d14 = this.f7416f;
            double d15 = this.f7417g;
            double d16 = ((((((-d2) * (d11 - d12)) - (d9 * d14)) / d15) * d13) / 2.0d) + d14;
            double d17 = ((((-((((d13 * d16) / 2.0d) + d11) - d12)) * d2) - (d16 * d9)) / d15) * d13;
            double d18 = (d17 / 2.0d) + d14;
            float f10 = (float) (d14 + d17);
            this.f7416f = f10;
            float f11 = (float) ((d18 * d13) + d11);
            this.f7415e = f11;
            int i10 = this.f7419i;
            if (i10 > 0) {
                if (f11 < 0.0f && (i10 & 1) == 1) {
                    this.f7415e = -f11;
                    this.f7416f = -f10;
                }
                float f12 = this.f7415e;
                if (f12 > 1.0f && (i10 & 2) == 2) {
                    this.f7415e = 2.0f - f12;
                    this.f7416f = -this.f7416f;
                }
            }
            i7++;
            d10 = d13;
        }
        this.d = f2;
        return this.f7415e;
    }
}
