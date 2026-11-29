package o;

/* JADX INFO: loaded from: classes.dex */
public final class g extends pa.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double[] f7404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double[][] f7405b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double[] f7406c;

    @Override // pa.e
    public final double p(double d) {
        double[] dArr = this.f7404a;
        int length = dArr.length;
        double d2 = dArr[0];
        double[][] dArr2 = this.f7405b;
        if (d <= d2) {
            return (t(d2) * (d - d2)) + dArr2[0][0];
        }
        int i7 = length - 1;
        double d9 = dArr[i7];
        if (d >= d9) {
            return (t(d9) * (d - d9)) + dArr2[i7][0];
        }
        int i10 = 0;
        while (i10 < i7) {
            double d10 = dArr[i10];
            if (d == d10) {
                return dArr2[i10][0];
            }
            int i11 = i10 + 1;
            double d11 = dArr[i11];
            if (d < d11) {
                double d12 = (d - d10) / (d11 - d10);
                return (dArr2[i11][0] * d12) + ((1.0d - d12) * dArr2[i10][0]);
            }
            i10 = i11;
        }
        return 0.0d;
    }

    @Override // pa.e
    public final void q(double d, float[] fArr) {
        double[] dArr = this.f7404a;
        int length = dArr.length;
        double[][] dArr2 = this.f7405b;
        int i7 = 0;
        int length2 = dArr2[0].length;
        double d2 = dArr[0];
        double[] dArr3 = this.f7406c;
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
                double d12 = (d - d11) / (d10 - d11);
                while (i7 < length2) {
                    fArr[i7] = (float) ((dArr2[i14][i7] * d12) + ((1.0d - d12) * dArr2[i12][i7]));
                    i7++;
                }
                return;
            }
            i12 = i14;
        }
    }

    @Override // pa.e
    public final void r(double[] dArr, double d) {
        double[] dArr2 = this.f7404a;
        int length = dArr2.length;
        double[][] dArr3 = this.f7405b;
        int i7 = 0;
        int length2 = dArr3[0].length;
        double d2 = dArr2[0];
        double[] dArr4 = this.f7406c;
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
                double d12 = (d - d11) / (d10 - d11);
                while (i7 < length2) {
                    dArr[i7] = (dArr3[i14][i7] * d12) + ((1.0d - d12) * dArr3[i12][i7]);
                    i7++;
                }
                return;
            }
            i12 = i14;
        }
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000a A[PHI: r3
      0x000a: PHI (r3v6 double) = (r3v0 double), (r3v2 double) binds: [B:3:0x0008, B:6:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // pa.e
    public final double t(double d) {
        double[] dArr = this.f7404a;
        int length = dArr.length;
        double d2 = dArr[0];
        if (d < d2) {
            d = d2;
        } else {
            d2 = dArr[length - 1];
            if (d >= d2) {
                d = d2;
            }
        }
        int i7 = 0;
        while (i7 < length - 1) {
            int i10 = i7 + 1;
            double d9 = dArr[i10];
            if (d <= d9) {
                double d10 = d9 - dArr[i7];
                double[][] dArr2 = this.f7405b;
                return (dArr2[i10][0] - dArr2[i7][0]) / d10;
            }
            i7 = i10;
        }
        return 0.0d;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000f A[PHI: r4
      0x000f: PHI (r4v6 double) = (r4v0 double), (r4v2 double) binds: [B:3:0x000d, B:6:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // pa.e
    public final void u(double[] dArr, double d) {
        double[] dArr2 = this.f7404a;
        int length = dArr2.length;
        double[][] dArr3 = this.f7405b;
        int length2 = dArr3[0].length;
        double d2 = dArr2[0];
        if (d <= d2) {
            d = d2;
        } else {
            d2 = dArr2[length - 1];
            if (d >= d2) {
                d = d2;
            }
        }
        int i7 = 0;
        while (i7 < length - 1) {
            int i10 = i7 + 1;
            double d9 = dArr2[i10];
            if (d <= d9) {
                double d10 = d9 - dArr2[i7];
                for (int i11 = 0; i11 < length2; i11++) {
                    dArr[i11] = (dArr3[i10][i11] - dArr3[i7][i11]) / d10;
                }
                return;
            }
            i7 = i10;
        }
    }

    @Override // pa.e
    public final double[] v() {
        return this.f7404a;
    }
}
