package l;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class b extends s4.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f11284i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public double[] f11285j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Object[] f11286p;

    public /* synthetic */ b() {
    }

    @Override // s4.a
    public final double[] B() {
        switch (this.f11284i) {
            case 0:
                break;
        }
        return this.f11285j;
    }

    @Override // s4.a
    public final double u(double d) {
        switch (this.f11284i) {
            case 0:
                a[] aVarArr = (a[]) this.f11286p;
                double d10 = aVarArr[0].c;
                if (d < d10) {
                    d = d10;
                } else if (d > aVarArr[aVarArr.length - 1].d) {
                    d = aVarArr[aVarArr.length - 1].d;
                }
                for (int i9 = 0; i9 < aVarArr.length; i9++) {
                    a aVar = aVarArr[i9];
                    if (d <= aVar.d) {
                        if (aVar.f11283r) {
                            return aVar.b(d);
                        }
                        aVar.d(d);
                        a aVar2 = aVarArr[i9];
                        return (aVar2.f11275j * aVar2.f11280o) + aVar2.f11277l;
                    }
                }
                return Double.NaN;
            default:
                double[] dArr = this.f11285j;
                int length = dArr.length;
                double d11 = dArr[0];
                double[][] dArr2 = (double[][]) this.f11286p;
                if (d <= d11) {
                    return dArr2[0][0];
                }
                int i10 = length - 1;
                if (d >= dArr[i10]) {
                    return dArr2[i10][0];
                }
                int i11 = 0;
                while (i11 < i10) {
                    double d12 = dArr[i11];
                    if (d == d12) {
                        return dArr2[i11][0];
                    }
                    int i12 = i11 + 1;
                    double d13 = dArr[i12];
                    if (d < d13) {
                        double d14 = (d - d12) / (d13 - d12);
                        return (dArr2[i12][0] * d14) + ((1.0d - d14) * dArr2[i11][0]);
                    }
                    i11 = i12;
                }
                return 0.0d;
        }
    }

    @Override // s4.a
    public final void v(double d, double[] dArr) {
        switch (this.f11284i) {
            case 0:
                a[] aVarArr = (a[]) this.f11286p;
                double d10 = aVarArr[0].c;
                if (d < d10) {
                    d = d10;
                }
                if (d > aVarArr[aVarArr.length - 1].d) {
                    d = aVarArr[aVarArr.length - 1].d;
                }
                for (int i9 = 0; i9 < aVarArr.length; i9++) {
                    a aVar = aVarArr[i9];
                    if (d <= aVar.d) {
                        if (aVar.f11283r) {
                            dArr[0] = aVar.b(d);
                            dArr[1] = aVarArr[i9].c(d);
                        } else {
                            aVar.d(d);
                            a aVar2 = aVarArr[i9];
                            dArr[0] = (aVar2.f11275j * aVar2.f11280o) + aVar2.f11277l;
                            dArr[1] = (aVar2.f11276k * aVar2.f11281p) + aVar2.f11278m;
                        }
                    }
                    break;
                }
                break;
            default:
                double[] dArr2 = this.f11285j;
                int length = dArr2.length;
                double[][] dArr3 = (double[][]) this.f11286p;
                int i10 = 0;
                int length2 = dArr3[0].length;
                if (d <= dArr2[0]) {
                    for (int i11 = 0; i11 < length2; i11++) {
                        dArr[i11] = dArr3[0][i11];
                    }
                } else {
                    int i12 = length - 1;
                    if (d >= dArr2[i12]) {
                        while (i10 < length2) {
                            dArr[i10] = dArr3[i12][i10];
                            i10++;
                        }
                    } else {
                        int i13 = 0;
                        while (i13 < i12) {
                            if (d == dArr2[i13]) {
                                for (int i14 = 0; i14 < length2; i14++) {
                                    dArr[i14] = dArr3[i13][i14];
                                }
                            }
                            int i15 = i13 + 1;
                            double d11 = dArr2[i15];
                            if (d < d11) {
                                double d12 = dArr2[i13];
                                double d13 = (d - d12) / (d11 - d12);
                                while (i10 < length2) {
                                    dArr[i10] = (dArr3[i15][i10] * d13) + ((1.0d - d13) * dArr3[i13][i10]);
                                    i10++;
                                }
                            } else {
                                i13 = i15;
                            }
                        }
                    }
                }
                break;
        }
    }

    @Override // s4.a
    public final void w(double d, float[] fArr) {
        switch (this.f11284i) {
            case 0:
                a[] aVarArr = (a[]) this.f11286p;
                double d10 = aVarArr[0].c;
                if (d < d10) {
                    d = d10;
                } else if (d > aVarArr[aVarArr.length - 1].d) {
                    d = aVarArr[aVarArr.length - 1].d;
                }
                for (int i9 = 0; i9 < aVarArr.length; i9++) {
                    a aVar = aVarArr[i9];
                    if (d <= aVar.d) {
                        if (aVar.f11283r) {
                            fArr[0] = (float) aVar.b(d);
                            fArr[1] = (float) aVarArr[i9].c(d);
                        } else {
                            aVar.d(d);
                            a aVar2 = aVarArr[i9];
                            fArr[0] = (float) ((aVar2.f11275j * aVar2.f11280o) + aVar2.f11277l);
                            fArr[1] = (float) ((aVar2.f11276k * aVar2.f11281p) + aVar2.f11278m);
                        }
                    }
                    break;
                }
                break;
            default:
                double[] dArr = this.f11285j;
                int length = dArr.length;
                double[][] dArr2 = (double[][]) this.f11286p;
                int i10 = 0;
                int length2 = dArr2[0].length;
                if (d <= dArr[0]) {
                    for (int i11 = 0; i11 < length2; i11++) {
                        fArr[i11] = (float) dArr2[0][i11];
                    }
                } else {
                    int i12 = length - 1;
                    if (d >= dArr[i12]) {
                        while (i10 < length2) {
                            fArr[i10] = (float) dArr2[i12][i10];
                            i10++;
                        }
                    } else {
                        int i13 = 0;
                        while (i13 < i12) {
                            if (d == dArr[i13]) {
                                for (int i14 = 0; i14 < length2; i14++) {
                                    fArr[i14] = (float) dArr2[i13][i14];
                                }
                            }
                            int i15 = i13 + 1;
                            double d11 = dArr[i15];
                            if (d < d11) {
                                double d12 = dArr[i13];
                                double d13 = (d - d12) / (d11 - d12);
                                while (i10 < length2) {
                                    fArr[i10] = (float) ((dArr2[i15][i10] * d13) + ((1.0d - d13) * dArr2[i13][i10]));
                                    i10++;
                                }
                            } else {
                                i13 = i15;
                            }
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000f A[PHI: r3
      0x000f: PHI (r3v7 double) = (r3v1 double), (r3v3 double) binds: [B:5:0x000d, B:8:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // s4.a
    public final double x(double d) {
        switch (this.f11284i) {
            case 0:
                a[] aVarArr = (a[]) this.f11286p;
                double d10 = aVarArr[0].c;
                if (d < d10) {
                    d = d10;
                }
                if (d > aVarArr[aVarArr.length - 1].d) {
                    d = aVarArr[aVarArr.length - 1].d;
                }
                for (int i9 = 0; i9 < aVarArr.length; i9++) {
                    a aVar = aVarArr[i9];
                    if (d <= aVar.d) {
                        if (aVar.f11283r) {
                            return aVar.f11277l;
                        }
                        aVar.d(d);
                        return aVarArr[i9].a();
                    }
                }
                return Double.NaN;
            default:
                double[] dArr = this.f11285j;
                int length = dArr.length;
                double d11 = dArr[0];
                if (d < d11) {
                    d = d11;
                } else {
                    d11 = dArr[length - 1];
                    if (d >= d11) {
                        d = d11;
                    }
                }
                int i10 = 0;
                while (i10 < length - 1) {
                    int i11 = i10 + 1;
                    double d12 = dArr[i11];
                    if (d <= d12) {
                        double d13 = d12 - dArr[i10];
                        double[][] dArr2 = (double[][]) this.f11286p;
                        return (dArr2[i11][0] - dArr2[i10][0]) / d13;
                    }
                    i10 = i11;
                }
                return 0.0d;
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0016 A[PHI: r4
      0x0016: PHI (r4v7 double) = (r4v1 double), (r4v3 double) binds: [B:5:0x0014, B:8:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // s4.a
    public final void y(double d, double[] dArr) {
        switch (this.f11284i) {
            case 0:
                a[] aVarArr = (a[]) this.f11286p;
                double d10 = aVarArr[0].c;
                if (d < d10) {
                    d = d10;
                } else if (d > aVarArr[aVarArr.length - 1].d) {
                    d = aVarArr[aVarArr.length - 1].d;
                }
                for (int i9 = 0; i9 < aVarArr.length; i9++) {
                    a aVar = aVarArr[i9];
                    if (d <= aVar.d) {
                        if (aVar.f11283r) {
                            dArr[0] = aVar.f11277l;
                            dArr[1] = aVar.f11278m;
                        } else {
                            aVar.d(d);
                            dArr[0] = aVarArr[i9].a();
                            a aVar2 = aVarArr[i9];
                            double d11 = aVar2.f11275j * aVar2.f11281p;
                            double d12 = (-aVar2.f11276k) * aVar2.f11280o;
                            double dHypot = aVar2.f11279n / Math.hypot(d11, d12);
                            dArr[1] = aVar2.f11282q ? (-d12) * dHypot : d12 * dHypot;
                        }
                    }
                    break;
                }
                break;
            default:
                double[] dArr2 = this.f11285j;
                int length = dArr2.length;
                double[][] dArr3 = (double[][]) this.f11286p;
                int length2 = dArr3[0].length;
                double d13 = dArr2[0];
                if (d <= d13) {
                    d = d13;
                } else {
                    d13 = dArr2[length - 1];
                    if (d >= d13) {
                        d = d13;
                    }
                }
                int i10 = 0;
                while (i10 < length - 1) {
                    int i11 = i10 + 1;
                    double d14 = dArr2[i11];
                    if (d <= d14) {
                        double d15 = d14 - dArr2[i10];
                        for (int i12 = 0; i12 < length2; i12++) {
                            dArr[i12] = (dArr3[i11][i12] - dArr3[i10][i12]) / d15;
                        }
                    } else {
                        i10 = i11;
                    }
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0032  */
    /* JADX WARN: Multi-variable type inference failed */
    public b(int[] iArr, double[] dArr, double[][] dArr2) {
        a aVar;
        int i9;
        double[] dArr3;
        b bVar = this;
        double[] dArr4 = dArr;
        bVar.f11285j = dArr4;
        int i10 = 1;
        bVar.f11286p = new a[dArr4.length - 1];
        boolean z10 = false;
        int i11 = 0;
        int i12 = 1;
        int i13 = 1;
        while (true) {
            a[] aVarArr = (a[]) bVar.f11286p;
            if (i11 >= aVarArr.length) {
                return;
            }
            int i14 = iArr[i11];
            if (i14 == 0) {
                i13 = 3;
            } else if (i14 == i10) {
                i12 = i10;
                i13 = i12;
            } else {
                if (i14 != 2) {
                    if (i14 == 3) {
                        if (i12 != i10) {
                            i12 = i10;
                        }
                        i13 = i12;
                    }
                }
                i12 = 2;
                i13 = i12;
            }
            double d = dArr4[i11];
            int i15 = i11 + 1;
            double d10 = dArr4[i15];
            double[] dArr5 = dArr2[i11];
            double d11 = dArr5[z10 ? 1 : 0];
            double d12 = dArr5[i10];
            double[] dArr6 = dArr2[i15];
            int i16 = i11;
            int i17 = i12;
            double d13 = dArr6[z10 ? 1 : 0];
            double d14 = dArr6[i10];
            a aVar2 = new a();
            aVar2.f11283r = z10;
            boolean z11 = i13 == i10 ? i10 : z10;
            aVar2.f11282q = z11;
            aVar2.c = d;
            aVar2.d = d10;
            double d15 = d10 - d;
            double d16 = 1.0d / d15;
            aVar2.f11274i = d16;
            if (3 == i13) {
                aVar2.f11283r = true;
            }
            int i18 = i13;
            double d17 = d13 - d11;
            double d18 = d14 - d12;
            if (aVar2.f11283r || Math.abs(d17) < 0.001d || Math.abs(d18) < 0.001d) {
                aVar = aVar2;
                i9 = 1;
                aVar.f11283r = true;
                aVar.f11270e = d11;
                aVar.f11271f = d13;
                aVar.f11272g = d12;
                aVar.f11273h = d14;
                double dHypot = Math.hypot(d18, d17);
                aVar.f11269b = dHypot;
                aVar.f11279n = dHypot * d16;
                aVar.f11277l = d17 / d15;
                aVar.f11278m = d18 / d15;
            } else {
                aVar2.f11268a = new double[101];
                aVar2.f11275j = ((double) (z11 != 0 ? -1 : 1)) * d17;
                aVar2.f11276k = d18 * ((double) (z11 != 0 ? 1 : -1));
                aVar2.f11277l = z11 != 0 ? d13 : d11;
                aVar2.f11278m = z11 != 0 ? d12 : d14;
                double d19 = d12 - d14;
                int i19 = 0;
                double dHypot2 = 0.0d;
                double d20 = 0.0d;
                double d21 = 0.0d;
                while (true) {
                    dArr3 = a.f11267s;
                    if (i19 >= 91) {
                        break;
                    }
                    a aVar3 = aVar2;
                    double radians = Math.toRadians((((double) i19) * 90.0d) / ((double) 90));
                    double dSin = Math.sin(radians) * d17;
                    double dCos = Math.cos(radians) * d19;
                    if (i19 > 0) {
                        dHypot2 += Math.hypot(dSin - d20, dCos - d21);
                        dArr3[i19] = dHypot2;
                    }
                    i19++;
                    d21 = dCos;
                    d20 = dSin;
                    aVar2 = aVar3;
                }
                double[] dArr7 = dArr3;
                aVar = aVar2;
                aVar.f11269b = dHypot2;
                for (int i20 = 0; i20 < 91; i20++) {
                    dArr7[i20] = dArr7[i20] / dHypot2;
                }
                int i21 = 0;
                while (true) {
                    double[] dArr8 = aVar.f11268a;
                    if (i21 >= dArr8.length) {
                        break;
                    }
                    double length = ((double) i21) / ((double) (dArr8.length - 1));
                    double[] dArr9 = dArr7;
                    int iBinarySearch = Arrays.binarySearch(dArr9, length);
                    if (iBinarySearch >= 0) {
                        dArr8[i21] = iBinarySearch / 90;
                    } else if (iBinarySearch == -1) {
                        dArr8[i21] = 0.0d;
                    } else {
                        int i22 = -iBinarySearch;
                        int i23 = i22 - 2;
                        double d22 = dArr9[i23];
                        dArr8[i21] = (((length - d22) / (dArr9[i22 - 1] - d22)) + ((double) i23)) / ((double) 90);
                    }
                    i21++;
                    dArr7 = dArr9;
                }
                aVar.f11279n = aVar.f11269b * aVar.f11274i;
                i9 = 1;
            }
            aVarArr[i16] = aVar;
            bVar = this;
            dArr4 = dArr;
            i10 = i9;
            i13 = i18;
            i12 = i17;
            i11 = i15;
            z10 = false;
        }
    }
}
