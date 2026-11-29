package o;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class b extends pa.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double[] f7385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a[] f7386b;

    /* JADX WARN: Code duplicated, block: B:16:0x002d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, o.b] */
    public b(int[] iArr, double[] dArr, double[][] dArr2) {
        int i7;
        a[] aVarArr;
        int i10;
        double[] dArr3;
        int i11;
        double[] dArr4 = dArr;
        ?? obj = new Object();
        obj.f7385a = dArr4;
        int i12 = 1;
        obj.f7386b = new a[dArr4.length - 1];
        char c5 = 0;
        int i13 = 0;
        int i14 = 1;
        int i15 = 1;
        b bVar = obj;
        while (true) {
            a[] aVarArr2 = bVar.f7386b;
            if (i13 >= aVarArr2.length) {
                return;
            }
            int i16 = iArr[i13];
            if (i16 == 0) {
                i15 = 3;
            } else if (i16 == i12) {
                i14 = i12;
                i15 = i14;
            } else {
                if (i16 != 2) {
                    if (i16 == 3) {
                        if (i14 != i12) {
                            i14 = i12;
                        }
                        i15 = i14;
                    }
                }
                i14 = 2;
                i15 = i14;
            }
            double d = dArr4[i13];
            int i17 = i13 + 1;
            double d2 = dArr4[i17];
            double[] dArr5 = dArr2[i13];
            double d9 = dArr5[c5];
            boolean z10 = i12;
            int i18 = i13;
            double d10 = dArr5[z10 ? 1 : 0];
            double[] dArr6 = dArr2[i17];
            double d11 = dArr6[c5];
            double d12 = dArr6[z10 ? 1 : 0];
            a aVar = new a();
            aVar.f7384r = false;
            boolean z11 = i15 == z10 ? z10 ? 1 : 0 : false;
            aVar.f7383q = z11;
            aVar.f7371c = d;
            aVar.d = d2;
            double d13 = d2 - d;
            double d14 = 1.0d / d13;
            aVar.f7376i = d14;
            if (3 == i15) {
                aVar.f7384r = z10;
            }
            double d15 = d11 - d9;
            boolean z12 = z11;
            int i19 = i14;
            double d16 = d12 - d10;
            if (aVar.f7384r || Math.abs(d15) < 0.001d || Math.abs(d16) < 0.001d) {
                i7 = i15;
                aVarArr = aVarArr2;
                i10 = 1;
                aVar.f7384r = true;
                aVar.f7372e = d9;
                aVar.f7373f = d11;
                aVar.f7374g = d10;
                aVar.f7375h = d12;
                double dHypot = Math.hypot(d16, d15);
                aVar.f7370b = dHypot;
                aVar.f7380n = dHypot * d14;
                aVar.f7378l = d15 / d13;
                aVar.f7379m = d16 / d13;
            } else {
                aVar.f7369a = new double[101];
                aVar.j = ((double) (z12 ? -1 : 1)) * d15;
                aVar.f7377k = d16 * ((double) (z12 ? 1 : -1));
                aVar.f7378l = z12 ? d11 : d9;
                aVar.f7379m = z12 ? d10 : d12;
                double d17 = d10 - d12;
                int i20 = 0;
                double dHypot2 = 0.0d;
                double d18 = 0.0d;
                double d19 = 0.0d;
                while (true) {
                    dArr3 = a.f7368s;
                    if (i20 >= 91) {
                        break;
                    }
                    double d20 = d18;
                    double radians = Math.toRadians((((double) i20) * 90.0d) / ((double) 90));
                    double dSin = Math.sin(radians) * d15;
                    double dCos = Math.cos(radians) * d17;
                    double d21 = d17;
                    if (i20 > 0) {
                        i11 = i20;
                        dHypot2 += Math.hypot(dSin - d20, dCos - d19);
                        dArr3[i11] = dHypot2;
                    } else {
                        i11 = i20;
                    }
                    i20 = i11 + 1;
                    d19 = dCos;
                    aVarArr2 = aVarArr2;
                    d17 = d21;
                    i15 = i15;
                    d18 = dSin;
                }
                i7 = i15;
                aVarArr = aVarArr2;
                aVar.f7370b = dHypot2;
                for (int i21 = 0; i21 < 91; i21++) {
                    dArr3[i21] = dArr3[i21] / dHypot2;
                }
                int i22 = 0;
                while (true) {
                    double[] dArr7 = aVar.f7369a;
                    if (i22 >= dArr7.length) {
                        break;
                    }
                    double length = ((double) i22) / ((double) (dArr7.length - 1));
                    int iBinarySearch = Arrays.binarySearch(dArr3, length);
                    if (iBinarySearch >= 0) {
                        dArr7[i22] = ((double) iBinarySearch) / ((double) 90);
                    } else if (iBinarySearch == -1) {
                        dArr7[i22] = 0.0d;
                    } else {
                        int i23 = -iBinarySearch;
                        int i24 = i23 - 2;
                        double d22 = dArr3[i24];
                        dArr7[i22] = (((length - d22) / (dArr3[i23 - 1] - d22)) + ((double) i24)) / ((double) 90);
                    }
                    i22++;
                }
                aVar.f7380n = aVar.f7370b * aVar.f7376i;
                i10 = 1;
            }
            aVarArr[i18] = aVar;
            bVar = this;
            dArr4 = dArr;
            i12 = i10;
            i14 = i19;
            i13 = i17;
            i15 = i7;
            c5 = 0;
        }
    }

    @Override // pa.e
    public final double p(double d) {
        a[] aVarArr = this.f7386b;
        a aVar = aVarArr[0];
        double d2 = aVar.f7371c;
        if (d < d2) {
            double d9 = d - d2;
            if (aVar.f7384r) {
                return (d9 * aVarArr[0].f7378l) + aVar.c(d2);
            }
            aVar.g(d2);
            return (aVarArr[0].a() * d9) + aVarArr[0].e();
        }
        if (d > aVarArr[aVarArr.length - 1].d) {
            double d10 = aVarArr[aVarArr.length - 1].d;
            double d11 = d - d10;
            int length = aVarArr.length - 1;
            return (d11 * aVarArr[length].f7378l) + aVarArr[length].c(d10);
        }
        for (int i7 = 0; i7 < aVarArr.length; i7++) {
            a aVar2 = aVarArr[i7];
            if (d <= aVar2.d) {
                if (aVar2.f7384r) {
                    return aVar2.c(d);
                }
                aVar2.g(d);
                return aVarArr[i7].e();
            }
        }
        return Double.NaN;
    }

    @Override // pa.e
    public final void q(double d, float[] fArr) {
        a[] aVarArr = this.f7386b;
        a aVar = aVarArr[0];
        double d2 = aVar.f7371c;
        if (d < d2) {
            double d9 = d - d2;
            if (aVar.f7384r) {
                double dC = aVar.c(d2);
                a aVar2 = aVarArr[0];
                fArr[0] = (float) ((aVar2.f7378l * d9) + dC);
                fArr[1] = (float) ((d9 * aVarArr[0].f7379m) + aVar2.d(d2));
                return;
            }
            aVar.g(d2);
            fArr[0] = (float) ((aVarArr[0].a() * d9) + aVarArr[0].e());
            fArr[1] = (float) ((aVarArr[0].b() * d9) + aVarArr[0].f());
            return;
        }
        if (d <= aVarArr[aVarArr.length - 1].d) {
            for (int i7 = 0; i7 < aVarArr.length; i7++) {
                a aVar3 = aVarArr[i7];
                if (d <= aVar3.d) {
                    if (aVar3.f7384r) {
                        fArr[0] = (float) aVar3.c(d);
                        fArr[1] = (float) aVarArr[i7].d(d);
                        return;
                    } else {
                        aVar3.g(d);
                        fArr[0] = (float) aVarArr[i7].e();
                        fArr[1] = (float) aVarArr[i7].f();
                        return;
                    }
                }
            }
            return;
        }
        double d10 = aVarArr[aVarArr.length - 1].d;
        double d11 = d - d10;
        int length = aVarArr.length - 1;
        a aVar4 = aVarArr[length];
        if (!aVar4.f7384r) {
            aVar4.g(d);
            fArr[0] = (float) aVarArr[length].e();
            fArr[1] = (float) aVarArr[length].f();
        } else {
            double dC2 = aVar4.c(d10);
            a aVar5 = aVarArr[length];
            fArr[0] = (float) ((aVar5.f7378l * d11) + dC2);
            fArr[1] = (float) ((d11 * aVarArr[length].f7379m) + aVar5.d(d10));
        }
    }

    @Override // pa.e
    public final void r(double[] dArr, double d) {
        a[] aVarArr = this.f7386b;
        a aVar = aVarArr[0];
        double d2 = aVar.f7371c;
        if (d < d2) {
            double d9 = d - d2;
            if (aVar.f7384r) {
                double dC = aVar.c(d2);
                a aVar2 = aVarArr[0];
                dArr[0] = (aVar2.f7378l * d9) + dC;
                dArr[1] = (d9 * aVarArr[0].f7379m) + aVar2.d(d2);
                return;
            }
            aVar.g(d2);
            dArr[0] = (aVarArr[0].a() * d9) + aVarArr[0].e();
            dArr[1] = (aVarArr[0].b() * d9) + aVarArr[0].f();
            return;
        }
        if (d <= aVarArr[aVarArr.length - 1].d) {
            for (int i7 = 0; i7 < aVarArr.length; i7++) {
                a aVar3 = aVarArr[i7];
                if (d <= aVar3.d) {
                    if (aVar3.f7384r) {
                        dArr[0] = aVar3.c(d);
                        dArr[1] = aVarArr[i7].d(d);
                        return;
                    } else {
                        aVar3.g(d);
                        dArr[0] = aVarArr[i7].e();
                        dArr[1] = aVarArr[i7].f();
                        return;
                    }
                }
            }
            return;
        }
        double d10 = aVarArr[aVarArr.length - 1].d;
        double d11 = d - d10;
        int length = aVarArr.length - 1;
        a aVar4 = aVarArr[length];
        if (aVar4.f7384r) {
            double dC2 = aVar4.c(d10);
            a aVar5 = aVarArr[length];
            dArr[0] = (aVar5.f7378l * d11) + dC2;
            dArr[1] = (d11 * aVarArr[length].f7379m) + aVar5.d(d10);
            return;
        }
        aVar4.g(d);
        dArr[0] = (aVarArr[length].a() * d11) + aVarArr[length].e();
        dArr[1] = (aVarArr[length].b() * d11) + aVarArr[length].f();
    }

    @Override // pa.e
    public final double t(double d) {
        a[] aVarArr = this.f7386b;
        double d2 = aVarArr[0].f7371c;
        if (d < d2) {
            d = d2;
        }
        if (d > aVarArr[aVarArr.length - 1].d) {
            d = aVarArr[aVarArr.length - 1].d;
        }
        for (int i7 = 0; i7 < aVarArr.length; i7++) {
            a aVar = aVarArr[i7];
            if (d <= aVar.d) {
                if (aVar.f7384r) {
                    return aVar.f7378l;
                }
                aVar.g(d);
                return aVarArr[i7].a();
            }
        }
        return Double.NaN;
    }

    @Override // pa.e
    public final void u(double[] dArr, double d) {
        a[] aVarArr = this.f7386b;
        double d2 = aVarArr[0].f7371c;
        if (d < d2) {
            d = d2;
        } else if (d > aVarArr[aVarArr.length - 1].d) {
            d = aVarArr[aVarArr.length - 1].d;
        }
        for (int i7 = 0; i7 < aVarArr.length; i7++) {
            a aVar = aVarArr[i7];
            if (d <= aVar.d) {
                if (aVar.f7384r) {
                    dArr[0] = aVar.f7378l;
                    dArr[1] = aVar.f7379m;
                    return;
                } else {
                    aVar.g(d);
                    dArr[0] = aVarArr[i7].a();
                    dArr[1] = aVarArr[i7].b();
                    return;
                }
            }
        }
    }

    @Override // pa.e
    public final double[] v() {
        return this.f7385a;
    }
}
