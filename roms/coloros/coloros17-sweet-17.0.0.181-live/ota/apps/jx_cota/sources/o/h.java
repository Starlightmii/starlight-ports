package o;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes.dex */
public final class h extends pa.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double[] f7407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double[][] f7408b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double[][] f7409c;
    public final double[] d;

    public h(double[] dArr, double[][] dArr2) {
        int length = dArr.length;
        int length2 = dArr2[0].length;
        this.d = new double[length2];
        int i7 = length - 1;
        Class cls = Double.TYPE;
        double[][] dArr3 = (double[][]) Array.newInstance((Class<?>) cls, i7, length2);
        double[][] dArr4 = (double[][]) Array.newInstance((Class<?>) cls, length, length2);
        for (int i10 = 0; i10 < length2; i10++) {
            int i11 = 0;
            while (i11 < i7) {
                int i12 = i11 + 1;
                double d = dArr[i12] - dArr[i11];
                double[] dArr5 = dArr3[i11];
                double d2 = (dArr2[i12][i10] - dArr2[i11][i10]) / d;
                dArr5[i10] = d2;
                if (i11 == 0) {
                    dArr4[i11][i10] = d2;
                } else {
                    dArr4[i11][i10] = (dArr3[i11 - 1][i10] + d2) * 0.5d;
                }
                i11 = i12;
            }
            dArr4[i7][i10] = dArr3[length - 2][i10];
        }
        for (int i13 = 0; i13 < i7; i13++) {
            for (int i14 = 0; i14 < length2; i14++) {
                double d9 = dArr3[i13][i14];
                if (d9 == 0.0d) {
                    dArr4[i13][i14] = 0.0d;
                    dArr4[i13 + 1][i14] = 0.0d;
                } else {
                    double d10 = dArr4[i13][i14] / d9;
                    int i15 = i13 + 1;
                    double d11 = dArr4[i15][i14] / d9;
                    double dHypot = Math.hypot(d10, d11);
                    if (dHypot > 9.0d) {
                        double d12 = 3.0d / dHypot;
                        double[] dArr6 = dArr4[i13];
                        double[] dArr7 = dArr3[i13];
                        dArr6[i14] = d10 * d12 * dArr7[i14];
                        dArr4[i15][i14] = d12 * d11 * dArr7[i14];
                    }
                }
            }
        }
        this.f7407a = dArr;
        this.f7408b = dArr2;
        this.f7409c = dArr4;
    }

    public static double A(double d, double d2, double d9, double d10, double d11, double d12) {
        double d13 = d2 * d2;
        double d14 = d13 * d2;
        double d15 = 3.0d * d13;
        double d16 = d14 * 2.0d * d9;
        double d17 = ((d16 + ((d15 * d10) + (((-2.0d) * d14) * d10))) - (d15 * d9)) + d9;
        double d18 = d * d12;
        double d19 = (d18 * d14) + d17;
        double d20 = d * d11;
        return (d20 * d2) + ((((d14 * d20) + d19) - (d18 * d13)) - (((d * 2.0d) * d11) * d13));
    }

    public static double z(double d, double d2, double d9, double d10, double d11, double d12) {
        double d13 = d2 * d2;
        double d14 = d2 * 6.0d;
        double d15 = 6.0d * d13 * d9;
        double d16 = (d15 + ((d14 * d10) + (((-6.0d) * d13) * d10))) - (d14 * d9);
        double d17 = 3.0d * d;
        return (d * d11) + (((((d17 * d11) * d13) + (((d17 * d12) * d13) + d16)) - (((2.0d * d) * d12) * d2)) - (((4.0d * d) * d11) * d2));
    }

    @Override // pa.e
    public final double p(double d) {
        double d2;
        double d9;
        double dT;
        double[] dArr = this.f7407a;
        int length = dArr.length;
        double d10 = dArr[0];
        double[][] dArr2 = this.f7408b;
        if (d <= d10) {
            d2 = dArr2[0][0];
            d9 = d - d10;
            dT = t(d10);
        } else {
            int i7 = length - 1;
            double d11 = dArr[i7];
            if (d < d11) {
                int i10 = 0;
                while (i10 < i7) {
                    double d12 = dArr[i10];
                    if (d == d12) {
                        return dArr2[i10][0];
                    }
                    int i11 = i10 + 1;
                    double d13 = dArr[i11];
                    if (d < d13) {
                        double d14 = d13 - d12;
                        double d15 = (d - d12) / d14;
                        double d16 = dArr2[i10][0];
                        double d17 = dArr2[i11][0];
                        double[][] dArr3 = this.f7409c;
                        return A(d14, d15, d16, d17, dArr3[i10][0], dArr3[i11][0]);
                    }
                    i10 = i11;
                }
                return 0.0d;
            }
            d2 = dArr2[i7][0];
            d9 = d - d11;
            dT = t(d11);
        }
        return (dT * d9) + d2;
    }

    @Override // pa.e
    public final void q(double d, float[] fArr) {
        double[] dArr = this.f7407a;
        int length = dArr.length;
        double[][] dArr2 = this.f7408b;
        int i7 = 0;
        int length2 = dArr2[0].length;
        double d2 = dArr[0];
        double[] dArr3 = this.d;
        if (d <= d2) {
            u(dArr3, d2);
            for (int i10 = 0; i10 < length2; i10++) {
                fArr[i10] = (float) (((d - dArr[0]) * dArr3[i10]) + dArr2[0][i10]);
            }
            return;
        }
        int i11 = length - 1;
        double d9 = dArr[i11];
        if (d >= d9) {
            u(dArr3, d9);
            while (i7 < length2) {
                fArr[i7] = (float) (((d - dArr[i11]) * dArr3[i7]) + dArr2[i11][i7]);
                i7++;
            }
            return;
        }
        int i12 = 0;
        while (i12 < length - 1) {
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
                while (i7 < length2) {
                    double d14 = dArr2[i12][i7];
                    double d15 = dArr2[i14][i7];
                    double[][] dArr4 = this.f7409c;
                    fArr[i7] = (float) A(d12, d13, d14, d15, dArr4[i12][i7], dArr4[i14][i7]);
                    i7++;
                }
                return;
            }
            i12 = i14;
        }
    }

    @Override // pa.e
    public final void r(double[] dArr, double d) {
        double[] dArr2 = this.f7407a;
        int length = dArr2.length;
        double[][] dArr3 = this.f7408b;
        int i7 = 0;
        int length2 = dArr3[0].length;
        double d2 = dArr2[0];
        double[] dArr4 = this.d;
        if (d <= d2) {
            u(dArr4, d2);
            for (int i10 = 0; i10 < length2; i10++) {
                dArr[i10] = ((d - dArr2[0]) * dArr4[i10]) + dArr3[0][i10];
            }
            return;
        }
        int i11 = length - 1;
        double d9 = dArr2[i11];
        if (d >= d9) {
            u(dArr4, d9);
            while (i7 < length2) {
                dArr[i7] = ((d - dArr2[i11]) * dArr4[i7]) + dArr3[i11][i7];
                i7++;
            }
            return;
        }
        int i12 = 0;
        while (i12 < length - 1) {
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
                while (i7 < length2) {
                    double d14 = dArr3[i12][i7];
                    double d15 = dArr3[i14][i7];
                    double[][] dArr5 = this.f7409c;
                    dArr[i7] = A(d12, d13, d14, d15, dArr5[i12][i7], dArr5[i14][i7]);
                    i7++;
                }
                return;
            }
            i12 = i14;
        }
    }

    @Override // pa.e
    public final double t(double d) {
        double[] dArr = this.f7407a;
        int length = dArr.length;
        double d2 = dArr[0];
        if (d >= d2) {
            d2 = dArr[length - 1];
            if (d < d2) {
                d2 = d;
            }
        }
        int i7 = 0;
        while (i7 < length - 1) {
            int i10 = i7 + 1;
            double d9 = dArr[i10];
            if (d2 <= d9) {
                double d10 = dArr[i7];
                double d11 = d9 - d10;
                double d12 = (d2 - d10) / d11;
                double[][] dArr2 = this.f7408b;
                double d13 = dArr2[i7][0];
                double d14 = dArr2[i10][0];
                double[][] dArr3 = this.f7409c;
                return z(d11, d12, d13, d14, dArr3[i7][0], dArr3[i10][0]) / d11;
            }
            i7 = i10;
        }
        return 0.0d;
    }

    @Override // pa.e
    public final void u(double[] dArr, double d) {
        double[] dArr2 = this.f7407a;
        int length = dArr2.length;
        double[][] dArr3 = this.f7408b;
        int length2 = dArr3[0].length;
        double d2 = dArr2[0];
        if (d > d2) {
            d2 = dArr2[length - 1];
            if (d < d2) {
                d2 = d;
            }
        }
        int i7 = 0;
        while (i7 < length - 1) {
            int i10 = i7 + 1;
            double d9 = dArr2[i10];
            if (d2 <= d9) {
                double d10 = dArr2[i7];
                double d11 = d9 - d10;
                double d12 = (d2 - d10) / d11;
                for (int i11 = 0; i11 < length2; i11++) {
                    double d13 = dArr3[i7][i11];
                    double d14 = dArr3[i10][i11];
                    double[][] dArr4 = this.f7409c;
                    dArr[i11] = z(d11, d12, d13, d14, dArr4[i7][i11], dArr4[i10][i11]) / d11;
                }
                return;
            }
            i7 = i10;
        }
    }

    @Override // pa.e
    public final double[] v() {
        return this.f7407a;
    }
}
