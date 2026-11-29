package o;

/* JADX INFO: loaded from: classes.dex */
public final class c extends pa.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f7387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double[] f7388b;

    @Override // pa.e
    public final double p(double d) {
        return this.f7388b[0];
    }

    @Override // pa.e
    public final void q(double d, float[] fArr) {
        int i7 = 0;
        while (true) {
            double[] dArr = this.f7388b;
            if (i7 >= dArr.length) {
                return;
            }
            fArr[i7] = (float) dArr[i7];
            i7++;
        }
    }

    @Override // pa.e
    public final void r(double[] dArr, double d) {
        double[] dArr2 = this.f7388b;
        System.arraycopy(dArr2, 0, dArr, 0, dArr2.length);
    }

    @Override // pa.e
    public final double t(double d) {
        return 0.0d;
    }

    @Override // pa.e
    public final void u(double[] dArr, double d) {
        for (int i7 = 0; i7 < this.f7388b.length; i7++) {
            dArr[i7] = 0.0d;
        }
    }

    @Override // pa.e
    public final double[] v() {
        return new double[]{this.f7387a};
    }
}
