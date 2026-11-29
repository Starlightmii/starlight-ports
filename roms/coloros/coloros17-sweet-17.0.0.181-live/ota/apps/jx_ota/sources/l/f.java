package l;

/* JADX INFO: loaded from: classes.dex */
public final class f extends s4.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public double[] f11294i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public double[][] f11295j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public double[][] f11296p;

    public static double k0(double d, double d10, double d11, double d12, double d13, double d14) {
        double d15 = d10 * d10;
        double d16 = d10 * 6.0d;
        double d17 = 6.0d * d15 * d11;
        double d18 = 3.0d * d;
        return (d * d13) + (((((d18 * d13) * d15) + (((d18 * d14) * d15) + ((d17 + ((d16 * d12) + (((-6.0d) * d15) * d12))) - (d16 * d11)))) - (((2.0d * d) * d14) * d10)) - (((4.0d * d) * d13) * d10));
    }

    public static double l0(double d, double d10, double d11, double d12, double d13, double d14) {
        double d15 = d10 * d10;
        double d16 = d15 * d10;
        double d17 = 3.0d * d15;
        double d18 = d16 * 2.0d * d11;
        double d19 = ((d18 + ((d17 * d12) + (((-2.0d) * d16) * d12))) - (d17 * d11)) + d11;
        double d20 = d * d14;
        double d21 = (d20 * d16) + d19;
        double d22 = d * d13;
        return (d22 * d10) + ((((d16 * d22) + d21) - (d20 * d15)) - (((2.0d * d) * d13) * d15));
    }

    @Override // s4.a
    public final double[] B() {
        return this.f11294i;
    }

    @Override // s4.a
    public final double u(double d) {
        double[] dArr = this.f11294i;
        int length = dArr.length;
        double d10 = dArr[0];
        double[][] dArr2 = this.f11295j;
        if (d <= d10) {
            return dArr2[0][0];
        }
        int i9 = length - 1;
        if (d >= dArr[i9]) {
            return dArr2[i9][0];
        }
        int i10 = 0;
        while (i10 < i9) {
            double d11 = dArr[i10];
            if (d == d11) {
                return dArr2[i10][0];
            }
            int i11 = i10 + 1;
            double d12 = dArr[i11];
            if (d < d12) {
                double d13 = d12 - d11;
                double d14 = (d - d11) / d13;
                double d15 = dArr2[i10][0];
                double d16 = dArr2[i11][0];
                double[][] dArr3 = this.f11296p;
                return l0(d13, d14, d15, d16, dArr3[i10][0], dArr3[i11][0]);
            }
            i10 = i11;
        }
        return 0.0d;
    }

    @Override // s4.a
    public final void v(double d, double[] dArr) {
        double[] dArr2 = this.f11294i;
        int length = dArr2.length;
        double[][] dArr3 = this.f11295j;
        int i9 = 0;
        int length2 = dArr3[0].length;
        if (d <= dArr2[0]) {
            for (int i10 = 0; i10 < length2; i10++) {
                dArr[i10] = dArr3[0][i10];
            }
            return;
        }
        int i11 = length - 1;
        if (d >= dArr2[i11]) {
            while (i9 < length2) {
                dArr[i9] = dArr3[i11][i9];
                i9++;
            }
            return;
        }
        int i12 = 0;
        while (i12 < i11) {
            if (d == dArr2[i12]) {
                for (int i13 = 0; i13 < length2; i13++) {
                    dArr[i13] = dArr3[i12][i13];
                }
            }
            int i14 = i12 + 1;
            double d10 = dArr2[i14];
            if (d < d10) {
                double d11 = dArr2[i12];
                double d12 = d10 - d11;
                double d13 = (d - d11) / d12;
                while (i9 < length2) {
                    double d14 = dArr3[i12][i9];
                    double d15 = dArr3[i14][i9];
                    double[][] dArr4 = this.f11296p;
                    dArr[i9] = l0(d12, d13, d14, d15, dArr4[i12][i9], dArr4[i14][i9]);
                    i9++;
                }
                return;
            }
            i12 = i14;
        }
    }

    @Override // s4.a
    public final void w(double d, float[] fArr) {
        double[] dArr = this.f11294i;
        int length = dArr.length;
        double[][] dArr2 = this.f11295j;
        int i9 = 0;
        int length2 = dArr2[0].length;
        if (d <= dArr[0]) {
            for (int i10 = 0; i10 < length2; i10++) {
                fArr[i10] = (float) dArr2[0][i10];
            }
            return;
        }
        int i11 = length - 1;
        if (d >= dArr[i11]) {
            while (i9 < length2) {
                fArr[i9] = (float) dArr2[i11][i9];
                i9++;
            }
            return;
        }
        int i12 = 0;
        while (i12 < i11) {
            if (d == dArr[i12]) {
                for (int i13 = 0; i13 < length2; i13++) {
                    fArr[i13] = (float) dArr2[i12][i13];
                }
            }
            int i14 = i12 + 1;
            double d10 = dArr[i14];
            if (d < d10) {
                double d11 = dArr[i12];
                double d12 = d10 - d11;
                double d13 = (d - d11) / d12;
                while (i9 < length2) {
                    double d14 = dArr2[i12][i9];
                    double d15 = dArr2[i14][i9];
                    double[][] dArr3 = this.f11296p;
                    fArr[i9] = (float) l0(d12, d13, d14, d15, dArr3[i12][i9], dArr3[i14][i9]);
                    i9++;
                }
                return;
            }
            i12 = i14;
        }
    }

    @Override // s4.a
    public final double x(double d) {
        double[] dArr = this.f11294i;
        int length = dArr.length;
        double d10 = dArr[0];
        if (d >= d10) {
            d10 = dArr[length - 1];
            if (d < d10) {
                d10 = d;
            }
        }
        int i9 = 0;
        while (i9 < length - 1) {
            int i10 = i9 + 1;
            double d11 = dArr[i10];
            if (d10 <= d11) {
                double d12 = dArr[i9];
                double d13 = d11 - d12;
                double d14 = (d10 - d12) / d13;
                double[][] dArr2 = this.f11295j;
                double d15 = dArr2[i9][0];
                double d16 = dArr2[i10][0];
                double[][] dArr3 = this.f11296p;
                return k0(d13, d14, d15, d16, dArr3[i9][0], dArr3[i10][0]) / d13;
            }
            i9 = i10;
        }
        return 0.0d;
    }

    @Override // s4.a
    public final void y(double d, double[] dArr) {
        double[] dArr2 = this.f11294i;
        int length = dArr2.length;
        double[][] dArr3 = this.f11295j;
        int length2 = dArr3[0].length;
        double d10 = dArr2[0];
        if (d > d10) {
            d10 = dArr2[length - 1];
            if (d < d10) {
                d10 = d;
            }
        }
        int i9 = 0;
        while (i9 < length - 1) {
            int i10 = i9 + 1;
            double d11 = dArr2[i10];
            if (d10 <= d11) {
                double d12 = dArr2[i9];
                double d13 = d11 - d12;
                double d14 = (d10 - d12) / d13;
                for (int i11 = 0; i11 < length2; i11++) {
                    double d15 = dArr3[i9][i11];
                    double d16 = dArr3[i10][i11];
                    double[][] dArr4 = this.f11296p;
                    dArr[i11] = k0(d13, d14, d15, d16, dArr4[i9][i11], dArr4[i10][i11]) / d13;
                }
                return;
            }
            i9 = i10;
        }
    }
}
