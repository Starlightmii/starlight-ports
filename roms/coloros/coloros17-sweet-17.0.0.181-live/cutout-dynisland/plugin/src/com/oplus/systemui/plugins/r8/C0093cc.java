package com.oplus.systemui.plugins.r8;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.cc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0093cc {
    public final double a;
    public final double b;
    public final double c;
    public final int d;

    public C0093cc(int i) {
        this.d = i;
        C0748zq c0748zq = C0748zq.k;
        int i2 = i & 255;
        double dB = fr.B((16711680 & i) >> 16);
        double dB2 = fr.B((65280 & i) >> 8);
        double dB3 = fr.B(i2);
        double d = (0.18051042d * dB3) + (0.35762064d * dB2) + (0.41233895d * dB);
        double d2 = (0.0722d * dB3) + (0.7152d * dB2) + (0.2126d * dB);
        double d3 = (dB3 * 0.95034478d) + (dB2 * 0.11916382d) + (dB * 0.01932141d);
        double[][] dArr = fr.c;
        double[] dArr2 = dArr[0];
        double d4 = (dArr2[2] * d3) + (dArr2[1] * d2) + (dArr2[0] * d);
        double[] dArr3 = dArr[1];
        double d5 = (dArr3[2] * d3) + (dArr3[1] * d2) + (dArr3[0] * d);
        double[] dArr4 = dArr[2];
        double d6 = (d3 * dArr4[2]) + (d2 * dArr4[1]) + (d * dArr4[0]);
        double[] dArr5 = c0748zq.g;
        double d7 = dArr5[0] * d4;
        double d8 = dArr5[1] * d5;
        double d9 = dArr5[2] * d6;
        double dAbs = Math.abs(d7);
        double d10 = c0748zq.h;
        double dPow = Math.pow((dAbs * d10) / 100.0d, 0.42d);
        double dPow2 = Math.pow((Math.abs(d8) * d10) / 100.0d, 0.42d);
        double dPow3 = Math.pow((Math.abs(d9) * d10) / 100.0d, 0.42d);
        double dSignum = ((Math.signum(d7) * 400.0d) * dPow) / (dPow + 27.13d);
        double dSignum2 = ((Math.signum(d8) * 400.0d) * dPow2) / (dPow2 + 27.13d);
        double dSignum3 = ((Math.signum(d9) * 400.0d) * dPow3) / (dPow3 + 27.13d);
        double d11 = ((((-12.0d) * dSignum2) + (dSignum * 11.0d)) + dSignum3) / 11.0d;
        double d12 = ((dSignum + dSignum2) - (dSignum3 * 2.0d)) / 9.0d;
        double d13 = dSignum2 * 20.0d;
        double d14 = ((21.0d * dSignum3) + ((dSignum * 20.0d) + d13)) / 20.0d;
        double d15 = (((dSignum * 40.0d) + d13) + dSignum3) / 20.0d;
        double degrees = Math.toDegrees(Math.atan2(d12, d11));
        if (degrees < 0.0d) {
            degrees += 360.0d;
        } else if (degrees >= 360.0d) {
            degrees -= 360.0d;
        }
        double radians = Math.toRadians(degrees);
        double d16 = d15 * c0748zq.b;
        double d17 = c0748zq.a;
        double d18 = c0748zq.j;
        double d19 = c0748zq.d;
        double dPow4 = (Math.pow(d16 / d17, d18 * d19) * 100.0d) / 100.0d;
        Math.sqrt(dPow4);
        double d20 = d17 + 4.0d;
        double dPow5 = Math.pow((Math.hypot(d11, d12) * (((((Math.cos(Math.toRadians(degrees < 20.14d ? degrees + 360.0d : degrees) + 2.0d) + 3.8d) * 0.25d) * 3846.153846153846d) * c0748zq.e) * c0748zq.c)) / (d14 + 0.305d), 0.9d) * Math.pow(1.64d - Math.pow(0.29d, c0748zq.f), 0.73d);
        double dSqrt = Math.sqrt(dPow4) * dPow5;
        double d21 = c0748zq.i * dSqrt;
        Math.sqrt((dPow5 * d19) / d20);
        Math.log1p(d21 * 0.0228d);
        Math.cos(radians);
        Math.sin(radians);
        this.a = degrees;
        this.b = dSqrt;
        this.c = (fr.z(Hc.t(new double[]{fr.B((i >> 16) & 255), fr.B((i >> 8) & 255), fr.B(i2)}, fr.d)[1] / 100.0d) * 116.0d) - 16.0d;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0358  */
    /* JADX WARN: Code duplicated, block: B:107:0x035c  */
    /* JADX WARN: Code duplicated, block: B:111:0x0367  */
    /* JADX WARN: Code duplicated, block: B:47:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:50:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:52:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:53:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:56:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:57:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:59:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:61:0x0209  */
    /* JADX WARN: Code duplicated, block: B:62:0x0215  */
    /* JADX WARN: Code duplicated, block: B:63:0x021c  */
    /* JADX WARN: Code duplicated, block: B:65:0x021f  */
    /* JADX WARN: Code duplicated, block: B:67:0x022f  */
    /* JADX WARN: Code duplicated, block: B:68:0x023a  */
    /* JADX WARN: Code duplicated, block: B:69:0x0240  */
    /* JADX WARN: Code duplicated, block: B:71:0x0250  */
    /* JADX WARN: Code duplicated, block: B:72:0x025b  */
    /* JADX WARN: Code duplicated, block: B:76:0x0267  */
    /* JADX WARN: Code duplicated, block: B:78:0x026d  */
    /* JADX WARN: Code duplicated, block: B:80:0x0277  */
    /* JADX WARN: Code duplicated, block: B:83:0x0285  */
    /* JADX WARN: Code duplicated, block: B:85:0x0297  */
    /* JADX WARN: Code duplicated, block: B:86:0x029d  */
    /* JADX WARN: Code duplicated, block: B:91:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:93:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:95:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:97:0x02dd  */
    public static C0093cc a(double d, double d2, double d3) {
        int iE;
        double d4;
        double[] dArr;
        double[] dArr2;
        boolean z;
        int i;
        boolean z2;
        double d5;
        double d6;
        double[] dArr3;
        double dW;
        double[] dArr4;
        int i2;
        double d7;
        double d8;
        int iCeil;
        double dFloor;
        int i3;
        int i4;
        int iFloor;
        double[] dArr5;
        double dW2;
        double d9;
        double d10;
        double d11;
        double d12;
        double d13;
        double d14;
        double d15;
        double[] dArr6;
        double d16;
        double dW3;
        double d17;
        double d18;
        double d19;
        if (d2 < 1.0E-4d || d3 < 1.0E-4d || d3 > 99.9999d) {
            int iP = fr.p(fr.T(d3));
            iE = fr.e(iP, iP, iP);
        } else {
            double dY = (Hc.y(d) / 180.0d) * 3.141592653589793d;
            double dT = fr.T(d3);
            double dSqrt = Math.sqrt(dT) * 11.0d;
            C0748zq c0748zq = C0748zq.k;
            double dPow = 1.0d / Math.pow(1.64d - Math.pow(0.29d, c0748zq.f), 0.73d);
            double dCos = (Math.cos(dY + 2.0d) + 3.8d) * 0.25d * 3846.153846153846d * c0748zq.e * c0748zq.c;
            double dSin = Math.sin(dY);
            double dCos2 = Math.cos(dY);
            int i5 = 0;
            while (true) {
                double[] dArr7 = AbstractC0324kl.j;
                int i6 = 1;
                if (i5 < 5) {
                    double d20 = dPow;
                    double d21 = dSqrt / 100.0d;
                    d4 = dY;
                    double d22 = dSin;
                    double dPow2 = Math.pow(((d2 == 0.0d || dSqrt == 0.0d) ? 0.0d : d2 / Math.sqrt(d21)) * d20, 1.1111111111111112d);
                    double dPow3 = (Math.pow(d21, (1.0d / c0748zq.d) / c0748zq.j) * c0748zq.a) / c0748zq.b;
                    double d23 = (((0.305d + dPow3) * 23.0d) * dPow2) / (((dPow2 * 108.0d) * d22) + (((dPow2 * 11.0d) * dCos2) + (23.0d * dCos)));
                    double d24 = d23 * dCos2;
                    double d25 = d23 * d22;
                    double d26 = dPow3 * 460.0d;
                    double[] dArrT = Hc.t(new double[]{AbstractC0324kl.y(((288.0d * d25) + ((451.0d * d24) + d26)) / 1403.0d), AbstractC0324kl.y(((d26 - (891.0d * d24)) - (261.0d * d25)) / 1403.0d), AbstractC0324kl.y(((d26 - (d24 * 220.0d)) - (d25 * 6300.0d)) / 1403.0d)}, AbstractC0324kl.i);
                    double d27 = dArrT[0];
                    if (d27 >= 0.0d) {
                        double d28 = dArrT[1];
                        if (d28 >= 0.0d) {
                            double d29 = dArrT[2];
                            if (d29 >= 0.0d) {
                                double d30 = (dArr7[2] * d29) + (dArr7[1] * d28) + (dArr7[0] * d27);
                                if (d30 > 0.0d) {
                                    if (i5 != 4) {
                                        double d31 = d30 - dT;
                                        if (Math.abs(d31) >= 0.002d) {
                                            dSqrt -= (d31 * dSqrt) / (d30 * 2.0d);
                                            i5++;
                                            dPow = d20;
                                            dSin = d22;
                                            dY = d4;
                                        }
                                    }
                                    double d32 = dArrT[0];
                                    if (d32 <= 100.01d && dArrT[1] <= 100.01d && dArrT[2] <= 100.01d) {
                                        iE = fr.e(fr.p(d32), fr.p(dArrT[1]), fr.p(dArrT[2]));
                                    }
                                    if (iE == 0) {
                                        dArr = new double[]{-1.0d, -1.0d, -1.0d};
                                        dArr2 = dArr;
                                        z = false;
                                        z2 = true;
                                        d5 = 0.0d;
                                        d6 = 0.0d;
                                        for (i = 0; i < 12; i++) {
                                            d10 = dArr7[0];
                                            d11 = dArr7[i6];
                                            d12 = dArr7[2];
                                            if (i % 4 <= i6) {
                                                d13 = 0.0d;
                                            } else {
                                                d13 = 100.0d;
                                            }
                                            if (i % 2 == 0) {
                                                d14 = 0.0d;
                                            } else {
                                                d14 = 100.0d;
                                            }
                                            if (i < 4) {
                                                d19 = ((dT - (d11 * d13)) - (d12 * d14)) / d10;
                                                if (AbstractC0324kl.z(d19)) {
                                                    dArr6 = new double[]{d19, d13, d14};
                                                } else {
                                                    dArr6 = new double[]{-1.0d, -1.0d, -1.0d};
                                                }
                                            } else if (i < 8) {
                                                d16 = ((dT - (d10 * d14)) - (d12 * d13)) / d11;
                                                if (AbstractC0324kl.z(d16)) {
                                                    dArr6 = new double[]{d14, d16, d13};
                                                } else {
                                                    dArr6 = new double[]{-1.0d, -1.0d, -1.0d};
                                                }
                                            } else {
                                                d15 = ((dT - (d10 * d13)) - (d11 * d14)) / d12;
                                                if (AbstractC0324kl.z(d15)) {
                                                    dArr6 = new double[]{d13, d14, d15};
                                                } else {
                                                    dArr6 = new double[]{-1.0d, -1.0d, -1.0d};
                                                }
                                            }
                                            if (dArr6[0] >= 0.0d) {
                                                dW3 = AbstractC0324kl.w(dArr6);
                                                if (!z) {
                                                    dArr = dArr6;
                                                    dArr2 = dArr;
                                                    d5 = dW3;
                                                    d6 = d5;
                                                    z = true;
                                                } else if (z2 || AbstractC0324kl.g(d5, dW3, d6)) {
                                                    d17 = d5;
                                                    d18 = d4;
                                                    d5 = d17;
                                                    d4 = d18;
                                                    if (AbstractC0324kl.g(d17, d18, dW3)) {
                                                        dArr2 = dArr6;
                                                        z2 = false;
                                                        d6 = dW3;
                                                    } else {
                                                        dArr = dArr6;
                                                        z2 = false;
                                                        d5 = dW3;
                                                    }
                                                }
                                            }
                                            i6 = 1;
                                        }
                                        double[][] dArr8 = {dArr, dArr2};
                                        dArr3 = dArr8[0];
                                        dW = AbstractC0324kl.w(dArr3);
                                        dArr4 = dArr8[i6];
                                        for (i2 = 0; i2 < 3; i2++) {
                                            d7 = dArr3[i2];
                                            d8 = dArr4[i2];
                                            if (d7 == d8) {
                                                if (d7 < d8) {
                                                    iCeil = (int) Math.floor(AbstractC0324kl.P(d7) - 0.5d);
                                                    dFloor = Math.ceil(AbstractC0324kl.P(dArr4[i2]) - 0.5d);
                                                } else {
                                                    iCeil = (int) Math.ceil(AbstractC0324kl.P(d7) - 0.5d);
                                                    dFloor = Math.floor(AbstractC0324kl.P(dArr4[i2]) - 0.5d);
                                                }
                                                i3 = (int) dFloor;
                                                for (i4 = 0; i4 < 8 && Math.abs(i3 - iCeil) > 1; i4++) {
                                                    iFloor = (int) Math.floor(((double) (iCeil + i3)) / 2.0d);
                                                    double d33 = AbstractC0324kl.k[iFloor];
                                                    double d34 = dArr3[i2];
                                                    double d35 = (d33 - d34) / (dArr4[i2] - d34);
                                                    double d36 = dArr3[0];
                                                    double d37 = ((dArr4[0] - d36) * d35) + d36;
                                                    double d38 = dArr3[1];
                                                    double d39 = ((dArr4[1] - d38) * d35) + d38;
                                                    double d40 = dArr3[2];
                                                    dArr5 = new double[]{d37, d39, ((dArr4[2] - d40) * d35) + d40};
                                                    dW2 = AbstractC0324kl.w(dArr5);
                                                    d9 = dW;
                                                    if (AbstractC0324kl.g(d9, d4, dW2)) {
                                                        i3 = iFloor;
                                                        dArr4 = dArr5;
                                                        dW = d9;
                                                    } else {
                                                        iCeil = iFloor;
                                                        dArr3 = dArr5;
                                                        dW = dW2;
                                                    }
                                                }
                                                dW = dW;
                                            }
                                        }
                                        double[] dArr9 = {(dArr3[0] + dArr4[0]) / 2.0d, (dArr3[1] + dArr4[1]) / 2.0d, (dArr3[2] + dArr4[2]) / 2.0d};
                                        iE = fr.e(fr.p(dArr9[0]), fr.p(dArr9[1]), fr.p(dArr9[2]));
                                    }
                                }
                            }
                        }
                    }
                } else {
                    d4 = dY;
                }
                iE = 0;
                if (iE == 0) {
                    dArr = new double[]{-1.0d, -1.0d, -1.0d};
                    dArr2 = dArr;
                    z = false;
                    z2 = true;
                    d5 = 0.0d;
                    d6 = 0.0d;
                    while (i < 12) {
                        d10 = dArr7[0];
                        d11 = dArr7[i6];
                        d12 = dArr7[2];
                        if (i % 4 <= i6) {
                            d13 = 0.0d;
                        } else {
                            d13 = 100.0d;
                        }
                        if (i % 2 == 0) {
                            d14 = 0.0d;
                        } else {
                            d14 = 100.0d;
                        }
                        if (i < 4) {
                            d19 = ((dT - (d11 * d13)) - (d12 * d14)) / d10;
                            if (AbstractC0324kl.z(d19)) {
                                dArr6 = new double[]{d19, d13, d14};
                            } else {
                                dArr6 = new double[]{-1.0d, -1.0d, -1.0d};
                            }
                        } else if (i < 8) {
                            d16 = ((dT - (d10 * d14)) - (d12 * d13)) / d11;
                            if (AbstractC0324kl.z(d16)) {
                                dArr6 = new double[]{d14, d16, d13};
                            } else {
                                dArr6 = new double[]{-1.0d, -1.0d, -1.0d};
                            }
                        } else {
                            d15 = ((dT - (d10 * d13)) - (d11 * d14)) / d12;
                            if (AbstractC0324kl.z(d15)) {
                                dArr6 = new double[]{d13, d14, d15};
                            } else {
                                dArr6 = new double[]{-1.0d, -1.0d, -1.0d};
                            }
                        }
                        if (dArr6[0] >= 0.0d) {
                            dW3 = AbstractC0324kl.w(dArr6);
                            if (!z) {
                                dArr = dArr6;
                                dArr2 = dArr;
                                d5 = dW3;
                                d6 = d5;
                                z = true;
                            } else if (z2) {
                                d17 = d5;
                                d18 = d4;
                                d5 = d17;
                                d4 = d18;
                                if (AbstractC0324kl.g(d17, d18, dW3)) {
                                    dArr2 = dArr6;
                                    z2 = false;
                                    d6 = dW3;
                                } else {
                                    dArr = dArr6;
                                    z2 = false;
                                    d5 = dW3;
                                }
                            } else {
                                d17 = d5;
                                d18 = d4;
                                d5 = d17;
                                d4 = d18;
                                if (AbstractC0324kl.g(d17, d18, dW3)) {
                                    dArr2 = dArr6;
                                    z2 = false;
                                    d6 = dW3;
                                } else {
                                    dArr = dArr6;
                                    z2 = false;
                                    d5 = dW3;
                                }
                            }
                        }
                        i6 = 1;
                    }
                    double[][] dArr10 = {dArr, dArr2};
                    dArr3 = dArr10[0];
                    dW = AbstractC0324kl.w(dArr3);
                    dArr4 = dArr10[i6];
                    while (i2 < 3) {
                        d7 = dArr3[i2];
                        d8 = dArr4[i2];
                        if (d7 == d8) {
                            if (d7 < d8) {
                                iCeil = (int) Math.floor(AbstractC0324kl.P(d7) - 0.5d);
                                dFloor = Math.ceil(AbstractC0324kl.P(dArr4[i2]) - 0.5d);
                            } else {
                                iCeil = (int) Math.ceil(AbstractC0324kl.P(d7) - 0.5d);
                                dFloor = Math.floor(AbstractC0324kl.P(dArr4[i2]) - 0.5d);
                            }
                            i3 = (int) dFloor;
                            while (i4 < 8) {
                                iFloor = (int) Math.floor(((double) (iCeil + i3)) / 2.0d);
                                double d310 = AbstractC0324kl.k[iFloor];
                                double d311 = dArr3[i2];
                                double d312 = (d310 - d311) / (dArr4[i2] - d311);
                                double d313 = dArr3[0];
                                double d314 = ((dArr4[0] - d313) * d312) + d313;
                                double d315 = dArr3[1];
                                double d316 = ((dArr4[1] - d315) * d312) + d315;
                                double d41 = dArr3[2];
                                dArr5 = new double[]{d314, d316, ((dArr4[2] - d41) * d312) + d41};
                                dW2 = AbstractC0324kl.w(dArr5);
                                d9 = dW;
                                if (AbstractC0324kl.g(d9, d4, dW2)) {
                                    i3 = iFloor;
                                    dArr4 = dArr5;
                                    dW = d9;
                                } else {
                                    iCeil = iFloor;
                                    dArr3 = dArr5;
                                    dW = dW2;
                                }
                            }
                            dW = dW;
                        }
                    }
                    double[] dArr11 = {(dArr3[0] + dArr4[0]) / 2.0d, (dArr3[1] + dArr4[1]) / 2.0d, (dArr3[2] + dArr4[2]) / 2.0d};
                    iE = fr.e(fr.p(dArr11[0]), fr.p(dArr11[1]), fr.p(dArr11[2]));
                }
            }
        }
        return new C0093cc(iE);
    }
}
