package l;

/* JADX INFO: loaded from: classes.dex */
public final class c extends s4.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public double f11287i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public double[] f11288j;

    @Override // s4.a
    public final double[] B() {
        return new double[]{this.f11287i};
    }

    @Override // s4.a
    public final double u(double d) {
        return this.f11288j[0];
    }

    @Override // s4.a
    public final void v(double d, double[] dArr) {
        double[] dArr2 = this.f11288j;
        System.arraycopy(dArr2, 0, dArr, 0, dArr2.length);
    }

    @Override // s4.a
    public final void w(double d, float[] fArr) {
        int i9 = 0;
        while (true) {
            double[] dArr = this.f11288j;
            if (i9 >= dArr.length) {
                return;
            }
            fArr[i9] = (float) dArr[i9];
            i9++;
        }
    }

    @Override // s4.a
    public final double x(double d) {
        return 0.0d;
    }

    @Override // s4.a
    public final void y(double d, double[] dArr) {
        for (int i9 = 0; i9 < this.f11288j.length; i9++) {
            dArr[i9] = 0.0d;
        }
    }
}
